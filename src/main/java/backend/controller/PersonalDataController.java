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

    @ApiOperation("Lista todos os pacientes ativos")
    @CrossOrigin(origins = "http://localhost:4200")
    @GetMapping("/ativos")
    public ResponseEntity listAllPatientActive() {
        
        if(patientService.listAllPatientActive().isEmpty()) {
            return new ResponseEntity(NOT_PATIENTS, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity(patientService.listAllPatientActive(), HttpStatus.OK);
        }
        
    }

    @ApiOperation("Lista todos os pacientes inativos")
    @CrossOrigin(origins = "http://localhost:4200")
    @GetMapping("/inativos")
    public ResponseEntity listAllPatientDisabled() {

        if(patientService.listAllPatientDisabled().isEmpty()) {
            return new ResponseEntity(NOT_PATIENTS, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity(patientService.listAllPatientDisabled(), HttpStatus.OK);
        }

    }

    @ApiOperation("Desabilita um paciente")
    @CrossOrigin(origins = "http://localhost:4200")
    @PutMapping("/desabilitar/{id}")
    public ResponseEntity<String> disablePatient(@PathVariable long id) {
        EnumPersonalData result = patientService.disablePatient(id);

        if (result == EnumPersonalData.DISABLED_PATIENT) {
            return ResponseEntity.ok(result.getDescription());
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(result.getDescription());
    }

    @ApiOperation("Habilita um paciente")
    @CrossOrigin(origins = "http://localhost:4200")
    @PutMapping("/habilitar/{id}")
    public ResponseEntity<String> enablePatient(@PathVariable long id) {
        EnumPersonalData result = patientService.enablePatient(id);

        if (result == EnumPersonalData.ENABLE_PATIENT) {
            return ResponseEntity.ok(result.getDescription());
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(result.getDescription());
    }

}


