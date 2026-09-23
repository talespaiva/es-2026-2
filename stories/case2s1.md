# Histórias de usuário

> Sistema de organização de partidas de futebol amador

### História 1

> Como um jogador, eu gostaria acessar minhas estatísticas para que eu possa visualizar minha velocidade máxima, distância percorrida, gols feitos, assistências dadas.

> Dado que existe uma partida no sistema <br> Quando essa partida for iniciada <br> Então as estatísticas começam a ser coletadas, monitoradas e armazenadas no banco de dados.

> Dado que existe uma partida no sistema <br> Quando essa partida terminar <br> Então as estatísticas param de ser coletadas.

> Dado que estou na tela de visualizar métricas pessoais (jogador) <br> Quando eu clicar no botão "visualizar dados" <br> Então eu posso visualizar meus dados ordenados cronologicamente.

### Caso de uso

Disponibilizar Estatísticas do Jogador

Ator: Cliente tipo Jogador

**Fluxo normal:**
1. <u>Autenticar como Jogador</u>
2. Jogador clica no botão "visualizar dados" do dashboard
3. Jogador informa a data desejada
4. Sistema mostra partidas em que o jogador participou na data escolhida
5. Jogador informa a partida desejada
6. Sistema mostra gráficos estatísticos

**Extensões:**

3. a. Se nao tiver partidas na data informada, solicitar nova data
