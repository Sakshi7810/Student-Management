show databases;

use studentmanagementsystem;

create table fee(course varchar(20),semester1 varchar(20),semester2 varchar(20),semester3 varchar(20),semester4 varchar(20),semester5 varchar(20),semester6 varchar(20),semester7 varchar(20),semester8 varchar(20));

insert into fee values("BTech","48000","50000","52000","54000","56000","58000","60000","62000");
insert into fee values("MTech","60000","62000","64000","66000","","","","");
insert into fee values("MCA","40000","43000","46000","49000","","","","");
insert into fee values("BCA","48000","50000","52000","54000","56000","58000","","");
insert into fee values("Diploma","48000","50000","52000","54000","56000","58000","","");

select * from fee;


create table collegefee(prn varchar(20),course varchar(20),branch varchar(20),semester varchar(20),total varchar(20));

select * from collegefee;