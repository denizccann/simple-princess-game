package com.example.demo;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private double ballDX = 3;
    private double ballDY = 3;

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();
        root.setPrefSize(500, 400);

        // Ball
        Circle ball = new Circle(10, Color.RED);
        ball.setCenterX(250);
        ball.setCenterY(200);

        // Paddle
        Rectangle paddle = new Rectangle(100, 15);
        paddle.setFill(Color.BLACK);
        paddle.setX(200);
        paddle.setY(360);

        root.getChildren().addAll(ball, paddle);

        Scene scene = new Scene(root);
        stage.setTitle("Ping Pong Game");
        stage.setScene(scene);
        stage.show();

        // Paddle control
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.LEFT && paddle.getX() > 0) {
                paddle.setX(paddle.getX() - 20);
            }
            if (e.getCode() == KeyCode.RIGHT && paddle.getX() < 400) {
                paddle.setX(paddle.getX() + 20);
            }
        });

        // Game loop
        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {

                ball.setCenterX(ball.getCenterX() + ballDX);
                ball.setCenterY(ball.getCenterY() + ballDY);

                // Wall collision
                if (ball.getCenterX() <= 10 || ball.getCenterX() >= 490) {
                    ballDX *= -1;
                }
                if (ball.getCenterY() <= 10) {
                    ballDY *= -1;
                }

                // Paddle collision
                if (ball.getBoundsInParent().intersects(paddle.getBoundsInParent())) {
                    ballDY *= -1;
                }

                // Missed paddle → reset
                if (ball.getCenterY() > 400) {
                    ball.setCenterX(250);
                    ball.setCenterY(200);
                    ballDY = -3;
                }
            }
        };

        gameLoop.start();
    }

    public static void main(String[] args) {
        launch();
    }
}
