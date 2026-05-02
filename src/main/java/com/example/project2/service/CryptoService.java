package com.example.project2.service;

import com.example.project2.model.Crypto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class CryptoService {

    private final List<Crypto> cryptos = new ArrayList<>();

    public Crypto addCrypto(Crypto crypto) {
        for (Crypto existing : cryptos) {
            if (existing.getId().equals(crypto.getId())) {
                throw new RuntimeException("Crypto with ID " + crypto.getId() + " already exists");
            }
        }
        cryptos.add(crypto);
        return crypto;
    }

    public CryptoService() {
        cryptos.add(new Crypto(1, "Bitcoin", "BTC", 65000.0, 1.0));
        cryptos.add(new Crypto(2, "Ethereum", "ETH", 3000.0, 2.0));
    }

    public List<Crypto> getAllCryptos(String sort) {
        List<Crypto> sortedCryptos = new ArrayList<>(cryptos);

        if (sort == null) {
            return sortedCryptos;
        }

        switch (sort.toLowerCase()) {
            case "name":
                sortedCryptos.sort(Comparator.comparing(Crypto::getName));
                break;
            case "price":
                sortedCryptos.sort(Comparator.comparing(Crypto::getPrice));
                break;
            case "quantity":
                sortedCryptos.sort(Comparator.comparing(Crypto::getQuantity));
                break;
        }

        return sortedCryptos;
    }

    public Crypto getCryptoById(Integer id) {
        for (Crypto crypto : cryptos) {
            if (crypto.getId().equals(id)) {
                return crypto;
            }
        }
        throw new RuntimeException("Crypto with ID " + id + " not found");
    }

    public Crypto updateCrypto(Integer id, Crypto updatedCrypto) {
        for (Crypto crypto : cryptos) {
            if (crypto.getId().equals(id)) {
                crypto.setName(updatedCrypto.getName());
                crypto.setSymbol(updatedCrypto.getSymbol());
                crypto.setPrice(updatedCrypto.getPrice());
                crypto.setQuantity(updatedCrypto.getQuantity());
                return crypto;
            }
        }
        throw new RuntimeException("Crypto with ID " + id + " not found");
    }

    public Double getPortfolioValue() {
        double total = 0;
        for (Crypto crypto : cryptos) {
            total += crypto.getPrice() * crypto.getQuantity();
        }
        return total;
    }
}