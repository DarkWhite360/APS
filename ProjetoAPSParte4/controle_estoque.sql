CREATE database controle_estoque;
USE controle_estoque;

CREATE TABLE (
	ID int primary key auto_increment,
    nome varchar(100),
    preco decimal(10,2),
    quantidade int(11),
    categoria varchar(50)
);

INSERT INTO produtos  VALUES (1, "CONTROLE", 150.00, 5, "HARDWARE" );

SELECT * FROM produtos ;