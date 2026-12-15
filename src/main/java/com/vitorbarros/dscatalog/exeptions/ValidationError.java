package com.vitorbarros.dscatalog.exeptions;

import java.util.ArrayList;
import java.util.List;

public class ValidationError extends StandardException {


    private List<FieldMessage> errors = new ArrayList();


    public List<FieldMessage> getErrors() {
        return errors;
    }

    public void addError(String name, String menssage){

        errors.add(new FieldMessage(name,menssage));

    }


}
