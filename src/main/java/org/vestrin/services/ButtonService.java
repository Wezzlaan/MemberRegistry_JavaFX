package org.vestrin.services;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.vestrin.Counter;
import org.vestrin.GUI.InputValidation;
import org.vestrin.customExceptions.EmptyListException;
import org.vestrin.customExceptions.EmptyTextFieldException;
import org.vestrin.entities.Member;
import org.vestrin.wrappers.MemberWrapper;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.List;

public class ButtonService {

    private final TextField firstNameField;
    private final TextField lastNameField;
    private final TextField phoneNumField;
    private final TextField addressField;

    private final TextArea memberDisplay;
    private final Label newMemberConfirm;
    private final Label errorMessage;
    private final Label timerLabel;

    private final InputValidation inputValidation;
    private final Counter counter;
    private final MemberWrapper memberWrapper;
    private final List<Member> memberList;

    public ButtonService(TextField firstNameField, TextField lastNameField,
                         TextField phoneNumField, TextField addressField,
                         TextArea memberDisplay, Label newMemberConfirm,
                         Label errorMessage, MemberWrapper memberWrapper,
                         List<Member> memberList, Label timerLabel) {
        this.firstNameField = firstNameField;
        this.lastNameField = lastNameField;
        this.phoneNumField = phoneNumField;
        this.addressField = addressField;

        this.memberDisplay = memberDisplay;
        this.newMemberConfirm = newMemberConfirm;
        this.errorMessage = errorMessage;
        this.memberWrapper = memberWrapper;
        this.memberList = memberList;
        this.timerLabel = timerLabel;

        this.inputValidation = new InputValidation();
        this.counter = new Counter();
    }

    public void store() throws IOException{
        validateInput();
        Member m = newMember();
        memberWrapper.addMember(m);
        newMemberConfirm.setText("Ny medlem tillagd: \n" + newMember());
        clearAllFields();
    }

    public void showAll(){
        if (memberList.isEmpty()){
            throw new EmptyListException("Fel: Medlemslistan är tom. Ingen information att visa...");
        } else {
            StringBuilder sb = new StringBuilder();
            memberList.forEach(member -> sb.append(member.toString()).append("\n"));
            memberDisplay.setText(sb.toString());
        }
    }

    public void toggleCounter(){
        if (!counter.getIsRunning()) {
            counter.startTimer(timerLabel);
        } else {
            counter.stop();
        }
    }

    public void clearAll() {
        memberWrapper.clear();
        memberDisplay.setText("Medlemslistan rensad.");
    }

    private Member newMember(){
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String phoneNum = phoneNumField.getText().trim();
        String address = addressField.getText().trim();

        return new Member(firstName, lastName, phoneNum, address);
    }

    private void validateInput() {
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

    private void clearAllFields(){
        firstNameField.clear();
        lastNameField.clear();
        phoneNumField.clear();
        addressField.clear();
    }

    public Label getErrorMessage(){
        return errorMessage;
    }

    public Label getNewMemberConfirm(){
        return newMemberConfirm;
    }
}
