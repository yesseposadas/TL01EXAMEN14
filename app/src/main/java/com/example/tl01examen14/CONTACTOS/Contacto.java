package com.example.tl01examen14.CONTACTOS;

public class Contacto {

    private String pais;
    private String imagenUri;

    public Contacto(int anInt, String string, String string1, String string2, String string3, String string4) {
    }

    public Contacto() {

    }

    public byte[] getPais() {
        return new byte[0];
    }


    public byte[] getNombre() {
        return new byte[0];
    }

    public byte[] getTelefono() {
        return new byte[0];
    }

    public int getNota() {
        return 0;
    }

    public byte[] getImagenUri() {
        return new byte[0];
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setNombre(String trim) {
    }

    public void setTelefono(String trim) {
    }

    public void setNota(String trim) {
    }

    public void setImagenUri(String imagenUri) {
        this.imagenUri = imagenUri;
    }

    public static class contacto {
        private int id;
        private String pais;
        private String nombre;
        private String telefono;
        private String nota;
        private String imagenUri; // guardamos URI de la imagen como texto

        public contacto() {}

        public contacto(int id, String pais, String nombre, String telefono, String nota, String imagenUri) {
            this.id = id;
            this.pais = pais;
            this.nombre = nombre;
            this.telefono = telefono;
            this.nota = nota;
            this.imagenUri = imagenUri;
        }

        // getters y setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getPais() { return pais; }
        public void setPais(String pais) { this.pais = pais; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
        public String getNota() { return nota; }
        public void setNota(String nota) { this.nota = nota; }
        public String getImagenUri() { return imagenUri; }
    }

}
