package com.company;
import javax.swing.*;
import java.awt.*;

/**
 * wheelPanel is a JPanel object used to display the wheel in the GUI.
 *
 * @author Peter Bedford
 * @version 1.0.1
 */
public class wheelPanel extends JPanel {

    //defining the wheel ImageIcon and loading it from a file path.
    ImageIcon wheel = new ImageIcon(new ImageIcon("assets/images/wheel.png").getImage());

    //Finds the center of the image which is used as the point of rotation.
    int cWidth = wheel.getIconWidth() / 2;
    int cHeight = wheel.getIconHeight() / 2;

    private final int ia;

    /**
     * The constructor sets the bounds on the panel and makes i global to the class so the pain function can access it.
     *
     * @param i accepts how many degrees the wheel should be rotated to before being added to the panel.
     */
    wheelPanel( int i){
        this.setBounds(50,50,400,400);
        ia = i;
    }

    /**
     * paint is automatically called every time a new wheelPanel is created. It rotates the ImageIcon and adds it to the JPanel.
     *
     */
    public void paint(Graphics g){
        Graphics2D g2D = (Graphics2D) g;

        //Rotate the image to the requested position around the center point.
        g2D.rotate(Math.toRadians(ia), cWidth, cHeight);

        //add the rotated icon to the JPanel.
        wheel.paintIcon(this, g2D, 0, 0);
    }
}
