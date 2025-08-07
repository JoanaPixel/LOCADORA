package org.example.model;

import java.time.LocalDate;

public class Aluguel {

    private static int id;
    private static int clienteId;
    private static int filmeId;
    private LocalDate dataAluguel;
    private LocalDate dataDevolucao;

    public Aluguel(int id, int clienteId, int filmeId, LocalDate dataAluguel, LocalDate dataDevolucao) {
        this.id = id;
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.dataAluguel = dataAluguel;
        this.dataDevolucao = dataDevolucao;
    }

    public Aluguel(int id, LocalDate dataAluguel) {
        this.id = id;
        this.dataAluguel = dataAluguel;
    }

    public Aluguel(int clienteId, int filmeId, LocalDate dataAluguel, LocalDate dataDevolucao) {
        this.clienteId = clienteId;
        this.filmeId = filmeId;
        this.dataAluguel = dataAluguel;
        this.dataDevolucao = dataDevolucao;
    }

    public Aluguel(int id, int clienteId, int filmeId, LocalDate dataAluguel) {
    }

    public static int getId() {
        return id;
    }

    public static int getClienteId() {
        return clienteId;
    }

    public static int getFilmeId() {
        return filmeId;
    }

    public LocalDate getDataAluguel() {
        return dataAluguel;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public static void setId(int id) {
        Aluguel.id = id;
    }

    public static void setClienteId(int clienteId) {
        Aluguel.clienteId = clienteId;
    }

    public static void setFilmeId(int filmeId) {
        Aluguel.filmeId = filmeId;
    }

    public void setDataAluguel(LocalDate dataAluguel) {
        this.dataAluguel = dataAluguel;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
}
