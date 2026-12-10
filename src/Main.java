public class Main {
    public static void main(String[] args) {
        MiembroDAO dao = new MiembroDAO();

        // 1. Crear
        dao.crearMiembro(new Miembro("Carlos Perez", "Mensual"));

        // 2. Leer
        for (Miembro m : dao.listarMiembros()) {
            System.out.println(m.getId() + " - " + m.getNombre() + " (" + m.getPlan() + ")");
        }

        // 3. Actualizar (ajusta el id según el registro creado)
        dao.actualizarPlan(1, "Trimestral");

        // 4. Eliminar (opcional si quieres dejarlo limpio o probar el borrado)
        // dao.eliminarMiembro(1);
    }
}