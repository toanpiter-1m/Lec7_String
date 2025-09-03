
package Lec7_String;
public class Ex2 {
    public static void main(String[] args) {
        String s1 = "Hello world";
        String s2 = "Hello world";
        String s3 = new String("Hello world");
        String s4 = "Hello world1";
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));
        System.out.println(s1.equals(s4));
    }
}
