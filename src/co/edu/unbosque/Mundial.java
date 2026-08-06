package co.edu.unbosque;

public class Mundial {

    private int id;
    private int anio;
    private String pais;
    private String campeon;
    private String subcampeon;
    private String estado;

    // Constructor
    public Mundial(int id, int anio, String pais, String campeon,
                   String subcampeon, String estado) {

        this.id = id;
        this.anio = anio;
        this.pais = pais;
        this.campeon = campeon;
        this.subcampeon = subcampeon;
        this.estado = estado;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getAnio() {
        return anio;
    }

    public String getPais() {
        return pais;
    }

    public String getCampeon() {
        return campeon;
    }

    public String getSubcampeon() {
        return subcampeon;
    }

    public String getEstado() {
        return estado;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setCampeon(String campeon) {
        this.campeon = campeon;
    }

    public void setSubcampeon(String subcampeon) {
        this.subcampeon = subcampeon;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Convierte el objeto al formato que guardaremos en el TXT
    @Override
    public String toString() {
        return id + ";" +
                anio + ";" +
                pais + ";" +
                campeon + ";" +
                subcampeon + ";" +
                estado;
    }
}