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
