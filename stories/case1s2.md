# Story 2

### Título: Visualizacao de vaga disponiveis no estacionamento do condomínio pelo visitante

<br> Como visitante que vou ao condomínio, eu gostaria verificar a disponibilidade das vagas de estacionamento e reservar por tempo planejado de estadia, para que eu consiga guardar o veículo e planejar minha estadia sem prejudicar os moradores que usam o estacionamento rotativo.

<br> Critérios de Aceitação

<br> Dado que o visitante não esteja logado mas tenha cadastrado o veículo e exista vagas disponíveis no estacionamento do condomínio e seu uso seja para moradores ou visitante, quando o visitante visualizar vaga disponível e clicar para reservar, então poderá reservar ou não, dependendo da disponibilidade,a vaga para o seu veículo durante um tempo limitado a menor que 24h.

### Caso e Uso

> Título: Reservar Vaga como Visitante

> Atores: Usuário Visitante e Condômino

> Fluxo Normal:
1. Visitante pesquisa e seleciona o condomínio a ser visitado
2. Visitante visualiza quais vagas estão disponíveis para reserva
3. Visitante envia requisição para o dono da vaga solicitando reserva
4. O condômino avalia a requisição do visitante
5. Sistema envia o resultado do processamento da requisição para solicitante
> Extensões:
- 4a: Se aprovado a vaga fica indisponível para outros visitantes e disponível para o solicitante
- 4b: Se for reprovado a vaga fica indisponível para o visitante que efetuou a requisição e disponível para outros visitantes