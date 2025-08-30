package com.mycompany.tarea3;
import java.util.Scanner;

/**
 *
 * @author Gabriel
 */

public class Tarea3 {
    public static void main(String[] args) {
        Scanner lector=new Scanner(System.in);
        int op;
        String pre;
        do{
        System.out.println("1. Calculadora");
        System.out.println("2. Meses del año");
        System.out.println("3. Descuento de un producto");
        System.out.println("4. Calculos de geometria ");
        System.out.println("5. Salir");
        System.out.println("ingrese una opcion ");
        op=lector.nextInt();
        switch(op){
            case 1:{
                System.out.println("++++++++++++++++++++++CALCULADORA+++++++++++++++++++++");
                calculadora();
                break;
            }
            case 2:{
                System.out.println("++++++++++++++++++MESES DEL AÑO++++++++++++++++++++++++");
                meses();
                break;
            }
            case 3:{
                System.out.println("++++++++++++++++++++DESCUENTO++++++++++++++++++++++++++");
                descuento();
                break;
            }
            case 4:{
                System.out.println("+++++++++++++++++++++GEOMETRIA++++++++++++++++++++++++");
                geometria();
            }
            case 5:{
                break;
            }
            default:{
                System.out.println("ingrese una opcion valida ");
            }
            }
        System.out.println("Quiere salir del programa?");
        pre=lector.next().toUpperCase();
        }while(pre.equals("NO"));
        System.out.println("saliendo del programa... ");
    }
    public static void calculadora(){
        Scanner lector=new Scanner(System.in);
        String op, pre;
        do{
        System.out.println("S. suma");
        System.out.println("R. resta");
        System.out.println("P o M. multiplicacion");
        System.out.println("D. division");
        System.out.println("ingrese una opcion");
        op=lector.next().toUpperCase();
        switch(op){
            case "S":{
                suma();
                break;
            }
            case "R":{
                resta();
                break;
            }
            case "P":{
                multiplicacion();
                break;
            }
            case "M":{
                multiplicacion();
                break;
            }
            case "D":{
                division();
                break;
            }
            default:{
                System.out.println("ingrese una opcion valida ");
            }
        }
        System.out.println("Quiere realizar otra operacion?");
        pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
    }
    public static void suma(){
        System.out.println("+++++++++SUMA+++++++++");
         int num1, num2, R;
         String pre;
        do{
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese un numero ");
        num1=lector.nextInt();
        System.out.println("ingrese otro numero ");
        num2=lector.nextInt();
        R=num1+num2;
        System.out.println("La suma es de "+R);
        System.out.println("Quiere seguir sumando? ");
        pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
    }
    public static void resta(){
        System.out.println("++++++++++RESTA+++++++++++");
         int num1, num2, R;
        String pre;
        Scanner lector=new Scanner(System.in);
        do{
        System.out.println("ingrese un numero ");
        num1=lector.nextInt();
        System.out.println("ingrese otro numero ");
        num2=lector.nextInt();
        R=num1-num2;
        System.out.println("La resta es de "+R);
        System.out.println("Quiere seguir restando?");
        pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
    }
    public static void multiplicacion(){
        System.out.println("+++++++++++MULTIPLICACION+++++++++++++");
        int num1, num2, R;
        String pre;
        Scanner lector=new Scanner(System.in);
        do{
        System.out.println("ingrese un numero ");
        num1=lector.nextInt();
        System.out.println("ingrese otro numero ");
        num2=lector.nextInt();
        R=num1*num2;
        System.out.println("El producto es de "+R);
        System.out.println("Quiere seguir multiplicando? ");
        pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
    }
    public static void division(){
        System.out.println("+++++++++++DIVISION+++++++++++");
         int num1, num2, R;
        String pre;
        Scanner lector=new Scanner(System.in);
        do{
        System.out.println("ingrese un numero ");
        num1=lector.nextInt();
        System.out.println("ingrese otro numero ");
        num2=lector.nextInt();
        if(num2==0){
            System.out.println("No se puede dividir en cero ");
        }else{
            R=num1/num2;
            System.out.println("La division es de "+R);
        }
            System.out.println("Quiere seguir dividiendo? ");
            pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
    }
    public static void  meses(){
        Scanner lector=new Scanner(System.in); 
        int m, a;
        String pre;
        do{
        System.out.println("ingrese año ");
        a=lector.nextInt();
        System.out.println("ingrese numero de mes ");
        m=lector.nextInt();
        if(m==1){
            System.out.println("enero tiene 31 días para el año "+a);
        }else if(m==2){
            if (a % 4 == 0){
                System.out.println("febrero tiene 29 días para el año "+a);
            }else{
                System.out.println("febrero tiene 28 días para el año "+a);
            }
        }else if(m==3){
            System.out.println("marzo tiene 31 días para el año "+a);
        }else if(m==4){
            System.out.println("abril tiene 30 días para el año "+a);
        }else if(m==5){
            System.out.println("mayo tiene 31 días para el año "+a);
        }else if(m==6){
            System.out.println("junio tiene 30 días para el año "+a);
        }else if(m==7){
            System.out.println("julio tiene 31 días para el año "+a);
        }else if(m==8){
            System.out.println("agosto tiene 31 días para el año "+a);
        }else if(m==9){
            System.out.println("septiembre tiene 30 días para el año "+a);
        }else if(m==10){
            System.out.println("octubre tiene 31 días para el año "+a);
        }else if(m==11){
            System.out.println("noviembre tiene 30 días para el año "+a);
        }else if(m==12){
            System.out.println("diciembre tiene 31 días para el año "+a);
        }else{
            System.out.println("ingrese un mes valido");
        }
        System.out.println("Quiere ingresar un nuevo mes y año? ");
        pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
     }
    public static void descuento(){
        Scanner lector=new Scanner(System.in);
        double p, pf, d;
        String pre;
        do{
        System.out.println("ingrese el monto de la compra ");
        p=lector.nextDouble();
        if(p<500){
            System.out.println("no hay descuento ");
            System.out.println("el precio final es de "+p);
        }else if(p>=500 ^ p<=1000){
            d=p*0.05;
            pf=p-d;
            System.out.println("El porcentaje de descuento es del 5% ");
            System.out.println("El descuento es de "+d);
            System.out.println("El precio final es de "+pf);
        }else if(p>=1001 ^ p<=7000){
            d=p*0.11;
            pf=p-d;
            System.out.println("El porcentaje de descuento es del 11% ");
            System.out.println("El descuento es de "+d);
            System.out.println("El precio final es de "+pf);
        }else if(p>=1001 ^ p<=7000){
            d=p*0.11;
            pf=p-d;
            System.out.println("El porcentaje de descuento es del 11% ");
            System.out.println("El descuento es de "+d);
            System.out.println("El precio final es de "+pf);
        }else if(p>=7001 ^ p<=15000){
            d=p*0.18;
            pf=p-d;
            System.out.println("El porcentaje de descuento es del 18% ");
            System.out.println("El descuento es de "+d);
            System.out.println("El precio final es de "+pf);
        }else if(p>=15001){
            d=p*0.25;
            pf=p-d;
            System.out.println("El porcentaje de descuento es del 25% ");
            System.out.println("El descuento es de "+d);
            System.out.println("El precio final es de "+pf);
        }
        System.out.println("Quiere ingresar un nuevo producto? ");
        pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
    }
    public static void geometria(){
        Scanner lector=new Scanner(System.in);
        double n1, n2, a, p;
        String op, pre;
        do{
            System.out.println("Las figuras permitidas son: Cuadrado, rectangulo y triangulo");
            System.out.println("ingrese alguna para continuar ");
            op=lector.next().toUpperCase();
            if(op.equals("CUADRADO")){
                System.out.println("ingrese un lado");
                n1=lector.nextDouble();
                a=n1*n1;
                p=n1*4;
                System.out.println("el perimetro es de "+p);
                System.out.println("el area es de "+a);
            }else if(op.equals("RECTANGULO")){
                System.out.println("ingrese la base ");
                n1=lector.nextDouble();
                System.out.println("ingrese la altura ");
                n2=lector.nextDouble();
                a=n1*n2;
                p=(2*n1)+(2*n2);
                System.out.println("el perimetro es de "+p);
                System.out.println("el area es de "+a);
            }else if(op.equals("TRIANGULO")){
                System.out.println("ingrese la base ");
                n1=lector.nextDouble();
                System.out.println("ingrese la altura ");
                n2=lector.nextDouble();
                a=(n1*n2)/2;
                System.out.println("el area es de "+a);
            }else{
                System.out.println("ingrese una figura valida ");
            }
         System.out.println("Quiere realizar otro calculo?");
         pre=lector.next().toUpperCase();
        }while(pre.equals("SI"));
    }
}
