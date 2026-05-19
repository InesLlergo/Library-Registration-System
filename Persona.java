public abstract class Persona {
    protected String nombre;
    protected String id;
    private String email;
    private String telefono;

		
    public Persona(String nombre, String id) {
		if (nombre == null || nombre.trim().isEmpty()) {
        throw new IllegalArgumentException("El nombre no puede ser null o vacío");
        }
        if (id == null || id.trim().isEmpty()) {
        throw new IllegalArgumentException("El ID no puede ser null o vacío");
        }
        this.nombre = nombre;
        this.id = id;
        this.email = "usuario@servidor.com";
        this.telefono = "0000000000";
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Formato de email inválido");
        }
        this.email = email;
    }

    public String getNombre() { 
        return nombre; 
    }
    public String getId() { 
        return id; 
    }
    public String getEmail() { 
        return email; 
    }
  
    public String getTelefono() { 
        return telefono; 
    }
    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("\\d{10}")) {
            throw new IllegalArgumentException("El teléfono debe tener 10 dígitos");
        }
        this.telefono = telefono;
    }

    public abstract String obtenerTipo();

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | ID: " + id + "\nTipo: " + obtenerTipo();
    }
}