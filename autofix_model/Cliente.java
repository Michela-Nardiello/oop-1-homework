package autofix_model;

import java.util.Objects;

public class Cliente {

    private String nome;
    private String telefono;

    public Cliente(String nome, String telefono) {
        this.nome = nome;
        this.telefono = telefono;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Cliente cliente = (Cliente) o;
        return Objects.equals(telefono, cliente.telefono);
    }

    public int hashCode() {
        return Objects.hash(telefono);
    }

    public String toString() {
        return "Cliente{nome='" + nome + "', telefono='" + telefono + "'}";
    }
}