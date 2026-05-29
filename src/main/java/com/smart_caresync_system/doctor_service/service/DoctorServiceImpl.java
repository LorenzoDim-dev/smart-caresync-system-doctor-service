package com.smart_caresync_system.doctor_service.service;

import com.smart_caresync_system.doctor_service.dto.DoctorRequest;
import com.smart_caresync_system.doctor_service.dto.DoctorResponse;
import com.smart_caresync_system.doctor_service.exception.DoctorAlreadyExistsException;
import com.smart_caresync_system.doctor_service.exception.DoctorNotFoundException;
import com.smart_caresync_system.doctor_service.mapper.DoctorMapper;
import com.smart_caresync_system.doctor_service.model.Doctor;
import com.smart_caresync_system.doctor_service.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DoctorMapper doctorMapper;

    @Override
    public DoctorResponse createNewDoctor(DoctorRequest request) {
        Optional<Doctor> doctorBySSN = doctorRepository.findBySsn(request.getSsn());
        if (doctorBySSN.isEmpty()) {
            Doctor doctor = doctorMapper.toEntity(request);
            return doctorMapper.toResponse(doctorRepository.save(doctor));
        } else throw new DoctorAlreadyExistsException("Doctor already exists");
    }

    @Override
    public DoctorResponse getDoctorById(Long doctorID) {
        Doctor doctor = doctorRepository.findById(doctorID)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor with id " + doctorID + " not found"));
        return doctorMapper.toResponse(doctor);
    }

    @Override
    public DoctorResponse getDoctorBySSN(String doctorSSN) {
        Doctor doctor = doctorRepository.findBySsn(doctorSSN)
                .orElseThrow(() -> new DoctorNotFoundException("Patient with ssn " + doctorSSN + " not found"));
        return doctorMapper.toResponse(doctor);
    }

    @Override
    public List<DoctorResponse> getAllDoctors(int page, int size) {
        Pageable pageRequest = PageRequest.of(page, size);

        return doctorMapper.toResponseList(
                doctorRepository.findAll(pageRequest).getContent()
        );
    }

    @Override
    public List<DoctorResponse> getDoctorsBySpecialization(String specialization) {
        List<Doctor> doctors = doctorRepository.findBySpecialization(specialization);
        return doctorMapper.toResponseList(doctors);
    }

    @Override
    public List<DoctorResponse> getDoctorsByCity(String city) {
        List<Doctor> doctors = doctorRepository.findByCity(city);
        return doctorMapper.toResponseList(doctors);
    }
}
