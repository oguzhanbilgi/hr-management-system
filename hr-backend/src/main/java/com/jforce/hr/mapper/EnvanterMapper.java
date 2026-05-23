package com.jforce.hr.mapper;

import com.jforce.hr.dto.EnvanterDto;
import com.jforce.hr.entitiy.Envanter;

public class EnvanterMapper {

    public static EnvanterDto mapToEnvanterDto(Envanter envanter) {
        return new EnvanterDto(
                envanter.getId(),
                envanter.getTip(),
                envanter.getEnvanterGirisTarihi(),
                envanter.getMarka(),
                envanter.getModel(),
                envanter.getSeriNumarasi(),
                envanter.getStatus()
        );
    }

    public static Envanter mapToEnvanter(EnvanterDto envanterDto) {
        return new Envanter(
                envanterDto.getId(),
                envanterDto.getTip(),
                envanterDto.getEnvanterGirisTarihi(),
                envanterDto.getMarka(),
                envanterDto.getModel(),
                envanterDto.getSeriNumarasi(),
                envanterDto.getStatus()
        );
    }
}
