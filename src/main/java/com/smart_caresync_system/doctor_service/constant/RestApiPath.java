package com.smart_caresync_system.doctor_service.constant;

public class RestApiPath {
    public static final String API_V1 = "/api/v1";
    public static final String DOCTOR = API_V1 +  "/doctors";
    public static final String DOCTOR_BY_ID = "/{doctorId}";
    public static final String DOCTOR_BY_SSN = "ssn/{doctorSsn}";
    public static final String DOCTOR_BY_SPECIALIZATION = "/specialization/{specialization}";
    public static final String DOCTOR_BY_CITY = "/city/{city}";
}
