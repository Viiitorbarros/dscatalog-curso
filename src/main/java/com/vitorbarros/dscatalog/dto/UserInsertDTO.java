package com.vitorbarros.dscatalog.dto;

import com.vitorbarros.dscatalog.models.User;
import com.vitorbarros.dscatalog.service.validator.UserInsertValid;


@UserInsertValid
public class UserInsertDTO  extends  UserDTO{

    private String passoword;


    public UserInsertDTO (){
        super();

    }

    public UserInsertDTO(String passoword) {
        this.passoword = passoword;
    }

    public UserInsertDTO(Long id, String firstName, String lastName, String email, String passoword) {
        super(id, firstName, lastName, email);
        this.passoword = passoword;
    }

    public UserInsertDTO(User entity, String passoword) {
        super(entity);
        this.passoword = passoword;
    }

    public String getPassoword() {
        return passoword;
    }

    public void setPassoword(String passoword) {
        this.passoword = passoword;
    }
}
