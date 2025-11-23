package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MyCalc extends Application {


    class MyButton extends Button {
        public MyButton(String text) {
            super(text);
            this.setPrefSize(50, 40);
            HBox.setHgrow(this, Priority.ALWAYS);
            GridPane.setHgrow(this, Priority.ALWAYS);
        }
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #E8E8E8;");


        root.getChildren().add(configureMenu());


        HBox mainContent = new HBox(15);
        mainContent.setPadding(new Insets(10));


        VBox programmer = configureProgrammerCalc();
        HBox.setHgrow(programmer, Priority.ALWAYS);


        VBox leasing = configureAutoLeasing();
        HBox.setHgrow(leasing, Priority.ALWAYS);

        mainContent.getChildren().addAll(programmer, leasing);

        root.getChildren().add(mainContent);
        VBox.setVgrow(mainContent, Priority.ALWAYS);


        Scene scene = new Scene(root, 1000, 650);
        primaryStage.setTitle("Калькулятор");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private MenuBar configureMenu() {
        MenuBar menuBar = new MenuBar();
        Menu menuView = new Menu("Вид");
        Menu menuEdit = new Menu("Правка");
        Menu menuHelp = new Menu("Довідка");

        menuView.getItems().addAll(
                new MenuItem("Звичайний"),
                new MenuItem("Інженерний"),
                new MenuItem("Програміст")
        );
        menuBar.getMenus().addAll(menuView, menuEdit, menuHelp);
        return menuBar;
    }



    private VBox configureProgrammerCalc() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));

        root.setStyle("-fx-border-color: lightgray; -fx-border-width: 1; -fx-padding: 10; -fx-background-color: #E8E8E8;");


        TextField display = new TextField("0");
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 20pt; -fx-padding: 5;");


        ToggleGroup modeGroup = new ToggleGroup();
        VBox modeSelectors = new VBox(5);
        String[] modes = {"Hex", "Dec", "Oct", "Bin"};
        for (String mode : modes) {
            RadioButton rb = new RadioButton(mode);
            rb.setToggleGroup(modeGroup);
            modeSelectors.getChildren().add(rb);
        }
        ((RadioButton)modeSelectors.getChildren().get(1)).setSelected(true);

        ToggleGroup sizeGroup = new ToggleGroup();
        VBox sizeSelectors = new VBox(5);
        String[] sizes = {"64 біт", "32 біт", "16 біт", "8 біт"};
        for (String size : sizes) {
            RadioButton rb = new RadioButton(size);
            rb.setToggleGroup(sizeGroup);
            sizeSelectors.getChildren().add(rb);
        }
        ((RadioButton)sizeSelectors.getChildren().get(0)).setSelected(true);


        GridPane buttons = configureProgrammerButtons();


        HBox content = new HBox(10);
        content.getChildren().addAll(modeSelectors, sizeSelectors, buttons);

        root.getChildren().addAll(display, content);
        VBox.setVgrow(content, Priority.ALWAYS);

        return root;
    }

    private GridPane configureProgrammerButtons() {
        GridPane pane = new GridPane();
        pane.setHgap(5);
        pane.setVgap(5);


        for (int i = 0; i < 7; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }

        String[][] buttonLayout = {
                {" ", "Mod", "A", "(", ")", "CE", "C"},
                {"RoL", "RoR", "B", "7", "8", "9", "/"},
                {"Or", "Xor", "C", "4", "5", "6", "*"},
                {"Lsh", "Rsh", "D", "1", "2", "3", "-"},
                {"Not", "And", "E", "±", "0", ".", "+"},
                {" ", " ", "F", "=", " ", " ", " "}
        };


        for (int r = 0; r < buttonLayout.length; r++) {
            for (int c = 0; c < buttonLayout[r].length; c++) {
                String text = buttonLayout[r][c];
                if (!text.equals(" ")) {
                    Button btn = new MyButton(text);

                    if (text.equals("0")) {
                        pane.add(btn, c, r, 2, 1);
                    } else if (text.equals("=")) {
                        pane.add(btn, c, r, 1, 2);
                    } else if (!text.equals("1/x")) {
                        pane.add(btn, c, r);
                    }
                }
            }
        }


        pane.add(new MyButton("1/x"), 6, 3);

        return pane;
    }



    private VBox configureAutoLeasing() {
        VBox container = new VBox(10);
        container.setPadding(new Insets(15));

        container.setStyle("-fx-border-color: lightgray; -fx-border-width: 1; -fx-padding: 15; -fx-background-color: white;");


        ComboBox<String> calculationType = new ComboBox<>();
        calculationType.getItems().addAll("Регулярний платіж", "Загальна вартість", "Термін лізингу");
        calculationType.setValue("Регулярний платіж");
        calculationType.setPrefWidth(200);

        HBox topBox = new HBox(10);
        topBox.getChildren().addAll(new Label("Виберіть значення для обчислення"), calculationType);
        topBox.setAlignment(Pos.CENTER_LEFT);


        GridPane paramsGrid = new GridPane();
        paramsGrid.setHgap(15);
        paramsGrid.setVgap(10);
        paramsGrid.setPadding(new Insets(10, 0, 10, 0));


        String[] labels = {"Вартість оренди", "Строк оренди (міс.)", "Річні виплати", "Залишкова вартість", "Процентна ставка (%)"};


        for (int i = 0; i < labels.length; i++) {
            paramsGrid.add(new Label(labels[i]), 0, i);

            TextField valueField = new TextField();
            valueField.setPromptText("Введіть значення");
            GridPane.setHgrow(valueField, Priority.ALWAYS);
            paramsGrid.add(valueField, 1, i);
        }


        Button calculateButton = new Button("Вирахувати");
        calculateButton.setPrefWidth(120);

        HBox buttonBox = new HBox();
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.getChildren().add(calculateButton);


        container.getChildren().addAll(topBox, new Separator(), paramsGrid, buttonBox);
        return container;
    }

    public static void main(String[] args) {
        launch(args);
    }
}