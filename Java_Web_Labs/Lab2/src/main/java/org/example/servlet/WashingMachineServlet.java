package org.example.servlet;

import com.google.gson.Gson;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import org.example.model.WashingMachine;
import org.example.service.WashingMachineService;

@WebServlet("/api/washing-machines")
public class WashingMachineServlet extends HttpServlet {

    private final WashingMachineService service = new WashingMachineService();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        setupResponse(response);
        List<WashingMachine> machines = service.getAll();

        PrintWriter out = response.getWriter();
        out.print(gson.toJson(machines));
        out.flush();
    }

    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        setupResponse(response);

        BufferedReader reader = request.getReader();
        WashingMachine newMachine = gson.fromJson(reader, WashingMachine.class);

        service.add(newMachine);

        response.setStatus(HttpServletResponse.SC_CREATED);
        response.getWriter().print("{\"message\": \"Машинку успішно додано\"}");
    }

    @Override
    protected void doPut(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        setupResponse(response);

        BufferedReader reader = request.getReader();
        WashingMachine updatedMachine = gson.fromJson(
            reader,
            WashingMachine.class
        );

        service.update(updatedMachine);

        response.getWriter().print("{\"message\": \"Дані успішно оновлено\"}");
    }

    @Override
    protected void doDelete(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        setupResponse(response);

        String idParam = request.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            service.delete(id);
            response
                .getWriter()
                .print("{\"message\": \"Машинку успішно видалено\"}");
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response
                .getWriter()
                .print("{\"error\": \"Не вказано ID для видалення\"}");
        }
    }

    private void setupResponse(HttpServletResponse response) {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
    }
}
