package org.vestrin.services;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.vestrin.GUI.ButtonHandler;

public class GUIService {

    public GUIService(){

    }

    /**Sets the size of the Stage.
     * @param primaryStage Stage to set size to.
     * @param width in pixels. 1920 for 1920x1080, as an example.
     * @param height in pixels. 1080 for 1920x1080.
     */
    public void setStageSize(Stage primaryStage, int width, int height){
        primaryStage.setWidth(width);
        primaryStage.setHeight(height);
        primaryStage.setResizable(true);
    }

    public VBox userManualBox(){
        VBox manualBox = new VBox();
        manualBox.setAlignment(Pos.TOP_LEFT);
        Label label = new Label("Skriv in förnamn, efternamn, telefonnummer och adress. " +
                "\nSamtliga fält tillåter endast förväntad inmatning.");
        label.setStyle("-fx-font-weight: bold");
        label.setStyle("-fx-text-fill: white;");
        manualBox.getChildren().addAll(label);

        return manualBox;
    }

    public HBox errorTextBox(Label errorLabel) {
        HBox errorRow = new HBox();
        errorRow.setMinHeight(40);
        errorRow.setMinWidth(300);
        errorRow.setAlignment(Pos.CENTER);
        errorLabel.setAlignment(Pos.CENTER);
        errorRow.getChildren().addAll(errorLabel);

        return errorRow;
    }

    public VBox counterButtonBox(Label timerLabel, Button counterButton){
        VBox counterBox = new VBox();
        timerLabel.setAlignment(Pos.BOTTOM_CENTER);
        counterBox.getChildren().addAll(counterButton, timerLabel);
        counterBox.setAlignment(Pos.CENTER);
        counterBox.setPadding(new Insets(10, 0, 10, 10));
        return counterBox;
    }

    public VBox clearAllBox(Button clearAll){
        VBox clearAllBox = new VBox();
        clearAllBox.getChildren().addAll(clearAll);
        clearAllBox.setAlignment(Pos.CENTER);
        return clearAllBox;
    }

    /**
     * @param newMemberConfirm
     * @return
     */
    public VBox memberConfirmationBox(Label newMemberConfirm){
        VBox bottomBox = new VBox();
        bottomBox.setMinHeight(70);
        bottomBox.getChildren().addAll(newMemberConfirm);
        bottomBox.setAlignment(Pos.CENTER_LEFT);
        return bottomBox;
    }

    /**
     * @param minHeight Minimum GridPane height.
     * @param insTop Top Insets for padding.
     * @param insRight Right Insets for padding.
     * @param insBottom Bottom Insets for padding.
     * @param insLeft Left Insets for padding.
     * @return new GridPane with set attributes.
     */
    public GridPane newRowConfig(int minHeight, int minWidth, int insTop, int insRight, int insBottom, int insLeft){
        GridPane row = new GridPane();
        row.setMinHeight(minHeight);
        row.setPadding(new Insets(insTop, insRight, insBottom, insLeft));

        return row;
    }

    /**
     * Sets the column constraints which the GridPane will adhere to.
     * @param row to set constrains to.
     * @param leftHPriority ENUM to set horizontal priority to left column.
     * @param rightHPriority ENUM to set horizontal priority to right column.
     */
    public void setGridConstraints(GridPane row, Priority leftHPriority, Priority rightHPriority){
        ColumnConstraints leftColumn = new ColumnConstraints();
        leftColumn.setHgrow(leftHPriority);
        ColumnConstraints rightColumn = new ColumnConstraints();
        rightColumn.setHgrow(rightHPriority);
        row.getColumnConstraints().addAll(leftColumn, rightColumn);
    }

    /**
     * Sets horizontal alignment for specified VBoxes. Uses ENUM to set position.
     * @param rightBox VBox on the right.
     * @param leftBox VBox on the left.
     * @param rightPos HPos ENUM.
     * @param leftPos HPos ENUM.
     */
    public void setGridHorizontalAlignment(VBox rightBox, VBox leftBox, HPos rightPos, HPos leftPos){
        GridPane.setHalignment(rightBox, rightPos);
        GridPane.setHalignment(leftBox, leftPos);
    }

    public void buttonPressHandler(Button store, Button showAll,
                                   Button clearAll, Button counterButton,
                                   ButtonService buttonService) {
        ButtonHandler handler = new ButtonHandler(store, showAll, clearAll, counterButton, buttonService);
        store.setOnAction(handler);
        showAll.setOnAction(handler);
        clearAll.setOnAction(handler);
        counterButton.setOnAction(handler);
    }
}
