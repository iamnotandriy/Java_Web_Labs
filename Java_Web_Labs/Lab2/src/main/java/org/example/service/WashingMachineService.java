package org.example.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.example.model.WashingMachine;

public class WashingMachineService {

    private static final String FILE_PATH = "/tmp/washing_machines.json";
    private final Gson gson = new Gson();

    public List<WashingMachine> getAll() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (Reader reader = new FileReader(file)) {
            Type listType = new TypeToken<
                ArrayList<WashingMachine>
            >() {}.getType();
            List<WashingMachine> list = gson.fromJson(reader, listType);
            return list != null ? list : new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private void saveAll(List<WashingMachine> machines) {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(machines, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void add(WashingMachine machine) {
        List<WashingMachine> machines = getAll();

        int newId =
            machines.stream().mapToInt(WashingMachine::getId).max().orElse(0) +
            1;
        machine.setId(newId);
        machines.add(machine);
        saveAll(machines);
    }

    public void update(WashingMachine updatedMachine) {
        List<WashingMachine> machines = getAll();
        for (int i = 0; i < machines.size(); i++) {
            if (machines.get(i).getId() == updatedMachine.getId()) {
                machines.set(i, updatedMachine);
                break;
            }
        }
        saveAll(machines);
    }

    public void delete(int id) {
        List<WashingMachine> machines = getAll();
        machines.removeIf(m -> m.getId() == id);
        saveAll(machines);
    }
}
