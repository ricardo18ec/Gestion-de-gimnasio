public class Reporte {
    private Rutina rutinaPopular;
    private int totalRutinasActivas;
    private Entrenador entrenadorTop;

    public Reporte(Rutina r, int total, Entrenador e) {
        this.rutinaPopular = r;
        this.totalRutinasActivas = total;
        this.entrenadorTop = e;
    }

    public String generarReporteGeneral() {
        return "Rutina más popular: " + 
            (rutinaPopular != null ? rutinaPopular.getNombre() : "Ninguna") +
            "\nTotal de rutinas activas: " + totalRutinasActivas +
            "\nEntrenador con más alumnos: " + 
            (entrenadorTop != null ? entrenadorTop.getNombre() : "Ninguno");
    }
}

