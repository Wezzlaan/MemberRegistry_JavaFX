package org.vestrin.GUI;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;

import org.vestrin.customExceptions.EmptyListException;
import org.vestrin.customExceptions.EmptyTextFieldException;

import org.vestrin.services.ButtonService;

import java.io.IOException;
import java.util.InputMismatchException;


public class ButtonHandler implements EventHandler<ActionEvent> {
    private final Button storeButton;
    private final Button showAllButton;
    private final Button clearAllButton;
    private final Button counterButton;
    private final ButtonService buttonService;

    public ButtonHandler(Button storeButton, Button showAllButton, Button clearAllButton, Button counterButton, ButtonService buttonService){
        this.storeButton = storeButton;
        this.showAllButton = showAllButton;
        this.counterButton = counterButton;
        this.clearAllButton =clearAllButton;
        this.buttonService = buttonService;
    }

    /**
     * Checks for buttonpress and runs logic depending on button. Throws EmptyTextFieldException and EmptyListException.
     * @param event Button press
     */
    @Override
    public void handle(ActionEvent event){

        try {
            if (event.getSource() == storeButton) {
                buttonService.store();
            }
            if (event.getSource() == showAllButton) {
                buttonService.showAll();
            }
            if (event.getSource() == clearAllButton){
                buttonService.clearAll();
            }
            if (event.getSource() == counterButton) {
                buttonService.toggleCounter();
            }
        } catch (EmptyTextFieldException | EmptyListException | InputMismatchException e) {
            buttonService.getErrorMessage().setText(e.getMessage());
            buttonService.getNewMemberConfirm().setText("");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
