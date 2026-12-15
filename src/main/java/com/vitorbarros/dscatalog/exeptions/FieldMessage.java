package com.vitorbarros.dscatalog.exeptions;

public class FieldMessage {

    private String fieldname;
    private String menssage;


    public FieldMessage(){

    }


    public FieldMessage(String fieldname, String menssage) {
        this.fieldname = fieldname;
        this.menssage = menssage;
    }


    public String getFieldName() {
        return fieldname;
    }

    public String getMessage() {
        return menssage;
    }
}
