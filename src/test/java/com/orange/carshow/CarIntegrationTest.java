package com.orange.carshow;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.orange.carshow.controllers.CarController;
import com.orange.carshow.services.CarService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class CarIntegrationTest {
	ObjectMapper mapper = new ObjectMapper();
    private final CarService service ;

    @Test
    void TestGetCars(){
        assertNotNull(service.getCars());
        assertEquals(service.getCars().size(),12);
        assertNotNull(service.getCars().get(0).getModel());
    }
}

