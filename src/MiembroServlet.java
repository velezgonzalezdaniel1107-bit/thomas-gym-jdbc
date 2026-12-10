import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/miembros")
public class MiembroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String planFiltro = request.getParameter("plan");

        MiembroDAO dao = new MiembroDAO();
        List<Miembro> todos = dao.listarMiembros();
        List<Miembro> filtrados = new ArrayList<>();

        if (planFiltro != null && !planFiltro.trim().isEmpty()) {
            String buscado = planFiltro.trim().toLowerCase();
            for (Miembro m : todos) {
                if (m.getPlan() != null && m.getPlan().toLowerCase().contains(buscado)) {
                    filtrados.add(m);
                }
            }
        } else {
            filtrados = todos;
        }

        request.setAttribute("miembros", filtrados);
        request.setAttribute("planFiltro", planFiltro);
        request.getRequestDispatcher("/miembros.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nombre = request.getParameter("nombre");
        String plan = request.getParameter("plan");

        if (nombre != null && !nombre.trim().isEmpty() && plan != null && !plan.trim().isEmpty()) {
            Miembro miembro = new Miembro(nombre.trim(), plan.trim());
            MiembroDAO dao = new MiembroDAO();
            dao.crearMiembro(miembro);
        }

        response.sendRedirect("miembros");
    }
}