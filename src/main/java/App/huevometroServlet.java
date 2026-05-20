package App;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/huevometroServlet")
public class huevometroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        //inicializamos
        if (session.getAttribute("suave") == null) {
            session.setAttribute("suave", new Cronometro("suave", 5 * 60));
        }
        if (session.getAttribute("medio") == null) {
            session.setAttribute("medio", new Cronometro("medio", 8 * 60));
        }
        if (session.getAttribute("duro") == null) {
            session.setAttribute("duro", new Cronometro("duro", 11 * 60));
        }

        //recuperamos
        Cronometro suave = (Cronometro) session.getAttribute("suave");
        Cronometro medio = (Cronometro) session.getAttribute("medio");
        Cronometro duro  = (Cronometro) session.getAttribute("duro");

        // procesamos los parámetros
        String accion = request.getParameter("accion");
        String huevo  = request.getParameter("huevo");

        if (accion != null && huevo != null) {
        	Cronometro t = (Cronometro) session.getAttribute(huevo);
            if (t != null) {
                if (accion.equals("iniciar")) {
                    t.iniciar();
                } else if (accion.equals("resetear")) {
                    t.resetear();
                }
                session.setAttribute(huevo, t);
            }
        }

        // avanza el tiempo 
        if (suave != null) suave.tick();
        if (medio != null) medio.tick();
        if (duro != null)  duro.tick();

        // evitar errores de casteo
        String tSuave = (suave != null) ? suave.getTiempoFormateado() : "5:00";
        String tMedio = (medio != null) ? medio.getTiempoFormateado() : "8:00";
        String tDuro  = (duro != null) ? duro.getTiempoFormateado() : "11:00";

        String cSuave = (suave != null && suave.corriendo) ? "true" : "false";
        String cMedio = (medio != null && medio.corriendo) ? "true" : "false";
        String cDuro  = (duro != null && duro.corriendo) ? "true" : "false";

        // configuramos la respuesta HTTP
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        // construimos el JSON
        out.println("{");
        out.println("  \"suave\": { \"tiempo\": \"" + tSuave + "\", \"corriendo\": " + cSuave + " },");
        out.println("  \"medio\": { \"tiempo\": \"" + tMedio + "\", \"corriendo\": " + cMedio + " },");
        out.println("  \"duro\":  { \"tiempo\": \"" + tDuro  + "\", \"corriendo\": " + cDuro  + " }");
        out.println("}");
    }
}