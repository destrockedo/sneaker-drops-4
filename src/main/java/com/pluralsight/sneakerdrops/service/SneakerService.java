package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class SneakerService {

    private List<Sneaker> sneakers;

    public SneakerService() {
        sneakers = new ArrayList<>();

        sneakers.add(new Sneaker(1, "Nike", "Air Max 90", new BigDecimal("130.00"), 2020, false));
        sneakers.add(new Sneaker(2, "Nike", "Air Jordan 1 High", new BigDecimal("180.00"), 2022, false));
        sneakers.add(new Sneaker(3, "Lacoste", "Carnaby", new BigDecimal("100.00"), 2023, false));
        sneakers.add(new Sneaker(4, "New Balance", "990", new BigDecimal("200.00"), 2023, false));
        sneakers.add(new Sneaker(5, "Fila", "Disruptor", new BigDecimal("150.00"), 2024, false));
    }

    public List<Sneaker> getAll() {
        return sneakers;
    }
}