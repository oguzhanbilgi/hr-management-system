package com.jforce.hr.service.imp;

import com.jforce.hr.dto.EnvanterDto;
import com.jforce.hr.exception.ResourceNotFoundException;
import com.jforce.hr.mapper.EnvanterMapper;
import com.jforce.hr.entitiy.Envanter;
import com.jforce.hr.repository.EnvanterRepository;
import com.jforce.hr.service.EnvanterService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EnvanterServiceImpl implements EnvanterService {

    private  EnvanterRepository envanterRepository;

    @Override
    public EnvanterDto createEnvanter(EnvanterDto envanterDto) {
        Envanter envanter = EnvanterMapper.mapToEnvanter(envanterDto);
        Envanter savedEnvanter = envanterRepository.save(envanter);
        return EnvanterMapper.mapToEnvanterDto(savedEnvanter);
    }

    @Override
    public EnvanterDto getEnvanterById(Long envanterId) {
        Envanter envanter = envanterRepository.findById(envanterId)
                .orElseThrow(() -> new ResourceNotFoundException("Envanter is not exist with given id : " + envanterId));
        return EnvanterMapper.mapToEnvanterDto(envanter);
    }

    @Override
    public List<EnvanterDto> getAllEnvanterler() {
        List<Envanter> envanterler = envanterRepository.findAll();
        return envanterler.stream()
                .map(EnvanterMapper::mapToEnvanterDto)
                .collect(Collectors.toList());
    }

    @Override
    public EnvanterDto updateEnvanter(Long envanterId, EnvanterDto updatedEnvanterDto) {
        Envanter envanter = envanterRepository.findById(envanterId)
                .orElseThrow(() -> new ResourceNotFoundException("Envanter is not exist with given id : " + envanterId));

        envanter.setTip(updatedEnvanterDto.getTip());
        envanter.setEnvanterGirisTarihi(updatedEnvanterDto.getEnvanterGirisTarihi());
        envanter.setMarka(updatedEnvanterDto.getMarka());
        envanter.setModel(updatedEnvanterDto.getModel());
        envanter.setSeriNumarasi(updatedEnvanterDto.getSeriNumarasi());
        envanter.setStatus(updatedEnvanterDto.getStatus());

        Envanter updatedEnvanter = envanterRepository.save(envanter);
        return EnvanterMapper.mapToEnvanterDto(updatedEnvanter);
    }

    @Override
    public void deleteEnvanter(Long envanterId) {
        Envanter envanter = envanterRepository.findById(envanterId)
                .orElseThrow(() -> new ResourceNotFoundException("Envanter is not exist with given id : " + envanterId));
        envanterRepository.deleteById(envanterId);
    }
}
