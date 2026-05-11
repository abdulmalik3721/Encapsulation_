import java.util.Scanner;
import java.util.*;
public class StrBasic{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the name: ");
        String name=sc.next();
        StringBuffer sb=new StringBuffer(name);
        System.out.println(sb.capacity());
        System.out.println(name);
    }
}