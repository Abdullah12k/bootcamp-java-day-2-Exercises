import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //all codes are running good but Q4 cant work with them all except when i make every thing a comment
        //Q1
        System.out.println("enter weight (in kilogram): ");
        double weight = input.nextDouble();

        System.out.println("enter height (in meter): ");
        double height = input.nextDouble();

        double BMI = weight / (height * height);
        System.out.println("BMI = " + BMI);

        //Q2
        System.out.println("enter you obtained marks: ");
        double obtainedMarks = input.nextDouble();

        System.out.println("enter the total marks: ");
        double totalMarks = input.nextDouble();

        double percentage = (obtainedMarks / totalMarks) * totalMarks;
        System.out.println("the percentage = " + percentage + "%");

        //Q3
        System.out.println("enter you amount in USD: ");
        double amountUSD = input.nextDouble();

        System.out.println("enter an exchange rate for any currency: ");
        double exchangeRate = input.nextDouble();

        double totalAmount = amountUSD * exchangeRate;
        System.out.println("new currency: " + totalAmount);

        //Q4
        System.out.println("enter a text: ");
        String beforeReverse = input.nextLine();
        int lengthOfText = beforeReverse.length();

        System.out.println(lengthOfText);
        StringBuilder sb = new StringBuilder(beforeReverse);
        System.out.println("reversed text: " + sb.reverse());

        //Q5
        System.out.println("please enter a sentence: ");
        String sentence = input.nextLine();
        System.out.println("the length of the sentence: " + sentence.length());
        System.out.println("please enter the start index: ");
        int startIndex = input.nextInt();
        System.out.println("please enter the end index: ");
        int endIndex = input.nextInt();
        System.out.println("the extracted sentence: " + sentence.substring(startIndex, endIndex));


        //Q6
        System.out.println("please enter a sentence: ");
        String sentence1 = input.nextLine();
        System.out.println("enter a keyword to look for: ");
        String keyword = input.nextLine();

        System.out.println((sentence1.contains(keyword) ? "the keyword is presented in the sentence" : "the keyword is NOT presented in the sentence"));
        /*
           I searched on google and found a way called Ternary operator in stack overflow
           its a  fast way to compare variables without the need of if else
           its print the first sentence if condition is true
           if its false then it will print the second condition
        */


        //Q7
        System.out.println("enter a sentence: ");
        String sentence2 = input.nextLine();
        System.out.println("enter a word to replace");
        String wordToReplace = input.nextLine();
        System.out.println("enter the replacement word");
        String replacementWord = input.nextLine();
        sentence2 = sentence2.replaceAll(wordToReplace, replacementWord);
        System.out.println("the sentence after replacement: ");
        System.out.println(sentence2);


        //Q8

        System.out.println("enter the first sentence: ");
        String sentence3 = input.nextLine();
        System.out.println("enter the second sentence: ");
        String sentence4 = input.nextLine();

        System.out.println(sentence3.equalsIgnoreCase(sentence4) ? "strings are equal" : "strings are NOT equal");
        // i used the same method in question 6


    }
}
