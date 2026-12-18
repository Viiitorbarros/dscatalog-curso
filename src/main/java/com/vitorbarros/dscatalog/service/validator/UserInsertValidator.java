package com.vitorbarros.dscatalog.service.validator;


import com.vitorbarros.dscatalog.dto.UserInsertDTO;
import com.vitorbarros.dscatalog.exeptions.FieldMessage;
import com.vitorbarros.dscatalog.models.User;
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
        System.out.println("ENTROU NO VALIDATOR");
        List<FieldMessage> list = new ArrayList<>();

        User user = userRepository.findByEmail(dto.getEmail());

        if(user != null){
            System.out.println("EMAIL JA CADASTRADO");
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