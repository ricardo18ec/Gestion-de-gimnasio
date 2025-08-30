import java.util.ArrayList;

public class GimnasioGestor {
    private ArrayList<Miembro> miembros;
    private ArrayList<Entrenador> entrenadores;
    private ArrayList<Rutina> rutinas;

    public GimnasioGestor() {
        miembros = new ArrayList<>();
        entrenadores = new ArrayList<>();
        rutinas = new ArrayList<>();
    }

    public void registrarMiembro(Miembro m) { miembros.add(m); }
    public void registrarEntrenador(Entrenador e) { entrenadores.add(e); }
    public void registrarRutina(Rutina r) { rutinas.add(r); }

    public boolean asignarRutinaAMiembro(int idMiembro, int idRutina) {
        Miembro m = buscarMiembroPorId(idMiembro);
        Rutina r = buscarRutinaPorId(idRutina);
        if (m != null && r != null) {
            m.agregarRutina(r);
            return true;
        }
        return false;
    }

    public boolean asignarEntrenadorAMiembro(int idMiembro, int idEntrenador) {
        Miembro m = buscarMiembroPorId(idMiembro);
        Entrenador e = buscarEntrenadorPorId(idEntrenador);
        if (m != null && e != null) {
            m.asignarEntrenador(e);
            return true;
        }
        return false;
    }

    public Rutina rutinaMasPopular() {
        Rutina popular = null;
        int max = -1;
        for (Rutina r : rutinas) {
            if (r.getConteo() > max) {
                max = r.getConteo();
                popular = r;
            }
        }
        return popular;
    }

    public int totalRutinasActivas() {
        int count = 0;
        for (Rutina r : rutinas) {
            if (r.getEstado()) count++;
        }
        return count;
    }

    public Entrenador entrenadorConMasAlumnos() {
        Entrenador top = null;
        int max = -1;
        for (Entrenador e : entrenadores) {
            if (e.getCantidadMiembros() > max) {
                max = e.getCantidadMiembros();
                top = e;
            }
        }
        return top;
    }

    public Miembro buscarMiembroPorId(int id) {
        for (Miembro m : miembros) {
            if (m.getId() == id) return m;
        }
        return null;
    }

    public Entrenador buscarEntrenadorPorId(int id) {
        for (Entrenador e : entrenadores) {
            if (e.getId() == id) return e;
        }
        return null;
    }

    public Rutina buscarRutinaPorId(int id) {
        for (Rutina r : rutinas) {
            if (r.getId() == id) return r;
        }
        return null;
    }
}

