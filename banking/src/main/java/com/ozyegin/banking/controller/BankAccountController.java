package com.ozyegin.banking.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ozyegin.banking.dto.BankAccountDTO;
import com.ozyegin.banking.dto.CreateAccountRequest;
import com.ozyegin.banking.dto.CreateAccountResponse;
import com.ozyegin.banking.model.ErrorDetails;
import com.ozyegin.banking.service.AccountService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/accounts")
@ResponseStatus(HttpStatus.FOUND)
@CrossOrigin()
public class BankAccountController {
	@Autowired
	AccountService service;

	@Operation(
	        summary = "Get bank accounts by owner",
	        description = "Retrieves a list of bank accounts associated with the specified owner name or TCKN.",
	        operationId = "getOwners"
	    )
	    @ApiResponses(value = {
	        @ApiResponse(
	            responseCode = "200",
	            description = "Accounts successfully retrieved.",
	            content = @Content(
	                mediaType = MediaType.APPLICATION_JSON_VALUE,
	                array = @ArraySchema(schema = @Schema(implementation = BankAccountDTO.class))
	            )
	        ),
	        @ApiResponse(
	            responseCode = "404",
	            description = "No accounts found for the given owner.",
	            content = @Content(
	                mediaType = MediaType.APPLICATION_JSON_VALUE,
	                schema = @Schema(example = "{\"error\": \"No accounts found\"}")
	            )
	        )
	    })

	@GetMapping("/{owner}")
		public ResponseEntity<?> getOwners(@PathVariable("owner") String owner,@RequestParam(name = "detail", required = false, defaultValue = "false") boolean detail) {
	        List<?> list = null;
	        
	    		if (detail) {
	    			list = service.getAccountDTOs(owner);
	    		} else {
	    			list = service.getAccountsByOwner(owner);
	    		}
	    		if (list != null && !list.isEmpty()) {
	    			return ResponseEntity.status(HttpStatus.OK).body(list);
	    		} else {
	    			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "No accounts found"));
	    		}

	    }

	

	

//	Example for using ResponseEntity object with Http status code
//	@PostMapping()
//	public ResponseEntity<BankAccount> saveNewAccount(@RequestBody BankAccount acc) {
//		
//		BankAccount accNew=service.addAccount(acc);
//		return ResponseEntity.status(HttpStatus.CREATED).body(accNew);
//	}

//	Example for using HttpServletResponse object with status code
//	@PostMapping()
//	public BankAccount saveNewAccount(@RequestBody BankAccount acc, HttpServletResponse response) {
//		response.setStatus(HttpStatus.CREATED.value());
//		BankAccount accNew=service.addAccount(acc);
//		return accNew;
//	}

	@Operation(summary = "Create a new bank account", 
			description = "Registers a new bank account in the system based on the provided account details (CreateAccountRequest) and returns the created account information.", 
			operationId = "saveNewAccount")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "201", 
					description = "Bank account successfully created.", 
					content =  @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, 
					schema = @Schema(implementation = CreateAccountResponse.class))),
		@ApiResponse(responseCode = "400", 
					description = "Invalid request body or missing/incorrect parameters.", 
					content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE)),
		@ApiResponse(responseCode = "500", 
					description = "An unexpected internal server error occurred during processing.", 
					content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE)) })
	@PostMapping()
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<?> saveNewAccount(
			@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Request body containing the details of the new account to be created", 
					required = true, 
					content = @Content(schema = @Schema(implementation = CreateAccountRequest.class)))
			
			@RequestBody CreateAccountRequest req) throws Exception {
		if(req.getOwner().isEmpty()||req.getBalance()==0) {
			ErrorDetails d=new ErrorDetails();
			d.setStatusCode(HttpStatus.BAD_REQUEST.value());
			d.setDetails("Amount and owner are required");
			d.setException("");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(d);
		}else {
			CreateAccountResponse res=service.addAccount(req);
			return ResponseEntity.status(HttpStatus.CREATED).body(res);
		}
		
		
		
	}

	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(RuntimeException.class)
	public ErrorDetails handleExceptions(RuntimeException e) {
		ErrorDetails d = new ErrorDetails();
		d.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
		d.setDetails("An error occured");
		d.setException(e.getMessage());
		return d;

	}

}
