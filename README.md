# API REST — Gestão de Categorias e Equipamentos

Implementação do desafio usando Java 21, Spring Boot, Spring Web, Spring Data JPA, PostgreSQL, Flyway e Spring Security com JWT (Bearer).

## Requisitos
- JDK 21+
- Maven 3.9+
- Docker + Docker Compose (ou PostgreSQL 16 instalado)

## Como executar
1. Na raiz do projeto, suba o banco:
   ```bash
   docker compose up -d
   ```
2. Execute a aplicação:
   ```bash
   mvn spring-boot:run
   ```
3. A API ficará disponível em `http://localhost:8080`. O Flyway cria as tabelas automaticamente na primeira execução. Os usuários de teste são inseridos pela inicialização da aplicação.

Variáveis de ambiente opcionais: `DB_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET` (Base64, mínimo 32 bytes) e `JWT_EXPIRATION_MS`.

## Usuários de teste
| Perfil | E-mail | Senha |
|---|---|---|
| ADMIN | admin@empresa.com | 123456 |
| USUARIO | usuario@empresa.com | 123456 |

As senhas são armazenadas com BCrypt. **Altere as credenciais e a chave JWT antes de qualquer uso real.**

## Autenticação
`POST /api/auth/login` (única rota pública):
```json
{ "email": "admin@empresa.com", "senha": "123456" }
```
Resposta:
```json
{ "token": "<jwt>", "tipo": "Bearer" }
```
Nas demais requisições, envie:
`Authorization: Bearer <token>`

Credenciais inválidas retornam HTTP 401.

## Endpoints

| Método | Rota | Permissão | Descrição |
|---|---|---|---|
| POST | `/api/auth/login` | Pública | Autenticação |
| POST | `/api/categorias` | ADMIN | Cadastrar categoria |
| GET | `/api/categorias` | ADMIN, USUARIO | Listar categorias |
| GET | `/api/categorias/{id}` | ADMIN, USUARIO | Consultar categoria |
| PUT | `/api/categorias/{id}` | ADMIN | Alterar categoria |
| DELETE | `/api/categorias/{id}` | ADMIN | Remover categoria sem equipamentos vinculados |
| POST | `/api/equipamentos` | ADMIN | Cadastrar equipamento |
| GET | `/api/equipamentos` | ADMIN, USUARIO | Listar e filtrar equipamentos |
| GET | `/api/equipamentos/{id}` | ADMIN, USUARIO | Consultar equipamento |
| PUT | `/api/equipamentos/{id}` | ADMIN | Alterar equipamento |
| PATCH | `/api/equipamentos/{id}/status` | ADMIN | Alterar somente o status |
| DELETE | `/api/equipamentos/{id}` | ADMIN | Remover equipamento |

### Filtros de equipamentos
- `/api/equipamentos?status=DISPONIVEL`
- `/api/equipamentos?categoriaId=1`
- Os dois filtros podem ser combinados: `/api/equipamentos?status=DISPONIVEL&categoriaId=1`

### Exemplos de payload

Categoria:
```json
{ "nome": "Informática", "descricao": "Equipamentos de tecnologia" }
```

Equipamento:
```json
{
  "patrimonio": "PAT-1001",
  "nome": "Notebook Dell",
  "descricao": "Notebook para desenvolvimento",
  "status": "DISPONIVEL",
  "categoriaId": 1
}
```

Alteração parcial do status:
```json
{ "status": "MANUTENCAO" }
```

Valores aceitos para status: `DISPONIVEL`, `EM_USO`, `MANUTENCAO`.

## Regras implementadas
- IDs gerados automaticamente.
- Nome da categoria obrigatório, entre 3 e 80 caracteres, único (sem distinção entre maiúsculas/minúsculas).
- Patrimônio obrigatório e único; nome do equipamento obrigatório, entre 3 e 100 caracteres.
- Descrições opcionais, limitadas a 255 caracteres.
- Todo equipamento pertence a uma categoria; uma categoria pode ter vários equipamentos.
- Somente ADMIN cadastra, altera e remove dados; ADMIN e USUARIO consultam.
- Senhas com hash BCrypt; JWT stateless; endpoints protegidos por Bearer.
- Validações e respostas HTTP apropriadas para dados inválidos, conflitos e recursos inexistentes.

## Observações
O desafio especifica PostgreSQL com banco `exame_final`. A configuração padrão e o `docker-compose.yml` já usam esse nome. A chave JWT padrão é apenas para desenvolvimento. Em produção, defina uma chave Base64 forte via `JWT_SECRET`.
