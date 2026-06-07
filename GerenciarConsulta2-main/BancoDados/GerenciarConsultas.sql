Drop database db_consultas;

Create database db_consultas;

Use db_consultas;

CREATE TABLE IF NOT EXISTS Cliente (
id INT PRIMARY KEY AUTO_INCREMENT,
nome VARCHAR(150) NOT NULL,
    cpf varchar(11) NOT NULL unique,
    email VARCHAR(150) NOT NULL,
    telefone VARCHAR(11) NOT NULL,
    nascimento DATE NOT NULL
    );


CREATE TABLE IF NOT EXISTS Medico (
id INT PRIMARY KEY AUTO_INCREMENT,
nome varchar(150) not null,
    cpf varchar(11) not null unique,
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



INSERT INTO Medico (nome, cpf, senha, telefone, especialidade, status) VALUES
('João Silva',       '11111111111', '12345678', '11911111111', 'Cardiologia',      'ATIVO'),
('Maria Oliveira',   '22222222222', '12345678', '11922222222', 'Cardiologia',      'ATIVO'),
('Carlos Santos',    '33333333333', '12345678', '11933333333', 'Dermatologia',     'ATIVO'),
('Fernanda Lima',    '44444444444', '12345678', '11944444444', 'Dermatologia',     'ATIVO'),
('Ricardo Souza',    '55555555555', '12345678', '11955555555', 'Ortopedia',        'ATIVO'),
('Patricia Rocha',   '66666666666', '12345678', '11966666666', 'Ortopedia',        'ATIVO'),
('Lucas Pereira',    '77777777777', '12345678', '11977777777', 'Pediatria',        'ATIVO'),
('Juliana Costa',    '88888888888', '12345678', '11988888888', 'Pediatria',        'ATIVO');

INSERT INTO Cliente (nome, cpf, email, telefone, nascimento) VALUES
('Ana Silva',       '12345678901', 'ana.silva@email.com',       '11987654321', '1990-05-12'),
('Bruno Santos',    '23456789012', 'bruno.santos@email.com',    '11987654322', '1988-11-23'),
('Carla Oliveira',  '34567890123', 'carla.oliveira@email.com',  '11987654323', '1995-02-18'),
('Daniel Souza',    '45678901234', 'daniel.souza@email.com',    '11987654324', '1987-07-30'),
('Eduarda Lima',    '56789012345', 'eduarda.lima@email.com',    '11987654325', '1992-09-14'),
('Felipe Costa',    '67890123456', 'felipe.costa@email.com',    '11987654326', '1998-01-08'),
('Gabriela Rocha',  '78901234567', 'gabriela.rocha@email.com',  '11987654327', '1993-12-21'),
('Henrique Alves',  '89012345678', 'henrique.alves@email.com',  '11987654328', '1985-04-10'),
('Isabela Martins', '90123456789', 'isabela.martins@email.com', '11987654329', '2000-06-05'),
('João Pereira',    '01234567890', 'joao.pereira@email.com',    '11987654330', '1991-08-17');

INSERT INTO Consulta (data_consulta, hora_consulta, status, id_cliente, id_medico) VALUES
('2026-06-08', '08:00:00', 'AGENDADA', 1, 5),
('2026-06-08', '09:00:00', 'AGENDADA', 2, 5),
('2026-06-08', '10:00:00', 'AGENDADA', 3, 5),
('2026-06-09', '08:00:00', 'AGENDADA', 4, 5),
('2026-06-09', '09:00:00', 'AGENDADA', 5, 5),
('2026-06-09', '10:00:00', 'AGENDADA', 6, 5),
('2026-06-10', '14:00:00', 'AGENDADA', 7, 5),
('2026-06-10', '15:00:00', 'AGENDADA', 8, 5),
('2026-06-11', '08:00:00', 'AGENDADA', 9, 5),
('2026-06-11', '09:00:00', 'AGENDADA', 10, 5);

select * from Medico;
SELECT * FROM Cliente;
SELECT * FROM Consulta;