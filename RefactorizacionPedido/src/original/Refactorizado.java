package original;

public class Refactorizado {

	private String nombreCliente;

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public boolean isEnviado() {
		return enviado;
	}

	public void setEnviado(boolean enviado) {
		this.enviado = enviado;
	}

	private String direccion;
	private String producto;
	private int cantidad;
	private double precioUnitario;
	private boolean enviado;

	public Refactorizado(String nombreCliente, String direccion, String producto, int cantidad, double precioUnitario,
			boolean enviado) {
		this.nombreCliente = nombreCliente;
		this.direccion = direccion;
		this.producto = producto;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.enviado = enviado;
	}

	public void mostrarPedido() {
		System.out.println("Cliente: " + nombreCliente);
		System.out.println("Dirección: " + direccion);
		System.out.println("Producto: " + producto);
		System.out.println("Cantidad: " + cantidad);
		System.out.println("Precio unitario: " + precioUnitario);
		System.out.println("Enviado: " + enviado);
	}

	public double calcularTotal() {
		double subtotal = cantidad * precioUnitario;
		double total = subtotal;

		if (cantidad > 10) {
			total = total - (total * 0.1);
		}

		if (total > 200) {
			total = total - 20;
		}

		return total;
	}

	public void procesarPedido() {
		if (enviado) {
			System.out.println("El pedido ya fue enviado");
			return;
		}

		if (cantidad <= 0) {
			System.out.println("Cantidad no válida");
			return;
		}

		if (precioUnitario <= 0) {
			System.out.println("Precio no válido");
			return;
		}

		confirmarProcesamiento();
		enviado = true;
	}

	/**
	 * 
	 */
	private void confirmarProcesamiento() {
		extracted();
	}

	/**
	 * 
	 */
	private void extracted() {
		mostrarProcesamiento();
	}

	/**
	 * 
	 */
	private void mostrarProcesamiento() {
		System.out.println("Procesando pedido...");
		System.out.println("Total: " + calcularTotal());
	}
}
