public class Rutina {
    private int idRutina;
    private String nombre;
    private String descripcion;
    private String nivel;
    private boolean activa;
    private int conteoPracticantes;

    public Rutina(int id, String nombre, String descripcion, String nivel) {
        this.idRutina = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.activa = true;
        this.conteoPracticantes = 0;
    }

    public void activar() { this.activa = true; }
    public void desactivar() { this.activa = false; }
    public void incrementarConteo() { conteoPracticantes++; }

    public boolean getEstado() { return activa; }
    public int getConteo() { return conteoPracticantes; }
    public int getId() { return idRutina; }
    public String getNombre() { return nombre; }
}

