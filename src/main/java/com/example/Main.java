package com.example;

import java.util.Scanner;

public class Main {

    static final double REGPRICE = 5.45;
    static final double LGPRICE = 8.95;
    static final double STUDENT_DISCOUNT = .10;
    static final double SENIOR_DISCOUNT = .20;
    static final int REGOPTION = 1;
    static final int LGOPTION = 2;
    static final double REGADDITIONAL = 1;
    static final double LGADDITIONAL = 1.75;

    static void main() {

        Scanner scanner = new Scanner(System.in);

        double discount = 0;
        double selectedPrice = 0;
        double loadedPrice = 0;
        int parsedInput = 0;

        System.out.println("1) Reg $"+REGPRICE);
        System.out.println("2) LG $"+LGPRICE);
        System.out.print("What Sandwich Would You Like: ");



        String userInput = scanner.nextLine();


        try{
            parsedInput = Integer.parseInt(userInput);
        }catch (NumberFormatException e){
            System.out.println("Wrong input");
        }




        if (parsedInput == REGOPTION){
            selectedPrice = REGPRICE;
        } else if (parsedInput == LGOPTION) {
            selectedPrice = LGPRICE;
        }else{
            System.out.println("Wrong input");
            return;
        }

        System.out.print("Would you like the sandwich loaded? (y/n): ");
        String userLoadedInput = scanner.nextLine();


        if(userLoadedInput.equalsIgnoreCase("y")){
            loadedPrice = parsedInput == REGOPTION ? REGADDITIONAL : LGADDITIONAL;
        }

        System.out.print("How old are you? ");
        String userAge = scanner.nextLine();

        int parseAge = Integer.parseInt(userAge);

        if(parseAge <= 17){
            discount = STUDENT_DISCOUNT;
        } else if (parseAge >= 65) {
            discount = SENIOR_DISCOUNT;
        }

        double totalDiscount = discount * (loadedPrice + selectedPrice);

        double totalPrice = (loadedPrice + selectedPrice) - totalDiscount ;

        System.out.println(String.format("Total After Discount: %.2f", totalPrice));
    }
}
