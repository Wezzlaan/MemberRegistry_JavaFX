package org.vestrin.customExceptions;

public class EmptyTextFieldException extends RuntimeException {

    public EmptyTextFieldException(String msg){
        super(msg);
    }

}
