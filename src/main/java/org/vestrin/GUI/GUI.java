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
import org.vestrin.wrappers.MemberWrapper;

public class GUI {
    private final MemberWrapper memberWrapper;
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
    private final Button store = new Button("Lagra");
    private final Button showAll = new Button("Visa medlemmar");
    private final Button clearAll = new Button("Rensa medlemslistan.");
    private final Button counterButton = new Button("Starta räkning");
    private final GridPane gridPane = new GridPane();
    private final BorderPane borderPane = new BorderPane();
    private final TextArea memberDisplay = new TextArea();

    public GUI (MemberWrapper memberWrapper){
        this.memberWrapper = memberWrapper;
    }

    public void createLayout(Stage primaryStage){
        setStageSize(primaryStage);
        setLabelColor();
        borderPane.setLeft(primaryInputGrid());
        borderPane.setBottom(createBottomRow());
        borderPane.setRight(memberDisplay);
        borderPane.setTop(userManualBox());
        borderPane.setStyle("-fx-background-color: #1E1E1E");
        memberDisplay.setEditable(false);
        memberDisplay.setStyle("-fx-control-inner-background: #121212");

        Scene scene = new Scene(borderPane);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Medlemsregister");
        primaryStage.show();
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

    private HBox createErrorTextRow(Label label) {
        HBox errorRow = new HBox();
        errorRow.setMinHeight(40);
        errorRow.setMinWidth(300);
        errorRow.setAlignment(Pos.CENTER);
        label.setAlignment(Pos.CENTER);
        errorRow.getChildren().addAll(label);

        return errorRow;
    }

    private GridPane createBottomRow(){
        GridPane bottomRow = new GridPane();
        bottomRow.setMinHeight(70);
        bottomRow.setPadding(new Insets(0, 20, 0, 20));
        ColumnConstraints leftColumn = new ColumnConstraints();
        leftColumn.setHgrow(Priority.ALWAYS);
        ColumnConstraints rightColumn = new ColumnConstraints();
        rightColumn.setHgrow(Priority.NEVER);
        bottomRow.getColumnConstraints().addAll(leftColumn, rightColumn);

        VBox leftBox = memberConfirmationBox();
        VBox rightBox = clearAllBox();
        VBox rightBox2 = counterButtonBox();
        rightBox2.setPadding(new Insets(10));

        bottomRow.add(leftBox, 0, 0);
        bottomRow.add(rightBox, 1, 0);

        GridPane.setHalignment(rightBox, HPos.RIGHT);
        GridPane.setHalignment(leftBox, HPos.LEFT);
        return bottomRow;
    }

    private VBox memberConfirmationBox(){
        VBox bottomBox = new VBox();
        bottomBox.setMinHeight(70);
        bottomBox.getChildren().addAll(newMemberConfirm);
        bottomBox.setAlignment(Pos.CENTER_LEFT);
        return bottomBox;
    }

    private VBox clearAllBox(){
        VBox clearAllBox = new VBox();
        clearAllBox.getChildren().addAll(clearAll);
        clearAllBox.setAlignment(Pos.CENTER);
        return clearAllBox;
    }

    private VBox counterButtonBox(){
        VBox counterBox = new VBox();
        counterBox.getChildren().addAll(counterButton);
        counterBox.setAlignment(Pos.CENTER);
        return counterBox;
    }

    public void buttonPressHandler() {

        ButtonHandler handler = new ButtonHandler(store, showAll, clearAll,
                firstNameField, lastNameField,
                phoneNumField, addressField,
                memberDisplay, newMemberConfirm,
                memberWrapper.getMemberList(), errorMessage, memberWrapper);
        store.setOnAction(handler);
        showAll.setOnAction(handler);
        clearAll.setOnAction(handler);
    }

    private void setStageSize(Stage primaryStage){
        primaryStage.setWidth(960);
        primaryStage.setHeight(720);
        primaryStage.setResizable(true);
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
        HBox errorMsgRow = createErrorTextRow(errorMessage);

        gridPane.add(errorMsgRow, 0, 0);
        gridPane.add(firstNameRow, 0, 1);
        gridPane.add(lastNameRow, 0, 2);
        gridPane.add(phoneNumRow, 0, 3);
        gridPane.add(addressRow, 0, 4);
        gridPane.add(buttonRow, 0, 5);

        return gridPane;
    }

    private HBox userManualBox(){
        HBox hBox = new HBox();
        hBox.setAlignment(Pos.TOP_LEFT);
        Label label = new Label("Skriv in förnamn, efternamn, telefonnummer och adress. " +
                                    "\nSamtliga fält tillåter endast förväntad inmatning.");
        label.setStyle("-fx-font-weight: bold");
        label.setStyle("-fx-text-fill: white;");
        hBox.getChildren().addAll(label);

        return hBox;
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
    }
}
