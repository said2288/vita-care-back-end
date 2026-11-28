package backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import backend.Enum.EnumPersonalData;

import backend.dtos.Request.PatientRequestDto;
import static backend.Enum.EnumPersonalData.NOT_PATIENTS;

import backend.service.PersonalDataService;


/**
 *
 * @author mohamad
 */

@Api(tags = "Controller Paciente")
@RestController
@RequestMapping("/paciente")
public class PersonalDataController {
    
    private final PersonalDataService patientService;
    
    PersonalDataController(PersonalDataService patientService) {
        this.patientService = patientService;
    }

    @ApiOperation("Cria um novo paciente")
    @CrossOrigin(origins = "http://localhost:4200")
    @PostMapping
    public ResponseEntity creationFromPatient(@RequestBody PatientRequestDto patientDto) {

        EnumPersonalData returnEnum = patientService.creationFromPatient(patientDto);

        if(returnEnum.getActive()) {
            return new ResponseEntity(String.format("%s", returnEnum.getDescription()), HttpStatus.CREATED);
        } else {
            return new ResponseEntity(String.format("%s", returnEnum.getDescription()), HttpStatus.BAD_REQUEST);
        }

    }

    @ApiOperation("Lista todos os pacientes")
    @CrossOrigin(origins = "http://localhost:4200")
    @GetMapping
    public ResponseEntity listAllPatient() {
        
        if(patientService.listAllPatient().isEmpty()) {
            return new ResponseEntity(NOT_PATIENTS, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity(patientService.listAllPatient(), HttpStatus.OK);
        }
        
    }

    @ApiOperation("Desabilita um paciente")
    @CrossOrigin(origins = "http://localhost:4200")
    @PutMapping("/desabilitar/{id}")
    public ResponseEntity<String> disablePatient(@PathVariable long id) {
        return ResponseEntity.ok(patientService.disablePatient(id).getDescription());
    }

}


