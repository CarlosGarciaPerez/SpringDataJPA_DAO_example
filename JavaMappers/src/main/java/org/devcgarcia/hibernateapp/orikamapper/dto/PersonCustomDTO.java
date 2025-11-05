package org.devcgarcia.hibernateapp.orikamapper.dto;

public class PersonCustomDTO {
    private Long idDTO;

    private String nameDTO;

    private String LastNameDTO;

    private String emailDTO;

    private byte ageDTO;

    private Character genderDTO;

    public PersonCustomDTO() {
    }

    public PersonCustomDTO(Long idDTO, String nameDTO, String lastNameDTO, String emailDTO, byte ageDTO, Character genderDTO) {
        this.idDTO = idDTO;
        this.nameDTO = nameDTO;
        LastNameDTO = lastNameDTO;
        this.emailDTO = emailDTO;
        this.ageDTO = ageDTO;
        this.genderDTO = genderDTO;
    }

    public Long getIdDTO() {
        return idDTO;
    }

    public void setIdDTO(Long idDTO) {
        this.idDTO = idDTO;
    }

    public String getNameDTO() {
        return nameDTO;
    }

    public void setNameDTO(String nameDTO) {
        this.nameDTO = nameDTO;
    }

    public String getLastNameDTO() {
        return LastNameDTO;
    }

    public void setLastNameDTO(String lastNameDTO) {
        LastNameDTO = lastNameDTO;
    }

    public String getEmailDTO() {
        return emailDTO;
    }

    public void setEmailDTO(String emailDTO) {
        this.emailDTO = emailDTO;
    }

    public byte getAgeDTO() {
        return ageDTO;
    }

    public void setAgeDTO(byte ageDTO) {
        this.ageDTO = ageDTO;
    }

    public Character getGenderDTO() {
        return genderDTO;
    }

    public void setGenderDTO(Character genderDTO) {
        this.genderDTO = genderDTO;
    }

    @Override
    public String toString() {
        return "PersonCustomDTO{" +
                "idDTO=" + idDTO +
                ", nameDTO='" + nameDTO + '\'' +
                ", LastNameDTO='" + LastNameDTO + '\'' +
                ", emailDTO='" + emailDTO + '\'' +
                ", ageDTO=" + ageDTO +
                ", genderDTO=" + genderDTO +
                '}';
    }
}
