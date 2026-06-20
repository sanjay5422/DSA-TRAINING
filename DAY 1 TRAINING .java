import java.util.*;public static Main{public static void main(String args[]){System.out.println("My First program :)");}}

{}-curley braces-Delimiters{
// Code block 
Used to write a code snippet to achieve a particular task}()-To pass an argument/parameters to method[]-Where there are group of data of similar type eg array<>-Angular bracket includes

main method-program start How JAva works JDK-Java Devemopment Kit JRE-Java Runtime Environment first compile second interpret third byte code-JVM-Java Virtual Machine work

Syntax:System.out.println("Hello");-New Line System.out.print("My First program :)");-same line System.out.printf("My First program :)");-same line return 1-"Hello"return 0-" "With error exit status 1 without error exit status 0 Static input
import java.util.*;

public class Main {
    public static void main(String args[]) {
        // System.out.println("hello ");
        int a = 10, b = 20;
        System.out.println("Add: " + (a + b));
        System.out.println("Subtract: " + (a - b));
    }
}variable,constat

Data Type-int,char,double,
float variable
int a;-variable,a-
identifier

Dynamic

import java.util.*;

public class Main{
    public static void main(String args[])
    {
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a valid number");
        a=sc.nextInt();
        System.out.println("Value is:"+a);  
    }
}
Vairable demonstrate
import java.util.*;

public class Main {
    public static void main(String args[]) {
        int a = 10;
        System.out.println("Value is:" + a);
        a = a + 10;// a=20
        System.out.println("Value is:" + a);
        a = a * 2;// 20 X 2=40
        System.out.println("Value is:" + a);

    }
}

WAP in
java to
get two
nos from
the user
and perform

arithmetic operation(+,-,*,/,%)
import java.util.*;

public class Main {
    public static void main(String args[]) {
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values for A & B");
        a = sc.nextInt();
        b = sc.nextInt();
        System.out.println("Add:" + (a + b));
        System.out.println("Subtract :" + (a - b));
        System.out.println("Multiply:" + (a * b));
        System.out.println("Divide:" + (a / b));
        System.out.println("Modulo:" + (a % b));
    }
}Operators

Arithmetic operator-+,-,*,/,%
Relational operator->,<.>=,<=,!=,==
Assognment operator-=
Logical AND&&,OR||,NOT!
Ternary operator<condition>?<statement>:<statement>
WAP to
find greatest
of two
nos using
tenary
operator
import java.util.*;

public class Main {
    public static void main(String args[]) {
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values for A & B");
        a = sc.nextInt();
        b = sc.nextInt();
        boolean res = false;
        res = (a > b) ? true : false;
        if (res) {
            System.out.println("A is greater:" + a);
        } else {
            System.out.println("B is greater:" + b);
        }
    }
}if...,if---else,nested if

WAP to
print greatest
of three
nos
a,b,c a>b-
a 
a>c-a
a
is gr else if(b>c)
b is gr else
c is
gr
import java.util.*;

public class Main{
    public static void main(String args[])
    {
        int a,b,c;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter values for A , B & C");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if((a==b)||(a==c))
        {
            System.out.println("Nos are equal");
            return;
        }
         if((a>b)&&(a>c))
        {
            System.out.println("A is greater:"+a);
        }
        else if(b>c)
        {
            System.out.println("B is greater:"+b);
        }
        else
        {
            System.out.println("C is greater:"+c);
        }
    }
}

Nested if

<40 - fail
41- 60 - Average
51-75 - Grade C
76-85- Grade B
86-90 - Grade A
>90- Distinction
import java.util.*;

public class Main {
    public static void main(String args[]) {
        int mark;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Marks");
        mark = sc.nextInt();
        if ((mark > 0) && (mark < 40)) {
            System.out.println("Fail");
        } else if ((mark >= 35) && (mark <= 60)) {
            System.out.println("Average");
        } else if ((mark >= 51) && (mark <= 75)) {
            System.out.println("Grade C");
        } else if ((mark >= 76) && (mark <= 85)) {
            System.out.println("Grade B");
        } else if ((mark >= 86) && (mark <= 90)) {
            System.out.println("Grade A");
        } else if (mark > 90) {
            System.out.println("Distinction");
        } else {
            System.out.println("Enter valid input 1-100");
        }
    }
}

Switch Case-
It will
work only
with ASCII
values WAP
to print
vowels
import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a char");
        char ch = sc.next().charAt(0);
        switch (Character.toLowerCase(ch)) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Its a vowel");
                break;
            default:
                System.out.println("Its a consonant");
        }
    }
}

WAP to
get the
input from
the user
and print
days of
the
week
import java.util.*;

public class Main{
    public static void main(String args[])
    {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a Number");
    int d=sc.nextInt();
    switch(d)
    {
        case 1:System.out.println("Sunday");
        break;
        case 2:System.out.println("Monday");
        break;
        case 3:System.out.println("Tuesday");
        break;
        case 4:System.out.println("Wednesday");
        break;
        case 5:System.out.println("Thursday");
        break;
        case 6:System.out.println("Friday");
        break;
        case 7:System.out.println("Saturday");
        break;
        
        default:
        System.out.println("Enter nos between 1 & 7");
    }
}
}
Loops
For Loop
import java.util.*;

public class Main{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
    for(int i=1;i<=n;i++)
    {
        System.out.print(" "+i);
    }
}
}
import java.util.*;

public class Main{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=1;
    for(;;)
    while(i<=n)
    {
    {
        System.out.print(" "+i);
        i++;
        
    }
    }
}
}Reverse for loop
import java.util.*;

public class Main{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();   
    for(int i=n;i>0;i--)
    {
        System.out.print(" "+i);
        
    }
}
}

Nested for loop
import java.util.*;

public class Main{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
    for(int i=1;i<=n;i++)// outer loop//n=5//i=1,i=2,i=3
    {
        for(int j=1;j<=i;j++)//inner loop//j=1,j=1,j=2,j=1,j=2,j=3
    {
    
        System.out.print(j);
    }
    System.out.println(" ");
}
}
}1 1 2 1 2 3 1 2 3 4 1 2 3 4 5
import java.util.*;

public class Main{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)// outer loop//n=5//i=1,i=2,i=3
    {
        for(int j=1;j<=i;j++)//inner loop//j=1,j=1,j=2,j=1,j=2,j=3
    {
    
        System.out.print(i);
    }
    System.out.println(" ");
}
}
}
1
2 2
3 3 3
4 4 4 4
5 5 5 5 5
Pattern Print
import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++)// outer loop//n=5//i=1,i=2,i=3
        {
            for (int j = 1; j <= i; j++)// inner loop//j=1,j=1,j=2,j=1,j=2,j=3
            {

                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}***************
import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = n; i > 0; i--)// outer loop//n=5//i=1,i=2,i=3
        {
            for (int j = 1; j <= i; j++)// inner loop//j=1,j=1,j=2,j=1,j=2,j=3
            {

                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}***************

output*************************
import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i < n; i++)// outer loop//n=5//i=1,i=2,i=3
        {
            for (int j = 1; j <= i; j++)// inner loop//j=1,j=1,j=2,j=1,j=2,j=3
            {

                System.out.print("*");
            }
            System.out.println(" ");
        }

        for (int i = n; i > 0; i--)// outer loop//n=5//i=1,i=2,i=3
        {
            for (int j = 1; j <= i; j++)// inner loop//j=1,j=1,j=2,j=1,j=2,j=3
            {

                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}1 1 1 1 1 2 2 2 2 2 3 3 3 3 3 4 4 4 4 4 5 5 5 5 5
import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++)// outer loop//n=5//i=1,i=2,i=3
        {
            for (int j = 1; j <= n; j++)// inner loop//j=1,j=1,j=2,j=1,j=2,j=3
            {

                System.out.print(i);
            }
            System.out.println(" ");
        }
    }
}1 2 3 4 5 1 2 3 4 5 1 2 3 4 5 1 2 3 4 5
import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++)// outer loop//n=5//i=1,i=2,i=3
        {
            for (int j = 1; j <= n; j++)// inner loop//j=1,j=1,j=2,j=1,j=2,j=3
            {

                System.out.print(j);
            }
            System.out.println(" ");
        }
    }
}1 2 3 4 5 2 3 4 5 6 3 4 5 6 7 4 5 6 7 8 5 6 7 8 9
import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i < n; i++) {
            for (int j = i; j < i + n; j++) {

                System.out.print(j);
            }
            System.out.println(" ");
        }
    }
}While
import java.util.*;

public class Main {
    public static void main(String args[]) {
        int i = 11;
        while (i < 10) {
            System.out.println(i);
        }
        System.out.println("End");
    }
}Do---while-

Minimum gurantee
loop and
only loop
has statement
terminator

import java.util.*;

public class Main {
    public static void main(String args[]) {
        int i = 11;
        do {
            System.out.println(i);
        } while (i < 10);
        System.out.println("End");
    }
}