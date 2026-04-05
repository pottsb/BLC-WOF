package com.company;

import javax.sound.sampled.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;


/**
 * masterWindow contains all the GUI elements and game logic.
 *
 * @author Peter Bedford
 * @version 1.0.1
 * 
 * Known Bugs:
 * - The wheel does not spin after the game has started. Threading problem from what I can tell? Lecturer doesn't know either.
 * - The score multipliers do not work correctly.
 */
public class masterWindow {


    //Declaring and instantiating constants.
    final String version = "1.0.1";
    final String gameFont = "Ravie";
    final String vowels = "ieaou";
    final String consonants = "bcdfghjklmnpqrstvwxyz";
    final boolean showDebugOpt = false;
    final String[][][] easyPhraseList = {
        //{{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "g", "o", "", "t", "i", "m", "e", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}},
        //{{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "s", "t", "a", "y", "", "c", "a", "l", "m", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}},
        //{{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "t", "a", "k", "e", "", "c", "a", "r", "e", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}},
        {{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "h", "i", "r", "e", "", "m", "e", "?", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}}
    };
    final String[][][] mediumPhraseList = {
        {{"", "w", "a", "l", "k", "", "i", "n", "", "t", "h", "e"}, {"", "p", "a", "r", "k", "", "o", "n", "", "s", "u", "n"}, {"", "d", "a", "y", "s", "", "a", "r", "e", "", "n", "i"}, {"", "c", "e", "", "t", "o", "", "h", "a", "v", "e"}},
        {{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "e", "a", "s", "y", "", "d", "o", "e", "s", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}},
        {{"", "l", "o", "s", "t", "", "i", "n", "", "t", "h", "e"}, {"", "s", "h", "u", "f", "f", "l", "e", "", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}}
    };
    final String[][][] hardPhraseList = {
        {{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "b", "e", "t", "t", "e", "r", "", "l", "a", "t", "e"}, {"", "t", "h", "a", "n", "", "n", "e", "v", "e", "r", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}},
        {{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "a", "c", "r", "o", "s", "s", "", "t", "h", "e", ""}, {"", "b", "o", "a", "r", "d", "", "c", "l", "e", "a", "n"}, {"", "", "", "", "", "", "", "", "", "", "", ""}},
        {{"", "", "", "", "", "", "", "", "", "", "", ""}, {"", "t", "h", "i", "n", "k", "", "o", "u", "t", "s", "i"}, {"", "d", "e", "", "t", "h", "e", "", "b", "o", "x", ""}, {"", "", "", "", "", "", "", "", "", "", "", ""}}
    };
    final String[][] debugPhrase =

            // {{"t", "e", "s", "t","a","c","a","t","w","b","a","t"}, {"w", "o", "r","d","m","d","o","g","a","r","a","t"}, {"t", "e", "s","t","a","f","i","s","h","a","a","a"}, {"w", "o", "r","d","a","m","o","u","s","e","a","a"}};

            {{"t", "e", "s", "t", "", "", "1", "2", "3", "!", "@", ";"}, {"'", "", "&", ":", "?", "<", ">", ".", "", "", "", ""}, {"'", "", "&", "", "", "", "", "", "", "", "", ""}, {"'", "", "&", "", "", "", "", "", "", "", "", ""}};

    //Declaring variables.
    String[][] phraseInPlay = {};
    String guessedChars;
    boolean game = false;
    int wheelPosition = 0;
    int scoreMultiplier;
    int playerTotal;
    int playerCurrent;
    int boxesInPlay;
    int boxesInPlayStatic;
    int consonantsInPlay;

    //Declaring objects.
    JFrame parentWindow;

    JPanel wheelContainer;
    JPanel difficultyPanel;
    JPanel playerCountPanel;
    JPanel playerNamePanel;
    JPanel gamePanel;
    JPanel gameArea;
    JPanel boardPanelHeader;
    JPanel keyboardPanel;
    JPanel[] scoreFramePlayer = new JPanel[6];

    JLayeredPane wheelStack;

    JLabel logoImageLabel;
    JLabel boardPanelHeaderCol0;
    JLabel boardPanelHeaderCol1;
    JLabel boardPanelHeaderCol2;
    JLabel nameValidationPrompt;
    JLabel[] playerName = new JLabel[6];
    JLabel[] playerScore = new JLabel[6];
    JLabel[] playerFreeSpin = new JLabel[6];
    JLabel[][] boardBox = new JLabel[4][12];

    Clip soundBankrupt;
    Clip soundBuzzer;
    Clip soundDing;
    Clip soundSolve;
    Clip soundWheel;

    wheelPanel wheel;
    player[] players = new player[6];

    JButton startButton;
    JButton spinButton;
    JButton newGameButton;
    JButton solveButton;

    JButton KBA;
    JButton KBB;
    JButton KBC;
    JButton KBD;
    JButton KBE;
    JButton KBF;
    JButton KBG;
    JButton KBH;
    JButton KBI;
    JButton KBJ;
    JButton KBK;
    JButton KBL;
    JButton KBM;
    JButton KBN;
    JButton KBO;
    JButton KBP;
    JButton KBQ;
    JButton KBR;
    JButton KBS;
    JButton KBT;
    JButton KBU;
    JButton KBV;
    JButton KBW;
    JButton KBX;
    JButton KBY;
    JButton KBZ;

    JTextField nameField1;
    JTextField nameField2;
    JTextField nameField3;
    JTextField nameField4;
    JTextField nameField5;
    JTextField nameField6;


    /**
     * This is the constructor for masterWindow. It initializes the audio. Creates the start screen and starts the wheel spinning.
     */
    masterWindow() {
        initAudio();
        initGame();
        spin();
    }

    /**
     * This initializes the GUI and creates the start screen.
     */
    public void initGame() {
        parentWindow = new JFrame("Wheel of Fortune!");
        parentWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        parentWindow.setSize(1250, 850);
        parentWindow.setLayout(null);
        parentWindow.setResizable(false);
        ImageIcon appIcon = new ImageIcon(new ImageIcon("assets/images/appIcon.png").getImage());
        parentWindow.setIconImage(appIcon.getImage());

        wheelContainer = new JPanel();
        wheelContainer.setBounds(367, 0, 500, 600);
        wheelContainer.setPreferredSize(new Dimension(500, 600));

        wheelStack = new JLayeredPane();
        wheelStack.setPreferredSize(new Dimension(500, 475));
        wheelStack.setBackground(Color.black);

        ImageIcon pinIcon = new ImageIcon(new ImageIcon("assets/images/pin.png").getImage());
        JLabel pinImageLabel = new JLabel();
        pinImageLabel.setIcon(pinIcon);
        pinImageLabel.setBounds(225, 10, 50, 50);

        ImageIcon logo = new ImageIcon(new ImageIcon("assets/images/WOFLogo.png").getImage());
        logoImageLabel = new JLabel();
        logoImageLabel.setIcon(logo);
        logoImageLabel.setBounds(100, 150, 300, 200);

        ImageIcon start = new ImageIcon(new ImageIcon("assets/images/buttons/start.png").getImage());
        ImageIcon startFocus = new ImageIcon(new ImageIcon("assets/images/buttons/startFocus.png").getImage());
        startButton = new JButton();
        startButton.addActionListener(e -> getDifficulty());
        startButton.setIcon(start);
        startButton.setRolloverIcon(startFocus);
        startButton.setOpaque(false);
        startButton.setContentAreaFilled(false);
        startButton.setBorderPainted(false);
        startButton.setFocusPainted(false);
        startButton.setFocusable(false);
        startButton.setSize(150, 75);

        JLabel versionLabel = new JLabel();
        versionLabel.setText("Version: " + version);
        versionLabel.setBounds(5, 5, 100, 20);

        wheel = new wheelPanel(0);
        wheelStack.add(wheel, JLayeredPane.DEFAULT_LAYER);
        wheelStack.add(logoImageLabel, JLayeredPane.DRAG_LAYER);
        wheelStack.add(pinImageLabel, JLayeredPane.DEFAULT_LAYER);
        wheelContainer.add(wheelStack);
        wheelContainer.add(startButton);

        wheelContainer.setVisible(true);
        parentWindow.add(wheelContainer);
        parentWindow.add(versionLabel);
        parentWindow.setVisible(true);
    }

    /**
     * Load audio files and repair them for use.
     */
    public void initAudio() {
        AudioInputStream bankruptIn = null;
        AudioInputStream buzzerIn = null;
        AudioInputStream dingIn = null;
        AudioInputStream solveIn = null;
        AudioInputStream wheelIn = null;
        try {
            bankruptIn = AudioSystem.getAudioInputStream(new File("assets/sounds/bankrupt.wav").getAbsoluteFile());
            buzzerIn = AudioSystem.getAudioInputStream(new File("assets/sounds/buzzer.wav").getAbsoluteFile());
            dingIn = AudioSystem.getAudioInputStream(new File("assets/sounds/ding.wav").getAbsoluteFile());
            solveIn = AudioSystem.getAudioInputStream(new File("assets/sounds/solve.wav").getAbsoluteFile());
            wheelIn = AudioSystem.getAudioInputStream(new File("assets/sounds/wheel.wav").getAbsoluteFile());
        } catch (UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
        soundBankrupt = null;
        soundBuzzer = null;
        soundDing = null;
        soundSolve = null;
        soundWheel = null;
        try {
            soundBankrupt = AudioSystem.getClip();
            soundBuzzer = AudioSystem.getClip();
            soundDing = AudioSystem.getClip();
            soundSolve = AudioSystem.getClip();
            soundWheel = AudioSystem.getClip();
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
        try {
            soundBankrupt.open(bankruptIn);
            soundBuzzer.open(buzzerIn);
            soundDing.open(dingIn);
            soundSolve.open(solveIn);
            soundWheel.open(wheelIn);
        } catch (LineUnavailableException | IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Sets up the get difficulty JPanel, hides the now unneeded start screen and shows the getDifficulty panel. Is called when the start button is pushed.
     */
    public void getDifficulty() {
        ImageIcon difficulty = new ImageIcon(new ImageIcon("assets/images/difficulty.png").getImage());
        JLabel difficultyLabel = new JLabel();
        difficultyLabel.setIcon(difficulty);
        difficultyLabel.setBounds(100, 50, 300, 200);

        difficultyPanel = new JPanel();
        difficultyPanel.setBounds(367, 0, 500, 600);
        difficultyPanel.setLayout(null);

        JButton easyButton = new JButton();
        easyButton.setBounds(90, 390, 100, 50);
        easyButton.setBorder(new EmptyBorder(10, 10, 10, 10));
        easyButton.addActionListener(e -> setDifficulty(1));
        ImageIcon easy = new ImageIcon(new ImageIcon("assets/images/buttons/easy.png").getImage());
        ImageIcon easyF = new ImageIcon(new ImageIcon("assets/images/buttons/easyFocus.png").getImage());
        easyButton.setIcon(easy);
        easyButton.setRolloverIcon(easyF);
        easyButton.setOpaque(false);
        easyButton.setContentAreaFilled(false);
        easyButton.setBorderPainted(false);
        easyButton.setFocusPainted(false);

        JButton mediumButton = new JButton();
        mediumButton.setBounds(200, 390, 100, 50);
        mediumButton.setMargin(new Insets(5, 5, 5, 5));
        mediumButton.addActionListener(e -> setDifficulty(2));
        ImageIcon medium = new ImageIcon(new ImageIcon("assets/images/buttons/medium.png").getImage());
        ImageIcon mediumF = new ImageIcon(new ImageIcon("assets/images/buttons/mediumFocus.png").getImage());
        mediumButton.setIcon(medium);
        mediumButton.setRolloverIcon(mediumF);
        mediumButton.setOpaque(false);
        mediumButton.setContentAreaFilled(false);
        mediumButton.setBorderPainted(false);
        mediumButton.setFocusPainted(false);

        JButton hardButton = new JButton();
        hardButton.setBounds(310, 390, 100, 50);
        hardButton.setMargin(new Insets(5, 5, 5, 5));
        hardButton.addActionListener(e -> setDifficulty(3));
        ImageIcon hard = new ImageIcon(new ImageIcon("assets/images/buttons/hard.png").getImage());
        ImageIcon hardF = new ImageIcon(new ImageIcon("assets/images/buttons/hardFocus.png").getImage());
        hardButton.setIcon(hard);
        hardButton.setRolloverIcon(hardF);
        hardButton.setOpaque(false);
        hardButton.setContentAreaFilled(false);
        hardButton.setBorderPainted(false);
        hardButton.setFocusPainted(false);

        JButton debugButton = new JButton();
        debugButton.setBounds(90, 450, 100, 50);
        debugButton.setMargin(new Insets(5, 5, 5, 5));
        debugButton.addActionListener(e -> setDifficulty(4));
        ImageIcon debug = new ImageIcon(new ImageIcon("assets/images/buttons/debug.png").getImage());
        ImageIcon debugF = new ImageIcon(new ImageIcon("assets/images/buttons/debugFocus.png").getImage());
        debugButton.setIcon(debug);
        debugButton.setRolloverIcon(debugF);
        debugButton.setOpaque(false);
        debugButton.setContentAreaFilled(false);
        debugButton.setBorderPainted(false);
        debugButton.setFocusPainted(false);

        difficultyPanel.add(easyButton);
        difficultyPanel.add(mediumButton);
        difficultyPanel.add(hardButton);

        //if debug mode is enabled show the debug button. useful for testing.
        if (showDebugOpt) {
            difficultyPanel.add(debugButton);
        }
        difficultyPanel.add(difficultyLabel);

        //This stops the wheel when leaving the start screen so it can be reset before the game starts.
        soundWheel.stop();
        wheelPosition = +10000;


        wheelContainer.setVisible(false);
        parentWindow.add(difficultyPanel);
    }

    /**
     * Picks a random phrase within the selected difficulty. Sets the phraseInPlay variable and moves onto get player count.
     * @param chosenDifficulty used to pass which button has been pushed in the GUI.
     */
    public void setDifficulty(int chosenDifficulty) {

        if (chosenDifficulty == 1) {
            int randomPhraseNumber = ThreadLocalRandom.current().nextInt(0, easyPhraseList.length);
            phraseInPlay = easyPhraseList[randomPhraseNumber];
        } else if (chosenDifficulty == 2) {
            int randomPhraseNumber = ThreadLocalRandom.current().nextInt(0, mediumPhraseList.length);
            phraseInPlay = mediumPhraseList[randomPhraseNumber];
        } else if (chosenDifficulty == 3) {
            int randomPhraseNumber = ThreadLocalRandom.current().nextInt(0, hardPhraseList.length);
            phraseInPlay = hardPhraseList[randomPhraseNumber];
        } else if (chosenDifficulty == 4) {
            phraseInPlay = debugPhrase;
        }

        getPlayerCount();
    }

    /**
     * Sets up the playerCountPanel JPanel, hides the now unneeded difficulty and shows the playerCountPanel panel. Is called after a phrase has been selected.
     */
    public void getPlayerCount() {

        ImageIcon numPlayers = new ImageIcon(new ImageIcon("assets/images/players.png").getImage());
        JLabel numPlayersLabel = new JLabel();
        numPlayersLabel.setIcon(numPlayers);
        numPlayersLabel.setBounds(100, 50, 300, 200);

        playerCountPanel = new JPanel();
        playerCountPanel.setBounds(367, 0, 500, 600);
        playerCountPanel.setLayout(null);

        JButton players1 = new JButton();
        players1.setBounds(90, 390, 100, 50);
        players1.setBorder(new EmptyBorder(10, 10, 10, 10));
        players1.addActionListener(e -> getPlayerNames(1));
        ImageIcon p1 = new ImageIcon(new ImageIcon("assets/images/buttons/p1.png").getImage());
        ImageIcon p1F = new ImageIcon(new ImageIcon("assets/images/buttons/p1Focus.png").getImage());
        players1.setIcon(p1);
        players1.setRolloverIcon(p1F);
        players1.setOpaque(false);
        players1.setContentAreaFilled(false);
        players1.setBorderPainted(false);
        players1.setFocusPainted(false);

        JButton players2 = new JButton();
        players2.setBounds(200, 390, 100, 50);
        players2.setMargin(new Insets(5, 5, 5, 5));
        players2.addActionListener(e -> getPlayerNames(2));
        ImageIcon p2 = new ImageIcon(new ImageIcon("assets/images/buttons/p2.png").getImage());
        ImageIcon p2F = new ImageIcon(new ImageIcon("assets/images/buttons/p2Focus.png").getImage());
        players2.setIcon(p2);
        players2.setRolloverIcon(p2F);
        players2.setOpaque(false);
        players2.setContentAreaFilled(false);
        players2.setBorderPainted(false);
        players2.setFocusPainted(false);

        JButton players3 = new JButton();
        players3.setBounds(310, 390, 100, 50);
        players3.setMargin(new Insets(5, 5, 5, 5));
        players3.addActionListener(e -> getPlayerNames(3));
        ImageIcon p3 = new ImageIcon(new ImageIcon("assets/images/buttons/p3.png").getImage());
        ImageIcon p3F = new ImageIcon(new ImageIcon("assets/images/buttons/p3Focus.png").getImage());
        players3.setIcon(p3);
        players3.setRolloverIcon(p3F);
        players3.setOpaque(false);
        players3.setContentAreaFilled(false);
        players3.setBorderPainted(false);
        players3.setFocusPainted(false);

        JButton players4 = new JButton();
        players4.setBounds(90, 450, 100, 50);
        players4.setMargin(new Insets(5, 5, 5, 5));
        players4.addActionListener(e -> getPlayerNames(4));
        ImageIcon p4 = new ImageIcon(new ImageIcon("assets/images/buttons/p4.png").getImage());
        ImageIcon p4F = new ImageIcon(new ImageIcon("assets/images/buttons/p4Focus.png").getImage());
        players4.setIcon(p4);
        players4.setRolloverIcon(p4F);
        players4.setOpaque(false);
        players4.setContentAreaFilled(false);
        players4.setBorderPainted(false);
        players4.setFocusPainted(false);

        JButton players5 = new JButton();
        players5.setBounds(200, 450, 100, 50);
        players5.setMargin(new Insets(5, 5, 5, 5));
        players5.addActionListener(e -> getPlayerNames(5));
        ImageIcon p5 = new ImageIcon(new ImageIcon("assets/images/buttons/p5.png").getImage());
        ImageIcon p5F = new ImageIcon(new ImageIcon("assets/images/buttons/p5Focus.png").getImage());
        players5.setIcon(p5);
        players5.setRolloverIcon(p5F);
        players5.setOpaque(false);
        players5.setContentAreaFilled(false);
        players5.setBorderPainted(false);
        players5.setFocusPainted(false);

        JButton players6 = new JButton();
        players6.setBounds(310, 450, 100, 50);
        players6.setMargin(new Insets(5, 5, 5, 5));
        players6.addActionListener(e -> getPlayerNames(6));
        ImageIcon p6 = new ImageIcon(new ImageIcon("assets/images/buttons/p6.png").getImage());
        ImageIcon p6F = new ImageIcon(new ImageIcon("assets/images/buttons/p6Focus.png").getImage());
        players6.setIcon(p6);
        players6.setRolloverIcon(p6F);
        players6.setOpaque(false);
        players6.setContentAreaFilled(false);
        players6.setBorderPainted(false);
        players6.setFocusPainted(false);

        playerCountPanel.add(players1);
        playerCountPanel.add(players2);
        playerCountPanel.add(players3);
        playerCountPanel.add(players4);
        playerCountPanel.add(players5);
        playerCountPanel.add(players6);
        playerCountPanel.add(numPlayersLabel);

        difficultyPanel.setVisible(false);
        parentWindow.add(playerCountPanel);
    }


    /**
     * Sets up the playerNamePanel JPanel, hides the now unneeded playerCountPanel and shows the playerNamePanel panel. Is called after player count button has been clicked.
     *
     * @param count how many players are in the game.
     */
    public void getPlayerNames(int count) {

        ImageIcon playerNameIcon = new ImageIcon(new ImageIcon("assets/images/enterNameSP.png").getImage());

        playerTotal = count;

        playerNamePanel = new JPanel();
        playerNamePanel.setBounds(367, 0, 500, 600);
        playerNamePanel.setLayout(null);

        JButton submitNamesButton = new JButton();
        submitNamesButton.setBounds(260, 500, 100, 50);
        submitNamesButton.addActionListener(e -> validateNames(count));
        ImageIcon next = new ImageIcon(new ImageIcon("assets/images/buttons/next.png").getImage());
        ImageIcon nextF = new ImageIcon(new ImageIcon("assets/images/buttons/nextFocus.png").getImage());
        submitNamesButton.setIcon(next);
        submitNamesButton.setRolloverIcon(nextF);
        submitNamesButton.setOpaque(false);
        submitNamesButton.setContentAreaFilled(false);
        submitNamesButton.setBorderPainted(false);
        submitNamesButton.setFocusPainted(false);

        JButton submitNamesBackButton = new JButton();
        submitNamesBackButton.setBounds(140, 500, 100, 50);
        submitNamesBackButton.addActionListener(e -> playerCountReturn());
        ImageIcon back = new ImageIcon(new ImageIcon("assets/images/buttons/back.png").getImage());
        ImageIcon backF = new ImageIcon(new ImageIcon("assets/images/buttons/backFocus.png").getImage());
        submitNamesBackButton.setIcon(back);
        submitNamesBackButton.setRolloverIcon(backF);
        submitNamesBackButton.setOpaque(false);
        submitNamesBackButton.setContentAreaFilled(false);
        submitNamesBackButton.setBorderPainted(false);
        submitNamesBackButton.setFocusPainted(false);

        nameValidationPrompt = new JLabel();
        nameValidationPrompt.setBounds(115, 260, 300, 20);

        JLabel nameLabel1 = new JLabel("Player 1");
        nameLabel1.setBounds(120, 300, 100, 20);
        nameLabel1.setFont(new Font(gameFont, Font.PLAIN, 12));

        nameField1 = new JTextField();
        nameField1.setBounds(200, 300, 175, 20);

        playerNamePanel.add(nameLabel1);
        playerNamePanel.add(nameField1);
        playerNamePanel.add(nameValidationPrompt);
        players[0] = new player();

        if (count >= 2) {
            JLabel nameLabel2 = new JLabel("Player 2");
            nameLabel2.setBounds(120, 325, 100, 20);
            nameLabel2.setFont(new Font(gameFont, Font.PLAIN, 12));

            nameField2 = new JTextField();
            nameField2.setBounds(200, 325, 175, 20);

            playerNamePanel.add(nameLabel2);
            playerNamePanel.add(nameField2);
            players[1] = new player();

            playerNameIcon = new ImageIcon(new ImageIcon("assets/images/enterName.png").getImage());
        }
        if (count >= 3) {
            JLabel nameLabel3 = new JLabel("Player 3");
            nameLabel3.setBounds(120, 350, 100, 20);
            nameLabel3.setFont(new Font(gameFont, Font.PLAIN, 12));

            nameField3 = new JTextField();
            nameField3.setBounds(200, 350, 175, 20);

            playerNamePanel.add(nameLabel3);
            playerNamePanel.add(nameField3);
            players[2] = new player();
        }
        if (count >= 4) {
            JLabel nameLabel4 = new JLabel("Player 4");
            nameLabel4.setBounds(120, 375, 100, 20);
            nameLabel4.setFont(new Font(gameFont, Font.PLAIN, 12));

            nameField4 = new JTextField();
            nameField4.setBounds(200, 375, 175, 20);

            playerNamePanel.add(nameLabel4);
            playerNamePanel.add(nameField4);
            players[3] = new player();
        }
        if (count >= 5) {
            JLabel nameLabel5 = new JLabel("Player 5");
            nameLabel5.setBounds(120, 400, 100, 20);
            nameLabel5.setFont(new Font(gameFont, Font.PLAIN, 12));

            nameField5 = new JTextField();
            nameField5.setBounds(200, 400, 175, 20);

            playerNamePanel.add(nameLabel5);
            playerNamePanel.add(nameField5);
            players[4] = new player();
        }
        if (count >= 6) {
            JLabel nameLabel6 = new JLabel("Player 6");
            nameLabel6.setBounds(120, 425, 100, 20);
            nameLabel6.setFont(new Font(gameFont, Font.PLAIN, 12));

            nameField6 = new JTextField();
            nameField6.setBounds(200, 425, 175, 20);

            playerNamePanel.add(nameLabel6);
            playerNamePanel.add(nameField6);
            players[5] = new player();
        }

        JLabel playerNameLabel = new JLabel();
        playerNameLabel.setIcon(playerNameIcon);
        playerNameLabel.setBounds(100, 50, 300, 200);

        playerNamePanel.add(playerNameLabel);
        playerNamePanel.add(submitNamesButton);
        playerNamePanel.add(submitNamesBackButton);

        playerCountPanel.setVisible(false);
        parentWindow.add(playerNamePanel);
    }

    /**
     * Allows the player to return from the player name screen to the player count screen. Also resets all player objects to null.
     */
    public void playerCountReturn() {

        playerNamePanel.setVisible(false);
        playerCountPanel.setVisible(true);

        players[0] = null;
        players[1] = null;
        players[2] = null;
        players[3] = null;
        players[4] = null;
        players[5] = null;
    }

    /**
     * Simple name validation to prevent names too long and not fitting in the GUI correctly. Shows an error if names are too long or too short.
     *
     * @param count How many players are in the game and should be validated.
     */
    public void validateNames(int count) {
        boolean nameValidationFailure;

        if (nameField1.getText().length() >= 2 && nameField1.getText().length() <= 12) {
            players[0].name = nameField1.getText();
            nameValidationFailure = false;
        } else {
            nameValidationFailure = true;
        }

        if (count > 1) {
            if (nameField2.getText().length() >= 2 && nameField2.getText().length() <= 12) {
                players[1].name = nameField2.getText();

            } else {
                nameValidationFailure = true;
            }
        }

        if (count > 2) {
            if (nameField3.getText().length() >= 2 && nameField3.getText().length() <= 12) {
                players[2].name = nameField3.getText();

            } else {
                nameValidationFailure = true;
            }
        }
        if (count > 3) {
            if (nameField4.getText().length() >= 2 && nameField4.getText().length() <= 12) {
                players[3].name = nameField4.getText();

            } else {
                nameValidationFailure = true;
            }
        }
        if (count > 4) {
            if (nameField5.getText().length() >= 2 && nameField5.getText().length() <= 12) {
                players[4].name = nameField5.getText();

            } else {
                nameValidationFailure = true;
            }
        }
        if (count > 5) {
            if (nameField6.getText().length() >= 2 && nameField6.getText().length() <= 12) {
                players[5].name = nameField6.getText();

            } else {
                nameValidationFailure = true;
            }
        }


        //If validation fails an error is displayed otherwise the game starts.
        if (nameValidationFailure) {
            nameValidationPrompt.setText("Please enter a name between 2 and 12 characters.");
        } else {
            startGame(count);
        }
    }


    /**
     * Sets up the game play area and player score boxes.
     *
     * @param count How many players are in the game.
     */
    public void startGame(int count) {

        ImageIcon board = new ImageIcon(new ImageIcon("assets/images/board.png").getImage());
        JLabel boardLabel = new JLabel();
        boardLabel.setIcon(board);
        boardLabel.setBounds(0, 0, 700, 342);
        boardLabel.setPreferredSize(new Dimension(700, 342));

        //sets up all the JLabels used as boxes on the game board. At this point they are all transparent.
        boardBox[0][0] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][0].setBackground(Color.white);
        boardBox[0][0].setBounds(80, 40, 33, 55);
        boardBox[0][0].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][1] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][1].setBackground(Color.white);
        boardBox[0][1].setBounds(125, 40, 33, 55);
        boardBox[0][1].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][2] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][2].setBackground(Color.white);
        boardBox[0][2].setBounds(172, 40, 33, 55);
        boardBox[0][2].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][3] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][3].setBackground(Color.white);
        boardBox[0][3].setBounds(217, 40, 33, 55);
        boardBox[0][3].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][4] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][4].setBackground(Color.white);
        boardBox[0][4].setBounds(263, 39, 33, 55);
        boardBox[0][4].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][5] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][5].setBackground(Color.white);
        boardBox[0][5].setBounds(310, 39, 33, 55);
        boardBox[0][5].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][6] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][6].setBackground(Color.white);
        boardBox[0][6].setBounds(356, 39, 33, 55);
        boardBox[0][6].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][7] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][7].setBackground(Color.white);
        boardBox[0][7].setBounds(403, 39, 33, 55);
        boardBox[0][7].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][8] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][8].setBackground(Color.white);
        boardBox[0][8].setBounds(450, 39, 33, 55);
        boardBox[0][8].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][9] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][9].setBackground(Color.white);
        boardBox[0][9].setBounds(496, 39, 33, 55);
        boardBox[0][9].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][10] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][10].setBackground(Color.white);
        boardBox[0][10].setBounds(542, 39, 33, 55);
        boardBox[0][10].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[0][11] = new JLabel("", SwingConstants.CENTER);
        boardBox[0][11].setBackground(Color.white);
        boardBox[0][11].setBounds(588, 39, 33, 55);
        boardBox[0][11].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][0] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][0].setBackground(Color.white);
        boardBox[1][0].setBounds(80, 109, 33, 55);
        boardBox[1][0].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][1] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][1].setBackground(Color.white);
        boardBox[1][1].setBounds(125, 108, 33, 55);
        boardBox[1][1].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][2] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][2].setBackground(Color.white);
        boardBox[1][2].setBounds(170, 108, 33, 55);
        boardBox[1][2].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][3] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][3].setBackground(Color.white);
        boardBox[1][3].setBounds(217, 108, 33, 55);
        boardBox[1][3].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][4] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][4].setBackground(Color.white);
        boardBox[1][4].setBounds(263, 108, 33, 55);
        boardBox[1][4].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][5] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][5].setBackground(Color.white);
        boardBox[1][5].setBounds(310, 108, 33, 55);
        boardBox[1][5].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][6] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][6].setBackground(Color.white);
        boardBox[1][6].setBounds(356, 108, 33, 55);
        boardBox[1][6].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][7] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][7].setBackground(Color.white);
        boardBox[1][7].setBounds(403, 108, 33, 55);
        boardBox[1][7].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][8] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][8].setBackground(Color.white);
        boardBox[1][8].setBounds(450, 108, 33, 55);
        boardBox[1][8].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][9] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][9].setBackground(Color.white);
        boardBox[1][9].setBounds(496, 108, 33, 55);
        boardBox[1][9].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][10] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][10].setBackground(Color.white);
        boardBox[1][10].setBounds(542, 108, 33, 55);
        boardBox[1][10].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[1][11] = new JLabel("", SwingConstants.CENTER);
        boardBox[1][11].setBackground(Color.white);
        boardBox[1][11].setBounds(588, 108, 33, 55);
        boardBox[1][11].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][0] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][0].setBackground(Color.white);
        boardBox[2][0].setBounds(80, 180, 36, 53);
        boardBox[2][0].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][1] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][1].setBackground(Color.white);
        boardBox[2][1].setBounds(125, 180, 36, 53);
        boardBox[2][1].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][2] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][2].setBackground(Color.white);
        boardBox[2][2].setBounds(170, 180, 36, 53);
        boardBox[2][2].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][3] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][3].setBackground(Color.white);
        boardBox[2][3].setBounds(217, 180, 36, 53);
        boardBox[2][3].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][4] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][4].setBackground(Color.white);
        boardBox[2][4].setBounds(263, 180, 36, 53);
        boardBox[2][4].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][5] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][5].setBackground(Color.white);
        boardBox[2][5].setBounds(310, 180, 36, 53);
        boardBox[2][5].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][6] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][6].setBackground(Color.white);
        boardBox[2][6].setBounds(356, 180, 36, 53);
        boardBox[2][6].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][7] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][7].setBackground(Color.white);
        boardBox[2][7].setBounds(403, 180, 36, 53);
        boardBox[2][7].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][8] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][8].setBackground(Color.white);
        boardBox[2][8].setBounds(450, 180, 36, 53);
        boardBox[2][8].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][9] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][9].setBackground(Color.white);
        boardBox[2][9].setBounds(496, 180, 36, 53);
        boardBox[2][9].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][10] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][10].setBackground(Color.white);
        boardBox[2][10].setBounds(542, 180, 36, 53);
        boardBox[2][10].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[2][11] = new JLabel("", SwingConstants.CENTER);
        boardBox[2][11].setBackground(Color.white);
        boardBox[2][11].setBounds(588, 180, 36, 53);
        boardBox[2][11].setFont(new Font(gameFont, Font.BOLD, 25));


        boardBox[3][0] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][0].setBackground(Color.white);
        boardBox[3][0].setBounds(80, 249, 36, 53);
        boardBox[3][0].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][1] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][1].setBackground(Color.white);
        boardBox[3][1].setBounds(125, 249, 36, 53);
        boardBox[3][1].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][2] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][2].setBackground(Color.white);
        boardBox[3][2].setBounds(170, 249, 36, 53);
        boardBox[3][2].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][3] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][3].setBackground(Color.white);
        boardBox[3][3].setBounds(217, 249, 36, 53);
        boardBox[3][3].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][4] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][4].setBackground(Color.white);
        boardBox[3][4].setBounds(263, 249, 36, 53);
        boardBox[3][4].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][5] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][5].setBackground(Color.white);
        boardBox[3][5].setBounds(310, 249, 36, 53);
        boardBox[3][5].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][6] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][6].setBackground(Color.white);
        boardBox[3][6].setBounds(356, 249, 36, 53);
        boardBox[3][6].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][7] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][7].setBackground(Color.white);
        boardBox[3][7].setBounds(403, 249, 36, 53);
        boardBox[3][7].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][8] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][8].setBackground(Color.white);
        boardBox[3][8].setBounds(450, 249, 36, 53);
        boardBox[3][8].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][9] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][9].setBackground(Color.white);
        boardBox[3][9].setBounds(496, 249, 36, 53);
        boardBox[3][9].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][10] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][10].setBackground(Color.white);
        boardBox[3][10].setBounds(542, 249, 36, 53);
        boardBox[3][10].setFont(new Font(gameFont, Font.BOLD, 25));

        boardBox[3][11] = new JLabel("", SwingConstants.CENTER);
        boardBox[3][11].setBackground(Color.white);
        boardBox[3][11].setBounds(588, 249, 36, 53);
        boardBox[3][11].setFont(new Font(gameFont, Font.BOLD, 25));


        //sets up the keyboard used for guessing letters.
        KBA = new JButton();
        KBA.setMargin(new Insets(0, 0, 0, 0));
        KBA.setPreferredSize(new Dimension(20, 20));
        KBA.addActionListener(e -> guess("a"));
        KBA.setFocusable(false);
        ImageIcon a = new ImageIcon(new ImageIcon("assets/images/kb/a.png").getImage());
        ImageIcon aF = new ImageIcon(new ImageIcon("assets/images/kb/aF.png").getImage());
        ImageIcon aD = new ImageIcon(new ImageIcon("assets/images/kb/aD.png").getImage());
        KBA.setIcon(a);
        KBA.setRolloverIcon(aF);
        KBA.setDisabledIcon(aD);
        KBA.setOpaque(false);
        KBA.setContentAreaFilled(false);
        KBA.setBorderPainted(false);
        KBA.setFocusPainted(false);

        KBB = new JButton();
        KBB.setMargin(new Insets(0, 0, 0, 0));
        KBB.setPreferredSize(new Dimension(20, 20));
        KBB.addActionListener(e -> guess("b"));
        KBB.setFocusable(false);
        ImageIcon b = new ImageIcon(new ImageIcon("assets/images/kb/b.png").getImage());
        ImageIcon bF = new ImageIcon(new ImageIcon("assets/images/kb/bF.png").getImage());
        ImageIcon bD = new ImageIcon(new ImageIcon("assets/images/kb/bD.png").getImage());
        KBB.setIcon(b);
        KBB.setRolloverIcon(bF);
        KBB.setDisabledIcon(bD);
        KBB.setOpaque(false);
        KBB.setContentAreaFilled(false);
        KBB.setBorderPainted(false);
        KBB.setFocusPainted(false);

        KBC = new JButton();
        KBC.setMargin(new Insets(0, 0, 0, 0));
        KBC.setPreferredSize(new Dimension(20, 20));
        KBC.addActionListener(e -> guess("c"));
        KBC.setFocusable(false);
        ImageIcon c = new ImageIcon(new ImageIcon("assets/images/kb/c.png").getImage());
        ImageIcon cF = new ImageIcon(new ImageIcon("assets/images/kb/cF.png").getImage());
        ImageIcon cD = new ImageIcon(new ImageIcon("assets/images/kb/cD.png").getImage());
        KBC.setIcon(c);
        KBC.setRolloverIcon(cF);
        KBC.setDisabledIcon(cD);
        KBC.setOpaque(false);
        KBC.setContentAreaFilled(false);
        KBC.setBorderPainted(false);
        KBC.setFocusPainted(false);

        KBD = new JButton();
        KBD.setMargin(new Insets(0, 0, 0, 0));
        KBD.setPreferredSize(new Dimension(20, 20));
        KBD.addActionListener(e -> guess("d"));
        KBD.setFocusable(false);
        ImageIcon d = new ImageIcon(new ImageIcon("assets/images/kb/d.png").getImage());
        ImageIcon dF = new ImageIcon(new ImageIcon("assets/images/kb/dF.png").getImage());
        ImageIcon dD = new ImageIcon(new ImageIcon("assets/images/kb/dD.png").getImage());
        KBD.setIcon(d);
        KBD.setRolloverIcon(dF);
        KBD.setDisabledIcon(dD);
        KBD.setOpaque(false);
        KBD.setContentAreaFilled(false);
        KBD.setBorderPainted(false);
        KBD.setFocusPainted(false);

        KBE = new JButton();
        KBE.setMargin(new Insets(0, 0, 0, 0));
        KBE.setPreferredSize(new Dimension(20, 20));
        KBE.addActionListener(e -> guess("e"));
        KBE.setFocusable(false);
        ImageIcon ee = new ImageIcon(new ImageIcon("assets/images/kb/e.png").getImage());
        ImageIcon eeF = new ImageIcon(new ImageIcon("assets/images/kb/eF.png").getImage());
        ImageIcon eeD = new ImageIcon(new ImageIcon("assets/images/kb/eD.png").getImage());
        KBE.setIcon(ee);
        KBE.setRolloverIcon(eeF);
        KBE.setDisabledIcon(eeD);
        KBE.setOpaque(false);
        KBE.setContentAreaFilled(false);
        KBE.setBorderPainted(false);
        KBE.setFocusPainted(false);

        KBF = new JButton();
        KBF.setMargin(new Insets(0, 0, 0, 0));
        KBF.setPreferredSize(new Dimension(20, 20));
        KBF.addActionListener(e -> guess("f"));
        KBF.setFocusable(false);
        ImageIcon f = new ImageIcon(new ImageIcon("assets/images/kb/f.png").getImage());
        ImageIcon fF = new ImageIcon(new ImageIcon("assets/images/kb/fF.png").getImage());
        ImageIcon fD = new ImageIcon(new ImageIcon("assets/images/kb/fD.png").getImage());
        KBF.setIcon(f);
        KBF.setRolloverIcon(fF);
        KBF.setDisabledIcon(fD);
        KBF.setOpaque(false);
        KBF.setContentAreaFilled(false);
        KBF.setBorderPainted(false);
        KBF.setFocusPainted(false);

        KBG = new JButton();
        KBG.setMargin(new Insets(0, 0, 0, 0));
        KBG.setPreferredSize(new Dimension(20, 20));
        KBG.addActionListener(e -> guess("g"));
        KBG.setFocusable(false);
        ImageIcon g = new ImageIcon(new ImageIcon("assets/images/kb/g.png").getImage());
        ImageIcon gF = new ImageIcon(new ImageIcon("assets/images/kb/gF.png").getImage());
        ImageIcon gD = new ImageIcon(new ImageIcon("assets/images/kb/gD.png").getImage());
        KBG.setIcon(g);
        KBG.setRolloverIcon(gF);
        KBG.setDisabledIcon(gD);
        KBG.setOpaque(false);
        KBG.setContentAreaFilled(false);
        KBG.setBorderPainted(false);
        KBG.setFocusPainted(false);

        KBH = new JButton();
        KBH.setMargin(new Insets(0, 0, 0, 0));
        KBH.setPreferredSize(new Dimension(20, 20));
        KBH.addActionListener(e -> guess("h"));
        KBH.setFocusable(false);
        ImageIcon h = new ImageIcon(new ImageIcon("assets/images/kb/h.png").getImage());
        ImageIcon hF = new ImageIcon(new ImageIcon("assets/images/kb/hF.png").getImage());
        ImageIcon hD = new ImageIcon(new ImageIcon("assets/images/kb/hD.png").getImage());
        KBH.setIcon(h);
        KBH.setRolloverIcon(hF);
        KBH.setDisabledIcon(hD);
        KBH.setOpaque(false);
        KBH.setContentAreaFilled(false);
        KBH.setBorderPainted(false);
        KBH.setFocusPainted(false);

        KBI = new JButton();
        KBI.setMargin(new Insets(0, 0, 0, 0));
        KBI.setPreferredSize(new Dimension(20, 20));
        KBI.addActionListener(e -> guess("i"));
        KBI.setFocusable(false);
        ImageIcon i = new ImageIcon(new ImageIcon("assets/images/kb/i.png").getImage());
        ImageIcon iF = new ImageIcon(new ImageIcon("assets/images/kb/iF.png").getImage());
        ImageIcon iD = new ImageIcon(new ImageIcon("assets/images/kb/iD.png").getImage());
        KBI.setIcon(i);
        KBI.setRolloverIcon(iF);
        KBI.setDisabledIcon(iD);
        KBI.setOpaque(false);
        KBI.setContentAreaFilled(false);
        KBI.setBorderPainted(false);
        KBI.setFocusPainted(false);

        KBJ = new JButton();
        KBJ.setMargin(new Insets(0, 0, 0, 0));
        KBJ.setPreferredSize(new Dimension(20, 20));
        KBJ.addActionListener(e -> guess("j"));
        KBJ.setFocusable(false);
        ImageIcon j = new ImageIcon(new ImageIcon("assets/images/kb/j.png").getImage());
        ImageIcon jF = new ImageIcon(new ImageIcon("assets/images/kb/jF.png").getImage());
        ImageIcon jD = new ImageIcon(new ImageIcon("assets/images/kb/jD.png").getImage());
        KBJ.setIcon(j);
        KBJ.setRolloverIcon(jF);
        KBJ.setDisabledIcon(jD);
        KBJ.setOpaque(false);
        KBJ.setContentAreaFilled(false);
        KBJ.setBorderPainted(false);
        KBJ.setFocusPainted(false);

        KBK = new JButton();
        KBK.setMargin(new Insets(0, 0, 0, 0));
        KBK.setPreferredSize(new Dimension(20, 20));
        KBK.addActionListener(e -> guess("k"));
        KBK.setFocusable(false);
        ImageIcon k = new ImageIcon(new ImageIcon("assets/images/kb/k.png").getImage());
        ImageIcon kF = new ImageIcon(new ImageIcon("assets/images/kb/kF.png").getImage());
        ImageIcon kD = new ImageIcon(new ImageIcon("assets/images/kb/kD.png").getImage());
        KBK.setIcon(k);
        KBK.setRolloverIcon(kF);
        KBK.setDisabledIcon(kD);
        KBK.setOpaque(false);
        KBK.setContentAreaFilled(false);
        KBK.setBorderPainted(false);
        KBK.setFocusPainted(false);

        KBL = new JButton();
        KBL.setMargin(new Insets(0, 0, 0, 0));
        KBL.setPreferredSize(new Dimension(20, 20));
        KBL.addActionListener(e -> guess("l"));
        KBL.setFocusable(false);
        ImageIcon l = new ImageIcon(new ImageIcon("assets/images/kb/l.png").getImage());
        ImageIcon lF = new ImageIcon(new ImageIcon("assets/images/kb/lF.png").getImage());
        ImageIcon lD = new ImageIcon(new ImageIcon("assets/images/kb/lD.png").getImage());
        KBL.setIcon(l);
        KBL.setRolloverIcon(lF);
        KBL.setDisabledIcon(lD);
        KBL.setOpaque(false);
        KBL.setContentAreaFilled(false);
        KBL.setBorderPainted(false);
        KBL.setFocusPainted(false);

        KBM = new JButton();
        KBM.setMargin(new Insets(0, 0, 0, 0));
        KBM.setPreferredSize(new Dimension(20, 20));
        KBM.addActionListener(e -> guess("m"));
        KBM.setFocusable(false);
        ImageIcon m = new ImageIcon(new ImageIcon("assets/images/kb/m.png").getImage());
        ImageIcon mF = new ImageIcon(new ImageIcon("assets/images/kb/mF.png").getImage());
        ImageIcon mD = new ImageIcon(new ImageIcon("assets/images/kb/mD.png").getImage());
        KBM.setIcon(m);
        KBM.setRolloverIcon(mF);
        KBM.setDisabledIcon(mD);
        KBM.setOpaque(false);
        KBM.setContentAreaFilled(false);
        KBM.setBorderPainted(false);
        KBM.setFocusPainted(false);

        KBN = new JButton();
        KBN.setMargin(new Insets(0, 0, 0, 0));
        KBN.setPreferredSize(new Dimension(20, 20));
        KBN.addActionListener(e -> guess("n"));
        KBN.setFocusable(false);
        ImageIcon n = new ImageIcon(new ImageIcon("assets/images/kb/n.png").getImage());
        ImageIcon nF = new ImageIcon(new ImageIcon("assets/images/kb/nF.png").getImage());
        ImageIcon nD = new ImageIcon(new ImageIcon("assets/images/kb/nD.png").getImage());
        KBN.setIcon(n);
        KBN.setRolloverIcon(nF);
        KBN.setDisabledIcon(nD);
        KBN.setOpaque(false);
        KBN.setContentAreaFilled(false);
        KBN.setBorderPainted(false);
        KBN.setFocusPainted(false);

        KBO = new JButton();
        KBO.setMargin(new Insets(0, 0, 0, 0));
        KBO.setPreferredSize(new Dimension(20, 20));
        KBO.addActionListener(e -> guess("o"));
        KBO.setFocusable(false);
        ImageIcon o = new ImageIcon(new ImageIcon("assets/images/kb/o.png").getImage());
        ImageIcon oF = new ImageIcon(new ImageIcon("assets/images/kb/oF.png").getImage());
        ImageIcon oD = new ImageIcon(new ImageIcon("assets/images/kb/oD.png").getImage());
        KBO.setIcon(o);
        KBO.setRolloverIcon(oF);
        KBO.setDisabledIcon(oD);
        KBO.setOpaque(false);
        KBO.setContentAreaFilled(false);
        KBO.setBorderPainted(false);
        KBO.setFocusPainted(false);


        KBP = new JButton();
        KBP.setMargin(new Insets(0, 0, 0, 0));
        KBP.setPreferredSize(new Dimension(20, 20));
        KBP.addActionListener(e -> guess("p"));
        KBP.setFocusable(false);
        ImageIcon p = new ImageIcon(new ImageIcon("assets/images/kb/p.png").getImage());
        ImageIcon pF = new ImageIcon(new ImageIcon("assets/images/kb/pF.png").getImage());
        ImageIcon pD = new ImageIcon(new ImageIcon("assets/images/kb/pD.png").getImage());
        KBP.setIcon(p);
        KBP.setRolloverIcon(pF);
        KBP.setDisabledIcon(pD);
        KBP.setOpaque(false);
        KBP.setContentAreaFilled(false);
        KBP.setBorderPainted(false);
        KBP.setFocusPainted(false);

        KBQ = new JButton();
        KBQ.setMargin(new Insets(0, 0, 0, 0));
        KBQ.setPreferredSize(new Dimension(20, 20));
        KBQ.addActionListener(e -> guess("q"));
        KBQ.setFocusable(false);
        ImageIcon q = new ImageIcon(new ImageIcon("assets/images/kb/q.png").getImage());
        ImageIcon qF = new ImageIcon(new ImageIcon("assets/images/kb/qF.png").getImage());
        ImageIcon qD = new ImageIcon(new ImageIcon("assets/images/kb/qD.png").getImage());
        KBQ.setIcon(q);
        KBQ.setRolloverIcon(qF);
        KBQ.setDisabledIcon(qD);
        KBQ.setOpaque(false);
        KBQ.setContentAreaFilled(false);
        KBQ.setBorderPainted(false);
        KBQ.setFocusPainted(false);

        KBR = new JButton();
        KBR.setMargin(new Insets(0, 0, 0, 0));
        //KBR.setBounds(340,0,20,20);
        KBR.setPreferredSize(new Dimension(20, 20));
        KBR.addActionListener(e -> guess("r"));
        KBR.setFocusable(false);
        ImageIcon r = new ImageIcon(new ImageIcon("assets/images/kb/r.png").getImage());
        ImageIcon rF = new ImageIcon(new ImageIcon("assets/images/kb/rF.png").getImage());
        ImageIcon rD = new ImageIcon(new ImageIcon("assets/images/kb/rD.png").getImage());
        KBR.setIcon(r);
        KBR.setRolloverIcon(rF);
        KBR.setDisabledIcon(rD);
        KBR.setOpaque(false);
        KBR.setContentAreaFilled(false);
        KBR.setBorderPainted(false);
        KBR.setFocusPainted(false);

        KBS = new JButton();
        KBS.setMargin(new Insets(0, 0, 0, 0));
        KBS.setPreferredSize(new Dimension(20, 20));
        KBS.addActionListener(e -> guess("s"));
        KBS.setFocusable(false);
        ImageIcon s = new ImageIcon(new ImageIcon("assets/images/kb/s.png").getImage());
        ImageIcon sF = new ImageIcon(new ImageIcon("assets/images/kb/sF.png").getImage());
        ImageIcon sD = new ImageIcon(new ImageIcon("assets/images/kb/sD.png").getImage());
        KBS.setIcon(s);
        KBS.setRolloverIcon(sF);
        KBS.setDisabledIcon(sD);
        KBS.setOpaque(false);
        KBS.setContentAreaFilled(false);
        KBS.setBorderPainted(false);
        KBS.setFocusPainted(false);

        KBT = new JButton();
        KBT.setMargin(new Insets(0, 0, 0, 0));
        KBT.setPreferredSize(new Dimension(20, 20));
        KBT.addActionListener(e -> guess("t"));
        KBT.setFocusable(false);
        ImageIcon t = new ImageIcon(new ImageIcon("assets/images/kb/t.png").getImage());
        ImageIcon tF = new ImageIcon(new ImageIcon("assets/images/kb/tF.png").getImage());
        ImageIcon tD = new ImageIcon(new ImageIcon("assets/images/kb/tD.png").getImage());
        KBT.setIcon(t);
        KBT.setRolloverIcon(tF);
        KBT.setDisabledIcon(tD);
        KBT.setOpaque(false);
        KBT.setContentAreaFilled(false);
        KBT.setBorderPainted(false);
        KBT.setFocusPainted(false);

        KBU = new JButton();
        KBU.setMargin(new Insets(0, 0, 0, 0));
        KBU.setPreferredSize(new Dimension(20, 20));
        KBU.addActionListener(e -> guess("u"));
        KBU.setFocusable(false);
        ImageIcon u = new ImageIcon(new ImageIcon("assets/images/kb/u.png").getImage());
        ImageIcon uF = new ImageIcon(new ImageIcon("assets/images/kb/uF.png").getImage());
        ImageIcon uD = new ImageIcon(new ImageIcon("assets/images/kb/uD.png").getImage());
        KBU.setIcon(u);
        KBU.setRolloverIcon(uF);
        KBU.setDisabledIcon(uD);
        KBU.setOpaque(false);
        KBU.setContentAreaFilled(false);
        KBU.setBorderPainted(false);
        KBU.setFocusPainted(false);

        KBV = new JButton();
        KBV.setMargin(new Insets(0, 0, 0, 0));
        KBV.setPreferredSize(new Dimension(20, 20));
        KBV.addActionListener(e -> guess("v"));
        KBV.setFocusable(false);
        ImageIcon v = new ImageIcon(new ImageIcon("assets/images/kb/v.png").getImage());
        ImageIcon vF = new ImageIcon(new ImageIcon("assets/images/kb/vF.png").getImage());
        ImageIcon vD = new ImageIcon(new ImageIcon("assets/images/kb/vD.png").getImage());
        KBV.setIcon(v);
        KBV.setRolloverIcon(vF);
        KBV.setDisabledIcon(vD);
        KBV.setOpaque(false);
        KBV.setContentAreaFilled(false);
        KBV.setBorderPainted(false);
        KBV.setFocusPainted(false);

        KBW = new JButton();
        KBW.setMargin(new Insets(0, 0, 0, 0));
        KBW.setPreferredSize(new Dimension(20, 20));
        KBW.addActionListener(e -> guess("w"));
        KBW.setFocusable(false);
        ImageIcon w = new ImageIcon(new ImageIcon("assets/images/kb/w.png").getImage());
        ImageIcon wF = new ImageIcon(new ImageIcon("assets/images/kb/wF.png").getImage());
        ImageIcon wD = new ImageIcon(new ImageIcon("assets/images/kb/wD.png").getImage());
        KBW.setIcon(w);
        KBW.setRolloverIcon(wF);
        KBW.setDisabledIcon(wD);
        KBW.setOpaque(false);
        KBW.setContentAreaFilled(false);
        KBW.setBorderPainted(false);
        KBW.setFocusPainted(false);

        KBX = new JButton();
        KBX.setMargin(new Insets(0, 0, 0, 0));
        KBX.setPreferredSize(new Dimension(20, 20));
        KBX.addActionListener(e -> guess("x"));
        KBX.setFocusable(false);
        ImageIcon x = new ImageIcon(new ImageIcon("assets/images/kb/x.png").getImage());
        ImageIcon xF = new ImageIcon(new ImageIcon("assets/images/kb/xF.png").getImage());
        ImageIcon xD = new ImageIcon(new ImageIcon("assets/images/kb/xD.png").getImage());
        KBX.setIcon(x);
        KBX.setRolloverIcon(xF);
        KBX.setDisabledIcon(xD);
        KBX.setOpaque(false);
        KBX.setContentAreaFilled(false);
        KBX.setBorderPainted(false);
        KBX.setFocusPainted(false);

        KBY = new JButton();
        KBY.setMargin(new Insets(0, 0, 0, 0));
        KBY.setPreferredSize(new Dimension(20, 20));
        KBY.addActionListener(e -> guess("y"));
        KBY.setFocusable(false);
        ImageIcon y = new ImageIcon(new ImageIcon("assets/images/kb/y.png").getImage());
        ImageIcon yF = new ImageIcon(new ImageIcon("assets/images/kb/yF.png").getImage());
        ImageIcon yD = new ImageIcon(new ImageIcon("assets/images/kb/yD.png").getImage());
        KBY.setIcon(y);
        KBY.setRolloverIcon(yF);
        KBY.setDisabledIcon(yD);
        KBY.setOpaque(false);
        KBY.setContentAreaFilled(false);
        KBY.setBorderPainted(false);
        KBY.setFocusPainted(false);

        KBZ = new JButton();
        KBZ.setMargin(new Insets(0, 0, 0, 0));
        KBZ.setPreferredSize(new Dimension(20, 20));
        KBZ.addActionListener(e -> guess("z"));
        KBZ.setFocusable(false);
        ImageIcon z = new ImageIcon(new ImageIcon("assets/images/kb/z.png").getImage());
        ImageIcon zF = new ImageIcon(new ImageIcon("assets/images/kb/zF.png").getImage());
        ImageIcon zD = new ImageIcon(new ImageIcon("assets/images/kb/zD.png").getImage());
        KBZ.setIcon(z);
        KBZ.setRolloverIcon(zF);
        KBZ.setDisabledIcon(zD);
        KBZ.setOpaque(false);
        KBZ.setContentAreaFilled(false);
        KBZ.setBorderPainted(false);
        KBZ.setFocusPainted(false);

        keyboardPanel = new JPanel();
        keyboardPanel.setLayout(new FlowLayout());
        keyboardPanel.add(KBA);
        keyboardPanel.add(KBB);
        keyboardPanel.add(KBC);
        keyboardPanel.add(KBD);
        keyboardPanel.add(KBE);
        keyboardPanel.add(KBF);
        keyboardPanel.add(KBG);
        keyboardPanel.add(KBH);
        keyboardPanel.add(KBI);
        keyboardPanel.add(KBJ);
        keyboardPanel.add(KBK);
        keyboardPanel.add(KBL);
        keyboardPanel.add(KBM);
        keyboardPanel.add(KBN);
        keyboardPanel.add(KBO);
        keyboardPanel.add(KBP);
        keyboardPanel.add(KBQ);
        keyboardPanel.add(KBR);
        keyboardPanel.add(KBS);
        keyboardPanel.add(KBT);
        keyboardPanel.add(KBU);
        keyboardPanel.add(KBV);
        keyboardPanel.add(KBW);
        keyboardPanel.add(KBX);
        keyboardPanel.add(KBY);
        keyboardPanel.add(KBZ);


        //sets up the header where game status text is displayed.
        boardPanelHeader = new JPanel();
        boardPanelHeader.setLayout(new GridBagLayout());
        GridBagConstraints c0 = new GridBagConstraints();
        boardPanelHeader.setPreferredSize(new Dimension(300, 60));
        c0.insets = new Insets(0, 0, 0, 10);

        boardPanelHeaderCol0 = new JLabel();
        boardPanelHeaderCol0.setFont(new Font(gameFont, Font.BOLD, 16));
        boardPanelHeaderCol0.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        c0.gridx = 0;
        c0.gridy = 0;
        c0.gridwidth = 1;

        boardPanelHeader.add(boardPanelHeaderCol0, c0);

        ImageIcon newGame = new ImageIcon(new ImageIcon("assets/images/buttons/newGame.png").getImage());
        ImageIcon newGameF = new ImageIcon(new ImageIcon("assets/images/buttons/newGameF.png").getImage());
        newGameButton = new JButton();
        newGameButton.addActionListener(e -> restartGame());
        newGameButton.setIcon(newGame);
        newGameButton.setRolloverIcon(newGameF);
        newGameButton.setOpaque(false);
        newGameButton.setContentAreaFilled(false);
        newGameButton.setBorderPainted(false);
        newGameButton.setFocusPainted(false);
        newGameButton.setFocusable(false);

        c0.gridx = 1;
        c0.gridy = 1;
        c0.gridwidth = 1;
        newGameButton.setVisible(false);
        boardPanelHeader.add(newGameButton, c0);

        boardPanelHeaderCol1 = new JLabel();
        boardPanelHeaderCol1.setFont(new Font(gameFont, Font.BOLD, 16));
        boardPanelHeaderCol1.setText("NEXT PLAYER: ");
        boardPanelHeaderCol1.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        c0.gridwidth = 1;
        c0.gridx = 0;
        c0.gridy = 1;
        boardPanelHeader.add(boardPanelHeaderCol1, c0);
        boardPanelHeaderCol2 = new JLabel();
        boardPanelHeaderCol2.setFont(new Font(gameFont, Font.BOLD, 16));
        boardPanelHeaderCol2.setText("NEXT ACTION: ");
        boardPanelHeaderCol2.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        c0.insets = new Insets(0, 10, 0, 0);
        c0.gridx = 1;
        c0.gridy = 1;
        boardPanelHeader.add(boardPanelHeaderCol2, c0);

        spinButton = new JButton();
        spinButton.setBounds(200, 465, 100, 50);
        spinButton.addActionListener(e -> spin());
        spinButton.setFocusable(false);
        spinButton.setPreferredSize(new Dimension(100, 50));
        ImageIcon spin = new ImageIcon(new ImageIcon("assets/images/buttons/spin.png").getImage());
        ImageIcon spinF = new ImageIcon(new ImageIcon("assets/images/buttons/spinFocus.png").getImage());
        ImageIcon spinD = new ImageIcon(new ImageIcon("assets/images/buttons/spinDisabled.png").getImage());
        spinButton.setIcon(spin);
        spinButton.setRolloverIcon(spinF);
        spinButton.setDisabledIcon(spinD);
        spinButton.setPressedIcon(spinD);
        spinButton.setOpaque(false);
        spinButton.setContentAreaFilled(false);
        spinButton.setBorderPainted(false);
        spinButton.setFocusPainted(false);

        JLayeredPane boardPane = new JLayeredPane();
        boardPane.setPreferredSize(new Dimension(700, 342));
        boardPane.add(boardLabel, JLayeredPane.DEFAULT_LAYER);

        solveButton = new JButton();
        solveButton.addActionListener(e -> solve());
        solveButton.setFocusable(false);
        solveButton.setPreferredSize(new Dimension(100, 50));
        ImageIcon solve = new ImageIcon(new ImageIcon("assets/images/buttons/solve.png").getImage());
        ImageIcon solveF = new ImageIcon(new ImageIcon("assets/images/buttons/solveFocus.png").getImage());
        ImageIcon solveD = new ImageIcon(new ImageIcon("assets/images/buttons/solveDisabled.png").getImage());
        solveButton.setIcon(solve);
        solveButton.setRolloverIcon(solveF);
        solveButton.setDisabledIcon(solveD);
        solveButton.setPressedIcon(solveD);
        solveButton.setOpaque(false);
        solveButton.setContentAreaFilled(false);
        solveButton.setBorderPainted(false);
        solveButton.setFocusPainted(false);
        solveButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel keyboardPanelTopSpacer = new JPanel();
        keyboardPanelTopSpacer.setPreferredSize(new Dimension(700, 50));
        keyboardPanelTopSpacer.setLayout(new BoxLayout(keyboardPanelTopSpacer, BoxLayout.Y_AXIS));
        keyboardPanelTopSpacer.add(solveButton);

        JPanel keyboardPanelBottomSpacer = new JPanel();
        keyboardPanelBottomSpacer.setPreferredSize(new Dimension(700, 90));

        //Builds the game area.
        gameArea = new JPanel();
        gameArea.setLayout(new GridBagLayout());
        GridBagConstraints c1 = new GridBagConstraints();
        c1.insets = new Insets(0, 0, 0, 0);
        c1.fill = GridBagConstraints.HORIZONTAL;
        gameArea.setSize(700, 525);
        c1.gridx = 0;
        c1.gridy = 0;
        gameArea.add(boardPanelHeader, c1);
        c1.gridx = 0;
        c1.gridy = 1;
        gameArea.add(boardPane, c1);
        c1.gridx = 0;
        c1.gridy = 2;
        gameArea.add(keyboardPanelTopSpacer, c1);
        c1.gridx = 0;
        c1.gridy = 3;
        gameArea.add(keyboardPanel, c1);
        gameArea.add(keyboardPanelBottomSpacer, c1);
        c1.gridx = 0;
        c1.gridy = 4;


        //reconfigures the wheel after being used on the start screen.
        wheelContainer.setBounds(700, 0, 500, 525);
        wheelContainer.add(spinButton);
        logoImageLabel.setVisible(false); //Remove unneeded object from wheelContainer
        startButton.setVisible(false); //Remove unneeded object from wheelContainer

        boardPane.add(boardBox[0][0], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][1], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][2], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][3], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][4], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][5], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][6], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][7], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][8], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][9], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][10], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[0][11], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][0], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][1], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][2], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][3], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][4], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][5], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][6], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][7], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][8], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][9], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][10], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[1][11], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][0], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][1], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][2], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][3], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][4], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][5], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][6], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][7], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][8], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][9], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][10], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[2][11], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][0], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][1], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][2], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][3], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][4], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][5], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][6], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][7], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][8], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][9], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][10], JLayeredPane.DRAG_LAYER);
        boardPane.add(boardBox[3][11], JLayeredPane.DRAG_LAYER);


        //set up player score frames.
        JPanel scoreFrame = new JPanel();
        scoreFrame.setOpaque(true);
        scoreFrame.setPreferredSize(new Dimension(1200, 200));

        playerName[0] = new JLabel();
        playerScore[0] = new JLabel();
        playerFreeSpin[0] = new JLabel();
        scoreFramePlayer[0] = new JPanel();
        scoreFramePlayer[0].setLayout(new BoxLayout(scoreFramePlayer[0], BoxLayout.Y_AXIS));
        scoreFramePlayer[0].setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.black), new EmptyBorder(10, 10, 10, 10)));

        playerName[0].setText(players[0].name);
        playerScore[0].setText(players[0].scoreString());
        playerFreeSpin[0].setText(players[0].freeSpinString());

        playerName[0].setAlignmentX(Component.CENTER_ALIGNMENT);
        playerScore[0].setAlignmentX(Component.CENTER_ALIGNMENT);
        playerFreeSpin[0].setAlignmentX(Component.CENTER_ALIGNMENT);

        playerName[0].setFont(new Font(gameFont, Font.BOLD, 16));
        playerScore[0].setFont(new Font(gameFont, Font.BOLD, 16));
        playerFreeSpin[0].setFont(new Font(gameFont, Font.BOLD, 16));
        playerName[0].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        playerScore[0].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        playerFreeSpin[0].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        scoreFramePlayer[0].add(playerName[0]);
        scoreFramePlayer[0].add(playerScore[0]);
        scoreFramePlayer[0].add(playerFreeSpin[0]);

        scoreFrame.add(scoreFramePlayer[0]);

        if (count > 1) {
            playerName[1] = new JLabel();
            playerScore[1] = new JLabel();
            playerFreeSpin[1] = new JLabel();
            scoreFramePlayer[1] = new JPanel();
            scoreFramePlayer[1].setLayout(new BoxLayout(scoreFramePlayer[1], BoxLayout.Y_AXIS));
            scoreFramePlayer[1].setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.black), new EmptyBorder(10, 10, 10, 10)));

            playerName[1].setText(players[1].name);
            playerScore[1].setText(players[1].scoreString());
            playerFreeSpin[1].setText(players[1].freeSpinString());

            playerName[1].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerScore[1].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerFreeSpin[1].setAlignmentX(Component.CENTER_ALIGNMENT);

            playerName[1].setFont(new Font(gameFont, Font.BOLD, 16));
            playerScore[1].setFont(new Font(gameFont, Font.BOLD, 16));
            playerFreeSpin[1].setFont(new Font(gameFont, Font.BOLD, 16));
            playerName[1].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerScore[1].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerFreeSpin[1].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

            scoreFramePlayer[1].add(playerName[1]);
            scoreFramePlayer[1].add(playerScore[1]);
            scoreFramePlayer[1].add(playerFreeSpin[1]);

            scoreFrame.add(scoreFramePlayer[1]);
        }
        if (count > 2) {
            playerName[2] = new JLabel();
            playerScore[2] = new JLabel();
            playerFreeSpin[2] = new JLabel();
            scoreFramePlayer[2] = new JPanel();
            scoreFramePlayer[2].setLayout(new BoxLayout(scoreFramePlayer[2], BoxLayout.Y_AXIS));
            scoreFramePlayer[2].setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.black), new EmptyBorder(10, 10, 10, 10)));

            playerName[2].setText(players[2].name);
            playerScore[2].setText(players[2].scoreString());
            playerFreeSpin[2].setText(players[2].freeSpinString());

            playerName[2].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerScore[2].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerFreeSpin[2].setAlignmentX(Component.CENTER_ALIGNMENT);

            playerName[2].setFont(new Font(gameFont, Font.BOLD, 16));
            playerScore[2].setFont(new Font(gameFont, Font.BOLD, 16));
            playerFreeSpin[2].setFont(new Font(gameFont, Font.BOLD, 16));
            playerName[2].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerScore[2].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerFreeSpin[2].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

            scoreFramePlayer[2].add(playerName[2]);
            scoreFramePlayer[2].add(playerScore[2]);
            scoreFramePlayer[2].add(playerFreeSpin[2]);

            scoreFrame.add(scoreFramePlayer[2]);
        }
        if (count > 3) {
            playerName[3] = new JLabel();
            playerScore[3] = new JLabel();
            playerFreeSpin[3] = new JLabel();
            scoreFramePlayer[3] = new JPanel();
            scoreFramePlayer[3].setLayout(new BoxLayout(scoreFramePlayer[3], BoxLayout.Y_AXIS));
            scoreFramePlayer[3].setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.black), new EmptyBorder(10, 10, 10, 10)));

            playerName[3].setText(players[3].name);
            playerScore[3].setText(players[3].scoreString());
            playerFreeSpin[3].setText(players[3].freeSpinString());
            playerFreeSpin[3].setAlignmentX(Component.CENTER_ALIGNMENT);

            playerName[3].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerScore[3].setAlignmentX(Component.CENTER_ALIGNMENT);

            playerName[3].setFont(new Font(gameFont, Font.BOLD, 16));
            playerScore[3].setFont(new Font(gameFont, Font.BOLD, 16));
            playerFreeSpin[3].setFont(new Font(gameFont, Font.BOLD, 16));
            playerName[3].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerScore[3].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerFreeSpin[3].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

            scoreFramePlayer[3].add(playerName[3]);
            scoreFramePlayer[3].add(playerScore[3]);
            scoreFramePlayer[3].add(playerFreeSpin[3]);

            scoreFrame.add(scoreFramePlayer[3]);
        }
        if (count > 4) {
            playerName[4] = new JLabel();
            playerScore[4] = new JLabel();
            playerFreeSpin[4] = new JLabel();
            scoreFramePlayer[4] = new JPanel();
            scoreFramePlayer[4].setLayout(new BoxLayout(scoreFramePlayer[4], BoxLayout.Y_AXIS));
            scoreFramePlayer[4].setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.black), new EmptyBorder(10, 10, 10, 10)));

            playerName[4].setText(players[4].name);
            playerScore[4].setText(players[4].scoreString());
            playerFreeSpin[4].setText(players[4].freeSpinString());

            playerName[4].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerScore[4].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerFreeSpin[4].setAlignmentX(Component.CENTER_ALIGNMENT);

            playerName[4].setFont(new Font(gameFont, Font.BOLD, 16));
            playerScore[4].setFont(new Font(gameFont, Font.BOLD, 16));
            playerFreeSpin[4].setFont(new Font(gameFont, Font.BOLD, 16));
            playerName[4].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerScore[4].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerFreeSpin[4].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

            scoreFramePlayer[4].add(playerName[4]);
            scoreFramePlayer[4].add(playerScore[4]);
            scoreFramePlayer[4].add(playerFreeSpin[4]);

            scoreFrame.add(scoreFramePlayer[4]);
        }
        if (count > 5) {
            playerName[5] = new JLabel();
            playerScore[5] = new JLabel();
            playerFreeSpin[5] = new JLabel();
            scoreFramePlayer[5] = new JPanel();
            scoreFramePlayer[5].setLayout(new BoxLayout(scoreFramePlayer[5], BoxLayout.Y_AXIS));
            scoreFramePlayer[5].setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.black), new EmptyBorder(10, 10, 10, 10)));

            playerName[5].setText(players[5].name);
            playerScore[5].setText(players[5].scoreString());
            playerFreeSpin[5].setText(players[5].freeSpinString());

            playerName[5].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerScore[5].setAlignmentX(Component.CENTER_ALIGNMENT);
            playerFreeSpin[5].setAlignmentX(Component.CENTER_ALIGNMENT);

            playerName[5].setFont(new Font(gameFont, Font.BOLD, 16));
            playerScore[5].setFont(new Font(gameFont, Font.BOLD, 16));
            playerFreeSpin[5].setFont(new Font(gameFont, Font.BOLD, 16));
            playerName[5].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerScore[5].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
            playerFreeSpin[5].setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

            scoreFramePlayer[5].add(playerName[5]);
            scoreFramePlayer[5].add(playerScore[5]);
            scoreFramePlayer[5].add(playerFreeSpin[5]);

            scoreFrame.add(scoreFramePlayer[5]);
        }

        //add the game area and the wheel to a parent JPanel gamePanel.
        gamePanel = new JPanel();
        gamePanel.setLayout(new GridBagLayout());
        GridBagConstraints c2 = new GridBagConstraints();
        c2.insets = new Insets(0, 0, 0, 0);

        gamePanel.setSize(1200, 800);
        c2.gridx = 0;
        c2.gridy = 0;
        gamePanel.add(gameArea, c2);
        c2.anchor = GridBagConstraints.FIRST_LINE_END;
        c2.gridx = 1;
        c2.gridy = 0;
        gamePanel.add(wheelContainer, c2);
        c2.anchor = GridBagConstraints.LAST_LINE_START;
        c2.gridx = 0;
        c2.gridy = 1;
        c2.gridwidth = 2;
        gamePanel.add(scoreFrame, c2);

        //Hides the player name panel and displays the game GUI.
        parentWindow.add(gamePanel);
        playerNamePanel.setVisible(false);
        wheelContainer.setVisible(true);

        wheel.setVisible(false);
        wheel = new wheelPanel(0);
        wheelStack.add(wheel, JLayeredPane.DEFAULT_LAYER);

        //resets game variables to a known state. This is required for player multiple games in a row.
        scoreMultiplier = 0;
        boxesInPlay = 0;
        guessedChars = "";
        game = true; //this prevents the game being advanced by the spin() call on the intro page.

        boardPanelHeaderCol2.setText("SPIN THE WHEEL!");
        boardPanelHeaderCol1.setText("Current Player: " + players[playerCurrent].name);

        KBDisable();
        boardSetup();
    }

    /**
     * Sets up the board by making the boxes that relate to the phrase opaque. If the character in the phrase is not guessable (a-z) like punctuation or numbers they are made visible. Also counts how many boxes and consonants are in player for game end detection.
     */
    public void boardSetup() {
        for (int i = 0; i < boardBox.length; ++i) {
            for (int j = 0; j < boardBox[i].length; ++j) {
                if (!phraseInPlay[i][j].equals("")) {
                    boardBox[i][j].setOpaque(true);
                    boxesInPlay++;
                    if (!Pattern.compile("[a-z]").matcher(phraseInPlay[i][j]).matches()) {
                        boardBox[i][j].setText(phraseInPlay[i][j]);
                        boxesInPlay--;
                    }
                    if (consonants.contains(phraseInPlay[i][j])) {
                        consonantsInPlay++;
                    }
                }
            }
        }
        boxesInPlayStatic = boxesInPlay;
    }

    /**
     * This processes game over be it a win or a loss (only vowels left and no player can afford them).
     *
     * @param in a int that represents how the game ended. 1 for a win 2 for a loss.
     */
    public void gameOver(int in) {

        soundSolve.stop();
        soundSolve.setMicrosecondPosition(0);
        soundSolve.start();

        KBDisable();
        spinButton.setEnabled(false);

        if (in == 1) {
            int winner = 0;
            //calculates how has the highest score.
            for (int x = 0; x < playerTotal; x++) {
                if (players[x].score > players[winner].score) {
                    winner = x;
                }
            }
            boardPanelHeaderCol1.setText("Thanks for playing :)");
            boardPanelHeaderCol0.setText(players[winner].name + " is the winner!");
        } else if (in == 2) {
            boardPanelHeaderCol1.setText("Thanks for playing :)");
            boardPanelHeaderCol0.setText("Game over. No one can afford a vowel :(");
        }

        boardPanelHeaderCol2.setText("");
        newGameButton.setVisible(true);
    }

    /**
     * Allows the player to start a new game after the game has ended.
     */
    public void restartGame() {
        parentWindow.setVisible(false);
        initGame();
    }

    /**
     * This allows players to guess the entire phrase ending the game if successful or moving to the next player if not.
     */
    public void solve() {

        StringBuilder phraseInPlayString = new StringBuilder();
        //shows a popup window to ask for the guess, removes all spaces, converts to lower case and stores it in solveGuess.
        String solveGuess = JOptionPane.showInputDialog("Enter your guess").replaceAll("\\s+", "").toLowerCase();


        //As the phraseInPlay is an array we must convert it to a string for comparison.
        for (String[] strings : phraseInPlay) {
            for (String string : strings) {
                phraseInPlayString.append(string);
            }
        }
        //Just used for debug.
        System.out.println("Phrase in play: " + phraseInPlayString);
        System.out.println("Player Guess:   " + solveGuess);


        if (phraseInPlayString.toString().toLowerCase().equals(solveGuess)) {
            //Successful guess.
            System.out.println("Good Solve.");
            //All letters on the board are revealed.
            for (int i = 0; i < boardBox.length; ++i) {
                for (int j = 0; j < boardBox[i].length; ++j) {
                    boardBox[i][j].setText(phraseInPlay[i][j]);
                }
            }
            //Players score is calculated.
            players[playerCurrent].score += scoreMultiplier * boxesInPlay;
            playerScore[playerCurrent].setText(players[playerCurrent].scoreString());

            //Game over is called.
            gameOver(1);
        } else {
            //failed guess. Buzzer sound plays. Next players turn starts.
            System.out.println("Failed Solve.");
            soundBuzzer.stop();
            soundBuzzer.setMicrosecondPosition(0);
            soundBuzzer.start();
            nextPlayer();
        }

    }

    /**
     * This is called by keyboard button pushes, checks if the guess in correct then progresses the game.
     *
     * @param g this is the char that's been guessed.
     */
    public void guess(String g) {

        int correctGuesses = 0;
        int correctContinents = 0;

        if (!guessedChars.contains(g))
            for (int i = 0; i < boardBox.length; ++i) {
                for (int j = 0; j < boardBox[i].length; ++j) {
                    if (phraseInPlay[i][j].equals(g)) { //if the guess is correct
                        boardBox[i][j].setText(g); //show the letter on the board
                        //update variables
                        boxesInPlay--;
                        correctGuesses++;
                        if (vowels.contains(g)) { //pay 250 if it's a vowel
                            players[playerCurrent].score -= 250;
                            playerScore[playerCurrent].setText(players[playerCurrent].scoreString());
                        } else {
                            correctContinents++;
                            consonantsInPlay--;
                        }
                    }
                }
            }
        if (correctGuesses >= 1) { //if a guess has been made correctly play the ding and update score
            soundDing.stop();
            soundDing.setMicrosecondPosition(0);
            soundDing.start();
            players[playerCurrent].score += scoreMultiplier * correctContinents;
            playerScore[playerCurrent].setText(players[playerCurrent].scoreString());
            guessedChars += g;

            //spin the wheel then guess again
            KBDisable();
            spinButton.setEnabled(true);
            boardPanelHeaderCol2.setText("SPIN THE WHEEL!");
            boardPanelHeaderCol1.setText("Current Player: " + players[playerCurrent].name);

        } else if (players[playerCurrent].freeSpin >= 1) { //if it wasn't a correct guess and the player has a free spin give them the option to use it
            soundBuzzer.stop();
            soundBuzzer.setMicrosecondPosition(0);
            soundBuzzer.start();
            int dialogButton = JOptionPane.YES_NO_OPTION;
            int dialogResult = JOptionPane.showConfirmDialog(null, "Would You Like To Use Your Free Spin?", "Warning", dialogButton);
            if (dialogResult == JOptionPane.YES_OPTION) {
                players[playerCurrent].freeSpin--;
                playerFreeSpin[playerCurrent].setText(players[playerCurrent].freeSpinString());
                KBDisable();
                spinButton.setEnabled(true);
                boardPanelHeaderCol2.setText("SPIN THE WHEEL!");
                boardPanelHeaderCol1.setText("Current Player: " + players[playerCurrent].name);
            } else {
                nextPlayer();
            }

        } else { //if a failed guess play the buzzer and pass to next player
            soundBuzzer.stop();
            soundBuzzer.setMicrosecondPosition(0);
            soundBuzzer.start();
            nextPlayer();
        }
        if (boxesInPlay == 0) {
            gameOver(1); //if there's no boxes remaining the game has ended.
        }
    }

    /**
     * Called when the spin button is pushed. Spins the wheel and sends the result to the decode spin function.
     */
    public void spin() {

        int randomNum = ThreadLocalRandom.current().nextInt(0, 361); //Pick a random wheel position between 0 and 360 degrees

        if (game) {//checks if the game is in play to prevent the wheel doing things on the start screen.
            if (players[playerCurrent].name.equals("Peter")) { //I'm not above cheating.
                randomNum = 347;
            }
        }

        if (randomNum % 5 == 0) {
            randomNum = +3; //Prevents landing between sectors.
        }

        
        wheelPosition = 0;

        int spinlength = randomNum + 360; //Add 1080 to this to make the wheel spin longer and more fun.

        while (wheelPosition <= spinlength) {//A loop rotating the wheel until it reaches its final position
            soundWheel.loop(1);
            wheel.setVisible(false); //Hides old panels so you can see the new rotated panel.
            wheel = new wheelPanel(wheelPosition); //create a new wheel
            wheelStack.add(wheel, JLayeredPane.DEFAULT_LAYER);//add the wheel to the gui
            try {
                Thread.sleep(5); //this prevents the wheel spinning too fast
                wheelPosition++;
            } catch (InterruptedException err) {
                err.printStackTrace();
            }
            if (wheelPosition == 1080 + randomNum) { //detects the end of spin
                soundWheel.stop();
            }
            //wheelStack.repaint();
        }
        if (game) {
            boardPanelHeaderCol2.setText("Make a guess!");
            spinButton.setEnabled(false);
            KBEnable();
            if (players[playerCurrent].score >= 250) { //enables vowels if the player can afford them
                KBEnableVowels();
            }
        }
        if (game) {
            System.out.println("Spin: " + decodeSpin(randomNum)); //used for debugging
        }
    }

    /**
     * Enables vowels on the keyboard
     */
    public void KBEnableVowels() {
        KBI.setEnabled(true);
        KBE.setEnabled(true);
        KBA.setEnabled(true);
        KBO.setEnabled(true);
        KBU.setEnabled(true);
    }

    /**
     * Disables the keyboard and solve button. This is called when the player needs to spin the wheel or at the end of a game.
     */
    public void KBDisable() {
        solveButton.setEnabled(false);
        KBA.setEnabled(false);
        KBB.setEnabled(false);
        KBC.setEnabled(false);
        KBD.setEnabled(false);
        KBE.setEnabled(false);
        KBF.setEnabled(false);
        KBG.setEnabled(false);
        KBH.setEnabled(false);
        KBI.setEnabled(false);
        KBJ.setEnabled(false);
        KBK.setEnabled(false);
        KBL.setEnabled(false);
        KBM.setEnabled(false);
        KBN.setEnabled(false);
        KBO.setEnabled(false);
        KBP.setEnabled(false);
        KBQ.setEnabled(false);
        KBR.setEnabled(false);
        KBS.setEnabled(false);
        KBT.setEnabled(false);
        KBU.setEnabled(false);
        KBV.setEnabled(false);
        KBW.setEnabled(false);
        KBX.setEnabled(false);
        KBY.setEnabled(false);
        KBZ.setEnabled(false);
    }

    /**
     * This enables consonants and the solve button.
     */
    public void KBEnable() {
        solveButton.setEnabled(true);
        KBB.setEnabled(true);
        KBC.setEnabled(true);
        KBD.setEnabled(true);
        KBF.setEnabled(true);
        KBG.setEnabled(true);
        KBH.setEnabled(true);
        KBJ.setEnabled(true);
        KBK.setEnabled(true);
        KBL.setEnabled(true);
        KBM.setEnabled(true);
        KBN.setEnabled(true);
        KBP.setEnabled(true);
        KBQ.setEnabled(true);
        KBR.setEnabled(true);
        KBS.setEnabled(true);
        KBT.setEnabled(true);
        KBV.setEnabled(true);
        KBW.setEnabled(true);
        KBX.setEnabled(true);
        KBY.setEnabled(true);
        KBZ.setEnabled(true);
    }

    /**
     * Moves to the next player. Also checks for a failed game where there's only vowels left and no one can afford them.
     */
    public void nextPlayer() {

        int highestScore = 0;

        for (int i = 0; i < playerTotal; i++) { //finds the player with the highest score.
            if (players[i].score > highestScore) {
                highestScore = players[i].score;
            }
        }

        if (consonantsInPlay == 0 && highestScore < 250) { // checks if there's only vowels in play and the highest score player is to poor to buy one.
            gameOver(2); //failed game over.
        } else {
            if (playerCurrent == playerTotal - 1) {//loops the playerCurrent var through all the players in the game.
                playerCurrent = 0;
            } else {
                playerCurrent++;
            }
            KBDisable();
            spinButton.setEnabled(true);
            boardPanelHeaderCol2.setText("SPIN THE WHEEL!");
            boardPanelHeaderCol1.setText("Current Player: " + players[playerCurrent].name);
        }
    }

    /**
     * If the wheel lands on bankrupt this plays the bankrupt sound, sets their score to 0 and passes to the next player.
     */
    public void bankrupt() {
        if (game) {
            soundBankrupt.stop();
            soundBankrupt.setMicrosecondPosition(0);
            soundBankrupt.start();
            players[playerCurrent].score = 0;
            playerScore[playerCurrent].setText(players[playerCurrent].scoreString());
            nextPlayer();
        }
    }

    /**
     * Decodes wheel spins to set the score multiplier and takes actions for special segments.
     *
     * @param i the random int representing how many degrees the wheel should be rotated from 0 degrees.
     * @return returns a string of the segment landed on. Only used for debugging.
     */
    public String decodeSpin(int i) {

        String output;

        if (i >= 345) {
            output = "1000";
            scoreMultiplier = 1000;
        } else if (i >= 330) {
            output = "900";
            scoreMultiplier = 900;
        } else if (i >= 315) {
            output = "500";
            scoreMultiplier = 500;
        } else if (i >= 300) {
            output = "200";
            scoreMultiplier = 200;
        } else if (i >= 285) {
            output = "Bankrupt!";
            bankrupt();
        } else if (i >= 270) {
            output = "700";
            scoreMultiplier = 700;
        } else if (i >= 255) {
            output = "450";
            scoreMultiplier = 450;
        } else if (i >= 240) {
            output = "1000";
            scoreMultiplier = 1000;
        } else if (i >= 225) {
            output = "400";
            scoreMultiplier = 400;
        } else if (i >= 210) {
            output = "Free Spin!";
            if (game) {
                boardPanelHeaderCol2.setText("SPIN THE WHEEL!");
                spinButton.setEnabled(true);
                KBDisable();
                players[playerCurrent].freeSpin++;
                playerFreeSpin[playerCurrent].setText(players[playerCurrent].freeSpinString());
            }
        } else if (i >= 195) {
            output = "750";
            scoreMultiplier = 750;
        } else if (i >= 180) {
            output = "400";
            scoreMultiplier = 400;
        } else if (i >= 165) {
            output = "150";
            scoreMultiplier = 150;
        } else if (i >= 150) {
            output = "600";
            scoreMultiplier = 600;
        } else if (i >= 135) {
            output = "400";
            scoreMultiplier = 400;
        } else if (i >= 120) {
            output = "Bankrupt!";
            bankrupt();
        } else if (i >= 105) {
            output = "1000";
            scoreMultiplier = 1000;
        } else if (i >= 90) {
            output = "800";
            scoreMultiplier = 800;
        } else if (i >= 75) {
            output = "250";
            scoreMultiplier = 250;
        } else if (i >= 60) {
            output = "500";
            scoreMultiplier = 500;
        } else if (i >= 45) {
            output = "300";
            scoreMultiplier = 300;
        } else if (i >= 30) {
            output = "200";
            scoreMultiplier = 200;
        } else if (i >= 15) {
            output = "Lose a turn";
            if (game) {
                nextPlayer();
            }
        } else {
            output = "400";
            scoreMultiplier = 400;
        }
        return output;
    }
}