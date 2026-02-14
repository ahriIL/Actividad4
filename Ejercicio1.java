import java.util.*;

public class Ejercicio1 {

    static class pacientes {

        private String nombre;
        private String especie;
        private int edad;
        private double peso;
        private cliente dueño;

        private ArrayList<consulta> consultas;

        public pacientes(String nombre, String especie, int edad, double peso, cliente dueño) {
            setNombre(nombre);
            setEspecie(especie);
            setEdad(edad);
            setPeso(peso);
            setDueño(dueño);
            consultas = new ArrayList<>();
        }

        public pacientes(pacientes p) {
            this.nombre = p.nombre;
            this.especie = p.especie;
            this.edad = p.edad;
            this.peso = p.peso;
            this.dueño = p.dueño;
        }

        public void addConsulta(consulta c) {
            consultas.add(c);
        }

        public ArrayList<consulta> getConsultas() {
            return consultas;
        }

        public String getNombre() {
            return nombre;
        }

        public String getEspecie() {
            return especie;
        }

        public int getEdad() {
            return edad;
        }

        public double getPeso() {
            return peso;
        }

        public cliente getPersona() {
            return dueño;
        }

        public void setNombre(String nombre) {
            if (nombre == null || nombre.trim().isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
                return;
            }
            this.nombre = nombre;
        }

        public void setEspecie(String especie) {
            if (especie == null || especie.trim().isEmpty()) {
                System.out.println("La especie no puede estar vacía.");
                return;
            }
            this.especie = especie;
        }

        public void setEdad(int edad) {
            if (edad < 0) {
                System.out.println("Error: la edad no puede ser negativa.");
                return;
            }
            this.edad = edad;
        }

        public void setPeso(double peso) {
            if (peso < 0) {
                System.out.println("El peso no puede ser negativo.");
                return;
            }
            this.peso = peso;
        }

        public void setDueño(cliente dueño) {
            if (dueño == null) {
                System.out.println("La mascota debe tener un dueño asociado.");
                return;
            }
            this.dueño = dueño;
        }
    }

    static class cliente {

        private String nombre;
        private int RFC;
        private int telefono;

        private ArrayList<pacientes> paciente;

        public cliente() {
            paciente = new ArrayList<>();
        }

        public ArrayList<pacientes> getPacientes() {
            return paciente;
        }

        public cliente(String nombre, int RFC, int telefono) {

            this.nombre = nombre;
            this.RFC = RFC;
            this.telefono = telefono;
            this.paciente = new ArrayList<>();
        }

        public cliente(cliente p) {

            setNombre(nombre);
            setRFC(RFC);
            setTelefono(telefono);
        }

        public void addPaciente(pacientes Paciente) {
            paciente.add(Paciente);
        }

        public String getNombre() {
            return nombre;
        }

        public int getRFC() {
            return RFC;
        }

        public int getTelefono() {
            return telefono;
        }

        public void setNombre(String nombre) {
            if (nombre == null || nombre.trim().isEmpty()) {
                System.out.println("El nombre del dueño no puede estar vacío.");
                return;
            }
            this.nombre = nombre;
        }

        public void setRFC(int RFC) {
            this.RFC = RFC;
        }

        public void setTelefono(int telefono) {
            this.telefono = telefono;
        }

    }

    static class veterinario {
        private String nombre;
        private String especialidad;
        private int añosExp;
        private ArrayList<consulta> consultas = new ArrayList<>();

        public veterinario(String nombre, String especialidad, int añosExp) {
            this.nombre = nombre;

            this.especialidad = especialidad;
            this.añosExp = añosExp;
        }

        public veterinario(veterinario p) {
            setNombre(nombre);

            setEspecialidad(especialidad);
            setAñosEx(añosExp);
        }

        public void addConsulta(consulta c) {
            consultas.add(c);
        }

        public ArrayList<consulta> getConsultas() {
            return consultas;
        }

        public String getNombre() {
            return nombre;
        }

        public String getEspecialidad() {
            return especialidad;
        }

        public int getañosExperiencia() {
            return añosExp;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setEspecialidad(String especialidad) {
            this.especialidad = especialidad;
        }

        public void setAñosEx(int añosExp) {
            this.añosExp = añosExp;
        }

    }

    static class consulta {

        private String nombreServicio;
        private double precio;
        private int duracion;
        private pacientes mascota;
        private veterinario vet;
        private String fecha;
        private double costoTotal;

        public consulta() {
        }

        public consulta(String nombreServicio, double precio, int duracion,
                pacientes mascota, veterinario vet, String fecha) {

            this.nombreServicio = nombreServicio;
            this.precio = precio;
            this.duracion = duracion;

            this.mascota = mascota;
            this.vet = vet;
            this.fecha = fecha;
            this.costoTotal = precio;
        }

        public consulta(consulta c) {
            this.nombreServicio = c.nombreServicio;
            this.precio = c.precio;
            this.duracion = c.duracion;
            this.mascota = c.mascota;
            this.vet = c.vet;
            this.fecha = c.fecha;
            this.costoTotal = c.costoTotal;
        }

        public String getNombreServ() {
            return nombreServicio;
        }

        public double getPrecio() {
            return precio;
        }

        public int getDuracion() {
            return duracion;
        }

        public pacientes getMascota() {
            return mascota;
        }

        public veterinario getVet() {
            return vet;
        }

        public String getFecha() {
            return fecha;
        }

        public double getCostoTotal() {
            return costoTotal;
        }

        public void setNombre(String nombreServicio) {
            this.nombreServicio = nombreServicio;
        }

        public void setPrecio(double precio) {
            this.precio = precio;
            this.costoTotal = precio;
        }

        public void setDuracion(int duracion) {
            this.duracion = duracion;
        }

        public void setMascota(pacientes mascota) {
            this.mascota = mascota;
        }

        public void setVet(veterinario vet) {
            this.vet = vet;
        }

        public void setFecha(String fecha) {
            this.fecha = fecha;
        }
    }

    static class Servicio {

        private String nombre;
        private double precio;
        private int duracion;

        public Servicio() {
        }

        public Servicio(String nombre, double precio, int duracion) {
            this.nombre = nombre;
            this.precio = precio;
            this.duracion = duracion;
        }

        public Servicio(Servicio s) {
            this(s.nombre, s.precio, s.duracion);
        }

        public double getPrecio() {
            return precio;
        }

        public String getNombre() {
            return nombre;
        }
    }

    public static void main(String[] args) {

        ArrayList<cliente> clientes = new ArrayList<>();
        ArrayList<veterinario> veterinarios = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println(" == M E N Ü ==");
            System.out.println("1- Agregar paciente\n" +
                    "2- Historial paciente\n" +
                    "3- Agregar cliente\n" +
                    "4- Información cliente\n" +
                    "5- Agregar Consulta\n" +
                    "6- Ver Consultas \n" +
                    "7- Afgregar veterinario\n" +
                    "8- Ver veterinarios");

            System.out.print("Qué desea hacer?: ");
            int usuario = sc.nextInt();
            sc.nextLine();

            System.out.println();

            switch (usuario) {
                case 1:

                    if (clientes.isEmpty()) {
                        System.out.println("No hay dueños registrados. Primero agrega uno.");
                        System.out.println();
                        break;
                    } else {
                        System.out.println("== Agregar paciente ==");
                        System.out.print("Nombre: ");
                        String n = sc.nextLine();

                        System.out.print("Especie: ");
                        String e = sc.nextLine();

                        System.out.print("Edad: ");
                        int a = sc.nextInt();

                        System.out.print("Peso: ");
                        double p = sc.nextDouble();

                        System.out.println();

                        System.out.println("== Clientes ==");
                        for (int i = 0; i < clientes.size(); i++) {

                            System.out.println((i + 1) + " - " + clientes.get(i).getNombre());
                        }
                        System.out.print("Seleccione el cliente:");
                        int usuario2 = sc.nextInt();
                        sc.nextLine();

                        cliente clienteS = clientes.get(usuario2 - 1);

                        pacientes nuevoPaciente = new pacientes(n, e, a, p, clienteS);
                        clienteS.addPaciente(nuevoPaciente);
                        System.out.println();

                        System.out.println("Paciente agregado correctamente.\n");

                        System.out.println();

                    }
                    break;

                case 2:
                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados.\n");
                        break;
                    }

                    for (int i = 0; i < clientes.size(); i++) {

                        cliente c = clientes.get(i);

                        System.out.println("== Cliente: " + c.getNombre() + " ==");

                        if (c.getPacientes().isEmpty()) {
                            System.out.println("  No tiene pacientes registrados.\n");
                        } else {

                            for (int j = 0; j < c.getPacientes().size(); j++) {

                                pacientes p = c.getPacientes().get(j);

                                System.out.println("  Paciente #" + j);
                                System.out.println("  Nombre: " + p.getNombre());
                                System.out.println("  Especie: " + p.getEspecie());
                                System.out.println("  Edad: " + p.getEdad());
                                System.out.println("  Peso: " + p.getPeso());
                                System.out.println();
                            }
                        }
                    }
                    break;
                case 3:
                    System.out.println(" == Agregar cliente ==");
                    System.out.print("Nombre: ");
                    String nC = sc.nextLine();

                    System.out.print("RFC: ");
                    int rC = sc.nextInt();

                    System.out.print("Teléfono: ");
                    int tC = sc.nextInt();

                    cliente clienteA = new cliente(nC, rC, tC);
                    clientes.add(clienteA);
                    System.out.println();
                    break;

                case 4:
                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados.\n");
                    } else {
                        System.out.println("== Lista de Clientes ==");
                        System.out.println();

                        for (int i = 0; i < clientes.size(); i++) {
                            cliente c = clientes.get(i);

                            System.out.println("== Cliente " + (i + 1) + " ==");
                            System.out.println("Nombre: " + c.getNombre());
                            System.out.println("RFC: " + c.getRFC());
                            System.out.println("Teléfono: " + c.getTelefono());
                            System.out.println();
                        }
                    }
                    break;

                case 5:

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados.\n");
                        break;
                    }

                    if (veterinarios.isEmpty()) {
                        System.out.println("No hay veterinarios registrados.\n");
                        break;
                    }

                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println((i + 1) + " - " + clientes.get(i).getNombre());
                    }
                    System.out.print("Agregue el numero del cliente");
                    
                    int indCliente = sc.nextInt() - 1;
                    sc.nextLine();
                    
                    cliente c = clientes.get(indCliente);
                    
                    if (c.getPacientes().isEmpty()) {
                        System.out.println("Este cliente no tiene pacientes.\n");
                        break;
                    }
                    
                    for (int i = 0; i < c.getPacientes().size(); i++) {
                        System.out.println((i + 1) + " - " + c.getPacientes().get(i).getNombre());
                    }
                    
                    System.out.print("Agregue el número del paciente");
                    int indPaciente = sc.nextInt() - 1;
                    sc.nextLine();
                    
                    pacientes p = c.getPacientes().get(indPaciente);
                    
                    for (int i = 0; i < veterinarios.size(); i++) {
                        System.out.println((i + 1) + " - " + veterinarios.get(i).getNombre());
                    }
                    
                    System.out.print("Agregue el número del veterianrio");
                    int indVet = sc.nextInt() - 1;
                    sc.nextLine();

                    veterinario vetSeleccionado = veterinarios.get(indVet);

                    System.out.print("Nombre del servicio: ");
                    String ns = sc.nextLine();

                    System.out.print("Precio: ");
                    double pr = sc.nextDouble();

                    System.out.print("Duración: ");
                    int dr = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Fecha: ");
                    String fecha = sc.nextLine();

                    consulta nueva = new consulta(ns, pr, dr, p, vetSeleccionado, fecha);

                    p.addConsulta(nueva);
                    vetSeleccionado.addConsulta(nueva);

                    System.out.println("Consulta agregada correctamente.\n");
                    break;

                case 6:

                    if (clientes.isEmpty()) {
                        System.out.println("No hay clientes registrados.\n");
                        break;
                    }

                    System.out.println("== Ver Consultas ==");

                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println((i + 1) + " - " + clientes.get(i).getNombre());
                    }

                    System.out.print("Seleccione el cliente: ");
                    int indCliente2 = sc.nextInt() - 1;
                    sc.nextLine();

                    cliente c2 = clientes.get(indCliente2);

                    if (c2.getPacientes().isEmpty()) {
                        System.out.println("Este cliente no tiene pacientes.\n");
                        break;
                    }

                    for (int i = 0; i < c2.getPacientes().size(); i++) {
                        System.out.println((i + 1) + " - " + c2.getPacientes().get(i).getNombre());
                    }

                    System.out.print("Seleccione el paciente: ");
                    int indPaciente2 = sc.nextInt() - 1;
                    sc.nextLine();

                    pacientes p2 = c2.getPacientes().get(indPaciente2);

                    if (p2.getConsultas().isEmpty()) {
                        System.out.println("Este paciente no tiene consultas registradas.\n");
                        break;
                    }

                    System.out.println("\n== Consultas de " + p2.getNombre() + " ==");

                    for (int i = 0; i < p2.getConsultas().size(); i++) {

                        consulta con = p2.getConsultas().get(i);

                        System.out.println("Consulta " + (i + 1));
                        System.out.println("Servicio: " + con.getNombreServ());
                        System.out.println("Precio: $" + con.getPrecio());
                        System.out.println("Duración: " + con.getDuracion() + " minutos");
                        System.out.println();
                    }

                    break;

                case 7:

                    System.out.println("== Agregar Veterinario ==");

                    System.out.print("Nombre: ");
                    String nv = sc.nextLine();

                    System.out.print("Especialidad: ");
                    String esp = sc.nextLine();

                    System.out.print("Años de experiencia: ");
                    int exp = sc.nextInt();
                    sc.nextLine();

                    veterinario nuevoVet = new veterinario(nv, esp, exp);
                    veterinarios.add(nuevoVet);

                    System.out.println("Veterinario agregado correctamente.\n");
                    break;
                case 8:

                    if (veterinarios.isEmpty()) {
                        System.out.println("No hay veterinarios registrados.\n");
                        break;
                    }

                    System.out.println("== Lista de Veterinarios ==");

                    for (int i = 0; i < veterinarios.size(); i++) {

                        veterinario v = veterinarios.get(i);

                        System.out.println("Veterinario " + (i + 1));
                        System.out.println("Nombre: " + v.getNombre());
                        System.out.println("Especialidad: " + v.getEspecialidad());
                        System.out.println("Experiencia: " + v.getañosExperiencia() + " años");
                        System.out.println();
                    }

                    break;

                default:
                    sc.close();
                    break;
            }

        }
    }

}
