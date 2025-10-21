package org.example;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try{
            File file=new File("test.txt");
            file.createNewFile();

            ArrayList<String> text=new ArrayList<String>();
            FileReader fileReader= new FileReader("test.txt");

            Random random=new Random();
            Scanner scanner=new Scanner(fileReader);

            while(scanner.hasNextLine()){
                String data =scanner.nextLine();
                text.add(data);
            }
            System.out.println(text.get(random.nextInt(text.size())));
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}