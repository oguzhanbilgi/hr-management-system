package com.jforce.hr.service.imp;

import com.jforce.hr.dto.PersonelDto;
import com.jforce.hr.entitiy.Personel;
import com.jforce.hr.exception.ResourceNotFoundException;
import com.jforce.hr.mapper.PersonelMapper;
import com.jforce.hr.repository.PersonelRepository;
import com.jforce.hr.service.PersonelService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PersonelServiceImpl implements PersonelService {

    private PersonelRepository personelRepository;

    @Override
    public PersonelDto createPersonel(PersonelDto personelDto) {


        Personel personel = PersonelMapper.mapToPersonel(personelDto);
        Personel savedPersonel = personelRepository.save(personel);

        return PersonelMapper.mapToPersonelDto(savedPersonel);
    }

    @Override
    public PersonelDto getPersonelById(Long personelId) {
       Personel personel=  personelRepository.findById(personelId)
                .orElseThrow(()->
                        new  ResourceNotFoundException("Personel is not exist with given id : " + personelId));

        return PersonelMapper.mapToPersonelDto(personel);
    }

    @Override
    public List<PersonelDto> getAllPersoneller() {
        List<Personel> personeller = personelRepository.findAll();
        return personeller.stream().map((personel) -> PersonelMapper.mapToPersonelDto(personel))
                .collect(Collectors.toList());
    }

    @Override
    public PersonelDto updatePersonel(Long personelId, PersonelDto updatedPersonel) {

        Personel personel = personelRepository.findById(personelId).orElseThrow(
                ()->new ResourceNotFoundException("Personel is not exist with given id : " + personelId)
        );

        personel.setAd(updatedPersonel.getAd());
        personel.setSoyad(updatedPersonel.getSoyad());
        personel.setCinsiyet(updatedPersonel.getCinsiyet());
        personel.setMedeniDurumu(updatedPersonel.getMedeniDurumu());
        personel.setTckn(updatedPersonel.getTckn());
        personel.setSicilNumarasi(updatedPersonel.getSicilNumarasi());
        personel.setMezuniyetDurumu(updatedPersonel.getMezuniyetDurumu());
        personel.setMevki(updatedPersonel.getMevki());
        personel.setGorev(updatedPersonel.getGorev());
        personel.setCalisiyormu(updatedPersonel.getCalisiyormu());
        personel.setProfilFoto(updatedPersonel.getProfilFoto());

        Personel updatedPersonelObj = personelRepository.save(personel);


        return PersonelMapper.mapToPersonelDto(updatedPersonelObj);
    }

    @Override
    public void deletePersonel(Long personelId) {

        Personel personel = personelRepository.findById(personelId).orElseThrow(
                ()->new ResourceNotFoundException("Personel is not exist with given id : " + personelId)
        );

        personelRepository.deleteById(personelId);

    }
}
