# Adega - API de loja de vinhos

Loja de vinhos com backend em Java: cadastro, login, catálogo, carrinho e finalização da compra.

## Tecnologias
- Java 25, Spring Boot, Spring Data JPA, MySQL, Docker, BCrypt, JUnit e Maven
- HTML, CSS e JavaScript nas telas

## Funcionalidades
- Visualizar os vinhos
- Cadastrar usuário, fazer login e logout
- Adicionar e remover vinhos do carrinho
- Ver o total e finalizar a compra
- Telas para login, catálogo e carrinho

## Como executar
```bash
export DB_PASSWORD='escolha-uma-senha'
docker run --name adega-mysql -e MYSQL_ROOT_PASSWORD="$DB_PASSWORD" -e MYSQL_DATABASE=adega -p 3306:3306 -d mysql:8.4
bash mvnw spring-boot:run
```

Aguarde o MySQL iniciar antes do último comando. Nas próximas vezes, use `docker start adega-mysql` no lugar do `docker run`.

## Telas
Com a aplicação rodando, acesse `/login.html`, `/catalogo.html` ou `/carrinho.html` na porta 8080.

## Como testar
```bash
bash mvnw test
```

O MySQL precisa estar ligado e a variável `DB_PASSWORD` definida.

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
- O pagamento é simulado
- As telas ainda não têm botões para remover itens e sair
- Próximos passos: criar esses botões e mais testes automatizados