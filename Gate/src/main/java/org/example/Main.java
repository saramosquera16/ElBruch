package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado=new Scanner(System.in)

        System.out.println("Listado de prengumtas");


        System.out.println("1. Alguna vez copiaste un codigo sin entender nada?");
        boolean preguntaUno=leerTeclado.nextBoolean();

        System.out.println("2. Has usado chatgt para todas las tareas?");
        boolean preguntaDos=leerTeclado.nextBoolean();

        System.out.printf("3. Cuantas veces has dicho mañana estudio eso?");
        String preguntaTres=leerTeclado.findInLine();

        System.out.println("4. Te has rendido al intentar programar?");
        boolean preguntaCuatro=leerTeclado.nextBoolean();

        System.out.println("5. Has querido golpear a Juan Jose?");
        boolean preguntaCinco=leerTeclado.nextBoolean();

        System.out.println("6. Te han servido los 0.5 para algo?");
        boolean preguntaSeis=leerTeclado.nextBoolean();

        System.out.println("7. Has querido renunciar a la JUANFE?");
        boolean preguntaSiete=leerTeclado.nextBoolean();

        System.out.println("8. Le has copiado a tu compañera?");
        boolean preguntaOcho=leerTeclado.nextBoolean();

        System.out.println("9. Te quedaste almorzando los viernes y dijiste que no ibas a clase?");
        boolean preguntaNueve=leerTeclado.nextBoolean();

        System.out.println("10. Te imaginas");
        boolean preguntaDies=leerTeclado.nextBoolean();

    }
}