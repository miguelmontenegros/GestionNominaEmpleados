package nomina;

import javax.swing.JOptionPane;

public abstract class Empleado {

    protected String nombre;
    protected String documento;
    protected int edad;
    protected float salarioBase;
    protected CategoriaEmpleado categoria;
    protected float descuentoSalud;
    protected float descuentoPension;

    public Empleado(String nombre, String documento, int edad, float salarioBase, CategoriaEmpleado categoria, float descuentoSalud, float descuentoPension) {
        this.nombre = nombre;
        this.documento = documento;
        this.edad = edad;
        this.salarioBase = salarioBase;
        this.categoria = categoria;
        this.descuentoSalud = descuentoSalud;
        this.descuentoPension = descuentoPension;
    }

    public abstract float calcularSalarioBruto();

    public float calcularBonificacionCategoria() {
        switch (this.categoria) {
            case JUNIOR:
                return this.salarioBase * 0.05f;
            case SEMI_SENIOR:
                return this.salarioBase * 0.10f;
            case SENIOR:
                return this.salarioBase * 0.15f;
            default:
                return 0.0f;
        }
    }

    public float calcularDescuentos() {
        float salarioBruto = calcularSalarioBruto();
        float montoSalud = salarioBruto * (this.descuentoSalud / 100);
        float montoPension = salarioBruto * (this.descuentoPension / 100);
        return montoSalud + montoPension;
    }

    public float calcularSalarioNeto() {
        return calcularSalarioBruto() - calcularDescuentos();
    }

    public ResumenPago generarResumenPago() {
        String tipoEmpleado = this.getClass().getSimpleName();

        return new ResumenPago(
                this.documento,
                this.nombre,
                tipoEmpleado,
                calcularSalarioBruto(),
                calcularDescuentos(),
                calcularSalarioNeto()
        );
    }

    public void mostrarInformacion() {
        String info = "=====================================\n" +
                "Documento: " + this.documento + "\n" +
                "Nombre: " + this.nombre + "\n" +
                "Categoría: " + this.categoria + "\n" +
                "Salario Base: $" + this.salarioBase + "\n" +
                "Salario Bruto: $" + calcularSalarioBruto() + "\n" +
                "Descuentos: $" + calcularDescuentos() + "\n" +
                "Salario Neto: $" + calcularSalarioNeto() + "\n" +
                "=====================================";
        JOptionPane.showMessageDialog(null, info, "Información del Empleado", JOptionPane.INFORMATION_MESSAGE);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public float getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public CategoriaEmpleado getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEmpleado categoria) {
        this.categoria = categoria;
    }

    public float getDescuentoSalud() {
        return descuentoSalud;
    }

    public void setDescuentoSalud(float descuentoSalud) {
        this.descuentoSalud = descuentoSalud;
    }

    public float getDescuentoPension() {
        return descuentoPension;
    }

    public void setDescuentoPension(float descuentoPension) {
        this.descuentoPension = descuentoPension;
    }
}