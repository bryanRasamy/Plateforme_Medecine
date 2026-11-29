DROP DATABASE plateforme_medecine;

CREATE DATABASE plateforme_medecine;

use plateforme_medecine;

CREATE TABLE role(
    id INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(100),
    sigle VARCHAR(100)
);

INSERT INTO role(libelle, sigle) VALUES
('Medecin','MD'),
('Patient','PT');

CREATE TABLE utilisateur(
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_role INT,
    pseudo VARCHAR(100) UNIQUE,
    password VARCHAR(100),

    FOREIGN KEY (id_role) REFERENCES role(id)
);

INSERT INTO utilisateur(id_role, pseudo, password) VALUES
(1,'Rakoto', '1234'),
(1,'Rabe', '1234'),
(2,'Harena', '1234'),
(2,'Noblette', '1234'),
(2,'Jonathan', '1234');

CREATE TABLE patient(
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_utilisateur INT,
    matricule VARCHAR(20),
    cin VARCHAR(20) UNIQUE,
    nom VARCHAR(100),
    prenom VARCHAR(100),
    Date_naissance DATE,

    FOREIGN KEY (id_utilisateur) REFERENCES utilisateur(id)
);

INSERT INTO patient(id_utilisateur,matricule, cin, nom, prenom, date_naissance) VALUES
(3,'PA001','101241227157','RAKOTOARISON','Harena','2006-02-01'),
(4, 'PA002','101241227158','RAMINIARISOA','Noblette','2000-12-10'),
(5, 'PA003','101241227159','RANDRIAMBOLOLONA','Jonathan','1995-03-20');

