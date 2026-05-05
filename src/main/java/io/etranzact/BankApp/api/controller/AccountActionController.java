package io.etranzact.BankApp.api.controller;

import io.etranzact.BankApp.app.dto.accountaction.AccountActionDto;
import io.etranzact.BankApp.app.dto.accountaction.AccountActionRequestModel;
import io.etranzact.BankApp.app.service.accountaction.AccountActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/action")
public class AccountActionController {

    @Autowired
    AccountActionService accountActionService;

    @PostMapping("/")
    public ResponseEntity<AccountActionDto> getProcess(@RequestBody AccountActionRequestModel actionRequestModel) {
        return new ResponseEntity<>(accountActionService.process(actionRequestModel), HttpStatus.OK);
    }
}
