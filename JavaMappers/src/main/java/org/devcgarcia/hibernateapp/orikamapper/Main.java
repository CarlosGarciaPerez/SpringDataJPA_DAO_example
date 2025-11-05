package org.devcgarcia.hibernateapp.orikamapper;

import ma.glasnost.orika.MapperFacade;
import ma.glasnost.orika.MapperFactory;
import ma.glasnost.orika.impl.DefaultMapperFactory;
import org.devcgarcia.hibernateapp.orikamapper.dto.PersonCustomDTO;
import org.devcgarcia.hibernateapp.orikamapper.dto.PersonDefaultDTO;
import org.devcgarcia.hibernateapp.orikamapper.entities.Person;

public class Main {
    /* Orika Mapper - Default */
   /* public static void main(String[] args) {
        MapperFactory mapperFactory = new DefaultMapperFactory.Builder().build();
        mapperFactory.classMap(Person.class, PersonDefaultDTO.class);

        MapperFacade mapperFacade = mapperFactory.getMapperFacade();

        Person person = new Person(1L, "Santigo", "Perez", "santy@gmail.com", (byte) 25, 'M' );
        System.out.println(person);

        PersonDefaultDTO personDefaultDTO = mapperFacade.map(person, PersonDefaultDTO.class);
        System.out.println(personDefaultDTO);
    } */

    public static void main(String[] args) {
        MapperFactory mapperFactory = new DefaultMapperFactory.Builder().build();
        mapperFactory.classMap(Person.class, PersonCustomDTO.class)
                .field("id", "idDTO")
                .field("name", "nameDTO")
                .field("lastName", "lastNameDTO")
                .field("email", "emailDTO")
                .field("age", "ageDTO")
                .field("gender", "genderDTO")
                .byDefault()
                .register();


        MapperFacade mapperFacade = mapperFactory.getMapperFacade();

        Person person = new Person(1L, "Santigo", "Perez", "santy@gmail.com", (byte) 25, 'M' );
        System.out.println(person);

        PersonCustomDTO personCustomDTO = mapperFacade.map(person, PersonCustomDTO.class);
        System.out.println(personCustomDTO);
    }
}
