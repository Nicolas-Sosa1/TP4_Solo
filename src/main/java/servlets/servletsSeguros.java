package servlets;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidades.Seguros;
import entidades.SegurosDao;
import entidades.TipoSeguros;
import entidades.TipoSegurosDao;


@WebServlet("/servletsSeguros")
public class servletsSeguros extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public servletsSeguros() {
        super();
       
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
        if(request.getParameter("Param")!=null) {
       
        TipoSegurosDao tiposDao = new TipoSegurosDao();
        ArrayList<TipoSeguros> listaTipos = tiposDao.obtenerTipos(); 
        request.setAttribute("listaTipos", listaTipos);

        
        SegurosDao segDao = new SegurosDao();
        ArrayList<Seguros> lista = segDao.obtenerTodosLosSeguros();
        request.setAttribute("listaU", lista);

        request.getRequestDispatcher("/ListarSeguro.jsp").forward(request, response);
        }
        else {
        	
          
            TipoSegurosDao tiposDao = new TipoSegurosDao();
            ArrayList<TipoSeguros> listaTipos = tiposDao.obtenerTipos();
            request.setAttribute("listaTipos", listaTipos);

           
            SegurosDao segDao = new SegurosDao();
            Integer proximoId = segDao.obtenerSiguienteId();
            request.setAttribute("proximoId", proximoId);

           
            request.getRequestDispatcher("/AgregarSeguro.jsp").forward(request, response);
        	
        }

	
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        int filas = 0;
        if (request.getParameter("btnAceptar") != null) {

            Seguros s = new Seguros();
            s.setDescripcion(request.getParameter("descripcion"));
            s.setIdTipo(Integer.parseInt(request.getParameter("tipoSeguro")));
            s.setCostoContratacion(Double.parseDouble(request.getParameter("contratacion")));
            s.setCostoAsegurado(Double.parseDouble(request.getParameter("costoMaximo")));

            SegurosDao segurosDao = new SegurosDao();
            filas = segurosDao.agregarSeguro(s);
        }


		//REQUESTDISPATCHER
		request.setAttribute("cantFilas", filas);
		RequestDispatcher rd = request.getRequestDispatcher("/AgregarSeguro.jsp");
		rd.forward(request, response);
		
		
	}

}
