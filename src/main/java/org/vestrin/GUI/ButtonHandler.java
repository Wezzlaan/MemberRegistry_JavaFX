package org.vestrin.GUI;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.vestrin.customExceptions.EmptyListException;
import org.vestrin.customExceptions.EmptyTextFieldException;
import org.vestrin.entities.Member;
import org.vestrin.wrappers.MemberWrapper;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;

public class ButtonHandler implements EventHandler<ActionEvent> {
    private final Button storeButton;
    private final Button showAllButton;
    private final Button clearAllButton;
    private final TextField firstNameField;
    private final TextField lastNameField;
    private final TextField phoneNumField;
    private final TextField addressField;
    private final TextArea memberDisplay;
    private final Label newMemberConfirm;
    private final Label errorMessage;
    private final InputValidation inputValidation = new InputValidation();
    private final MemberWrapper memberWrapper;
    private final List<Member> memberList;

    public ButtonHandler(Button storeButton, Button showAllButton, Button clearAllButton,
                         TextField firstName, TextField lastName,
                         TextField phoneNum, TextField address,
                         TextArea memberDisplay, Label newMemberConfirm,
                         List<Member> memberList, Label errorMessage, MemberWrapper memberWrapper){
        this.storeButton = storeButton;
        this.showAllButton = showAllButton;
        this.firstNameField = firstName;
        this.lastNameField = lastName;
        this.phoneNumField = phoneNum;
        this.addressField = address;
        this.memberDisplay = memberDisplay;
        this.newMemberConfirm = newMemberConfirm;
        this.memberList = memberList;
        this.errorMessage = errorMessage;
        this.memberWrapper = memberWrapper;
        this.clearAllButton = clearAllButton;
    }

    /**
     * Checks for buttonpress and runs logic depending on button. Throws EmptyTextFieldException and EmptyListException.
     * @param event Button press
     */
    @Override
    public void handle(ActionEvent event){
        newMemberConfirm.setText("");
        errorMessage.setText("");

        try {
            if (event.getSource() == storeButton) {
                storeButtonLogic();
            }
            if (event.getSource() == showAllButton) {
                showAllButtonLogic();
            }
            if (event.getSource() == clearAllButton){
                clearAllButtonLogic();
            }
        } catch (EmptyTextFieldException | EmptyListException | InputMismatchException e) {
            errorMessage.setText(e.getMessage());
            newMemberConfirm.setText("");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Clears all TextFields.
     */
    public void clearAllFields(){
        firstNameField.clear();
        lastNameField.clear();
        phoneNumField.clear();
        addressField.clear();
    }


    private Member newMember(){
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String phoneNum = phoneNumField.getText().trim();
        String address = addressField.getText().trim();

        return new Member(firstName, lastName, phoneNum, address);
    }

    private void storeButtonLogic() throws IOException {
            inputChecker();
            Member m = newMember();
            memberWrapper.addMember(m);
            newMemberConfirm.setText("Ny medlem tillagd: \n" + newMember());
            clearAllFields();

    }

    private void inputChecker(){
        if (inputValidation.isEmptyTextField(firstNameField, lastNameField, phoneNumField, addressField)) {
            throw new EmptyTextFieldException("Fel: Ofullständig information. Var vänlig fyll i alla textrutor.");
        }
        if (!inputValidation.isValidName(firstNameField.getText()) || !inputValidation.isValidName(lastNameField.getText())) {
            throw new InputMismatchException("Fel: Namn får endast innehålla bokstäver och '-'.");
        }
        if (!inputValidation.isValidNumber(phoneNumField.getText())) {
            throw new InputMismatchException("Fel: Format för telefonnummer tillåts ej.");
        }
    }

    private void showAllButtonLogic(){
        if (memberList.isEmpty()){
            throw new EmptyListException("Fel: Medlemslistan är tom. Ingen information att visa...");
        }
        else {
            StringBuilder sb = new StringBuilder();
            memberList.forEach(member -> sb.append(member.toString()).append("\n"));
            memberDisplay.setText(sb.toString());
        }
    }

    private void clearAllButtonLogic(){
        memberWrapper.clear();
        memberDisplay.setText("Medlemslistan rensad.");
    }

}
