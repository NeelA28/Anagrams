/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package anagrams;

/**
 *
 * @author 26atsr28
 */

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PermutationGenerator implements ActionListener{

    /**
     * @param args the command line arguments
     */
    //The main method (you could put this into a separate class file)
    static JTextField tf;
    static String word;
    static boolean b = false;
    public static void main(String[] args)
    {
        //make GUI
        JFrame frame = new JFrame("Anagrams");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Enter Word");
        tf = new JTextField(10);
        panel.add(label);
        panel.add(tf);
        frame.getContentPane().add(BorderLayout.NORTH,panel);
        JTextArea ta = new JTextArea("All Anagrams:",5,21);
        ta.setEditable(false);
        JScrollPane scroll = new JScrollPane(ta);
        JTextArea ta2 = new JTextArea("Valid Anagrams:",5,21);
        ta2.setEditable(false);
        JScrollPane scroll2 = new JScrollPane(ta2);
        frame.getContentPane().add(BorderLayout.WEST,scroll);
        frame.getContentPane().add(BorderLayout.EAST,scroll2);
        frame.setVisible(true);
        
        
        //Construct a PermutationGenerator object
        PermutationGenerator theGenerator = new PermutationGenerator();
        
        tf.addActionListener(theGenerator);
        while(b == false)
        {
            System.out.println("a");
        }
        //tell it to generate the permutations and make dictionary
        ArrayList<String> dict = theGenerator.loadDictionary();
        ArrayList<String> perms = theGenerator.getPermutations(word);

        //make new list with valid anagrams only
        ArrayList<String> vWords  = new ArrayList<String>();
        for(String s : perms)
        {
            for(String a : dict)
            {
                if(s.equals(a))
                    vWords.add(s);
            }
        }
        
        //sort  words list
        Collections.sort(vWords);
        Collections.sort(perms);
        
        //Loop through and print them all out
        ta.append("\n");
        for(String s: perms)
        {
            ta.append(s+"\n");

        }
        
        //print sorted and only valid words
        ta2.append("\n");
        for(String s : vWords)
        {
            ta2.append(s+"\n");
        }
    } //--end of main() method--
        
    /*
     * This method receives a String and returns all permutations (anagrams) of the String.  
     */
    public ArrayList<String> getPermutations(String word)
    {
        //A list for storing the results
        ArrayList<String> result = new ArrayList<String>();
    
        //If the word one or fewer characters, there is only one perutation!
        if(word.length() <= 1) //Always need an end case for recursion!!! :-)  
        {
            result.add(word);
            return result;  //Return the list with one element.  
        }
        
        //Otherwise, loop through all the characters
        for(int i=0;i<word.length();i++)
        {
            //makes new word without i'th character
            String newWord = word.substring(0,i) + word.substring(i+1,word.length());
            //gets premutations for new word
            ArrayList<String> nresult = getPermutations(newWord);
            //adds is to the i'th letter and adds it to list
            for(String s : nresult)
            {
                result.add(word.substring(i,i+1)+s);
            }
        }   
        //Return all permutations (result)
        return result;
    }

    public void actionPerformed(ActionEvent e)
    {
        word = tf.getText();
        b = true;
    }
    
     public ArrayList<String> loadDictionary() 
    { 
        ArrayList<String> wordList = new ArrayList<>();
        Scanner stream;
        File file = new File("C:\\Users\\n" + //
                        "eela\\Downloads\\Anagrams\\Anagrams\\src\\anagrams\\dictionary.txt");
        
        try
        {
            stream = new Scanner(file);
            while(stream.hasNext())
            {
                wordList.add(stream.next());
            }
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Dictionary file not found!!!  Yikes! ");
        }
//        System.out.println(wordList.size());
        return wordList;
    }

   
}
