package com.product.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductApplication {



	public static void main(String[] args) {
		SpringApplication.run(ProductApplication.class, args);
	}

}


// TODo
//  - Gelen her request ve response için bir log at
//      - Bu log'u ilk önce console'a sonra elastic implement edip oraya at
//  Prometheus&Grafana implement et hangi katmanda ne kadar zaman geçmiş kaç request gelmiş vs gör.
//  Test'leri yaz,
//  Pipeline'ı yaz test'ler pipeline'da çalışsın uygulama build alsın docker'a push atsın
//  test container kullan
//  glomal Exeption handling yaz
//  timeout set'le db için ve request'ler için
//  service discovery eurokua
//  deployment k8
//  secret managment / vault
//

//Todo
// Get endpoint'ini yaz
// Update endpoint'ini yaz
//  stock düşen endpoint'i yaz
// Ürünü release eden geliştirmeyi yap
// ürünü lock'layan geliştirmeyi yap