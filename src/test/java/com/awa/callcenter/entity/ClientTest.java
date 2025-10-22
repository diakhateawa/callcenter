package com.awa.callcenter.entity;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ClientTest {

    @Test
    public void testClientCreation() {
        Client client = new Client(null, "DIAKHATE", "Awa", "772095021", new ArrayList<>());
        assertNull(client.getId());
        assertEquals("DIAKHATE", client.getNom());
        assertEquals("Awa", client.getPrenom());
        assertEquals("772095021", client.getTelephone());
        assertTrue(client.getProblemes().isEmpty());
    }
}