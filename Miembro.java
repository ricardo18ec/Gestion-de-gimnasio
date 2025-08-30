import java.util.ArrayList;

public class Miembro {
    private int idMiembro;
    private String nombre;
    private int edad;
    private String membresia;
    private Entrenador entrenador;
    private ArrayList<Rutina> rutinas;

    public Miembro(int id, String nombre, int edad, String membresia) {
        this.idMiembro = id;
        this.nombre = nombre;
        this.edad = edad;
        this.membresia = membresia;
        this.rutinas = new ArrayList<>();
    }

    public void asignarEntrenador(Entrenador e) {
        this.entrenador = e;
        if (e != null) {
            e.agregarMiembro(this);
        }
    }

    public void agregarRutina(Rutina r) {
        rutinas.add(r);
        r.incrementarConteo();
    }

    public ArrayList<Rutina> getRutinas() {
        return rutinas;
    }

    public int getId() { return idMiembro; }
    public String getNombre() { return nombre; }
    public Entrenador getEntrenador() { return entrenador; }
}

