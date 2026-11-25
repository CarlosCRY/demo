package com.ccasais.demo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class FlowTile extends Application {
    private static Scene scene;
    private static int TEN = 10;
    private static int ALPHA = 65;
    @Override
    public void start(Stage stage) throws IOException {

        VBox root = new VBox();
        FlowPane dracula = new FlowPane();
        dracula.setHgap(TEN);
        dracula.setVgap(TEN);
        TilePane tetris = new TilePane();
        tetris.setHgap(TEN);
        tetris.setVgap(TEN);
        paneIt(dracula);
        paneIt(tetris);
        root.getChildren().addAll(dracula, tetris);
        scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    public static void paneIt (Pane x) {
        Button bt[] = new Button[TEN];
        for (int i = 0; i < TEN; i++) {
            bt[i] = new Button(String.valueOf((char) (ALPHA + i)));
            bt[i].setPrefSize((i + 3) * TEN, (i + 3) * TEN);
            x.getChildren().add(bt[i]);
        }
    }
    public static void main (String[] args) {launch();}
}

