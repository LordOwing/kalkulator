import java.util.ArrayList;
import java.util.Scanner;
//Michał lolo 4TP-E
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        String odp ="x";
        ArrayList<String> h = new ArrayList<String>();

        double a;
        double b;
        double c;

        Scanner sc = new Scanner(System.in);
        System.out.println("Wybierz działanie (+,-,*,/,s,h,x)");
        odp= sc.next();
        while(!odp.equals("x")){
            switch(odp){
                case "+":
                    System.out.println("Podaj liczbę a i b");
                    a = sc.nextDouble();
                    b= sc.nextDouble();
                    c = a + b;
                    h.add(a + " + " +b + " = " + c);
                    System.out.println("a: " + a + " + b: "+ b + " = "+ c);
                    break;

                case "-":
                    System.out.println("Podaj liczbę a i b");
                    a = sc.nextDouble();
                    b= sc.nextDouble();
                    c = a - b;
                    h.add(a + " - " +b + " = " + c);
                    System.out.println("a: " + a + " - b: "+ b + " = "+ c);
                    break;

                case "*":
                    System.out.println("Podaj liczbę a i b");
                    a = sc.nextDouble();
                    b= sc.nextDouble();
                    c = a * b;
                    h.add(a + " * " +b + " = " + c);
                    System.out.println("a: " + a + " * b: "+ b + " = "+ c);
                    break;

                case "/":
                    System.out.println("Podaj liczbę a i b");
                    a = sc.nextDouble();
                    b= sc.nextDouble();
                    if(a==0 | b==0){
                        System.out.println("Nie dziel przez zero");
                        break;
                    }
                    c = a / b;
                    h.add(a + " / " +b + " = " + c);
                    System.out.println("a: " + a + " / b: "+ b + " = "+ c);
                    break;

                case "s":
                    System.out.println("Podaj liczbę a i b");
                    a = sc.nextDouble();
                    b= sc.nextDouble();
                    c = (a + b)/2;
                    h.add("Średnia z: a: "+ a + " i b: " +b + " = " + c);
                    System.out.println("Średnia z: a: "+ a + " i b: " +b + " = " + c);
                    break;

                case "h":
                    System.out.println("Historia operacji:");
                    if(h.isEmpty()){
                        System.out.println("Historia jest pusta");
                    }else{
                        for(String i: h){
                            System.out.println(i);
                        }
                    }
                    break;
                default:
                    System.out.println("Nie poprawnie podana wartość");

            }

            System.out.println("Wybierz działanie (+,-,*,/,s,h,x)");
            odp= sc.next();

        }
        System.out.println("Koniec programu");

    }
}