package org.example.proyectosistemascontables;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

import java.io.File;

public class HelloController {

    @FXML
    private Label lblRol;

    @FXML
    private Label lblUser;

    @FXML
    private Label welcomeText;

    @FXML
    private MediaView mvpresentacion;


    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    public void recibirRol(String rol){this.lblRol.setText(rol);}
    public void recibirUser(String user){this.lblUser.setText(user);}

    public void initialize() {
//        String path = getClass().getResource("img/video.mp4").toExternalForm();
//        Media media = new Media(path);
//        MediaPlayer mediaPlayer = new MediaPlayer(media);
//        mvpresentacion.setMediaPlayer(mediaPlayer);
//        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
//        mediaPlayer.setAutoPlay(true);
    }
}