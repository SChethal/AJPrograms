package Swing;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

	class program4a {
		SwingExample () {
		//Create a new JFrame container.
		JFrame jfrm = new JFrame(&quot;A Simple Swing Application&quot;);
		//jfrm.setFont(&quot;Serif&quot;,Font.BOLD,18);
		//label = new JLabel(&quot;A label&quot;); label.setFont(new Font(&quot;Serif&quot;, Font.PLAIN, 14));
		//Give the frame an initial size.
		jfrm.setSize(275, 100);
		//Terminate the program when the user closes the application.
		jfrm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//Create a text-based label.
		JLabel jlab = new JLabel(&quot; Hello! VI C , Welcome to Swing Programming!&quot;);
		// set properties for label
		jlab.setFont(new Font(&quot;Verdana&quot;, Font.PLAIN,32));
		jlab.setForeground(new Color(0,0,255));
		//Add the label to the content pane.
		jfrm.add(jlab);
		//Display the frame.
		jfrm.setVisible(true);
		}
		public static void main(String args[]) {
		//Create the frame on the event dispatching thread.
		SwingUtilities.invokeLater(new Runnable() {
		public void run() {
		new program4a();
		}
		});
		}
		
	
}
