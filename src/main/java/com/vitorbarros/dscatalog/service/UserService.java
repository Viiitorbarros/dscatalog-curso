package com.vitorbarros.dscatalog.service;

import com.vitorbarros.dscatalog.dto.CategoryDTO;
import com.vitorbarros.dscatalog.dto.ProductDTO;
import com.vitorbarros.dscatalog.dto.RoleDTO;
import com.vitorbarros.dscatalog.dto.UserDTO;
import com.vitorbarros.dscatalog.exeptions.DatabaseException;
import com.vitorbarros.dscatalog.exeptions.ResourceNotFoundException;
import com.vitorbarros.dscatalog.models.Category;
import com.vitorbarros.dscatalog.models.Product;
import com.vitorbarros.dscatalog.models.Role;
import com.vitorbarros.dscatalog.models.User;


import com.vitorbarros.dscatalog.repository.RoleRepository;
import com.vitorbarros.dscatalog.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserService {


    private UserRepository userRepository;
    private RoleRepository roleRepository;

    @Autowired
    private BCryptPasswordEncoder encoder;

    public UserService(UserRepository userRepository, RoleRepository roleRepository ){
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }


    @Transactional(readOnly = true)
   public ResponseEntity <Page<UserDTO>> findAllPaged(Pageable pageable){

        Page<User> userPeged =userRepository.findAll(pageable);

        Page<UserDTO> userDto = userPeged.map(x->new UserDTO(x));

        return ResponseEntity.ok(userDto);

   }

   @Transactional(readOnly = true)
   public ResponseEntity<UserDTO> findById(Long id){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entidade Nao Encontrada "));

        UserDTO userDTO = new UserDTO(user);

        return ResponseEntity.ok().body(userDTO);

   }

   @Transactional
   public ResponseEntity <UserDTO> save (UserDTO userDTO){


        User entity = new User();
        copyDtotoEnity(userDTO, entity);
        userRepository.save(entity);

        UserDTO dto = new UserDTO(entity);

       return ResponseEntity.status(HttpStatus.CREATED).body(dto);

   }


   @Transactional
   public  UserDTO update(Long id, UserDTO userDTO){

        try {
            User entity = userRepository.getReferenceById(id);
            copyDtotoEnity(userDTO, entity);;
            userRepository.save(entity);
            return new UserDTO(entity);
        }catch (EntityNotFoundException e){

            throw new ResourceNotFoundException(id + "Não Encontrado");
        }
   }


   public void delete(Long id){

        if (!userRepository.existsById(id)){
            throw new ResourceNotFoundException("Id não Encontrado");
        }
        try {
            userRepository.deleteById(id);
        }catch (DataIntegrityViolationException e){
            throw new DatabaseException("Falha na integridade");
        }

   }


   private void copyDtotoEnity(UserDTO userDTO, User entity){

        entity.setFirstName(userDTO.getFirstName());
        entity.setLastName(userDTO.getLastName());
        entity.setEmail(userDTO.getEmail());

        entity.setPassword(encoder.encode(userDTO.getPassword()));

        entity.getRoles().clear();

        for (RoleDTO roleDTO : userDTO.getRoles()) {
            Role role = roleRepository.getReferenceById(roleDTO.getId());
            entity.getRoles().add(role);
         }

   }

}
