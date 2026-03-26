import jm.JMC;              // Import Music libraries
import jm.music.data.*;
import jm.util.Play;

import java.util.Random;    // Import Util Libraries
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;       // Import GUI libraries
import java.awt.*;          
import java.awt.event.*;

import javax.imageio.ImageIO;// Import Image handling libraries
import java.io.File;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Test implements JMC {

    private static int score = 0; // Set the initial score
    
    public static String getNoteName(int pitch){        // Pitch value -> Note Name
        String[] notes = {"C","C#","D","D#","E","F","F#","G","G#","A","A#","B"};    // Musical Notes
        int noteIdx = pitch % 12;
        return notes[noteIdx];
    }
    public static int generatePitch(int score){         // Generate Random Pitch based on the current score
        Random random = new Random();
        if (score>5){
            int pitch = 20 + random.nextInt(108);    // extended Range
            return pitch;
        }else{
            int pitch = 60 + random.nextInt(13);// C3 to C4 only
            return pitch;
        }
        
    }
    public static void playNote(int pitch){ 

        // Play a note based on the pitch value
        Note note = new Note(pitch,1.0);
        Phrase phrase = new Phrase(note);
        Part part = new Part(phrase);
        Score score = new Score(part);

        Play.midi(score);
    }
    
    public static void main(String[] args) {            // Main Method

        Random random = new Random();

        String[] notes = {"C","C#","D","D#","E","F","F#","G","G#","A","A#","B"};

        // GUI code
        JFrame jframe = new JFrame("EAR TRAINING FOR MUSICIANS (WAIT FOR 10 SEC ONCE ANSWERED FOR THE NEXT NOTE)");
        
        Container contentPane = jframe.getContentPane();                        
        Color customColor = Color.decode("#023E8A");                // Set color for background
        Color buttonColor = Color.decode("#0096C7");                // Set color for the buttons
        Font font = new Font("Arial",Font.BOLD,50);            // Set the font
        contentPane.setBackground(customColor);

        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setLayout(new GridLayout(2,2,30,30));

        // Add a speaker icon on the screen
        JPanel panel = new JPanel();

        try{   
        File imageFile = new File("C:\\Users\\Hanoch\\OneDrive\\Desktop\\College\\sem 3\\java\\java project\\src\\speaker_image.png");          // Get image from the local Host
        BufferedImage bufferedImg = ImageIO.read(imageFile);
        
            if(bufferedImg != null){
                ImageIcon img = new ImageIcon(bufferedImg);
                JLabel label = new JLabel(img);
                panel.add(label);
            }
        }
        catch(IOException e){
            System.err.println("Image not Found!");       // Exception : if image not found
            panel.add(new JFrame("Image not Found!"));
        }
        jframe.add(panel);

        JButton option1 = new JButton("");             // Create Buttons
        JButton option2 = new JButton("");
        JButton option3 = new JButton("");
        JButton option4 = new JButton("");
        
        JButton scoreCard = new JButton("SCORE : "+score);  // Score Card (Bottom left)
        scoreCard.setBackground(Color.WHITE);
        scoreCard.setForeground(Color.WHITE);
        scoreCard.setOpaque(true);
        scoreCard.setBorderPainted(false);
        scoreCard.setContentAreaFilled(false);
        scoreCard.setFocusPainted(false);

        List<JButton> buttons = new ArrayList<>();           // Create list of JButtons

        buttons.add(option1);                                // Add buttons in the list
        buttons.add(option2);
        buttons.add(option3);
        buttons.add(option4);

        for(JButton i: buttons){                             // Set background color and text color for the buttons
            i.setBackground(buttonColor);
            i.setFont(font);
        }
        scoreCard.setFont(font);

        jframe.add(option1);                                  // Show all buttons
        jframe.add(option2);
        jframe.add(scoreCard);
        jframe.add(option3);
        jframe.add(option4);


        jframe.setSize(400, 300);               // Set the size of screen
        jframe.pack();
        jframe.setVisible(true);                            // Display the output

        // Infinite loop for continuous gameplay
        while(true) {
            int pitch = generatePitch(score);
            playNote(pitch);

            //System.out.println("Note Played : "+getNoteName(pitch));

            // Remove all previous mouse listeners and reset button text
            for(JButton btn : buttons) {
                MouseListener[] listeners = btn.getMouseListeners();
                for(MouseListener listener : listeners) {
                    btn.removeMouseListener(listener);
                }
            }

            // Generate new random button positions for options
            int randomIdx1 = random.nextInt(notes.length);
            int randomIdx2 = random.nextInt(notes.length);      
            int randomIdx3 = random.nextInt(notes.length);
            int randomIdx4 = random.nextInt(notes.length);
            
            option1.setText(notes[randomIdx1]);
            option2.setText(notes[randomIdx2]);
            option3.setText(notes[randomIdx3]);
            option4.setText(notes[randomIdx4]);

            int optionRandomIdx = random.nextInt(4);
            JButton randomButton = buttons.get(optionRandomIdx);
            String correctNote = getNoteName(pitch);
            randomButton.setText(correctNote);

            // Remove previous listeners from panel
            MouseListener[] panelListeners = panel.getMouseListeners();
            for(MouseListener listener : panelListeners) {
                panel.removeMouseListener(listener);
            }

            // Play the note when the speaker is clicked
            panel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                playNote(pitch);
            }
            });
            // Show Pop Up window when the right answer is clicked
            randomButton.addMouseListener(new MouseAdapter(){
                public void mouseClicked(MouseEvent e){
                    playNote(pitch);
                   
                    score += 1;
                    scoreCard.setText("SCORE : "+score);
                    JOptionPane.showMessageDialog(
                            panel,
                            "Absolutely Correct!",
                            "Popup Window",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }     
              
            });

            // Wait for user to click a button before proceeding to next round
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    
    }
}
