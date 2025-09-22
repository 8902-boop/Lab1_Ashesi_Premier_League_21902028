// Paa Ekow Ean Ackon
// 19th September 2025.
//Cohort A
// In this project I am making a class named FootballPlayer where his info can be taken such as age, height,weight and jersey number.
// After I convert the wight into kilograms and the height into cm and then display the info.
// Simulate changes in the player’s statistics over time. A player’s age increases by 1
//after each season.
// I then create boolean expressions such that the coach can check whether a player is eligible to play.
// I then categorize the player in terms of their age so that a general description can be applied to them.
// After I assign positions based on the jersey number.
// I explore how cases behave when break is not applied
// Select player for starting lineup. Rule: if category is Prime Player and weight < 80,
//then starting lineup; else bench. Using nested Ifs.




import java.util.Scanner;

public class FootballPlayer {
    public static void main(String[] args){
        String name;
        int age;
        double height;
        double weight;
        int jerseyNumber;
        final double POUND = 0.453592;
        final int METER = 100;





        Scanner input = new Scanner(System.in);

        System.out.println("Enter player's name:");
        name = input.nextLine();

        System.out.println("Enter player's age ");
        age = input.nextInt();

        System.out.println("Enter player's height");
        height = input.nextDouble();

        System.out.println("Enter player's weight");
        weight = input.nextDouble();

        System.out.println("Enter player's jerseyNumber");
        jerseyNumber = input.nextInt();

        double heightCentimeters = height * METER;
        double weightKilograms = weight * POUND;
        int weightKilogramsInt = (int) weightKilograms;

        System.out.println("\n -----Player Details ------");
        System.out.println("Name:" + name);
        System.out.println("Age" + age);
        System.out.println("Height:" + (int)heightCentimeters + "cm");
        System.out.println("Weight:" + weightKilogramsInt + "kg");
        System.out.println("JerseyNumber:" + jerseyNumber);

        // Changes after one season

        System.out.println("\n   Simulating changes after one season   ");
        System.out.println("Current age:" + age);

        age++;
        jerseyNumber--;

        System.out.println("New age:" + age);
        System.out.println("Updated jerseyNumber:" + jerseyNumber);

        boolean eligible = (age >=18 ) && (age<=35) && (weightKilogramsInt<90);

        if(eligible) {
            System.out.println("Player is eligible");
        } else{
            System.out.println("Player is not eligible");
        }

        String finalStatus = eligible ? "Play" : "Rest";
        System.out.println("Final Decision: "+ finalStatus);

        boolean issue = (age<18) || (weight>90);

        if (issue) {
            System.out.println("Player has an issue(either the player is too young or overweight)");
        } else{
            System.out.println("Player does not have an issue");
        }
        boolean notEligible = !eligible;

        if(notEligible) {
            System.out.println("Not Eligible(checked with not)");
        } else {
            System.out.println("Eligible(checked with not)");
        }

        String category;

        if (age<20) {
            category = "Rising star";
            System.out.println("Category: Rising star");
        } else if(age <=30) {
            category = "Prime player";
            System.out.println("Category: Prime player");
        } else {
            category = "Veteran";
            System.out.println("Category: Veteran");
        }
        String lineupDecision;

        if (age>=20 && age<=30){
            if ( weightKilogramsInt<80){
                lineupDecision = "Starting lineup";
                System.out.println("Decision: starting lineup");
            } else {
                lineupDecision = "Bench";
                System.out.println("Decision: bench");
            }
        } else {
            lineupDecision = "Bench";
            System.out.println("Decision : bench");
        }
        String position = "";

        switch (jerseyNumber){
            case 1:
                System.out.println("Position: Goalkeeper");
                break;

            case 2:
                System.out.println("Position: Defender");
                break;

            case 5:
                System.out.println("Position : Defender");
                break;

            case 6:
                System.out.println("Position: midfielder");
                break;

            case 7: case 11:
                System.out.println("Position: Winger");
                break;

            case 8:
                System.out.println("Position : midfielder");
                break;


            case 10:
                System.out.println("Position: Playmaker");
                break;

            case 9:
                System.out.println("Position: Striker");
                break;

            default:
                System.out.println("Undetermined position");
        }

        System.out.println("\n Unwanted fall-through");

        switch (jerseyNumber) {
            case 1:
                System.out.println("Position: Goalkeeper");
            case 2:
                System.out.println("Position: Defender");
                break;
            case 5:
                System.out.println("Position: Defender");
            case 6:
                System.out.println("Position: midfielder");
            case 7:
                System.out.println("Position: Winger");
            case 8:
                System.out.println("Position: midfielder");
                break;
            case 9:
                System.out.println("Position: Striker");
                break;
            case 10:
                System.out.println("Position: Playmaker");
                break;
            case 11:
                System.out.println("Position: Winger");
                break;

            default:
                System.out.println("Undetermined position");


        }
        switch (jerseyNumber) {
            case 1:
                System.out.println("Position: Goalkeeper");
                break;
            case 2:
            case 5:
                System.out.println("Position: Defender");
                break;
            case 6:
            case 8:
                System.out.println("Position: midfielder");
                break;
            case 7:
            case 11:
                System.out.println("Position: Winger");
                break;
            case 10:
                System.out.println("Position: Playmaker");
                break;
            case 9:
                System.out.println("Position: Striker");
                break;
            default:
                System.out.println("Undetermined position");
        }

        String attacker = (jerseyNumber == 7 || jerseyNumber == 9 || jerseyNumber ==11 || jerseyNumber ==10) ? "Yes" : "No";
        System.out.println("\n Player report");
        System.out.println("Name:" + name);
        System.out.println("Age" + age +"(" + category + ")");
        System.out.println("Height:"+ (int)heightCentimeters + "cm");
        System.out.println("Weight:"+ weightKilogramsInt + "kg");
        System.out.println("JerseyNumber:" + jerseyNumber);
        System.out.println("Position:" + position);
        System.out.println("Attacker jerseyNumber:" + attacker);
        System.out.println("Eligibility:"+(eligible ? "Eligible": "Not Eligible"));
        System.out.println("Lineup Decision"+ lineupDecision);
        System.out.println("Final Decision:" + finalStatus);










        



























































        input.close();



    }
}
