package com.example.TPStoreAPI.bo;

public class ResponseCode<T> {
    public String codeReponse;
    public String messageRetour;
    public T donnees;

    public ResponseCode(String codeReponse, String messageRetour) {
        this.codeReponse = codeReponse;
        this.messageRetour = messageRetour;
    }

    public ResponseCode(String codeReponse, String messageRetour, T donnees) {
        this.codeReponse = codeReponse;
        this.messageRetour = messageRetour;
        this.donnees = donnees;
    }
}
