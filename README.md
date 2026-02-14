# Ejercicios Prácticos - POO Intermedia

Estos ejercicios te permitirán practicar los conceptos de Programación Orientada a Objetos: constructores, encapsulación, relaciones entre clases y flujos de llamadas.

---

## Ejercicio 1: Sistema de Gestión de Veterinaria

### Enunciado del Problema

Una veterinaria necesita un programa para gestionar las mascotas que atienden, los servicios que ofrecen y los veterinarios que trabajan ahí. La información que se registra es la siguiente:

**Mascotas:** Nombre, especie (perro, gato, etc.), edad y peso. Cada mascota tiene un dueño asociado.

**Dueños:** Nombre, RFC y teléfono. Un dueño puede tener varias mascotas.

**Veterinarios:** Nombre, número de empleado, especialidad y años de experiencia.

**Servicios:** Nombre del servicio, precio y duración en minutos.

**Consultas:** Cada consulta es realizada por un veterinario a una mascota, utilizando un servicio específico. Cada consulta tiene una fecha y un costo total.

### Requisitos del Ejercicio

1. **Modela las clases** necesarias con sus atributos y relaciones:
   - Una Mascota **pertenece a** un Dueño (asociación)
   - Un Veterinario **realiza** Consultas (asociación)
   - Una Mascota **recibe** Consultas (asociación)
   - Una Consulta **incluye** un Servicio (dependencia)

2. **Identifica el tipo de relación** entre cada par de clases y justifícalo.

3. **Crea el diagrama de secuencia** que muestre cómo se crea una consulta.

4. **Implementa las clases** en Java con:
   - Constructor por defecto
   - Constructor con parámetros
   - Constructor de copia
   - Getters y setters
   - Métodos funcionales necesarios

5. **Crea un programa** donde se demuestre la creación de objetos.

### Ejemplo de Salida Esperada

```
=== Datos de la Mascota ===
Nombre: Max
Especie: Perro
Edad: 3 años
Peso: 15.5 kg
Dueño: Juan Pérez

=== Datos del Veterinario ===
Nombre: Dra. García
Especialidad: Medicina General
Experiencia: 5 años

=== Consulta Realizada ===
Fecha: 2024-01-15
Servicio: Vacunación
Costo: $350.00
```

---

**codigo**

```java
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

```

**salida**

![](Imagen1.png)
![](Imagen2.png)

![](Imagen3.png)

---
# Actividad 4

**Objetivo**
En esta actividad, diseñarás y desarrollarás un programa para control escolar, el cual debe incluir clases para manejo de alumnos, profesores y materias que se relacionen entre sí.

**Instrucciones**
1. Lee detenidamente el siguiente caso práctico:

En una escuela, los directivos necesitan crear un programa para control escolar que permita manejar profesores, alumnos, cursos y materias. Los datos que se registran para cada caso son los siguientes:
 - Profesores. Nombre, número de nómina, sueldo por hora y materia que imparten. Un profesor solo puede impartir una materia, pero puede darse de alta antes de tener una ya asignada; además, el sueldo semanal de cada docente depende del número de horas que imparte su materia, así como de su sueldo por hora.
- Alumnos. Matrícula, nombre, edad y el curso en el que está inscrito.
- Materias y cursos. Las materias cuentan con nombre, clave, número de créditos que amparan y cantidad de horas semanales que se imparten. Por su parte, cada curso tiene un nombre y está formado siempre por tres materias, cuyos créditos se suman para obtener el del curso que integran.

3. Aplica el modelado de abstracciones para diseñar la estructura de clases que debe tener el programa del caso planteado. En esta ocasión, considera que se deben tener ciertas clases con sus respectivas especificaciones: un alumno tiene un curso, un profesor imparte una materia y un curso está compuesto por tres de ellas.
4. Crea el diagrama de secuencia para la estructura que diseñaste.
Describe el tipo de relación que existe entre las diferentes clases: composición, agregación o dependencia.
5. Crea un programa en Java que implemente la estructura de clases que diseñaste.
6. Para cada clase, incluye un constructor por defecto, un constructor con parámetros y un constructor de copia; además, procura incorporar los métodos getters, setters y funcionales que consideres necesarios para la estructura que diseñaste.
7. Construye un programa donde se creen objetos con las clases diseñadas.

**codigo :)**
```java
import java.util.ArrayList;
import java.util.Scanner;

public class Actividad4 {
    static class Materia {

        private String nombre;
        private String clave;
        private int creditos;
        private int horasSemanales;

        public Materia() {
        }

        public Materia(String nombre, String clave, int creditos, int horasSemanales) {
            this.nombre = nombre;
            this.clave = clave;
            this.creditos = creditos;
            this.horasSemanales = horasSemanales;
        }

        public Materia(Materia m) {
            setNombre(nombre);
            setClave(clave);
            setCreditos(creditos);
            setHorasSemanales(horasSemanales);
        }

        public String getNombre() {
            return nombre;
        }

        public String getClave() {
            return clave;
        }

        public int getCreditos() {
            return creditos;
        }

        public int getHorasSemanales() {
            return horasSemanales;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setClave(String clave) {
            this.clave = clave;
        }

        public void setCreditos(int creditos) {
            this.creditos = creditos;
        }

        public void setHorasSemanales(int horasSemanales) {
            this.horasSemanales = horasSemanales;
        }
    }

    static class Curso {

        private String nombre;
        private Materia materia1;
        private Materia materia2;
        private Materia materia3;

        public Curso() {
        }

        public Curso(String nombre, Materia m1, Materia m2, Materia m3) {
            this.nombre = nombre;
            this.materia1 = m1;
            this.materia2 = m2;
            this.materia3 = m3;
        }

        public Curso(Curso c) {
            setNombre(nombre);
            setMateria1(materia1);
            setMateria2(materia2);
            setMateria3(materia3);
        }

        public String getNombre() {
            return nombre;
        }

        public Materia getMateria1() {
            return materia1;
        }

        public Materia getMateria2() {
            return materia2;
        }

        public Materia getMateria3() {
            return materia3;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setMateria1(Materia materia1) {
            this.materia1 = materia1;
        }

        public void setMateria2(Materia materia2) {
            this.materia2 = materia2;
        }

        public void setMateria3(Materia materia3) {
            this.materia3 = materia3;
        }

        public int calcularCreditosTotales() {
            return materia1.getCreditos() +
                    materia2.getCreditos() +
                    materia3.getCreditos();
        }
    }

    static class Profesor {

        private String nombre;
        private String nomina;
        private double sueldoHora;
        private Materia materia; // puede ser null

        public Profesor() {
        }

        public Profesor(String nombre, String nomina, double sueldoHora) {
            this.nombre = nombre;
            this.nomina = nomina;
            this.sueldoHora = sueldoHora;
        }

        public Profesor(Profesor p) {
            this.nombre = p.nombre;
            this.nomina = p.nomina;
            this.sueldoHora = p.sueldoHora;
            this.materia = p.materia;
        }

        public String getNombre() {
            return nombre;
        }

        public String getNomina() {
            return nomina;
        }

        public double getSueldoHora() {
            return sueldoHora;
        }

        public Materia getMateria() {
            return materia;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setNomina(String nomina) {
            this.nomina = nomina;
        }

        public void setSueldoHora(double sueldoHora) {
            this.sueldoHora = sueldoHora;
        }

        public void setMateria(Materia materia) {
            this.materia = materia;
        }

        public void asignarMateria(Materia materia) {
            this.materia = materia;
        }

        public double calcularSueldoSemanal() {
            if (materia == null) {
                return 0;
            }
            return sueldoHora * materia.getHorasSemanales();
        }
    }

    static class Alumno {

        private String matricula;
        private String nombre;
        private int edad;
        private Curso curso;

        public Alumno() {
        }

        public Alumno(String matricula, String nombre, int edad, Curso curso) {
            this.matricula = matricula;
            this.nombre = nombre;
            this.edad = edad;
            this.curso = curso;
        }

        public Alumno(Alumno a) {
            this.matricula = a.matricula;
            this.nombre = a.nombre;
            this.edad = a.edad;
            this.curso = a.curso;
        }

        public String getMatricula() {
            return matricula;
        }

        public String getNombre() {
            return nombre;
        }

        public int getEdad() {
            return edad;
        }

        public Curso getCurso() {
            return curso;
        }

        public void setMatricula(String matricula) {
            this.matricula = matricula;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setEdad(int edad) {
            this.edad = edad;
        }

        public void setCurso(Curso curso) {
            this.curso = curso;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Materia> materias = new ArrayList<>();
        ArrayList<Curso> cursos = new ArrayList<>();
        ArrayList<Alumno> alumnos = new ArrayList<>();
        ArrayList<Profesor> profesores = new ArrayList<>();

        while (true) {

            System.out.println("\n=== CONTROL ESCOLAR ===");
            System.out.println("1- Agregar Materia");
            System.out.println("2- Crear Curso");
            System.out.println("3- Agregar Alumno");
            System.out.println("4- Agregar Profesor");
            System.out.println("5- Asignar Materia a Profesor");
            System.out.println("6- Ver Alumnos");
            System.out.println("7- Ver Profesores");


            System.out.print("Opción: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    System.out.println("====================");
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine();

                    System.out.print("Clave: ");
                    String clave = sc.nextLine();

                    System.out.print("Créditos: ");
                    int cred = sc.nextInt();

                    System.out.print("Horas semanales: ");
                    int horas = sc.nextInt();
                    sc.nextLine();

                    materias.add(new Materia(nom, clave, cred, horas));
                    System.out.println("Materia agregada.");
                    System.out.println("====================");
                    break;

                case 2:

                    System.out.println("====================");
                    if (materias.size() < 3) {
                        System.out.println("Necesitas al menos 3 materias.");
                        break;
                    }

                    System.out.print("Nombre del curso: ");
                    String nombreCurso = sc.nextLine();

                    for (int i = 0; i < materias.size(); i++) {
                        System.out.println((i + 1) + " - " + materias.get(i).getNombre());
                    }

                    System.out.print("Selecciona materia 1: ");
                    Materia m1 = materias.get(sc.nextInt() - 1);

                    System.out.print("Selecciona materia 2: ");
                    Materia m2 = materias.get(sc.nextInt() - 1);

                    System.out.print("Selecciona materia 3: ");
                    Materia m3 = materias.get(sc.nextInt() - 1);
                    sc.nextLine();

                    cursos.add(new Curso(nombreCurso, m1, m2, m3));
                    System.out.println("Curso creado.");
                    System.out.println("====================");
                    break;

                case 3:
                    System.out.println("====================");

                    if (cursos.isEmpty()) {
                        System.out.println("Primero crea un curso.");
                        break;
                    }

                    System.out.print("Matrícula: ");
                    String mat = sc.nextLine();

                    System.out.print("Nombre: ");
                    String nomAl = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < cursos.size(); i++) {
                        System.out.println((i + 1) + " - " + cursos.get(i).getNombre());
                    }

                    System.out.print("Selecciona curso: ");
                    Curso cursoSel = cursos.get(sc.nextInt() - 1);
                    sc.nextLine();

                    alumnos.add(new Alumno(mat, nomAl, edad, cursoSel));
                    System.out.println("Alumno agregado.");
                    System.out.println("====================");
                    break;

                case 4:

                    System.out.println("====================");
                    System.out.print("Nombre: ");
                    String nomProf = sc.nextLine();

                    System.out.print("Nómina: ");
                    String nomina = sc.nextLine();

                    System.out.print("Sueldo por hora: ");
                    double sueldo = sc.nextDouble();
                    sc.nextLine();

                    profesores.add(new Profesor(nomProf, nomina, sueldo));
                    System.out.println("Profesor agregado.");
                    System.out.println("====================");
                    break;

                case 5:

                    System.out.println("====================");
                    if (profesores.isEmpty() || materias.isEmpty()) {
                        System.out.println("Necesitas profesores y materias.");
                        break;
                    }

                    for (int i = 0; i < profesores.size(); i++) {
                        System.out.println((i + 1) + " - " + profesores.get(i).getNombre());
                    }

                    System.out.print("Selecciona profesor: ");
                    Profesor profSel = profesores.get(sc.nextInt() - 1);

                    for (int i = 0; i < materias.size(); i++) {
                        System.out.println((i + 1) + " - " + materias.get(i).getNombre());
                    }

                    System.out.print("Selecciona materia: ");
                    Materia matSel = materias.get(sc.nextInt() - 1);
                    sc.nextLine();

                    profSel.asignarMateria(matSel);
                    System.out.println("Materia asignada.");
                    System.out.println("====================");
                    break;

                case 6:

                    System.out.println("====================");
                    for (Alumno a : alumnos) {
                        System.out.println("Alumno: " + a.getNombre());
                        System.out.println("Curso: " + a.getCurso().getNombre());
                        System.out.println("Créditos del curso: " +
                                a.getCurso().calcularCreditosTotales());
                        System.out.println();
                    }
                    System.out.println("====================");
                    break;

                case 7:

                    System.out.println("====================");
                    for (Profesor p : profesores) {
                        System.out.println("Profesor: " + p.getNombre());
                        System.out.println("Sueldo semanal: $" +
                                p.calcularSueldoSemanal());
                        System.out.println();
                    }
                    System.out.println("====================");
                    break;

                default:

                    sc.close();
                    break;

            }
        }
    }

}

```

**salida**

Agregamos 3 materias, en este caso sería, matemáticas, física y ciencias.

![](AImagen1.png)

---
Después de eso creamos el curso.

![](AImagen2.png)

---
Creamos el profesor y el alumno.

![](AImagen3.png)

---

Asignamos materias a cada profesor

![](AImagen4.png)

---

Vemos la información del alumno

![](AImagen5.png)