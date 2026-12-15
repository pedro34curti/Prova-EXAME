CREATE TABLE usuarios (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(180) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    perfil VARCHAR(20) NOT NULL CHECK (perfil IN ('ADMIN', 'USUARIO'))
);

CREATE TABLE categorias (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(80) NOT NULL UNIQUE,
    descricao VARCHAR(255),
    CONSTRAINT ck_categoria_nome CHECK (char_length(nome) BETWEEN 3 AND 80)
);

CREATE TABLE equipamentos (
    id BIGSERIAL PRIMARY KEY,
    patrimonio VARCHAR(60) NOT NULL UNIQUE,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    status VARCHAR(20) NOT NULL CHECK (status IN ('DISPONIVEL', 'EM_USO', 'MANUTENCAO')),
    categoria_id BIGINT NOT NULL REFERENCES categorias(id),
    CONSTRAINT ck_equipamento_nome CHECK (char_length(nome) BETWEEN 3 AND 100)
);
CREATE INDEX idx_equipamentos_status ON equipamentos(status);
CREATE INDEX idx_equipamentos_categoria ON equipamentos(categoria_id);
