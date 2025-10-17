package hibernate1.com.test;

import hibernate1.com.entities.Machine;
import hibernate1.com.entities.Salle;
import hibernate1.com.services.MachineService;
import hibernate1.com.services.SalleService;

import java.util.Date;

public class Test {

    public static void main(String[] args) {
        SalleService salleService = new SalleService();
        MachineService machineService = new MachineService();

        // create and insert salles
        Salle salle1 = new Salle("A1");
        Salle salle2 = new Salle("B2");
        Salle salle3 = new Salle("C3");

        salleService.create(salle1);
        salleService.create(salle2);
        salleService.create(salle3);


        // create and insert machines
        Machine machine1 = new Machine("M123", new Date(), salleService.findById(1));
        Machine machine2 = new Machine("M124", new Date(), salleService.findById(2));
        Machine machine3 = new Machine("M125", new Date(), salleService.findById(3));

        machineService.create(machine1);
        machineService.create(machine2);
        machineService.create(machine3);

        // Display all salles and their machines
        for(Salle s : salleService.findAll()) {
            System.out.println("Salle : " + s.getCode());
            for (Machine m : s.getMachines()) {
                System.out.println("  Machine : " + m.getRef());
            }
        }
    }
}
