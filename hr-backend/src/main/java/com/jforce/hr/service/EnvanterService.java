package com.jforce.hr.service;

import com.jforce.hr.dto.EnvanterDto;

import java.util.List;

public interface EnvanterService {
    EnvanterDto createEnvanter(EnvanterDto envanterDto);

    EnvanterDto getEnvanterById(Long envanterId);

    List<EnvanterDto> getAllEnvanterler();

    EnvanterDto updateEnvanter(Long envanterId, EnvanterDto updatedEnvanterDto);

    void deleteEnvanter(Long envanterId);
}
