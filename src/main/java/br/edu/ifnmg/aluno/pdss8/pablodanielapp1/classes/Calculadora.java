/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifnmg.aluno.pdss8.pablodanielapp1.classes;

/**
 *
 * @author PABLO DANIEL
 */
public class Calculadora {

    private Double valorA;
    private Double valorB;

    
    public Double somar(){
        return valorA+valorB;
    }
    
    public Double subtrair(){
        return valorA-valorB;
    }
    
    public Double multiplicar(){
        return valorA*valorB;
    }
    
    public Double dividir(){
        return valorA/valorB;
    }
    
    public Double getValorA() {
        return valorA;
    }

    public void setValorA(Double valorA) {
        this.valorA = valorA;
    }

    public Double getValorB() {
        return valorB;
    }

    public void setValorB(Double valorB) {
        this.valorB = valorB;
    }

}
