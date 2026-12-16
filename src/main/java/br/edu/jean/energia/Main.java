package br.edu.jean.energia;

/** Desenvolvido pelo professor Jean Palmeira. */
public final class Main {
    record Rota(int origem, int destino, int capacidade, int custo) {}
    static final class Aresta {
        final int destino, reversa, custo;
        int livre;
        Aresta(int destino, int reversa, int livre, int custo) {
            this.destino=destino; this.reversa=reversa; this.livre=livre; this.custo=custo;
        }
    }
    static long custo(int n, Rota[] rotas, int demanda) {
        var grafo = new java.util.ArrayList<java.util.List<Aresta>>();
        for (int i=0;i<n;i++) grafo.add(new java.util.ArrayList<>());
        for (Rota r : rotas) {
            var a=grafo.get(r.origem()); var b=grafo.get(r.destino());
            int direto=a.size(), reverso=b.size();
            a.add(new Aresta(r.destino(),reverso,r.capacidade(),r.custo()));
            b.add(new Aresta(r.origem(),direto,0,-r.custo()));
        }
        long total=0;
        while (demanda>0) {
            long[] dist=new long[n];
            java.util.Arrays.fill(dist,Long.MAX_VALUE);
            dist[0]=0;
            int[] pai=new int[n];
            Aresta[] caminho=new Aresta[n];
            // Bellman–Ford aceita custos negativos das arestas reversas.
            for(int passo=1;passo<n;passo++)
                for(int u=0;u<n;u++) if(dist[u]!=Long.MAX_VALUE)
                    for(Aresta e:grafo.get(u)) if(e.livre>0 && dist[u]+e.custo<dist[e.destino]) {
                        dist[e.destino]=dist[u]+e.custo;
                        pai[e.destino]=u;
                        caminho[e.destino]=e;
                    }
            if(caminho[n-1]==null) throw new IllegalArgumentException("Demanda inviável");
            int envio=demanda;
            for(int v=n-1;v!=0;v=pai[v]) envio=Math.min(envio,caminho[v].livre);
            for(int v=n-1;v!=0;v=pai[v]) {
                Aresta e=caminho[v];
                e.livre-=envio;
                grafo.get(v).get(e.reversa).livre+=envio;
            }
            demanda-=envio;
            total+=envio*dist[n-1];
        }
        return total;
    }
    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--estudo")) { estudo(); return; }
        if (args.length != 0) throw new IllegalArgumentException("Use --estudo ou execute sem argumentos");
        long resultado=custo(4,new Rota[]{new Rota(0,1,3,2),new Rota(0,2,5,5),
            new Rota(1,3,3,1),new Rota(2,3,5,1)},5);
        if(resultado!=21) throw new AssertionError(resultado);
        System.out.println("Custo mínimo: "+resultado);
    }

    static Rota[] rede(int solar, int precoReserva) {
        return new Rota[]{new Rota(0,1,solar,2),new Rota(0,2,6,precoReserva),
            new Rota(1,3,solar,1),new Rota(2,3,6,1)};
    }
    static long custoEnumerado(int demanda, int solar, int precoReserva) {
        long menor = Long.MAX_VALUE;
        // A enumeração independente serve como oráculo para esta topologia de duas fontes.
        for (int despachoSolar = 0; despachoSolar <= solar; despachoSolar++) {
            int reserva = demanda - despachoSolar;
            if (reserva >= 0 && reserva <= 6)
                menor = Math.min(menor, 3L * despachoSolar + (precoReserva + 1L) * reserva);
        }
        return menor;
    }
    static void estudo() {
        System.out.println("solar,preco_reserva,demanda,custo,custo_marginal_discreto");
        for (int solar : new int[]{0, 2, 5}) for (int preco : new int[]{1, 5, 11}) {
            long anterior = 0;
            for (int demanda=1; demanda<=solar+6; demanda++) {
                long atual = custo(4,rede(solar,preco),demanda);
                if (atual != custoEnumerado(demanda,solar,preco)) throw new AssertionError("Solução subótima");
                System.out.printf("%d,%d,%d,%d,%d%n",solar,preco,demanda,atual,atual-anterior);
                anterior=atual;
            }
        }
    }
}
