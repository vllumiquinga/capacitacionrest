package ec.fin.bce.sef.filters;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter("/openapi") // Solo aplica a /openapi
public class CORSFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No se necesita inicialización
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Permite solo solicitudes desde cualquier origen
        res.setHeader("Access-Control-Allow-Origin", "*");
        res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        res.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");

        // Bloquear cabeceras de override
        if (req.getHeader("X-HTTP-Method") != null || req.getHeader("X-HTTP-Method-Override") != null
                || req.getHeader("X-Method-Override") != null || req.getParameter("_method") != null) {
            
            sendJsonError(res, HttpServletResponse.SC_BAD_REQUEST, "Sobreescribir métodos HTTP no está permitidos");            
            return;
        }

        // Preflight request (OPTIONS)
        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
            res.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // No se necesita limpieza
    }

    /** * Método auxiliar para devolver errores en formato JSON */
    private void sendJsonError(HttpServletResponse res, int statusCode, String message) throws IOException {
        res.setStatus(statusCode);
        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
        String jsonError = String.format("{\"esError\":true,\"mensajeError\":\"%s\",\"resultado\":[]}", message);
        res.getWriter().write(jsonError);
        res.getWriter().flush();
    }

}