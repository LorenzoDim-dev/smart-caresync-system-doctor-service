package com.smart_caresync_system.doctor_service.mapper;

import com.smart_caresync_system.doctor_service.dto.DoctorRequest;
import com.smart_caresync_system.doctor_service.dto.DoctorResponse;
import com.smart_caresync_system.doctor_service.model.Doctor;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {

    Doctor toEntity(DoctorRequest doctorDTORequest);

    DoctorResponse toResponse(Doctor doctor);

    List<DoctorResponse> toResponseList(List<Doctor> doctor);
}
