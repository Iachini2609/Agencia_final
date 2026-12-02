package Modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class Horarios {

    private int id;
    private int empleadoId;
    private LocalDate fecha;
    private String turno;
    private LocalTime horaEntrada;
    private LocalTime horaSalida;
    private boolean feriado;
    private String observaciones;

    public Horarios() {
        this.observaciones = "";
    }

    public Horarios(int empleadoId, LocalDate fecha, String turno, LocalTime horaEntrada, LocalTime horaSalida, boolean feriado) {
        this(empleadoId, fecha, turno, horaEntrada, horaSalida, feriado, "");
    }

    public Horarios(int empleadoId, LocalDate fecha, String turno, LocalTime horaEntrada, LocalTime horaSalida, boolean feriado, String observaciones) {
        this.empleadoId = empleadoId;
        this.fecha = fecha;
        this.turno = turno;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.feriado = feriado;
        this.observaciones = observaciones != null ? observaciones : "";
    }

    public Horarios(int id, int empleadoId, LocalDate fecha, String turno, LocalTime horaEntrada, LocalTime horaSalida, boolean feriado) {
        this(id, empleadoId, fecha, turno, horaEntrada, horaSalida, feriado, "");
    }

    public Horarios(int id, int empleadoId, LocalDate fecha, String turno, LocalTime horaEntrada, LocalTime horaSalida, boolean feriado, String observaciones) {
        this.id = id;
        this.empleadoId = empleadoId;
        this.fecha = fecha;
        this.turno = turno;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.feriado = feriado;
        this.observaciones = observaciones != null ? observaciones : "";
    }

    public Horarios(int id, int empleadoId, LocalDate fecha, String turno, LocalTime horaEntrada, LocalTime horaSalida) {
        this(id, empleadoId, fecha, turno, horaEntrada, horaSalida, false, "");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEmpleadoId() { return empleadoId; }
    public void setEmpleadoId(int empleadoId) { this.empleadoId = empleadoId; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public LocalTime getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(LocalTime horaEntrada) { this.horaEntrada = horaEntrada; }

    public LocalTime getHoraSalida() { return horaSalida; }
    public void setHoraSalida(LocalTime horaSalida) { this.horaSalida = horaSalida; }

    public boolean isFeriado() { return feriado; }
    public void setFeriado(boolean feriado) { this.feriado = feriado; }

    public String getObservaciones() { return observaciones != null ? observaciones : ""; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones != null ? observaciones : ""; }
}