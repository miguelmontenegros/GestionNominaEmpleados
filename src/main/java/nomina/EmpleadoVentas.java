package nomina;

public class EmpleadoVentas extends Empleado {

    private float totalVentas;
    private float porcentajeComision;

    public EmpleadoVentas(String nombre, String documento, int edad, float salarioBase,
                          CategoriaEmpleado categoria, float descuentoSalud, float descuentoPension,
                          float totalVentas, float porcentajeComision) {
        super(nombre, documento, edad, salarioBase, categoria, descuentoSalud, descuentoPension);
        this.totalVentas = totalVentas;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public float calcularSalarioBruto() {

        float comision = (this.totalVentas * this.porcentajeComision) / 100;


        return this.salarioBase + calcularBonificacionCategoria() + comision;
    }

    public float getTotalVentas() { return totalVentas; }
    public void setTotalVentas(float totalVentas) { this.totalVentas = totalVentas; }

    public float getPorcentajeComision() { return porcentajeComision; }
    public void setPorcentajeComision(float porcentajeComision) { this.porcentajeComision = porcentajeComision; }
}