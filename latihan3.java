import java.util.Scanner;
public class latihan3 {
    public static void main(String[] args) {
        // 3.1 algebra: solve quadratic equations
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a, b, c: ");
        // double a = input.nextDouble();
        // double b = input.nextDouble();
        // double c = input.nextDouble();
        // double discriminant = Math.pow(b, 2) - 4 * a * c;
        // if (discriminant > 0) {
        //     double r1 = (-b + Math.pow(discriminant, 0.5)) / (2 * a);
        //     double r2 = (-b - Math.pow(discriminant, 0.5)) / (2 * a);
        // System.out.printf("The equation has two roots %.6f and %.5f%n", r1, r2);
        // } else if (discriminant == 0) {
        //     double r = -b / (2 * a);
        //     System.out.printf("The equation has one root %.0f%n", r);
        // } else {
        //     System.out.println("The equation has no real roots");
        // }

        // 3.2 game: add three numbers
        // int number1 = (int)(System.currentTimeMillis() % 10);
        // int number2 = (int)(System.currentTimeMillis() / 7 % 10);
        // int number3 = (int)(System.currentTimeMillis() / 13 % 10);
        // Scanner input = new Scanner(System.in);
        // System.out.print("What is " + number1 + " + " + number2 + " + " + number3 + "? ");
        // int answer = input.nextInt();
        // System.out.println(number1 + " + " + number2 + " + " + number3 + " = " + answer + " is " + (number1 + number2 + number3 == answer));

        // 3.3 algebra: solve 2 X 2 linear equations
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a, b, c, d, e, f: ");
        // double a = input.nextDouble();
        // double b = input.nextDouble();
        // double c = input.nextDouble();
        // double d = input.nextDouble();
        // double e = input.nextDouble();
        // double f = input.nextDouble();
        // double determinan = a * d - b * c;
        // double x = (e * d - b * f) / determinan;
        // double y = (a * f - e * c) / determinan;
        // if (determinan == 0) {
        //     System.out.println("The equation has no solution");
        // } else {
        //     System.out.printf("x is %.1f and y is %.1f%n", x, y);
        // }

        // 3.4 random month
        // int month = (int)(Math.random() * 12) + 1;
        // switch (month) {
        //     case 1: System.out.println(month + " is January"); break;
        //     case 2: System.out.println(month + " is February"); break;
        //     case 3: System.out.println(month + " is March"); break;
        //     case 4: System.out.println(month + " is April"); break;
        //     case 5: System.out.println(month + " is May"); break;
        //     case 6: System.out.println(month + " is June"); break;
        //     case 7: System.out.println(month + " is July"); break;
        //     case 8: System.out.println(month + " is August"); break;
        //     case 9: System.out.println(month + " is September"); break;
        //     case 10: System.out.println(month + " is October"); break;
        //     case 11: System.out.println(month + " is November"); break;
        //     case 12: System.out.println(month + " is December");
        // }

        // 3.5 finding future dates
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter today's day: ");
        // int today = input.nextInt();
        // System.out.print("Enter trhe number of days elapsed since today: ");
        // int daysAfter = input.nextInt();
        // int futureDay = (today + daysAfter) % 7;
        // String todayName = "";
        // String futureDayName = "";
        // switch (today) {
        //     case 0: todayName = "Sunday"; break;
        //     case 1: todayName = "Monday"; break;
        //     case 2: todayName = "Tuesday"; break;
        //     case 3: todayName = "Wednesday"; break;
        //     case 4: todayName = "Thursday"; break;
        //     case 5: todayName = "Friday"; break;
        //     case 6: todayName = "Saturday";
        // }
        // switch (futureDay) {
        //     case 0: futureDayName = "Sunday"; break;
        //     case 1: futureDayName = "Monday"; break;
        //     case 2: futureDayName = "Tuesday"; break;
        //     case 3: futureDayName = "Wednesday"; break;
        //     case 4: futureDayName = "Thursday"; break;
        //     case 5: futureDayName = "Friday"; break;
        //     case 6: futureDayName = "Saturday";
        // }
        // System.out.println("Today is " + todayName + " and the future day is " + futureDayName);

        // 3.6 health application:BMI
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter weight in pounds: ");
        // double weight = input.nextDouble();
        // System.out.print("Enter feet: ");
        // double feet = input.nextDouble();
        // System.out.print("Enter inches: ");
        // double height = input.nextDouble();
        // final double KILOGRAMS_PER_POUND = 0.45359237;
        // final double METERS_PER_FEET = 0.3048;
        // final double METERS_PER_INCH = 0.0254;
        // double weightInKilograms = weight * KILOGRAMS_PER_POUND;
        // double heightInMeters = (height * METERS_PER_INCH) + (feet * METERS_PER_FEET);
        // double bmi = weightInKilograms / (heightInMeters * heightInMeters);
        // System.out.println("BMI is " + bmi);
        // if (bmi < 18.5)
        //     System.out.println("Underweight");
        // else if (bmi < 25)
        //     System.out.println("Normal");
        // else if (bmi < 30)
        //     System.out.println("Overweight");
        // else 
        //     System.out.println("Obese");

        // 3.7 financial application: monetary units
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter an amount in double: ");
        // double amount = input.nextDouble();
        // int remainingAmount = (int)(amount * 100);
        // int dollars = remainingAmount / 100;
        // remainingAmount = remainingAmount % 100;
        // int quarters = remainingAmount / 25;
        // remainingAmount = remainingAmount % 25;
        // int dimes = remainingAmount / 10;
        // remainingAmount = remainingAmount % 10;
        // int nickels = remainingAmount / 5;
        // remainingAmount = remainingAmount % 5;
        // int pennies = remainingAmount;
        // System.out.println("Your amount " + amount + " consists of");
        // if (dollars > 0) {
        //     System.out.println(dollars + (dollars == 1 ? " dollar" : " dollars"));
        // } 
        // if (quarters > 0) {
        //     System.out.println(quarters + (quarters == 1 ? " quarter" : " quarters"));
        // }  
        // if (dimes > 0) {
        //     System.out.println(dimes + (dimes == 1 ? " dime" : "dimes"));
        // }
        // if (nickels > 0) {
        //     System.out.println(nickels + (nickels == 1 ? " nickel" : " nickels"));
        // }
        // if (pennies > 0) {
        //     System.out.println(pennies + (pennies == 1 ? " penny" : " pennies"));
        // }

        // 3.8 sort three integers
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter three integers: ");
        // int a = input.nextInt();
        // int b = input.nextInt();
        // int c = input.nextInt();
        // if (a > b) {
        //     int temp = a;
        //     a = b;
        //     b = temp;
        // }
        // if (a > c) {
        //     int temp = a;
        //     a = c;
        //     c = temp;
        // }
        // if (b > c) {
        //     int temp = b;
        //     b = c;
        //     c = temp;
        // }
        // System.out.println("The sorted numbers are " + a + " " + b + " " + c);

        // 3.9 business: check ISBN-10
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the first 9 digits of an ISBN as integer: ");
        // int isbn = input.nextInt();
        // int temp = isbn;
        // int d9 = temp % 10; temp /= 10;
        // int d8 = temp % 10; temp /= 10;
        // int d7 = temp % 10; temp /= 10;
        // int d6 = temp % 10; temp /= 10;
        // int d5 = temp % 10; temp /= 10;
        // int d4 = temp % 10; temp /= 10;
        // int d3 = temp % 10; temp /= 10;
        // int d2 = temp % 10; temp /= 10;
        // int d1 = temp % 10;
        // int checksum = (d1 * 1 + d2 * 2 + d3 * 3 + d4 * 4 + d5 * 5 + d6 * 6
        //                     + d7 * 7 + d8 * 8 + d9 * 9) % 11;
        // System.out.print("The ISBN-10 number is ");
        // if (checksum == 10) {
        //     System.out.println(isbn + "X");
        // } else {
        //     System.out.println(isbn + "" + checksum);
        // }

        // 3.10 game: addition quiz
        // int number1 = (int)(Math.random() * 100);
        // int number2 = (int)(Math.random() * 100);
        // if (number1 < number2) {
        //     int temp = number1;
        //     number1 = number2;
        //     number2 = temp;
        // }
        // Scanner input = new Scanner(System.in);
        // System.out.print("What is " + number1 + " - " + number2 + "? ");
        // int answer = input.nextInt();
        // if(number1 - number2 == answer)
        //     System.out.println("You are correct!");
        // else {
        //     System.out.println("Your answer is wrong");
        //     System.out.println(number1 + " - " + number2 + " should be " + (number1 - number2));
        // }

        // 3.11 find the number of days in a month
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a number of month: ");
        // int month = input.nextInt();
        // System.out.print("Enter a number of year: ");
        // int year = input.nextInt();
        // int days = 0;
        // String monthName = "";
        // boolean validMonth = true;
        // boolean leapYear = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
        // switch (month) {
        //     case 1: monthName = "January"; days = 31; break;
        //     case 2:
        //         monthName = "February";
        //         days = leapYear ? 29 : 28;
        //         break;
        //     case 3: monthName = "March";      days = 31; break;
        //     case 4:  monthName = "April";     days = 30; break;
        //     case 5:  monthName = "May";       days = 31; break;
        //     case 6:  monthName = "June";      days = 30; break;
        //     case 7:  monthName = "July";      days = 31; break;
        //     case 8:  monthName = "August";    days = 31; break;
        //     case 9:  monthName = "September"; days = 30; break;
        //     case 10: monthName = "October";   days = 31; break;
        //     case 11: monthName = "November";  days = 30; break;
        //     case 12: monthName = "December";  days = 31; break;
        //     default:
        //         validMonth = false;
        //         System.out.println("Invalid month!");
        // }
        // if (validMonth) {
        //     System.out.println(monthName + " " + year + " had " + days + " days.");
        // }

        // 3.12 polindrome number
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a three-digit integer: ");
        // int number = input.nextInt();
        // int digit1 = number / 100;
        // int digit3 = number % 10;
        // if (digit1 == digit3) {
        //     System.out.println(number + " is a polindrome");
        // } else {
        //     System.out.println(number + " is not a polindrome");
        // }

        // 3.13 financial application: compute taxes
        // Scanner input = new Scanner(System.in);
        // System.out.print(" 0.single filer 1-married jointly or " + 
        //     "qualifying widow(er), 2-married separately, 3-head of " + 
        //     "household) Enter the filing status: ");
        // int status = input.nextInt();
        // System.out.print("Enter the taxable income: ");
        // double income = input.nextDouble();

        // double tax = 0;
        // if (status == 0) {
        //     if (income <= 8350)
        //         tax = income * 0.10;
        //     else if (income <= 33950)
        //         tax = 8350 * 0.10 + (income - 8350) * 0.15;
        //     else if (income <= 82250)
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (income - 33950) * 0.25;
        //     else if (income <= 171550)
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (income - 82250) * 0.28;
        //     else if (income <= 372950)
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (171550 - 82250) * 0.28 + (income - 171550) * 0.33;
        //     else
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (171550 - 82250) * 0.28 + (372950 - 171550) * 0.33 + (income - 372950) * 0.35;
        // }
        // else if (status == 1) {
        //     if (income <= 16700)
        //         tax = income * 0.10;
        //     else if (income <= 67900)
        //         tax = 16700 * 0.10 + (income - 16700) * 0.15;
        //     else if (income <= 137050)
        //         tax = 16700 * 0.10 + (67900 - 16700) * 0.15 + (income - 67900) * 0.25;
        //     else if (income <= 208850)
        //         tax = 16700 * 0.10 + (67900 - 16700) * 0.15 + (137050 - 67900) * 0.25 + (income - 137050) * 0.28;
        //     else if (income <= 372950)
        //         tax = 16700 * 0.10 + (67900 - 16700) * 0.15 + (137050 - 67900) * 0.25 + (208850 - 137050) * 0.28 + (income - 208850) * 0.33;
        //     else
        //         tax = 16700 * 0.10 + (67900 - 16700) * 0.15 + (137050 - 67900) * 0.25 + (208850 - 137050) * 0.28 + (372950 - 208850) * 0.33 + (income - 372950) * 0.35;
        // }
        // else if (status == 2) {
        //     if (income <= 8350)
        //         tax = income * 0.10;
        //     else if (income <= 33950)
        //         tax = 8350 * 0.10 + (income - 8350) * 0.15;
        //     else if (income <= 68525)
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (income - 33950) * 0.25;
        //     else if (income <= 104425)
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (68525 - 33950) * 0.25 + (income - 68525) * 0.28;
        //     else if (income <= 186475)
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (68525 - 33950) * 0.25 + (104425 - 68525) * 0.28 + (income - 104425) * 0.33;
        //     else
        //         tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (68525 - 33950) * 0.25 + (104425 - 68525) * 0.28 + (186475 - 104425) * 0.33 + (income - 186475) * 0.35;
        // }
        // else if (status == 3) {
        //     if (income <= 11950)
        //         tax = income * 0.10;
        //     else if (income <= 45500)
        //         tax = 11950 * 0.10 + (income - 11950) * 0.15;
        //     else if (income <= 117450)
        //         tax = 11950 * 0.10 + (45500 - 11950) * 0.15 + (income - 45500) * 0.25;
        //     else if (income <= 190200)
        //         tax = 11950 * 0.10 + (45500 - 11950) * 0.15 + (117450 - 45500) * 0.25 + (income - 117450) * 0.28;
        //     else if (income <= 372950)
        //         tax = 11950 * 0.10 + (45500 - 11950) * 0.15 + (117450 - 45500) * 0.25 + (190200 - 117450) * 0.28 + (income - 190200) * 0.33;
        //     else
        //         tax = 11950 * 0.10 + (45500 - 11950) * 0.15 + (117450 - 45500) * 0.25 + (190200 - 117450) * 0.28 + (372950 - 190200) * 0.33 + (income - 372950) * 0.35;
        // }
        // else {
        //     System.out.println("Error: ivalid status");
        //     System.exit(1);
        // }
        // System.out.println("Tax is " + (int)(tax * 100) / 100.0);

        // 3.14 game: heads or tails
        // int coin = (int)(Math.random() * 2);
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter your guess (0 for heads, 1 for tails): ");
        // int guess = input.nextInt();
        // String result = (coin == 0) ? "heads" : "tails";
        // System.out.println("The coin shows " + result);
        // if (guess == coin) {
        //     System.out.println("Your guess is correct!");
        // } else {
        //     System.out.println("Your guess is incorrect!");
        // }

        // 3.15 game: lottery
        // int lottery = (int)(Math.random() * 1000);
        // int digit1 = lottery / 100;
        // int digit2 = (lottery / 10) % 10;
        // int digit3 = lottery % 10;
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a three-digit number: ");
        // int guess = input.nextInt();
        // int guess1 = guess / 100;
        // int guess2 = (guess / 10) % 10;
        // int guess3 = guess % 10;
        // System.out.println("The lottery number is " + lottery);
        // if (guess == lottery) {
        //     System.out.println("Exact match: you win $10,000");
        // }
        // else if (
        //     (guess1 == digit1 || guess1 == digit2 || guess1 == digit3) &&
        //     (guess2 == digit1 || guess2 == digit2 || guess2 == digit3) &&
        //     (guess3 == digit1 || guess3 == digit2 || guess3 == digit3)
        // ) {
        //     System.out.println("Match all digit: you win $3,000");
        // }
        // else if (
        //     guess1 == digit1 || guess1 == digit2 || guess1 == digit3 ||
        //     guess2 == digit1 || guess2 == digit2 || guess2 == digit3 ||
        //     guess3 == digit1 || guess3 == digit2 || guess3 == digit3 
        // ) {
        //     System.out.println("Match one digit: you win $1,000");
        // }
        // else {
        //     System.out.println("Sorry, no match");
        // }

        // 3.16 random point
        // int x = (int)(Math.random() * 100 - 50);
        // int y = (int)(Math.random() * 200 - 100);
        // System.out.println("Random point: (" + x + ", " + y + ")");

        // 3.17 game: scissor, rok paper
        // int computer = (int)(Math.random() * 3);
        // Scanner input = new Scanner(System.in);
        // System.out.print("Scissor (0), rock (1), paper (2): ");
        // int user = input.nextInt();
        // String computerChoice = "";
        // String userChoice = "";
        // switch (computer) {
        //     case 0: computerChoice = "scissor"; break;
        //     case 1: computerChoice = "rock"; break;
        //     case 2: computerChoice = "paper"; break;
        // }
        // switch (user) {
        //     case 0: userChoice = "scissor"; break;
        //     case 1: userChoice = "rock"; break;
        //     case 2: userChoice = "paper"; break;
        // }
        // if (computer == user) {
        //     System.out.println("The computer is " + computerChoice + ". You are " + userChoice + " too. It is a draw");
        // }
        // else if (
        //     (user == 0 && computer == 2) ||
        //     (user == 1 && computer == 0) ||
        //     (user == 2 && computer == 1)
        // ) {
        //     System.out.println("The computer is " + computerChoice + ". You are" + userChoice + ". You won");
        // }
        // else {
        //     System.out.println(" The computer is " + computerChoice + ". You are " + userChoice + ". You lose");
        // }
        
        // 3.18 cost of shipping
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the weight of the package: ");
        // double weight = input.nextDouble();
        // if (weight <= 1) {
        //     System.out.println("The cost is 3.5");
        // } else if (weight <= 3) {
        //     System.out.println("The cost is 5.5");
        // } else if (weight <= 10) {
        //     System.out.println("The cost is 8.5");
        // } else if (weight <= 20) {
        //     System.out.println("The cost is 10.5");
        // } else if (weight <= 50) {
        //     System.out.println("The cost is 10.5");
        // } else {
        //     System.out.println("The package cannot be shipped");
        // }

        // 3.19 compute trhe perimeter of a triangle
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter three edges for a triangle: ");
        // double a = input.nextDouble();
        // double b = input.nextDouble();
        // double c = input.nextDouble();
        // if ((a + b > c) && (a + c > b) && (b + c > a)) {
        //     double perimeter = a + b + c;
        //     System.out.println("The input is valid. The perimeter of the triangle is " + perimeter);
        // } else {
        //     System.out.println("The input is invalid");
        // }

        // 3.20 Science: wind-chill temperature
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the temperature in Fahrenheit between -58 ºF and 41ºF: ");
        // double t = input.nextDouble();
        // System.out.print("Enter the wind speed (>=2) in miles per hour: ");
        // double v = input.nextDouble();
        // if ( t >= -58 && t <= 41 && v >= 2) {
        //     double wind = 35.74 + (0.6215 * t) - (35.75 * Math.pow(v, 0.16)) + (0.4275 * t * Math.pow(v, 0.16));
        //     System.out.printf("The wind chill index is %.5f%n", wind);
        // } else {
        //     if (t < -58 || t > 41) {
        //         System.out.println("Temperature is invalid");
        //     }
        //     if (v < 2) {
        //         System.out.println("wind speed is invalid");
        //     }
        // }

        // 3.21 science: day of the week
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter year (e.g., 2012): ");
        // int year = input.nextInt();
        // System.out.print("Enter month (1-12): ");
        // int month = input.nextInt();
        // System.out.print("Enter the day of the month (1-31): ");
        // int day = input.nextInt();

        // if (month == 1 || month == 2) {
        //     month += 12;
        //     year--;
        // }
        // int q = day;
        // int m = month;
        // int k = year % 100;
        // int j = year / 100;
        // int h = (q + (26 * (m + 1)) / 10 + k + (k / 4) + (j / 4) + (5 * j)) % 7;
        // String dayName = "";
        // switch (h) {
        //     case 0: dayName = "Saturday"; break;
        //     case 1: dayName = "Sunday"; break;
        //     case 2: dayName = "Monday"; break;
        //     case 3: dayName = "Tuesday"; break;
        //     case 4: dayName = "Wedbesday"; break;
        //     case 5: dayName = "Thursday"; break;
        //     case 6: dayName = "Friday"; break;
        // }
        // System.out.println("Day of the week is " + dayName);

        // 3.22 geometry: point in a circle
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a point with two coordinates: ");
        // double x = input.nextDouble();
        // double y = input.nextDouble();
        // double distance = Math.sqrt(x * x + y * y);
        // if (distance <= 10) {
        //     System.out.println("Point (" + x + ", " + y + ") is in the circle" );
        // } else {
        //     System.out.println("Point (" + x + ", " + y + ") is not in the circle");
        // }
        
        // 3.23 geometry: point in a rectangle
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a point with two coordinates: ");
        // double x = input.nextDouble();
        // double y = input.nextDouble();
        // if (Math.abs(x) <= 5 && Math.abs(y) <= 2.5) {
        //     System.out.println("Point (" + x + ", " + y + ") is in the rectangle");
        // } else {
        //     System.out.println("Point (" + x + ", " + y + ") is not in the rectangle");
        // }

        // 3.24 game: pick a card
        // int rank = (int)(Math.random() * 13);
        // int suit = (int)(Math.random() * 4);
        // String rankName = "";
        // String suitName = "";
        // switch (rank) {
        //     case 0: rankName = "Ace"; break;
        //     case 10: rankName = "Jack"; break;
        //     case 11: rankName = "Queen"; break;
        //     case 12: rankName = "King"; break;
        //     default: rankName = String.valueOf(rank + 1);
        // }
        // switch (suit) {
        //     case 0: suitName = "Clubs"; break;
        //     case 1: suitName = "Diamonds"; break;
        //     case 2: suitName = "Hearts"; break;
        //     case 3: suitName = "Spades"; break;
        // }
        // System.out.println("The card you picked is " + rankName + " of " + suitName);

        // 3.25 geometry: intersecting point
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter x1, y1, x2, y2, x3, y3, x4, y4: ");
        // double x1 = input.nextDouble();
        // double y1 = input.nextDouble();
        // double x2 = input.nextDouble();
        // double y2 = input.nextDouble();
        // double x3 = input.nextDouble();
        // double y3 = input.nextDouble();
        // double x4 = input.nextDouble();
        // double y4 = input.nextDouble();
        // double a = y1 - y2;
        // double b = x2 - x1;
        // double c = y3 - y4;
        // double d = x4 - x3;
        // double e = a * x1 + b * y1;
        // double f = c * x3 + d * y3;
        // double D = a * d - b * c;
        // if (D == 0) {
        //     System.out.println("The two lines are parallel");
        // } else {
        //     double x = (e * d - b * f) / D;
        //     double y = (a * f - e * c) / D;
        //     System.out.printf("The intrersecting point is at (%.5f, %.5f)%n", x , y);
        // }

        // 3.26 use the &&, || and ^ operators
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter an integer: ");
        // int n = input.nextInt();
        // boolean div5 = n % 5 == 0;
        // boolean div6 = n % 6 == 0;
        // System.out.println("Is " + n + " divisible by 5 and 6? " + (div5 && div6));
        // System.out.println("Is " + n + " divisible by 5 or 6? " + (div5 || div6 ));
        // System.out.println("Is " + n + " divisible by 5 or 6, but not both? " + (div5 ^ div6));

        // 3.27 geometry: points in triangle
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter a point's x- and y-coordinatres: ");
        // double x = input.nextDouble();
        // double y = input.nextDouble();
        // if (x >= 0 && y <= (-0.5 * x + 100)) {
        //     System.out.println("The point is in the triangle");
        // } else {
        //     System.out.println("The point is not in the triangle");
        // }

        // 3.28 geometry: two rectangles 
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter r1's center x-, y-coordinates, width, and height: ");
        // double x1 = input.nextDouble();
        // double y1 = input.nextDouble();
        // double w1 = input.nextDouble();
        // double h1 = input.nextDouble();
        // System.out.print("Enter r2's center x-, y-coordinates, width, and height: ");
        // double x2 = input.nextDouble();
        // double y2 = input.nextDouble();
        // double w2 = input.nextDouble();
        // double h2 = input.nextDouble();
        // double h = Math.abs(x2 - x1);
        // double v = Math.abs(y2 - y1);
        // if (h + w2 / 2 <= w1 / 2 && v +h2 / 2 <= h1 / 2) {
        //     System.out.println("r2 is inside r1");
        // } else if (h < (w1 / 2 + w2 / 2) && v < (h1 / 2 + h2 / 2)) {
        //     System.out.println("r2 overlaps r1");
        // } else {
        //     System.out.println("r2 does not overlap r1");
        // }
        
        // 3.29 geometry: two circle
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter circle1's center x-, y-coordinates, and radius: ");
        // double x1 = input.nextDouble();
        // double y1 = input.nextDouble();
        // double r1 = input.nextDouble();
        // System.out.print("Enter circle2's center x-, y-coordinates, and radius: ");
        // double x2 = input.nextDouble();
        // double y2 = input.nextDouble();
        // double r2 = input.nextDouble();
        // double d = Math.pow((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1), 0.5);
        // if (d <= Math.abs(r1 - r2)) {
        //     System.out.println("circle2 is inside circle1");
        // } else if (d <= r1 + r2) {
        //     System.out.println("circle2 overlaps circle1");
        // } else {
        //     System.out.println("circle2 does not overlap circle");
        // }

        // 3.30 current time
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the time zone offset to GMT: ");
        // long timeZone = input.nextLong();
        // long totalMilliseconds = System.currentTimeMillis();
        // long totalSeconds = totalMilliseconds / 1000;
        // long currentSecond = totalSeconds % 60;
        // long totalMinutes = totalSeconds / 60;
        // long currentMinute = totalMinutes % 60;
        // long totalHours = totalMinutes / 60;
        // long currentHour = (totalHours + timeZone) % 24;
        // if (currentHour < 0) {
        //     currentHour += 24;
        // }
        // String amPm;
        // long displayHour;
        // if (currentHour == 0) {
        //     displayHour = 12;
        //     amPm = "AM";
        // } else if (currentHour < 12) {
        //     displayHour = currentHour;
        //     amPm = "AM";
        // } else if (currentHour == 12) {
        //     displayHour = 12;
        //     amPm = "PM";
        // } else {
        //     displayHour = currentHour - 12;
        //     amPm = "PM";
        // }
        // System.out.printf("The current time is %d:%02d:%02d %s%n",
        //                 currentHour, currentMinute, currentSecond, amPm );
    
        // 3.31 financial: currency exchange
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter the exchange rate from dollars to RMB: ");
        // double rate = input.nextDouble();
        // System.out.print("Enter 0 to convert dollars to RMB and 1 vice versa: ");
        // int convert = input.nextInt();
        // if (convert == 0) {
        //     System.out.print("Enter the dollar amount: ");
        //     double dollars = input.nextDouble();
        //     double yuan = dollars * rate;
        //     System.out.println("$" + dollars + " is " + yuan + " yuan");
        // } else if (convert == 1) {
        //     System.out.print("Enter the RMB amount: ");
        //     double yuan = input.nextDouble();
        //     double dollars = yuan / rate;
        //     System.out.printf("%.1f yuan is $%.2f%n", yuan, dollars);
        // } else {
        //     System.out.println("Incorrect input");
        // }

        // 3.32 geometry: point position
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter three points for p0, p1, and p2: ");
        // double x0 = input.nextDouble();
        // double y0 = input.nextDouble();
        // double x1 = input.nextDouble();
        // double y1 = input.nextDouble();
        // double x2 = input.nextDouble();
        // double y2 = input.nextDouble();
        // double position = (x1 - x0) * (y2 - y0) - (x2 - x0) * (y1 - y0);
        // if (position > 0) {
        //     System.out.println("(" + x2 + ", " + y2 + ") is on the left side of the line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
        // } else if (position == 0) {
        //     System.out.println("(" + x2 + ", " + y2 + ") is on the line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
        // } else {
        //     System.out.println("(" + x2 + ", " + y2 + ") is on the right side of the line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
        // }

        // 3.33 financial: compare cost
        // Scanner input = new Scanner(System.in);
        // System.out.print("Enter weight and price for package 1: ");
        // double weight1 = input.nextDouble();
        // double price1 = input.nextDouble();
        // System.out.print("Enter weight and price for package 2: ");
        // double weight2 = input.nextDouble();
        // double price2 = input.nextDouble();
        // double priceOne = weight1 * price1;
        // double priceTwo = weight2 * price2;
        // if (priceOne > priceTwo) {
        //     System.out.println("Package 2 has a better price.");
        // } else if (priceTwo > priceOne) {
        //     System.out.println("Package 1 has a better price.");
        // } else {
        //     System.out.println("Two packages have the same price.");
        // }

        // 3.34 geometry: point on line segment
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three points for p0, p1, and p2: ");
        double x0 = input.nextDouble();
        double y0 = input.nextDouble();
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();
        double position = (x1 - x0) * (y2 - y0) - (x2 - x0) * (y1 - y0);
        if (position != 0) {
            System.out.println("(" + x2 + ", " + y2 + ") is not on the line segment from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
        } else if (x2 >= Math.min(x0, x1) && x2 <= Math.max(x0, x1)
                && y2 >= Math.min(y0, y1) && y2 <= Math.max (y0, y1)) {
                    System.out.println("(" + x2 + ", " + y2 + ") is on the line segment from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
        } else {
            System.out.println("(" + x2 + ", " + y2 + ") is not on the line segment from (" 
        + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
        }
        input.close();
    }
}
