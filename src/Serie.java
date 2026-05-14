public class Serie {
    //Atributos
    private String nombreSerie;
    private int numeroTemporadas;
    private boolean disponibilidad;
    private String genero;
    private String creador;

    // Constructor
    // El constructor tiene que tener
    // como modificador en publico

    //Constructor vacio
    public Serie (){

    }

    //Constructor con parametros
    public Serie(String nombreRecibido, int numeroTemporadasRecibido, boolean disponibilidadRecibido, String generoRecibido, String creadorRecibido){
        this.nombreSerie = nombreRecibido; // Reasignando
        this.numeroTemporadas = numeroTemporadasRecibido;
        this.disponibilidad = disponibilidadRecibido;
        this.genero = generoRecibido;
        this.creador = creadorRecibido;
    }

    // Getters, acceder u obtener los valores (atributos)
    // Getter para obtener el nombre de la serie
    public String getNombreSerie(){
        return nombreSerie;
    }

    // Getter para obtener el numero de temporadas
    public int getNumeroTemporadas(){
        return numeroTemporadas;
    }


    // Setters, modifica el valor de un atributo
    // Setter para modificar el nombre de la serie
    public void setNombreSerie(String nuevoNombre){
        this.nombreSerie = nuevoNombre;
    }

    // Setter para modificar la cantidad de numero de temporadas
    public void setNumeroTemporadas(int nuevaCantidadNumeroTemporadas){
        this.numeroTemporadas = nuevaCantidadNumeroTemporadas;
    }
}