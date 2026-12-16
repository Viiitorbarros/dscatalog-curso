package com.vitorbarros.dscatalog.service;


import com.vitorbarros.dscatalog.dto.UserInsertDTO;
import com.vitorbarros.dscatalog.exeptions.FieldMessage;
import com.vitorbarros.dscatalog.repository.UserRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.ArrayList;
import java.util.List;

public class UserInsertValidator implements ConstraintValidator<UserInsertValid, UserInsertDTO> {


    private UserRepository userRepository;

    public UserInsertValidator(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public void initialize(UserInsertValid ann) {
    }

    @Override
    public boolean isValid(UserInsertDTO dto, ConstraintValidatorContext context) {

        List<FieldMessage> list = new ArrayList<>();

        if(userRepository.findByEmail(dto.getEmail()) != null){
            list.add(new FieldMessage("Email","Email ja Cadastrado"));
        }

        for (FieldMessage e : list) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(e.getMessage()).addPropertyNode(e.getFieldName())
                    .addConstraintViolation();
        }
        return list.isEmpty();
    }
}