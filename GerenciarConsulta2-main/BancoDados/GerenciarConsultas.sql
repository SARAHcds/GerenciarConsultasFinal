Drop database db_consultas;

Create database db_consultas;

Use db_consultas;

CREATE TABLE IF NOT EXISTS Cliente (
                                       id INT PRIMARY KEY AUTO_INCREMENT,
                                       nome VARCHAR(150) NOT NULL,
    cpf varchar(11) NOT NULL,
    email VARCHAR(150) NOT NULL,
    telefone VARCHAR(11) NOT NULL,
    nascimento DATE NOT NULL
    );


CREATE TABLE IF NOT EXISTS Medico (
                                      id INT PRIMARY KEY AUTO_INCREMENT,
                                      nome varchar(150) not null,
    cpf varchar(11) not null,
    senha varchar(8) not null,
    telefone varchar(11) not null,
    especialidade varchar(30),
    status VARCHAR(15) DEFAULT 'ATIVO'
    );


Create table if not exists Consulta (
                                        protocolo bigint primary key auto_increment,
                                        data_consulta date not null,
                                        hora_consulta time not null,
                                        status varchar(15),
    id_cliente int,
    foreign key (id_cliente) references Cliente(id),
    id_medico int,
    foreign key (id_medico) references Medico(id)
    );
