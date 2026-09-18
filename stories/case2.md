# Histórias de usuário

> Sistema de organização de partidas de futebol amador

### História 1

> Como um jogador, eu gostaria acessar minhas estatísticas para que eu possa visualizar minha velocidade máxima, distância percorrida, gols feitos, assistências dadas.

> Dado que existe uma partida no sistema <br> Quando essa partida for iniciada <br> Então as estatísticas começam a ser coletadas, monitoradas e armazenadas no banco de dados.

> Dado que existe uma partida no sistema <br> Quando essa partida terminar <br> Então as estatísticas param de ser coletadas.

> Dado que estou na tela de visualizar métricas pessoais (jogador) <br> Quando eu clicar no botão "visualizar dados" <br> Então eu posso visualizar meus dados ordenados cronologicamente.

### História 2

> Como um visitante, eu gostaria visualizar partidas acontecendo em uma região próxima para que eu possa visualizar local, horário, times, escalação.

> Dado que estou na tela de criar uma partida <br> Quando a partida for criada no sistema <br> Então os visitantes de região próxima do local da partida recebe uma notificação.

> Dado que estou na tela de visualizar uma partida <br> Quando o usuário favoritar essa partida <br> Então o mesmo pode receber atualizações de atividades da partida pela interface da aplicação.

> Dado que estou na tela de visualizar um jogador <br> Quando o usuário favoritar esse jogador <br> Então ele pode acompanhar as estatísticas do jogador pela interface da aplicação.

### História 3

> Como um organizador, eu gostaria de sistematizar o agendamento das partidas para que não tenha colisão de horários para um mesmo local.

> Dado que estou na tela de criar uma partida <br> Quando clico no botão de agendamento <br> Então ficam bloqueados local e horário da partida se os mesmos coincidirem com outro agendamento.

> Dado que estou na tela de editar uma partida <br> Quando clicar em reagendamento/cancelamento <br> Então os usuários finais serão notificados por email.

> Dado que estou na tela de editar uma partida <br> Quando clicar em reagendamento/cancelamento <br> Então o horário agendado é liberado.
