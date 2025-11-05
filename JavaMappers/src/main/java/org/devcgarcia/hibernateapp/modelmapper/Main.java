package org.devcgarcia.hibernateapp.modelmapper;


import org.devcgarcia.hibernateapp.modelmapper.dto.PersonCustomDTO;
import org.devcgarcia.hibernateapp.modelmapper.dto.PersonDefaultDTO;
import org.devcgarcia.hibernateapp.modelmapper.entities.Person;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;

public class Main {
    /*  Model Mapper - Defautl */
    public static void main(String[] args) {
      /*  ModelMapper modelMapper = new ModelMapper();

        Person person = new Person(1L, "Santigo", "Perez", "santy@gmail.com", (byte) 25, 'M' );
        System.out.println(person);

        PersonDefaultDTO personDefaultDTO = modelMapper.map(person, PersonDefaultDTO.class );

        System.out.println(personDefaultDTO);
       } */

        ModelMapper modelMapper = new ModelMapper();

        TypeMap<Person, PersonCustomDTO> propertyMapper = modelMapper.createTypeMap(Person.class, PersonCustomDTO.class);
        propertyMapper.addMapping(Person::getId, PersonCustomDTO::setIdDTO);
        propertyMapper.addMapping(Person::getName, PersonCustomDTO::setNameDTO);
        propertyMapper.addMapping(Person::getLastName, PersonCustomDTO::setLastNameDTO);
        propertyMapper.addMapping(Person::getEmail, PersonCustomDTO::setEmailDTO);
        propertyMapper.addMapping(Person::getGender, PersonCustomDTO::setGenderDTO);

        Person person = new Person(1L, "Santigo", "Perez", "santy@gmail.com", (byte) 25, 'M' );
        System.out.println(person);

        PersonCustomDTO personCustomDTO = propertyMapper.map(person);
        System.out.println(personCustomDTO);
    }
}