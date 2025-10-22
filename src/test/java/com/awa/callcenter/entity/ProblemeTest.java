package com.awa.callcenter.entity;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ProblemeTest {
    @Test
    public void testProblemeCreation() {
        Client client = new Client(null, "DIA", "Adama", "771463019", new ArrayList<>());
        Probleme probleme = new Probleme(null, "Problème de connexion", "En attente", client);
        assertNull(probleme.getId());
        assertEquals("Problème de connexion", probleme.getDescription());
        assertEquals("En attente", probleme.getStatut());
        assertEquals(client, probleme.getClient());
    }
}