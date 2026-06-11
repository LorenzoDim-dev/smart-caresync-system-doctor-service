package com.smart_caresync_system.doctor_service.controller;

import com.smart_caresync_system.doctor_service.dto.DoctorRequest;
import com.smart_caresync_system.doctor_service.dto.DoctorResponse;
import com.smart_caresync_system.doctor_service.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DoctorControllerImpl implements DoctorController {

    private final DoctorService doctorService;

    @Override
    public ResponseEntity<DoctorResponse> createNewDoctor(DoctorRequest request) {
        DoctorResponse response = doctorService.createNewDoctor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<DoctorResponse> getDoctorById(Long doctorId) {
        DoctorResponse doctorResponse = doctorService.getDoctorById(doctorId);
        return ResponseEntity.status(HttpStatus.OK).body(doctorResponse);
    }

    @Override
    public ResponseEntity<DoctorResponse> getDoctorBySSN(String doctorSsn) {
        DoctorResponse doctorResponse = doctorService.getDoctorBySSN(doctorSsn);
        return ResponseEntity.status(HttpStatus.OK).body(doctorResponse);
    }

    @Override
    public ResponseEntity<List<DoctorResponse>> getAllDoctors(int page, int size) {
        List<DoctorResponse> doctorResponses = doctorService.getAllDoctors(page, size);
        return ResponseEntity.status(HttpStatus.OK).body(doctorResponses);
    }

    @Override
    public ResponseEntity<List<DoctorResponse>> getDoctorsBySpecialization(String specialization) {
        List<DoctorResponse> doctorResponses = doctorService.getDoctorsBySpecialization(specialization);
        return ResponseEntity.status(HttpStatus.OK).body(doctorResponses);
    }

    @Override
    public ResponseEntity<List<DoctorResponse>> getDoctorsByCity(String city) {
        List<DoctorResponse> doctorResponses = doctorService.getDoctorsByCity(city);
        return  ResponseEntity.status(HttpStatus.OK).body(doctorResponses);
    }
}
