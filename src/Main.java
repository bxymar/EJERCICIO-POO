public class Main {
    public static void main(String[] args) {
        // Primer Objeto Creado
        Serie serie = new Serie("The Walking Dead", 12, false, "Ciencia Ficción", "Pepe");
        // Segundo Objeto Creado
        Serie serie2 = new Serie("The Mentalisttt", 9, true, "Acción", "Juan");

        // Obtenemos y mostramos (Se muestra el valor mediante el System.out.println) el nombre de la serie
        System.out.println("Nombre serie: " +serie2.getNombreSerie());

        // Modificamos el nombre de la serie 2 (The Mentalisttt por The Mentalist)
        serie2.setNombreSerie("The Mentalist");

        // Obtenemos y mostramos nuevamente el valor del nombre de la serie.
        System.out.println("DATOS DE LA SERIE 2:");
        System.out.println("Nombre serie: " +serie2.getNombreSerie());
        System.out.println("Número de Temporadas: " +serie2.getNumeroTemporadas());

        // Obtenemos y mostramos nuevamente el valor del nombre de la serie.
        System.out.println("DATOS DE LA SERIE 1:");
        System.out.println("Nombre serie: " +serie.getNombreSerie());
        System.out.println("Número de Temporadas: " +serie.getNumeroTemporadas());

        // Modificar el numero de temporadas de la serie 1 (The Walking Dead)
        serie.setNumeroTemporadas(13);

        // Obtenemos y mostramos nuevamente el valor del nombre de la serie.
        System.out.println("DATOS DE LA SERIE 1:");
        System.out.println("Nombre serie: " +serie.getNombreSerie());
        System.out.println("Número de Temporadas: " +serie.getNumeroTemporadas());
    }

    public static void cambiarNombre(String nuevoNombre){
        // Logica
    }
}