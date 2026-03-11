//simple calculator

import java.util.Scanner;

public class sixth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char operator;
        do{
            int num1=sc.nextInt();
            int num2=sc.nextInt();
            operator=sc.next().charAt(0);
            int result=0;
            
            switch(operator){
                case '+':
                    result=num1+num2;
                    break;
                case '-':
                    result=num1-num2;
                    break;
                case '*':
                    result=num1*num2;
                    break;
                case '/':
                    if(num2!=0){
                        result=num1/num2;
                    }
                    else{
                        System.out.println("Cannot divide by zero");
                        return;
                    }
                    break;
                default:
                    System.out.println("Invalid operator");
            }
            System.out.println("Result: "+result);
            
        } while(operator!='e');
        
    }
}


// Scanner sc = new Scanner(System.in);
//         char choice;

//         do {
//             int a = 10;
//             int b = 5;
//             System.out.print("Enter operator (+, -, *, /, %): ");
//             char op = sc.next().charAt(0);
//             switch(op) {
//                 case '+':
//                     System.out.println("Result = " + (a + b));
//                     break;
//                 case '-':
//                     System.out.println("Result = " + (a - b));
//                     break;
//                 case '*':
//                     System.out.println("Result = " + (a * b));
//                     break;
//                 case '%':
//                     System.out.println("Result = " + (a % b));
//                     break;
//                 case '/':
//                     System.out.println("Result = " + (a / b));
//                     break;
//                 default:
//                     System.out.println("Invalid operator");
//             }

//             System.out.print("Continue? (y/n): ");
//             choice = sc.next().charAt(0);

//         } while(choice=='y' || choice== 'Y');

//         sc.close();