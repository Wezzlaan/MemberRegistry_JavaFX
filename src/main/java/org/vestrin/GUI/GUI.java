package org.vestrin.GUI;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.vestrin.services.ButtonService;
import org.vestrin.services.GUIService;
import org.vestrin.wrappers.MemberWrapper;

public class GUI {
    private final ButtonService buttonService;
    private final GUIService guiService= new GUIService();
    private final TextField firstNameField = new TextField();
    private final TextField lastNameField = new TextField();
    private final TextField phoneNumField = new TextField();
    private final TextField addressField = new TextField();
    private final Label firstNameLabel = new Label("Förnamn: ");
    private final Label lastNameLabel = new Label("Efternamn: ");
    private final Label phoneNumLabel = new Label("Telefonnummer: ");
    private final Label addressLabel = new Label("Adress: ");
    private final Label newMemberConfirm = new Label();
    private final Label errorMessage = new Label();
    private final Label timerLabel = new Label();
    private final Button store = new Button("Lagra");
    private final Button showAll = new Button("Visa medlemmar");
    private final Button clearAll = new Button("Rensa medlemslistan.");
    private final Button counterButton = new Button("Starta/stoppa tidtagning");
    private final GridPane gridPane = new GridPane();
    private final BorderPane borderPane = new BorderPane();
    private final TextArea memberDisplay = new TextArea();

    public GUI (MemberWrapper memberWrapper){
        buttonService = new ButtonService(firstNameField, lastNameField, phoneNumField,
                                            addressField, memberDisplay, newMemberConfirm,
                                            errorMessage, memberWrapper, memberWrapper.getMemberList(), timerLabel);
    }

    public void createLayout(Stage primaryStage){
        guiService.setStageSize(primaryStage, 960, 720);
        setLabelColor();
        borderPaneLayout();
        memberDisplay.setEditable(false);
        memberDisplay.setStyle("-fx-control-inner-background: #121212");

        Scene scene = new Scene(borderPane);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Medlemsregister & Tidtagare");
        primaryStage.show();

        guiService.buttonPressHandler(store, showAll, clearAll, counterButton, buttonService);
    }

    private void borderPaneLayout(){
        borderPane.setLeft(primaryInputGrid());
        borderPane.setBottom(createBottomRow());
        borderPane.setRight(memberDisplay);
        borderPane.setTop(createTopRow());
        borderPane.setStyle("-fx-background-color: #1E1E1E");
    }

    private HBox createInputRow(Label label, TextField textField){
        HBox row = new HBox();
        row.setAlignment(Pos.CENTER);
        label.setMinWidth(140);
        label.setAlignment(Pos.CENTER_RIGHT);
        row.getChildren().addAll(label, textField);
        return row;
    }

    private HBox createButtonRow(Button button1, Button button2){
        HBox buttonRow = new HBox();
        buttonRow.setSpacing(5);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);
        button1.setAlignment(Pos.CENTER_RIGHT);
        button2.setAlignment(Pos.CENTER_LEFT);
        buttonRow.getChildren().addAll(button1, button2);

        return buttonRow;
    }

    private GridPane createTopRow(){
        GridPane topRow = guiService.newRowConfig(70, 0,0, 20, 0, 0);
        guiService.setGridConstraints(topRow, Priority.ALWAYS, Priority.NEVER);
        VBox leftBox = guiService.userManualBox();
        VBox rightBox = guiService.counterButtonBox(timerLabel, counterButton);
        topRow.add(leftBox, 0, 0);
        topRow.add(rightBox, 1, 0);
        guiService.setGridHorizontalAlignment(rightBox, leftBox, HPos.RIGHT, HPos.LEFT);
        return topRow;
    }

    private GridPane createBottomRow(){
        GridPane bottomRow = guiService.newRowConfig(70, 0, 0, 20, 0, 20);
        guiService.setGridConstraints(bottomRow, Priority.ALWAYS, Priority.NEVER);
        VBox leftBox = guiService.memberConfirmationBox(newMemberConfirm);
        VBox rightBox = guiService.clearAllBox(clearAll);
        bottomRow.add(leftBox, 0, 0);
        bottomRow.add(rightBox, 1, 0);
        guiService.setGridHorizontalAlignment(rightBox, leftBox, HPos.RIGHT, HPos.LEFT);
        return bottomRow;
    }

    private GridPane primaryInputGrid(){
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(0, 70, 0, 70));
        HBox firstNameRow = createInputRow(firstNameLabel, firstNameField);
        HBox lastNameRow = createInputRow(lastNameLabel, lastNameField);
        HBox phoneNumRow = createInputRow(phoneNumLabel, phoneNumField);
        HBox addressRow = createInputRow(addressLabel, addressField);
        HBox buttonRow = createButtonRow(store, showAll);

        gridPane.add(guiService.errorTextBox(errorMessage), 0, 0);
        gridPane.add(firstNameRow, 0, 1);
        gridPane.add(lastNameRow, 0, 2);
        gridPane.add(phoneNumRow, 0, 3);
        gridPane.add(addressRow, 0, 4);
        gridPane.add(buttonRow, 0, 5);

        return gridPane;
    }

    private void setLabelColor(){
        firstNameLabel.setStyle("-fx-text-fill: white;");
        firstNameLabel.setFont(new Font("Sans-Serif", 15));

        lastNameLabel.setStyle("-fx-text-fill: white;");
        lastNameLabel.setFont(new Font("Sans-Serif", 15));

        phoneNumLabel.setStyle("-fx-text-fill: white;");
        phoneNumLabel.setFont(new Font("Sans-Serif", 15));

        addressLabel.setStyle("-fx-text-fill: white;");
        addressLabel.setFont(new Font("Sans-Serif", 15));

        newMemberConfirm.setStyle("-fx-text-fill: green;");
        newMemberConfirm.setFont(new Font("Sans-Serif", 10));

        errorMessage.setStyle("-fx-text-fill: red;");
        errorMessage.setFont(new Font("Sans-Serif", 11));

        timerLabel.setStyle("-fx-text-fill: white;");
        timerLabel.setFont(new Font("Sans-Serif", 13));
    }
}
