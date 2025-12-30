package model;

abstract class Commurtial extends Employe {
    protected double chiffreAff;
    Commurtial(double chiffreAff,String nom,int age ,String date){
        super(nom,age,date);
        this.chiffreAff=chiffreAff;
    }
}
