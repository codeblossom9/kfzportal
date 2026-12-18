package de.kfzportal.tarif;

public enum Deckung {
    /** Pflicht: zahlt Schäden, die man anderen verursacht. */
    HAFTPFLICHT,
    /** Dazu Diebstahl, Glasbruch, Sturm und Wildunfall. */
    TEILKASKO,
    /** Dazu Schäden am eigenen Auto, auch selbst verursacht. */
    VOLLKASKO
}