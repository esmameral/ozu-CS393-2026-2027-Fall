package com.ozyegin.banking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ozyegin.banking.dto.CreateAccountRequest;
import com.ozyegin.banking.dto.CreateAccountResponse;
import com.ozyegin.banking.model.BankAccount;

@Mapper(componentModel = "spring")
public interface BankAccountMapper {

    @Mapping(source = "accountId", target = "id")
    public CreateAccountResponse entityToResponse(BankAccount acc);
    
    @Mapping(target = "transactions", ignore = true)
    @Mapping(target = "accountId", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    public BankAccount requestToEntity(CreateAccountRequest req);
    
    
   
}
