package com.usal;

import com.google.gson.*;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();
        Persona p = new Persona("Gabriel", "Sobrino");
        String personJSON = gson.toJson(p);
        System.out.println(personJSON);
    }
}