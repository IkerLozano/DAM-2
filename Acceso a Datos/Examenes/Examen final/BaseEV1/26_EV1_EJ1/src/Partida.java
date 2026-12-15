import java.time.LocalDate;
import java.time.LocalTime;

public class Partida {
    private String idPartida;
    //private LocalDate fecha;
    private LocalTime hora;
    private String jugador;
    private String juego;
    private String genero;
    private String plataforma;
    private int duracionMin;
    private int puntuacion;
    private boolean modoOnline;
    private boolean logroDesbloqueado;

    //constructor
    public Partida(String idPartida, LocalTime hora, String jugador, String juego, String genero, String plataforma, int duracionMin, int puntuacion, boolean modoOnline, boolean logroDesbloqueado) {
        this.idPartida = idPartida;
        this.hora = hora;
        this.jugador = jugador;
        this.juego = juego;
        this.genero = genero;
        this.plataforma = plataforma;
        this.duracionMin = duracionMin;
        this.puntuacion = puntuacion;
        this.modoOnline = modoOnline;
        this.logroDesbloqueado = logroDesbloqueado;
    }

    //getter y setter
    public String getIdPartida() {
        return idPartida;
    }

    public void setIdPartida(String idPartida) {
        this.idPartida = idPartida;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public String getJugador() {
        return jugador;
    }

    public void setJugador(String jugador) {
        this.jugador = jugador;
    }

    public String getJuego() {
        return juego;
    }

    public void setJuego(String juego) {
        this.juego = juego;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public boolean isModoOnline() {
        return modoOnline;
    }

    public void setModoOnline(boolean modoOnline) {
        this.modoOnline = modoOnline;
    }

    public boolean isLogroDesbloqueado() {
        return logroDesbloqueado;
    }

    public void setLogroDesbloqueado(boolean logroDesbloqueado) {
        this.logroDesbloqueado = logroDesbloqueado;
    }


    //ToString
    @Override
    public String toString() {
        return "Partida{" +
                "idPartida='" + idPartida + '\'' +
                ", hora=" + hora +
                ", jugador='" + jugador + '\'' +
                ", juego='" + juego + '\'' +
                ", genero='" + genero + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", duracionMin=" + duracionMin +
                ", puntuacion=" + puntuacion +
                ", modoOnline=" + modoOnline +
                ", logroDesbloqueado=" + logroDesbloqueado +
                '}';
    }
}
	
	