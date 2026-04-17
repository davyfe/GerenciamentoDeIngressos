create database projeto;
use projeto;

create table Pessoa (
	id integer not null auto_increment primary key,
    nome varchar(100),
    cpf varchar(16),
    email varchar(100),
    senha varchar(50),
    telefone varchar(15),
    dataNasc varchar(10),
    tipo varchar(5)
);

insert into Pessoa (nome, cpf, email, senha, telefone, dataNasc, tipo)
values ('admin', null, 'administrador@email.com', 'admin', null, null, 'admin');

insert into Pessoa (nome, cpf, email, senha, telefone, dataNasc, tipo)
values ('Davy', '102.435.003-38', 'davy@email.com', 'password', '(82) 99349-4193', '18/03/2009', 'comum');

select * from Pessoa;

create table Filmes (
	id_filme integer not null auto_increment primary key,
    codigo integer(4),
    titulo varchar(150),
    genero varchar(50),
	sinopse text,
    diretor varchar(100),
    ano varchar(12),
    clasIndicativa varchar(5), -- alterei para varchar
    duracao int (5), -- em minutos
    caminho varchar(500)
);

select * from Filmes;

create table Sala (
	id_sala integer not null auto_increment primary key,
	numeroSala integer not null,
    statusS boolean
);

select * from Sala;

create table Sessao (
	id_sessao integer not null auto_increment primary key,
	id_filme int,
	id_sala int,
    hora varchar(5),
    dataS varchar(10)
);

select * from Sessao; 

create table Ingresso (
	id_ingresso integer not null auto_increment primary key,
    id_sessao int,
    id int,
    preco float
);

select * from Ingresso;