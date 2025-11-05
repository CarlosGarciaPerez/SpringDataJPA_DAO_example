package org.devcgarcia.hibernateapp.mapstruct;

import org.devcgarcia.hibernateapp.mapstruct.dto.PersonCustomDTO;
import org.devcgarcia.hibernateapp.mapstruct.entities.Person;
import org.devcgarcia.hibernateapp.mapstruct.mapper.PersonMapper;
import org.devcgarcia.hibernateapp.mapstruct.dto.PersonDefaultDTO;


public class Main {
    /* Mapstruct  - default */
    /*
    public static void main(String[] args) {

        Person person = new Person(1L, "Santigo", "Perez", "santy@gmail.com", (byte) 25, 'M' );
        System.out.println(person);

        PersonDefaultDTO personDefaultDTO = PersonMapper.INSTANCE.personToPersonDefaultDTO(person);
        System.out.println(personDefaultDTO);
    }  */
    public static void main(String[] args) {
        Person person = new Person(1L, "Santigo", "Perez", "santy@gmail.com", (byte) 25, 'M' );
        System.out.println(person);

        PersonCustomDTO personCustomDTO =  PersonMapper.INSTANCE.personToPersonCustomDTO(person);
        System.out.println(personCustomDTO);
    }

}
