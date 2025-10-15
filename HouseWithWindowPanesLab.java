/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package housewithwindowpaneslab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

//GitHub link: https://github.com/wembythegoat/Lab6.git
/**
 *
 * @author 2472557
 */
public class HouseWithWindowPanesLab extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {
        final double SCENE_WIDTH = 600;
        final double SCENE_HEIGHT = 400;

        Pane pane = new Pane();

        Rectangle houseBase = new Rectangle(150, 150, 250, 200);
        houseBase.setFill(Color.LIGHTGREY);
        houseBase.setStroke(Color.BLACK);
        houseBase.setStrokeWidth(3);

        Polygon roof = new Polygon();
        roof.getPoints().addAll(
                150.0, 150.0,
                280.0, 50.0,
                400.0, 150.0
        );
        roof.setFill(Color.RED);
        roof.setStroke(Color.BLACK);
        roof.setStrokeWidth(2);

        Rectangle door = new Rectangle(275, 250, 50, 100);
        door.setFill(Color.DARKRED);
        door.setStroke(Color.BLACK);
        door.setStrokeWidth(2);

        Rectangle window1 = new Rectangle(180, 180, 50, 50);
        window1.setFill(Color.LIGHTBLUE);
        window1.setStroke(Color.BLACK);
        window1.setStrokeWidth(1);

        Line pane1 = new Line(180, 205, 230, 205);

        Rectangle window2 = new Rectangle(330, 180, 50, 50);
        window2.setFill(Color.LIGHTBLUE);
        window2.setStroke(Color.BLACK);
        window2.setStrokeWidth(1);

        Line pane2 = new Line(330, 205, 380, 205);

        Circle sun = new Circle(500, 70, 30);
        sun.setFill(Color.YELLOW);
        sun.setStroke(Color.ORANGE);
        sun.setStrokeWidth(2);

        Line ray1 = new Line(500, 10, 500, 40);
        Line ray2 = new Line(470, 70, 440, 70);
        Line ray3 = new Line(500, 100, 500, 130);
        Line ray4 = new Line(530, 70, 560, 70);
        ray1.setStroke(Color.ORANGE);
        ray2.setStroke(Color.ORANGE);
        ray3.setStroke(Color.ORANGE);
        ray4.setStroke(Color.ORANGE);

        Rectangle chimney = new Rectangle(370, 80, 20, 60);
        chimney.setFill(Color.DARKGRAY);
        chimney.setStroke(Color.BLACK);
        chimney.setStrokeWidth(1);

        Rectangle lawn = new Rectangle(0, 350, SCENE_WIDTH, 50);
        lawn.setFill(Color.GREEN);

        pane.getChildren().addAll(
                lawn, houseBase, roof, door,
                window1, pane1, window2, pane2,
                sun, ray1, ray2, ray3, ray4,
                chimney
        );

        Scene scene = new Scene(pane, SCENE_WIDTH, SCENE_HEIGHT);
        stage.setTitle("House With Window Panes");
        stage.setScene(scene);
        stage.show();
    }

}
