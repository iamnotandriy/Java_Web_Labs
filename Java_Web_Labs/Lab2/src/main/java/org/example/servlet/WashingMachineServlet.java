package org.example.servlet;

import com.google.gson.Gson;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import org.example.model.WashingMachine;

@WebServlet("/api/washing-machines")
public class WashingMachineServlet extends HttpServlet {

    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        List<WashingMachine> machines = new ArrayList<>();
        machines.add(new WashingMachine(1, "Bosch", "Serie 6", 8, 15500.00));
        machines.add(
            new WashingMachine(2, "LG", "ThinQ Direct Drive", 7, 13999.50)
        );
        machines.add(
            new WashingMachine(3, "Samsung", "EcoBubble", 9, 17200.00)
        );

        Gson gson = new Gson();
        String jsonResponse = gson.toJson(machines);

        PrintWriter out = response.getWriter();
        out.print(jsonResponse);
        out.flush();
    }
}
