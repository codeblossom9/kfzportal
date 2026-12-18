package de.kfzportal.vertrag;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import de.kfzportal.common.IbanPruefung;
import de.kfzportal.tarif.Deckung;
import de.kfzportal.tarif.Fahrerkreis;
import de.kfzportal.tarif.Fahrzeugklasse;
import de.kfzportal.tarif.Regionalklasse;
import de.kfzportal.tarif.SfKlasse;
import de.kfzportal.tarif.TarifAnfrage;
import de.kfzportal.tarif.TarifErgebnis;
import de.kfzportal.tarif.Zahlweise;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "kfz_vertrag")
public class Vertrag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String vertragsnummer;

    @Column(nullable = false, unique = true, length = 7)
    private String evbNummer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private VertragStatus status;

    // Versicherungsnehmer
    @Column(nullable = false, length = 100)
    private String vorname;

    @Column(nullable = false, length = 100)
    private String nachname;

    @Column(nullable = false, length = 200)
    private String email;

    @Column(nullable = false)
    private LocalDate geburtsdatum;

    @Column(length = 12)
    private String kennzeichen;

    // In einem echten System verschlüsselt speichern
    @Column(nullable = false, length = 22)
    private String iban;

    // Tarifmerkmale
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Fahrzeugklasse fahrzeugklasse;

    @Column(nullable = false)
    private int fahrleistungKm;

    @Column(nullable = false, length = 5)
    private String plz;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Fahrerkreis fahrerkreis;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private SfKlasse sfKlasse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Deckung deckung;

    private Integer selbstbeteiligungVk;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Zahlweise zahlweise;

    // Ergebnis der Tarifierung zum Abschlusszeitpunkt
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 2)
    private Regionalklasse regionalklasse;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal jahresbeitrag;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal rate;

    @Column(nullable = false)
    private LocalDate beginn;

    @Column(nullable = false)
    private Instant angelegtAm;

    protected Vertrag() {
        // für JPA
    }

    public Vertrag(String vertragsnummer, String evbNummer, NeuerVertrag anfrage, TarifErgebnis tarif, Instant angelegtAm) {
        TarifAnfrage t = anfrage.tarif();
        Versicherungsnehmer vn = anfrage.versicherungsnehmer();

        this.vertragsnummer = vertragsnummer;
        this.evbNummer = evbNummer;
        this.status = VertragStatus.AKTIV;
        this.vorname = vn.vorname().trim();
        this.nachname = vn.nachname().trim();
        this.email = vn.email().trim();
        this.geburtsdatum = vn.geburtsdatum();
        this.kennzeichen = anfrage.kennzeichen();
        this.iban = IbanPruefung.normalisiere(anfrage.iban());
        this.fahrzeugklasse = t.fahrzeugklasse();
        this.fahrleistungKm = t.fahrleistungKm();
        this.plz = t.plz();
        this.fahrerkreis = t.fahrerkreis();
        this.sfKlasse = t.sfKlasse();
        this.deckung = t.deckung();
        this.selbstbeteiligungVk = t.deckung() == Deckung.VOLLKASKO ? t.selbstbeteiligungVk() : null;
        this.zahlweise = t.zahlweise();
        this.regionalklasse = tarif.regionalklasse();
        this.jahresbeitrag = tarif.jahresbeitrag();
        this.rate = tarif.rate();
        this.beginn = anfrage.beginn();
        this.angelegtAm = angelegtAm;
    }

    public String getVertragsnummer() {
        return vertragsnummer;
    }

    public String getEvbNummer() {
        return evbNummer;
    }

    public VertragStatus getStatus() {
        return status;
    }

    public String getVorname() {
        return vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public String getKennzeichen() {
        return kennzeichen;
    }

    public Fahrzeugklasse getFahrzeugklasse() {
        return fahrzeugklasse;
    }

    public Deckung getDeckung() {
        return deckung;
    }

    public Zahlweise getZahlweise() {
        return zahlweise;
    }

    public BigDecimal getJahresbeitrag() {
        return jahresbeitrag;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public LocalDate getBeginn() {
        return beginn;
    }
}