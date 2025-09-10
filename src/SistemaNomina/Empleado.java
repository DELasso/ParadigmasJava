public class Empleado {
    private String cedula;
    private String password;
    private double saldo;

    public Empleado(String cedula, String password) {
        this.cedula = cedula;
        this.password = password;
        this.saldo = 0.0;
    }

    public String getCedula() { return cedula; }
    public String getPassword() { return password; }
    public double getSaldo() { return saldo; }

    public void setPassword(String password) {
        this.password = password;
    }

    public void consignar(double cantidad) {
        saldo += cantidad;
    }

    public boolean retirar(double cantidad) {
        if (saldo >= cantidad) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }
}
