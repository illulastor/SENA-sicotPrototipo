#LOS NOMBRES SON RECORTADOS DE ESTA MANERA SI LA VARIABLE ES INSTRUCTOR CENTRO
#SERA INSCEN TOMANDO LAS PRIMERAS 3 LETRAS DE CADA UNO Y SI ES UNA LLAVE FORANEA EJM
#APRENDIZ SERA INSCENAPR INS-TRUCTOR CEN-TRO APR-ENDIZ

CREATE DATABASE SICOT; 
USE SICOT;

CREATE TABLE regional(
codReg INT NOT NULL, #codigo de la regional
nomReg VARCHAR(45) NOT NULL, #nombre de la regionla
PRIMARY KEY(codReg)
);

CREATE TABLE programa(
codPro int NOT NULL, #codigo programa
nomPro varchar (200) NOT NULL, #nombre programa
nivPro enum('Tecnólogo', 'Técnico', 'Auxiliar', 'Operario', 'Especialización Tecnológica') NOT NULL, #nivel de formacion programa
durPro TINYINT NOT NULL, #duracion del programa 12 meses... o tynint
redPro varchar(100) NULL, #red de conocimiento del programa
primary key(codPro)
);

CREATE TABLE aprendiz(
tipDocApr ENUM("CC","TI","CE") NOT NULL, #tipo documento
docApr VARCHAR(15) NOT NULL, #documento
nomApr VARCHAR(30) NOT NULL, #nombre 
aplApr VARCHAR(30) NOT NULL, #apellido
dirApr VARCHAR(150) NOT NULL, #direccion 
telApr VARCHAR(20) NOT NULL, #telefono 
genApr ENUM("Masculino","Femenino") NOT NULL, #genero
corApr VARCHAR(100) NOT NULL, #correo
fecApr TIMESTAMP DEFAULT CURRENT_TIMESTAMP, #fecha creacion
PRIMARY KEY(tipDocApr, docApr),
UNIQUE(telApr),
UNIQUE(corApr)
 );
 
CREATE TABLE instructor(
tipDocIns ENUM("CC","TI","CE") NOT NULL, #tipo documento
docIns VARCHAR(15) NOT NULL, #documento
tipIns ENUM("Planta","Tecnico") NOT NULL, #tipo instructor
espIns VARCHAR(200) NOT NULL, #especialidad
nomIns VARCHAR(30) NOT NULL, #nombre 
aplIns VARCHAR(30) NOT NULL, #apellido 
telIns VARCHAR(20) NOT NULL, #telefono 
corIns VARCHAR(100) NOT NULL, #correo 
fecIns TIMESTAMP DEFAULT CURRENT_TIMESTAMP, #fecha creacion
PRIMARY KEY(tipDocIns, docIns), 
UNIQUE(telIns),
UNIQUE(corIns)
);

CREATE TABLE empleador(
tipDocEmp ENUM("CC","TI","CE") NOT NULL, #tipo documento
docEmp VARCHAR(15) NOT NULL, #documento
nomEmp VARCHAR(30) NOT NULL, #nombre 
aplEmp VARCHAR(30) NOT NULL, #apellido 
nitEmp VARCHAR(15) NOT NULL, #nit empresa
depEmp VARCHAR(30) NOT NULL, #departamento
ciuEmp VARCHAR(30) NOT NULL, #ciudad
dirEmp VARCHAR(150) NOT NULL, #direccion
telEmp VARCHAR(20) NOT NULL, #telefono 
corEmp VARCHAR(100) NOT NULL, #correo 
fecEmp TIMESTAMP DEFAULT CURRENT_TIMESTAMP, #fecha creacion
PRIMARY KEY(tipDocEmp, docEmp), 
UNIQUE(nitEmp), 
UNIQUE(telEmp),
UNIQUE(corEmp)  
);

CREATE TABLE centro(
codCen INT NOT NULL, #codigo centro
cenReg INT NOT NULL, #fk
nomCen VARCHAR(60) NOT NULL, #nombre centro
dirCen VARCHAR(100) NOT NULL, #direccion centro
PRIMARY KEY(codCen),
FOREIGN KEY(cenReg) REFERENCES regional(codReg)
);

CREATE TABLE ficha(
codFic INT NOT NULL, #codigo ficha
ficPro INT NOT NULL, #fk
ficCen INT NOT NULL, #fk
fecIniFic DATE NOT NULL, #fecha inicio ficha
fecFinFic DATE NOT NULL, #fecha fin ficha
estFic ENUM("Activa","Finalizada","Cancelada") NOT NULL, #estado ficha
jorFic  ENUM("Diurna","Nocturna","Mixta") NOT NULL, #tipo de jornada
modFic ENUM("Presencial","Virtual") NOT NULL, #tipo de jornada
horUniFic TIME NOT NULL, #hora inicio de jornada
horFinfic TIME NOT NULL, #tipo fin de jornada
ambFic VARCHAR(20) NULL, #ambiente de formacion
PRIMARY KEY(codFic),
FOREIGN KEY(ficPro) REFERENCES programa(codPro),
FOREIGN KEY(ficCen) REFERENCES centro(codCen)
);

CREATE TABLE instructorCentro( 
idInsCen INT AUTO_INCREMENT NOT NULL, #id instructor centro
tipDocIns ENUM("CC","TI","CE") NOT NULL, #fk
docIns VARCHAR(15) NOT NULL, #fk
insCenCen INT NOT NULL, #fk
fecInsCen DATE NOT NULL, #fecha instructor centro
estInsCen ENUM("Activa","Inactiva","Temporal") DEFAULT "Activa" NOT NULL,  #estado de instructor en centro
PRIMARY KEY(idInsCen), 
FOREIGN KEY (tipDocIns, docIns) REFERENCES instructor(tipDocIns, docIns),
FOREIGN KEY(insCenCen) REFERENCES centro(codCen) 
); 

CREATE TABLE aprendizFicha( 
idAprFic INT AUTO_INCREMENT NOT NULL, #id aprendiz ficha
tipDocApr ENUM("CC","TI","CE") NOT NULL, #fk
docApr VARCHAR(15) NOT NULL, #fk
aprFicFic INT NOT NULL, #fk
fecAprFic DATE NOT NULL, #fecha aprendiz ficha
estApr ENUM("Activo","Retirado","Suspendido","Graduado"), #estado de aprendiz en ficha
PRIMARY KEY(idAprFic), 
FOREIGN KEY (tipDocApr, docApr) 
REFERENCES aprendiz(tipDocApr, docApr),
FOREIGN KEY(aprFicFic) REFERENCES ficha(codFic), 
UNIQUE(tipDocApr, docApr, aprFicFic) 
);

CREATE TABLE contratoAprendiz( 
idConApr INT AUTO_INCREMENT NOT NULL, #id contrato
tipDocEmp ENUM("CC","TI","CE") NOT NULL, #fk
docEmp VARCHAR(15) NOT NULL, #fk
conAprAprFic INT NOT NULL, #fk
salConApr DECIMAL(15,2) NOT NULL, #salario aprendiz en contrato
fecIniConApr DATE NOT NULL, #fecha inicio contrato
fecFinConApr DATE NOT NULL, #fecha fin contrato
estConApr ENUM("Activo","Finalizado","Suspendido") DEFAULT "Activo" NOT NULL, 
PRIMARY KEY(idConApr), 
FOREIGN KEY (tipDocEmp, docEmp) REFERENCES empleador(tipDocEmp, docEmp), 
FOREIGN KEY(conAprAprFic) REFERENCES aprendizFicha(idAprFic)
);

CREATE TABLE periodoAsignado( 
idPerAsi INT AUTO_INCREMENT NOT NULL, #id periodo asignado
perAsiFic INT NOT NULL, #fk
perAsiInsCen INT NOT NULL, #fk
fecIniPerAsi DATE NOT NULL, #fecha inicio periodo asignado
fecFinPerAsi DATE NOT NULL, #fecha fin  periodo asignado
horPerAsi INT NOT NULL, #total de horas
estPerAsi ENUM("Activo","Finalizado") DEFAULT "Activo" NOT NULL, #estado del periodo asignado
PRIMARY KEY(idPerAsi), 
FOREIGN KEY(perAsiFic) REFERENCES ficha(codFic), 
FOREIGN KEY(perAsiInsCen) REFERENCES instructorCentro(idInsCen)
 );
 
CREATE TABLE asistencia(
idAsi INT AUTO_INCREMENT NOT NULL, #id asistencia
asiAprFic INT NOT NULL, #fk
asiPerAsi INT NOT NULL, #fk
horEntAsi TIME NULL, #hora entrada
horSalAsi TIME NULL, #hora salida
obsAsi VARCHAR(200) NULL, #observacion asistencia
tipAsi ENUM("Asistido","No asistido") NOT NULL, #tipo asistencia
fecAsi DATE NOT NULL, #fecha asistencia
PRIMARY KEY(idAsi),
FOREIGN KEY(asiAprFic) REFERENCES aprendizFicha(idAprFic),
FOREIGN KEY(asiPerAsi) REFERENCES periodoAsignado(idPerAsi)
);
 
CREATE TABLE perdidaTiempo(
idPerTie INT AUTO_INCREMENT NOT NULL, #id retardo distraccion
perTieAsi INT NOT NULL, #fk 
tipPerTie  ENUM("Retardo","Distracción","Abandono laboral") NOT NULL, # tipo tiempo perdido
horIniPerTie TIME NOT NULL, # Hora en que inició la distracción o debió llegar
horFinPerTie TIME NOT NULL, # Hora en que terminó la distracción o llegó
obsPerTie  VARCHAR(200) NULL, # Observacion de lo sucedido 
jusPerTie  VARCHAR(200) NULL, # Justificación del aprendiz
PRIMARY KEY(idPerTie),
FOREIGN KEY(perTieAsi ) REFERENCES asistencia(idAsi)
);

CREATE TABLE permiso(
idPer INT AUTO_INCREMENT NOT NULL,
perAsi INT NOT NULL, #fk
TipPer ENUM("Personal","Médico","Académico") NOT NULL, #tipo de permiso
fecPer DATE NOT NULL, #fecha permiso
motPer VARCHAR(200) NULL, #motivo permiso
EstPer ENUM("Aprobado","Pendiente","Rechazado") NOT NULL, #estado permiso
PRIMARY KEY(idPer),
FOREIGN KEY(perAsi) REFERENCES asistencia(idAsi)
);

CREATE TABLE evidencia(
idEvi INT AUTO_INCREMENT NOT NULL, #id evidencia
eviPerAsi INT NOT NULL, #fk
fecEvi DATE NOT NULL, #fecha evidencia
nomEvi VARCHAR(100) NOT NULL, #nombre evidencia
insEvi VARCHAR(200) NOT NULL, #instruccion evidencia
desEvi VARCHAR(200) NULL, #descripcion evidencia
PRIMARY KEY(idEvi),
FOREIGN KEY(eviPerAsi) REFERENCES periodoAsignado(idPerAsi)
);

create table reporteEvidencia(
idRepEvi INT AUTO_INCREMENT NOT NULL, #id reporte
repEviEvi INT NOT NULL, #fk
repEviAprFic INT NOT NULL, #fk
aprRepEvi ENUM("Aprobada","No aprobada") NOT NULL, #evidencia aprovada?
fecRepEvi DATE NOT NULL, #fecha entrega evidencia
obsRepEvi VARCHAR(200) NULL, #observaciones evidenca
estRepEvi ENUM("Entregado","No entregado") NOT NULL, #entrega entregada?
PRIMARY KEY(idRepEvi),
FOREIGN KEY(repEviEvi) REFERENCES evidencia(idEvi),
FOREIGN KEY(repEviAprFic) REFERENCES aprendizFicha(idAprFic)
);