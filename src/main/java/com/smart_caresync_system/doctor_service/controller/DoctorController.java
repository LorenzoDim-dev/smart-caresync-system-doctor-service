package com.smart_caresync_system.doctor_service.controller;

import com.smart_caresync_system.doctor_service.constant.RestApiPath;
import com.smart_caresync_system.doctor_service.dto.DoctorRequest;
import com.smart_caresync_system.doctor_service.dto.DoctorResponse;
import com.smart_caresync_system.doctor_service.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(name = "Doctor Controller", description = " APIs for managing doctors")
@RequestMapping(RestApiPath.DOCTOR)
public interface DoctorController {


    @Operation(summary = "Create a new doctor",
            description ="Creates a doctor.\n" +
                    "SSN must be unique across the system." )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Doctor created successfully"),
            @ApiResponse(responseCode = "409", description = "Doctor already exists",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid Request")
    })
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<DoctorResponse> createNewDoctor(@Valid @RequestBody DoctorRequest doctorDTORequest);


    @Operation(summary = "Get Doctor by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Doctor found"),
            @ApiResponse(responseCode = "404", description = "Doctor not found",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class))),
    })
    @GetMapping(RestApiPath.DOCTOR_BY_ID)
    ResponseEntity<DoctorResponse> getDoctorById(@Parameter(description = "Doctor ID") @PathVariable Long doctorId);


    @Operation(summary = "Get Doctor by SSN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Doctor found"),
            @ApiResponse(responseCode = "404", description = "Doctor not found",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class))),
    })
    @GetMapping(RestApiPath.DOCTOR_BY_SSN)
    ResponseEntity<DoctorResponse> getDoctorBySSN(@Parameter(description ="Doctor SSN")@PathVariable String doctorSsn);

    @GetMapping
    ResponseEntity<List<DoctorResponse>> getAllDoctors(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size);

    @GetMapping(RestApiPath.DOCTOR_BY_SPECIALIZATION)
    ResponseEntity<List<DoctorResponse>> getDoctorsBySpecialization(@PathVariable String specialization);

    @GetMapping(RestApiPath.DOCTOR_BY_CITY)
    ResponseEntity<List<DoctorResponse>> getDoctorsByCity(@PathVariable String city);
}
