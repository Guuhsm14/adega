# Adega - API de loja de vinhos

Uma API de loja de vinhos realizando o login, navegação e conclusão da compra do produto selecionado.

## Tecnologias
- Java 25, Spring Boot, Spring Data JPA, H2, BCrypt, JUnit e Maven

## Funcionalidades
- Visualizar os vinhos
- Cadastrar usuário
- Fazer login
- Adicionar vinhos ao carrinho
- Remover vinhos do carrinho
- Ver o total
- Finalizar a compra
- Efetuar o logout

## Como executar
    bash mvnw spring-boot:run

## Como testar
    bash mvnw test

## Rotas
| Método | Rota | O que faz | Precisa de login? |
|--------|------|-----------|-------------------|
| GET | / | Mensagem de boas-vindas | Não |
| GET | /vinhos | Lista os vinhos | Não |
| GET | /vinhos/{id} | Busca um vinho pelo id | Não |
| POST | /usuarios | Cadastra um usuário | Não |
| POST | /login | Faz o login | Não |
| GET | /sessao | Mostra quem está logado | Sim |
| POST | /logout | Encerra a sessão | Não |
| POST | /carrinho | Adiciona um vinho ao carrinho | Sim |
| GET | /carrinho | Mostra o carrinho | Sim |
| DELETE | /carrinho/{vinhoId} | Remove uma unidade do vinho | Sim |
| GET | /carrinho/total | Calcula o total | Sim |
| POST | /carrinho/finalizar | Finaliza a compra | Sim |

## Limitações e próximos passos
- O banco H2 fica em memória: os dados somem ao reiniciar
- O pagamento é simulado
- Próximos passos: usar MySQL e criar telas em HTML