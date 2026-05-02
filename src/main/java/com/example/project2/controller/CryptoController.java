package com.example.project2.controller;

import com.example.project2.model.Crypto;
import com.example.project2.service.CryptoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CryptoController {

    private final CryptoService cryptoService;

    public CryptoController(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }

    @PostMapping("/cryptos")
    public Crypto addCrypto(@RequestBody Crypto crypto) {
        return cryptoService.addCrypto(crypto);
    }

    @GetMapping("/cryptos")
    public List<Crypto> getAllCryptos(@RequestParam(required = false) String sort) {
        return cryptoService.getAllCryptos(sort);
    }

    @GetMapping("/cryptos/{id}")
    public Crypto getCryptoById(@PathVariable Integer id) {
        return cryptoService.getCryptoById(id);
    }

    @PutMapping("/cryptos/{id}")
    public Crypto updateCrypto(@PathVariable Integer id, @RequestBody Crypto updatedCrypto) {
        return cryptoService.updateCrypto(id, updatedCrypto);
    }

    @GetMapping("/portfolio-value")
    public Double getPortfolioValue() {
        return cryptoService.getPortfolioValue();
    }
}