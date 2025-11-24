package org.vestrin.GUI;

import javafx.scene.control.TextField;

public class InputValidation {

    public InputValidation(){}

    protected boolean isValidName(String text) {
        for (char c : text.toCharArray()) {
            if (!Character.isLetter(c) && c != '-' && c != ' '){
                return false;
            }
        }
        return true;
    }

    protected boolean isValidNumber(String number) {
        char[] chars = number.toCharArray();
        if (chars.length != 10){
            return false;
        } else {
            for (char c : number.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return false;
                }
            }
        }
        return true;
    }

    protected boolean isEmptyTextField(TextField firstNameField, TextField lastNameField,
                                       TextField phoneNumField, TextField addressField){

        return firstNameField.getText().isEmpty() || lastNameField.getText().isEmpty() ||
                phoneNumField.getText().isEmpty() || addressField.getText().isEmpty();
    }
}
