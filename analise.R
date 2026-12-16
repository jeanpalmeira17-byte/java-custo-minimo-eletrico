# Desenvolvido pelo professor Jean Palmeira.
# Enumera as alocações inteiras que atendem a demanda de duas fontes.
p <- expand.grid(solar = 0:3, reserva = 0:5)
p <- subset(p, solar + reserva == 5)
p$custo <- with(p, 3 * solar + 6 * reserva)
print(p[order(p$custo), ])
stopifnot(min(p$custo) == 21)
