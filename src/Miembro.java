public class Miembro {
    private int id;
    private String nombre;
    private String plan;

    public Miembro(int id, String nombre, String plan) {
        this.id = id;
        this.nombre = nombre;
        this.plan = plan;
    }

    public Miembro(String nombre, String plan) {
        this.nombre = nombre;
        this.plan = plan;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPlan() { return plan; }
}