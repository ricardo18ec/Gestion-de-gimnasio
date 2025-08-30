import java.util.ArrayList;

public class Entrenador {
    private int idEntrenador;
    private String nombre;
    private String especialidad;
    private ArrayList<Miembro> miembrosAsignados;

    public Entrenador(int id, String nombre, String especialidad) {
        this.idEntrenador = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.miembrosAsignados = new ArrayList<>();
    }

    public void agregarMiembro(Miembro m) {
        if (!miembrosAsignados.contains(m)) {
            miembrosAsignados.add(m);
        }
    }

    public int getCantidadMiembros() {
        return miembrosAsignados.size();
    }

    public int getId() { return idEntrenador; }
    public String getNombre() { return nombre; }
}
