package com.smart_caresync_system.doctor_service.service;

import com.smart_caresync_system.doctor_service.dto.DoctorRequest;
import com.smart_caresync_system.doctor_service.dto.DoctorResponse;

import java.util.List;

public interface DoctorService {

    DoctorResponse createNewDoctor(DoctorRequest request);

    DoctorResponse getDoctorById(Long doctorID);

    DoctorResponse getDoctorBySSN(String doctorSSN);

    List<DoctorResponse> getAllDoctors(int page, int size);

    List<DoctorResponse> getDoctorsBySpecialization(String specialization);

    List<DoctorResponse> getDoctorsByCity(String city);

}
