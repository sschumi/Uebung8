package p2;
import java.lang.Object;
import java.util.Arrays;

public class P2_main {
    public static void main(String[] args){
        System.out.println(shortenToLowerCase("RindfleischetikETTierung", 13));
    }
    public static String shortenToLowerCase(String input, int shortenBy){
        char[] h = input.toCharArray();
        h = Arrays.copyOfRange(h, 0, h.length - shortenBy);
        return input.valueOf(h);
    }
}
