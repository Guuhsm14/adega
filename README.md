# Adega - API de loja de vinhos

Uma API de loja de vinhos realizando o login, navegação e conclusão da compra do produto selecionado.

## Tecnologias
- Java 25, Spring Boot, Spring Data JPA, MySQL, Docker, BCrypt, JUnit e Maven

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
    export DB_PASSWORD='escolha-uma-senha'
    docker run --name adega-mysql -e MYSQL_ROOT_PASSWORD="$DB_PASSWORD" -e MYSQL_DATABASE=adega -p 3306:3306 -d mysql:8.4
    bash mvnw spring-boot:run

Aguarde o MySQL iniciar antes do último comando. Nas próximas vezes, use `docker start adega-mysql` no lugar do `docker run`.

## Como testar
    bash mvnw test

O MySQL precisa estar ligado e a variável `DB_PASSWORD` definida.

## Rotas
| Método | Rota | O que faz | Precisa de login? |
|--------|------|-----------|----------------