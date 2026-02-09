drop database if exists agenda_telefonica_mvc_v1;

create database agenda_telefonica_mvc_v1;

use agenda_telefonica_mvc_v1;

CREATE TABLE `pessoa` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(150) NOT NULL,
  `email` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
);

CREATE TABLE `telefone` (
  `id` int NOT NULL AUTO_INCREMENT,
  `ddd` varchar(3)  NOT NULL,
  `numero` varchar(10) NOT NULL,
  `id_pessoa` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_telefone_pessoa` (`id_pessoa`),
  CONSTRAINT `fk_telefone_pessoa` FOREIGN KEY (`id_pessoa`) REFERENCES `pessoa` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
);

