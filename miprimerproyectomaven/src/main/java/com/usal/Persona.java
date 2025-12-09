package com.usal;
/**
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
public class Persona {
    String nombre;
    String apellidos;

    
    public Persona(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }
    /**
     * 
     * Esto es un metodo tactory que sirve para crear una persona
     * a partir de un string separado por comas
     * 
     * 
     * 
     * @param personaString stirng separado por comas
     * @return retorna una persona o lanza un @IllegalArgumentException
     */
    public static Persona fromCSVString(String personaString){

        String [] trozos = personaString.split(",");

        if(trozos.length !=2){
            throw new IllegalArgumentException("Formato incorrecto de persona en CSV");
        }else{
            return new Persona(personaString,personaString);
        }
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    
}
