Projeto para um aplicativo estilo gympass, implementado em Java. Baseado na implementação feita em TypeScript em aulas da [rocketseat](https://github.com/rocketseat-education/ignite-nodejs-03-api-solid-nodejs), com algumas mudanças.

## RFs (Requisitos funcionais)

- [x] Deve ser possível se cadastrar;
- [x] Deve ser possível se autenticar;
- [x] Deve ser possível obter o perfil de um usuário logado;
- [x] Deve ser possível obter o número de check-ins realizados pelo usuário logado;
- [x] Deve ser possível o usuário obter seu histórico de check-ins;
- [x] Deve ser possível o usuário buscar academias próximas (até 10km);
- [x] Deve ser possível o usuário buscar academias pelo nome;
- [x] Deve ser possível o usuário realizar check-in em uma academia;
- [x] Deve ser possível validar o check-in de um usuário;
- [x] Deve ser possível cadastrar uma academia;

## RNs (Regras de negócio)

- [x] O usuário não deve poder se cadastrar com um e-mail duplicado;
- [x] O usuário não pode fazer 2 check-ins no mesmo dia;
- [x] O usuário não pode fazer check-in se não estiver perto (100m) da academia;
- [x] O check-in só pode ser validado até 20 minutos após criado;

# RNFs (Requisitos não-funcionais)

- [x] A senha do usuário precisa estar criptografada;

## Verificação estática

Com o Docker Desktop aberto, execute na raiz do projeto:

```bash
docker compose build
docker compose run --rm openjml
```

Para verificar apenas algumas classes ou pastas (caminhos relativos a `src/main/java/com/gympass/`; pastas incluem as subpastas):

```bash
docker compose run --rm openjml utils/Coordenada.java
docker compose run --rm openjml usecases/exceptions
docker compose run --rm openjml utils/Coordenada.java repositories
```

O OpenJML também verifica as classes do projeto usadas pelos arquivos informados.

O container executa o OpenJML e é removido ao terminar.
