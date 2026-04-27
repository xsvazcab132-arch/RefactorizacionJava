package original;

public class Refactorizado {

    private String nombreCliente;
    private String direccion;
    private String producto;
    private int cantidad;
    private double precioUnitario;
    private boolean enviado;

    public Refactorizado(String nombreCliente, String direccion, String producto, int cantidad, double precioUnitario, boolean enviado) {
        this.setNombreCliente(nombreCliente);
        this.setDireccion(direccion);
        this.setProducto(producto);
        this.setCantidad(cantidad);
        this.setPrecioUnitario(precioUnitario);
        this.setEnviado(enviado);
    }

    public void mostrarPedido() {
        System.out.println("Cliente: " + getNombreCliente());
        System.out.println("Dirección: " + getDireccion());
        System.out.println("Producto: " + getProducto());
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Precio unitario: " + getPrecioUnitario());
        System.out.println("Enviado: " + isEnviado());
    }

    public double calcularTotal() {
        double total = getCantidad() * getPrecioUnitario();

        if (getCantidad() > 10) {
            total = total - (total * 0.1);
        }

        if (total > 200) {
            total = total - 20;
        }

        return total;
    }

    public void procesarPedido() {
        if (isEnviado()) {
            System.out.println("El pedido ya fue enviado");
        } else {
            if (getCantidad() <= 0) {
                System.out.println("Cantidad no válida");
            } else {
                if (getPrecioUnitario() <= 0) {
                    System.out.println("Precio no válido");
                } else {
                    confirmarProcesamiento();
                }
            }
        }
    }

	private void confirmarProcesamiento() {
		System.out.println("Procesando pedido...");
		System.out.println("Total: " + calcularTotal());
		setEnviado(true);
	}

	public boolean isEnviado() {
		return enviado;
	}

	public void setEnviado(boolean enviado) {
		this.enviado = enviado;
	}

	public double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
}