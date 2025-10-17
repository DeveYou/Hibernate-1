package hibernate1.com;

import hibernate1.com.entities.Salle;
import hibernate1.com.services.SalleService;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class SalleServiceTest {

    private SalleService salleService;
    private Salle salle;

    @Before
    public void setUp() {
        salleService = new SalleService();
        salle = new Salle();
        salle.setCode("A101");

        // create and persist the salle before each test
        salleService.create(salle);
    }

    @After
    public void tearDown() {
        // delete the salle after each test
        Salle foundSalle = salleService.findById(salle.getId());
        if (foundSalle != null)
            salleService.delete(salle);
    }

    @Test
    public void testCreateSalle() {
        assertNotNull("Salle should be created and have an ID", salle.getId());
    }

    @Test
    public void testUpdateSalle() {
        salle.setCode("B202");
        boolean result = salleService.update(salle);
        assertTrue("Salle should be updated successfully", result);

        Salle updatedSalle = salleService.findById(salle.getId());
        assertEquals("Updated salle code should match", "B202", updatedSalle.getCode());
    }

    @Test
    public void testDeleteSalle() {
        boolean result = salleService.delete(salle);
        assertTrue("Salle should be deleted successfully", result);

        Salle deletedSalle = salleService.findById(salle.getId());
        assertNull("Deleted salle should not be found", deletedSalle);
    }

    @Test
    public void testFindSalleById() {
        Salle foundSalle = salleService.findById(salle.getId());
        assertNotNull("Salle should be found by ID", foundSalle);
        assertEquals("Found salle code should match", salle.getCode(), foundSalle.getCode());
    }

    @Test
    public void testFindAll() {
        List<Salle> salles = salleService.findAll();
        assertNotNull("List of salles should not be null", salles);
        assertTrue("List of salles should contain at least one salle", salles.size() >= 1);
    }

}
