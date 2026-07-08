package com.universite.reclamation.util;

public enum Statut {

    EN_ATTENTE("En attente"),
    AFFECTEE("Affectée"),
    EN_TRAITEMENT("En traitement"),
    REPONDUE("Réponse envoyée"),
    VALIDEE("Validée"),
    REJETEE("Rejetée"),
    CLOTUREE("Clôturée");

    private final String label;

    Statut(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean estFinal() {
        return this == CLOTUREE || this == REJETEE;
    }
}