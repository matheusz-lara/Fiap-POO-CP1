package br.com.fiapride.model;

public class Veiculos {

public String nomeDono;
public String placa;
public double gasolinaDoCarro;
public double tanqueCapacidade;

public void adicionar(double volumeGasolina) {
	if ((volumeGasolina + this.gasolinaDoCarro) <= this.tanqueCapacidade) {
		this.gasolinaDoCarro += volumeGasolina;
		System.out.println("Você adicionou " + volumeGasolina + " litro(s) de gasolina. Você possui " + this.gasolinaDoCarro + " litro(s).");
	} else {
		System.out.println("Não foi possível adicionar " + volumeGasolina + " litro(s) de gasolina ao taque do carro");
		
};
}

public void gastar(double volumeGasolina) {
	if (this.gasolinaDoCarro > 0 && volumeGasolina <= this.gasolinaDoCarro) {
		gasolinaDoCarro = gasolinaDoCarro - volumeGasolina;
		System.out.println("Você agora possui " + this.gasolinaDoCarro);
	}
}

public double getTanqueCapacidade() {
	return tanqueCapacidade;
}

public void setTanqueCapacidade(double tanqueDoCarro) {
	if (tanqueDoCarro > 0) {
		this.tanqueCapacidade = tanqueDoCarro;
		System.out.println("Seu tanque possui a capacidade de " + tanqueDoCarro + " litros");
	} else {
		System.out.println("Valor do tanque inválido");
	}
}

public String getNomeDono() {
	return nomeDono;
}

public void setNomeDono(String nomeDono) {
	if (nomeDono != null && !nomeDono.isBlank()) {
		this.nomeDono = nomeDono;
	} else {
		System.out.println("Nome inválido!");
	}

}

public String getPlaca() {
	return placa;
}

public void setPlaca(String placa) {
	if ((placa != null && !placa.isBlank()) && placa.length() <= 8) {
		this.placa = placa;
	} else {
		System.out.println("Placa inválida!");
	}
	this.placa = placa;
}

public double getGasolinaDoCarro() {
	return gasolinaDoCarro;
}

public void setGasolinaDoCarro(double gasolinaDoCarro) {
	if ((gasolinaDoCarro <= tanqueCapacidade) && (gasolinaDoCarro >= 0)) {
		this.gasolinaDoCarro = gasolinaDoCarro;
		System.out.println("Seu tanque possui " + gasolinaDoCarro + " litros de gasolina");
	} else {
		System.out.println("Volume de gasolina inválido!");
	}

}

}

