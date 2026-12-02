package main.java;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.java.model.DataManager;
import main.java.model.Person;
import main.java.controller.MainScreenController;
import main.java.controller.TransactionController;
import main.java.controller.BudgetController;
import main.java.controller.ReportController;

public class BankingApplication extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {

        primaryStage = stage;

        // Load Login Screen
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/layouts/login-screen.fxml")
        );

        Parent root = loader.load();

        // Create Scene
        Scene scene = new Scene(root, 900, 700);

        // Configure Window
        primaryStage.setTitle("Rowdy Budgeteers");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    // Allows controllers to switch between screens
    public static void changeScene(String fxmlFile,
                                   DataManager dataManager,
                                   Person currentPerson) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                BankingApplication.class.getResource(
                        "/layouts/" + fxmlFile
                )
        );

        // Pass information to MainScreenController
        loader.setControllerFactory(controllerClass -> {

            if (controllerClass == MainScreenController.class) {
                return new MainScreenController(dataManager, currentPerson);
            }

            if (controllerClass == TransactionController.class) {
                return new TransactionController(dataManager, currentPerson);
            }

            if (controllerClass == BudgetController.class) {
                return new BudgetController(dataManager, currentPerson);
            }

            if (controllerClass == ReportController.class) {
                return new ReportController(dataManager, currentPerson);
            }

            try {
                return controllerClass.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // Remember the current window settings.
        double previousWidth = primaryStage.getWidth();
        double previousHeight = primaryStage.getHeight();

        boolean wasMaximized = primaryStage.isMaximized();
        boolean wasFullScreen = primaryStage.isFullScreen();

        // Load the new screen without forcing new dimensions.
        Parent root = loader.load();

        primaryStage.setScene(new Scene(root));

        // Keep the window resizable.
        primaryStage.setResizable(true);

        primaryStage.show();

        // Restore the previous window state.
        if (wasFullScreen) {
            primaryStage.setFullScreen(true);
        } else if (wasMaximized) {
            primaryStage.setMaximized(true);
        } else {
            primaryStage.setWidth(previousWidth);
            primaryStage.setHeight(previousHeight);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}