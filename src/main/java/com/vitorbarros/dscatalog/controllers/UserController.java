package com.vitorbarros.dscatalog.controllers;


import com.vitorbarros.dscatalog.dto.UserDTO;
import com.vitorbarros.dscatalog.dto.UserInsertDTO;
import com.vitorbarros.dscatalog.dto.UserUpdateDTO;
import com.vitorbarros.dscatalog.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;


@RestController
@RequestMapping(value = "/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }


    @GetMapping
    public ResponseEntity <Page<UserDTO>> findAllPaged(Pageable pageable){

        return userService.findAllPaged(pageable);

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<UserDTO> findById(@PathVariable Long id){

       return userService.findById(id);

    }


    @PostMapping
    public  ResponseEntity<UserDTO> save(@Valid @RequestBody UserInsertDTO userInsertDTO){

        UserDTO userDTO = userService.save(userInsertDTO).getBody();

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(userDTO.getId())
                .toUri();

        return ResponseEntity.created(uri).body(userDTO);

    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<UserDTO> update(@PathVariable Long id, @Valid @RequestBody UserUpdateDTO userDTO){

        UserDTO userUpateDTO = userService.update(id,userDTO);

        return ResponseEntity.ok().body(userUpateDTO);

    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }




}
