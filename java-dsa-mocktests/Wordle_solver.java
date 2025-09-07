import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays; 



public class Wordle_solver{
    private static List<String> ignorewords = new ArrayList<>();
    private static List<String> board = new ArrayList<>();
    private static void display(List<String> currentboard){
        System.out.println(currentboard);
    }
    private static void resetboard(){
        board.clear();
        for(int i =0;i<5;i++){
            board.add("_");
        }
    }
    private static String getinput(String prompt){
        System.out.println(prompt +" ");
        Scanner sc = new Scanner(System.in);
        return sc.nextLine();
    }
    public static void play(){
        System.out.println(getinput("Enter some text: "));
    }
    public static void main(String[] args){
        play();
    }

}
