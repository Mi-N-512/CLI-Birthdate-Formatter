/*Contributor 08/13/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package namesdates;
import javax.swing.*;
import java.io.*;
import java.util.*;

/**
 *
 * @author Contributor
 */
public class NamesDates {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException {
        // TODO code application logic here
         Scanner scFile = new Scanner (new File ("Birthdates.txt"));
         String line, fName, sName, dob, y, m, d;
     //    int pos;//position
         while (scFile.hasNext ())
         {
            line = scFile.nextLine ();
            Scanner scLine = new Scanner (line).useDelimiter("#");//# is the "space" to look for
            fName = scLine.next();
            sName = scLine.next();
            dob = scLine.next();
            y = dob.substring(0,2);//Year in 2 digits
            m = dob.substring(2,4);//month in 2 digits
            d = dob.substring(4);//Day is the rest	
            scLine.close();
            System.out.println (fName + " " + sName + " " +d + "/" + m + "/19" + y);
         }
         scFile.close ();
        
    }
    
}
