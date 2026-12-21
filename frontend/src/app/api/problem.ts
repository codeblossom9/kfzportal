/** Fehlerantwort von Spring nach RFC 9457 (ProblemDetail) */
export interface ProblemAntwort {
  status: number;
  title?: string;
  detail?: string;
  /** Feldname und Meldung, nur bei Validierungsfehlern */
  feldfehler?: Record<string, string>;
}
