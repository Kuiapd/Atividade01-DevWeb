/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifnmg.aluno.pdss8.pablodanielapp1.classes;

/**
 *
 * @author PABLO DANIEL
 */
public class Ponto {
    private Double x , y;

    public double calcularDistancia(double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - this.x, 2) + Math.pow(y2 - this.y, 2));
    }

    @Override
    public String toString() {
        return "Ponto("+ this.x + "," + this.y + ')';
    }

    public Ponto(Double x, Double y) {
        this.x = x;
        this.y = y;
    }
    
    public Double getX() {
        return x;
    }

    public void setX(Double x) {
        this.x = x;
    }

    public Double getY() {
        return y;
    }

    public void setY(Double y) {
        this.y = y;
    }
    
    
}
