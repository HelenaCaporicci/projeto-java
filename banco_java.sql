CREATE DATABASE cronicas_terra_media;

USE cronicas_terra_media;

-- 1. TRILOGIAS
CREATE TABLE trilogia (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT
);

-- 2. FILMES
CREATE TABLE filme (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(150) NOT NULL,
    ano_lancamento INT NOT NULL,
    sinopse TEXT,
    ordem_narrativa INT NOT NULL,
    id_trilogia INT NOT NULL,

    FOREIGN KEY (id_trilogia)
        REFERENCES trilogia(id)
);

-- 3. PERSONAGENS
CREATE TABLE personagem (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    origem VARCHAR(100),
    historia TEXT,
    tipo VARCHAR(30) NOT NULL
);

-- 4. ESPECIALIZACOES DOS PERSONAGENS

CREATE TABLE hobbit (
    id_personagem INT PRIMARY KEY,
    caracteristica VARCHAR(100),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id)
);

CREATE TABLE humano (
    id_personagem INT PRIMARY KEY,
    reino VARCHAR(100),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id)
);

CREATE TABLE elfo (
    id_personagem INT PRIMARY KEY,
    habilidade VARCHAR(100),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id)
);

CREATE TABLE anao (
    id_personagem INT PRIMARY KEY,
    especialidade VARCHAR(100),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id)
);

CREATE TABLE maia (
    id_personagem INT PRIMARY KEY,
    ordem VARCHAR(100),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id)
);

-- 5. LOCALIDADES
CREATE TABLE localidade (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    regiao VARCHAR(100)
);

-- 6. EVENTOS
CREATE TABLE evento (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    descricao TEXT,
    ordem_cronologica INT NOT NULL,
    id_filme INT NOT NULL,
    id_localidade INT,

    FOREIGN KEY (id_filme)
        REFERENCES filme(id),

    FOREIGN KEY (id_localidade)
        REFERENCES localidade(id)
);

-- 7. BATALHAS
CREATE TABLE batalha (
    id_evento INT PRIMARY KEY,
    resultado VARCHAR(150),
    exercitos_envolvidos VARCHAR(255),

    FOREIGN KEY (id_evento)
        REFERENCES evento(id)
);

-- 8. ARTEFATOS
CREATE TABLE artefato (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    poder VARCHAR(255)
);

-- 9. PERSONAGENS E FILMES
CREATE TABLE personagem_filme (
    id_personagem INT,
    id_filme INT,

    PRIMARY KEY (id_personagem, id_filme),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id),

    FOREIGN KEY (id_filme)
        REFERENCES filme(id)
);

-- 10. PERSONAGENS E EVENTOS
CREATE TABLE personagem_evento (
    id_personagem INT,
    id_evento INT,

    PRIMARY KEY (id_personagem, id_evento),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id),

    FOREIGN KEY (id_evento)
        REFERENCES evento(id)
);

-- 11. PERSONAGENS E ARTEFATOS
CREATE TABLE personagem_artefato (
    id_personagem INT,
    id_artefato INT,

    PRIMARY KEY (id_personagem, id_artefato),

    FOREIGN KEY (id_personagem)
        REFERENCES personagem(id),

    FOREIGN KEY (id_artefato)
        REFERENCES artefato(id)
);

-- 12. RELACIONAMENTOS ENTRE PERSONAGENS
CREATE TABLE relacao_personagem (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_personagem_a INT NOT NULL,
    id_personagem_b INT NOT NULL,
    tipo_relacao VARCHAR(50) NOT NULL,
    descricao TEXT,

    FOREIGN KEY (id_personagem_a)
        REFERENCES personagem(id),

    FOREIGN KEY (id_personagem_b)
        REFERENCES personagem(id),

    CHECK (id_personagem_a <> id_personagem_b)
);



-- TRILOGIAS

INSERT INTO trilogia (nome, descricao) VALUES
('O Hobbit', 'A jornada de Bilbo Bolseiro e a companhia de Thorin'),
('O Senhor dos Anéis', 'A jornada para destruir o Um Anel');

-- FILMES

INSERT INTO filme
(titulo, ano_lancamento, sinopse, ordem_narrativa, id_trilogia)
VALUES
(
    'Uma Jornada Inesperada',
    2012,
    'Bilbo acompanha Gandalf e um grupo de anoes em uma jornada para recuperar Erebor.',
    1,
    1
),
(
    'A Desolacao de Smaug',
    2013,
    'Bilbo e a companhia continuam sua jornada e enfrentam o dragao Smaug.',
    2,
    1
),
(
    'A Batalha dos Cinco Exercitos',
    2014,
    'A disputa pela Montanha Solitaria resulta em uma grande batalha.',
    3,
    1
),
(
    'A Sociedade do Anel',
    2001,
    'Frodo recebe a missao de destruir o Um Anel.',
    4,
    2
),
(
    'As Duas Torres',
    2002,
    'A Sociedade se divide enquanto a guerra contra Sauron se intensifica.',
    5,
    2
),
(
    'O Retorno do Rei',
    2003,
    'A batalha final pela Terra Media acontece enquanto Frodo se aproxima da Montanha da Perdicao.',
    6,
    2
);



INSERT INTO personagem
(nome, descricao, origem, historia, tipo)
VALUES
('Bilbo Bolseiro', 'Hobbit aventureiro', 'Condado',
 'Participou da jornada para recuperar Erebor e encontrou o Um Anel.',
 'Hobbit'),

('Frodo Bolseiro', 'Portador do Um Anel', 'Condado',
 'Recebeu a responsabilidade de levar o Um Anel até Mordor.',
 'Hobbit'),

('Samwise Gamgee', 'Companheiro de Frodo', 'Condado',
 'Acompanhou Frodo durante sua jornada para destruir o Anel.',
 'Hobbit'),

('Merry Brandebuque', 'Hobbit da Sociedade', 'Condado',
 'Acompanhou os acontecimentos da Sociedade do Anel.',
 'Hobbit'),

('Pippin Tûk', 'Hobbit da Sociedade', 'Condado',
 'Participou da jornada e dos acontecimentos da guerra.',
 'Hobbit'),

('Aragorn', 'Herdeiro de Isildur', 'Terra Media',
 'Ajudou a proteger a Sociedade e liderou os povos livres na guerra.',
 'Humano'),

('Boromir', 'Guerreiro de Gondor', 'Gondor',
 'Participou da Sociedade e foi tentado pelo poder do Um Anel.',
 'Humano'),

('Thorin Escudo de Carvalho', 'Lider da companhia de anoes', 'Erebor',
 'Liderou a expedicao para recuperar o reino sob a Montanha.',
 'Anao'),

('Gimli', 'Guerreiro anao', 'Montanhas Azuis',
 'Participou da Sociedade do Anel e lutou contra as forcas de Sauron.',
 'Anao'),

('Legolas', 'Principe elfo', 'Floresta das Trevas',
 'Participou da companhia de Thorin e posteriormente da Sociedade.',
 'Elfo'),

('Elrond', 'Senhor de Valfenda', 'Valfenda',
 'Ajudou os povos livres da Terra Media em diferentes momentos da historia.',
 'Elfo'),

('Gandalf', 'Mago da Terra Media', 'Terra Media',
 'Orientou Bilbo e Frodo em suas respectivas jornadas.',
 'Maia'),

('Saruman', 'Mago corrompido pelo poder', 'Isengard',
 'Abandonou sua antiga alianca e passou a servir seus proprios interesses.',
 'Maia');



-- HOBBITS
INSERT INTO hobbit VALUES
(1, 'Coragem e curiosidade'),
(2, 'Resistencia ao poder do Anel'),
(3, 'Lealdade e coragem'),
(4, 'Espontaneidade'),
(5, 'Curiosidade e coragem');

-- HUMANOS
INSERT INTO humano VALUES
(6, 'Gondor'),
(7, 'Gondor');

-- ANOES
INSERT INTO anao VALUES
(8, 'Lideranca e combate'),
(9, 'Forca e resistencia');

-- ELFOS
INSERT INTO elfo VALUES
(10, 'Arco e flecha'),
(11, 'Sabedoria e conhecimento');

-- MAIAR
INSERT INTO maia VALUES
(12, 'Istari'),
(13, 'Istari');



INSERT INTO localidade (nome, descricao, regiao) VALUES
('Condado', 'Terra natal dos hobbits.', 'Eriador'),
('Valfenda', 'Refugio dos elfos governado por Elrond.', 'Eriador'),
('Erebor', 'Reino dos anoes sob a Montanha Solitaria.', 'Terra Media'),
('Floresta das Trevas', 'Floresta habitada por elfos e criaturas perigosas.', 'Rhovanion'),
('Moria', 'Antigo reino anao nas Montanhas Sombrias.', 'Montanhas Sombrias'),
('Abismo de Helm', 'Fortaleza onde ocorreu uma grande batalha.', 'Rohan'),
('Gondor', 'Reino dos homens com capital em Minas Tirith.', 'Terra Media'),
('Mordor', 'Territorio de Sauron.', 'Terra Media'),
('Montanha da Perdicao', 'Local onde o Um Anel foi destruido.', 'Mordor');



INSERT INTO evento
(nome, descricao, ordem_cronologica, id_filme, id_localidade)
VALUES
('Bilbo encontra o Um Anel',
 'Bilbo encontra o anel nas cavernas de Gollum.',
 1, 1, NULL),

('A Batalha dos Cinco Exercitos',
 'Diversos exercitos se enfrentam na disputa pela regiao de Erebor.',
 2, 3, 3),

('Formacao da Sociedade do Anel',
 'Representantes de diferentes povos se unem para destruir o Um Anel.',
 3, 4, 2),

('A Sociedade se desfaz',
 'A Sociedade se separa e seus integrantes seguem caminhos diferentes.',
 4, 4, NULL),

('Batalha do Abismo de Helm',
 'Os povos de Rohan enfrentam o exercito de Saruman.',
 5, 5, 6),

('Batalha dos Campos do Pelennor',
 'Gondor e seus aliados enfrentam as forcas de Mordor.',
 6, 6, 7),

('Destruicao do Um Anel',
 'O Um Anel e destruido na Montanha da Perdicao.',
 7, 6, 9);

INSERT INTO batalha
(id_evento, resultado, exercitos_envolvidos)
VALUES
(2, 'Vitoria dos povos aliados',
 'Anões, elfos, homens, orcs e wargs'),

(5, 'Vitoria dos defensores',
 'Rohan contra as forcas de Saruman'),

(6, 'Vitoria dos povos livres',
 'Gondor, Rohan e aliados contra Mordor');



INSERT INTO artefato (nome, descricao, poder) VALUES
('Um Anel',
 'Artefato criado por Sauron para controlar os outros anéis de poder.',
 'Concede poder e corrompe seu portador.'),

('Ferrão',
 'Espada encontrada por Bilbo durante sua aventura.',
 'Brilha quando orcs estão próximos.'),

('Andúril',
 'Espada reforjada a partir dos fragmentos de Narsil.',
 'Simboliza a herança dos reis de Gondor.'),

('Arkenstone',
 'Joia preciosa do reino dos anões de Erebor.',
 'Possui grande valor simbólico para os anões.'),

('Cota de Mithril',
 'Armadura especial recebida por Bilbo.',
 'Oferece grande proteção ao usuário.'),

('Frasco de Galadriel',
 'Presente dado por Galadriel a Frodo.',
 'Emite uma luz capaz de ajudar em momentos de escuridão.');



INSERT INTO personagem_filme (id_personagem, id_filme) VALUES
-- Bilbo
(1,1), (1,2), (1,3), (1,4), (1,6),

-- Frodo
(2,4), (2,5), (2,6),

-- Sam
(3,4), (3,5), (3,6),

-- Merry
(4,4), (4,5), (4,6),

-- Pippin
(5,4), (5,5), (5,6),

-- Aragorn
(6,4), (6,5), (6,6),

-- Boromir
(7,4),

-- Thorin
(8,1), (8,2), (8,3),

-- Gimli
(9,4), (9,5), (9,6),

-- Legolas
(10,2), (10,3), (10,4), (10,5), (10,6),

-- Elrond
(11,1), (11,2), (11,3), (11,4),

-- Gandalf
(12,1), (12,2), (12,3), (12,4), (12,5), (12,6),

-- Saruman
(13,1), (13,2), (13,3), (13,4), (13,5);



INSERT INTO personagem_artefato
(id_personagem, id_artefato)
VALUES
(1,1), -- Bilbo e Um Anel
(1,2), -- Bilbo e Ferrão
(1,5), -- Bilbo e Cota de Mithril
(2,1), -- Frodo e Um Anel
(2,2), -- Frodo e Ferrão
(2,6), -- Frodo e Frasco de Galadriel
(6,3); -- Aragorn e Anduril



INSERT INTO relacao_personagem
(id_personagem_a, id_personagem_b, tipo_relacao, descricao)
VALUES
(1,2, 'Parentesco', 'Bilbo e Frodo são parentes.'),
(2,3, 'Amizade', 'Sam acompanha Frodo em sua jornada.'),
(6,10, 'Amizade', 'Aragorn e Legolas são companheiros.'),
(6,9, 'Amizade', 'Aragorn e Gimli são companheiros.'),
(12,2, 'Orientacao', 'Gandalf orienta Frodo em sua missão.'),
(8,1, 'Alianca', 'Bilbo acompanha Thorin em sua jornada.');



INSERT INTO personagem_evento
(id_personagem, id_evento)
VALUES
(1,1), -- Bilbo encontra o Anel
(8,2), -- Thorin na Batalha dos Cinco Exércitos
(10,2), -- Legolas na Batalha dos Cinco Exércitos
(12,3), -- Gandalf na formação da Sociedade
(2,3), -- Frodo na formação da Sociedade
(6,3), -- Aragorn na formação da Sociedade
(7,4), -- Boromir na separação da Sociedade
(2,4), -- Frodo na separação da Sociedade
(6,5), -- Aragorn no Abismo de Helm
(9,5), -- Gimli no Abismo de Helm
(10,5), -- Legolas no Abismo de Helm
(6,6), -- Aragorn nos Campos do Pelennor
(2,7), -- Frodo na destruição do Anel
(3,7); -- Sam na destruição do Anel


SELECT
    f.titulo,
    f.ano_lancamento,
    t.nome AS trilogia
FROM filme f
JOIN trilogia t
    ON f.id_trilogia = t.id
ORDER BY f.ordem_narrativa;

SELECT
    nome,
    origem,
    tipo
FROM personagem
ORDER BY nome;

SELECT
    p.nome AS personagem,
    f.titulo AS filme
FROM personagem p
JOIN personagem_filme pf
    ON p.id = pf.id_personagem
JOIN filme f
    ON f.id = pf.id_filme
WHERE p.nome = 'Gandalf';

SELECT
    e.nome AS acontecimento,
    f.titulo AS filme,
    l.nome AS localidade
FROM evento e
JOIN filme f
    ON e.id_filme = f.id
LEFT JOIN localidade l
    ON e.id_localidade = l.id
ORDER BY e.ordem_cronologica;


SELECT
    p.nome AS personagem,
    a.nome AS artefato,
    a.descricao
FROM personagem p
JOIN personagem_artefato pa
    ON p.id = pa.id_personagem
JOIN artefato a
    ON pa.id_artefato = a.id
WHERE p.nome = 'Frodo Bolseiro';

