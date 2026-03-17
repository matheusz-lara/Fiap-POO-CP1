package br.com.fiapride.main;

import br.com.fiapride.model.Veiculos;

public class Principal {
public static void main(String[] args) {

Veiculos v1 = new Veiculos();
Veiculos v2 = new Veiculos();

v1.setNomeDono(null);
v1.setNomeDono("Carlos");
v1.setTanqueCapacidade(50);
v1.setPlaca("ABC-1234");
v1.setGasolinaDoCarro(-10);
v1.setGasolinaDoCarro(49);
v1.adicionar(1);


v2.setNomeDono("");
v2.setNomeDono("Rogério");
v2.setTanqueCapacidade(200);
v2.setPlaca("DEF-");
v2.setPlaca("DEF-5678");
v2.setGasolinaDoCarro(20000);
v2.setGasolinaDoCarro(150);
v2.adicionar(1202000);
v2.adicionar(30);

System.out.println(v1.getNomeDono() + " possui um veiculo de placa " + v1.getPlaca() + " com " + v1.getTanqueCapacidade() + " litros de capacidade e " + v1.getGasolinaDoCarro() + " litros de gasolina no tanque!");
System.out.println(v2.getNomeDono() + " possui um veiculo de placa " + v2.getPlaca() + " com " + v2.getTanqueCapacidade() + " litros de capacidade e " + v2.getGasolinaDoCarro() + " litros de gasolina no tanque!");
}
}
