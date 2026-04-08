/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core.ligaTenis;

import core.persona.Juez;
import core.persona.Jugador;
import java.util.ArrayList;

/**
 *
 * @author adria
 */
public class LigaTenis {
    private ArrayList<Campeonato> campeonatos;
    private ArrayList<Juez> jueces;
    private ArrayList<Jugador> jugadores;

    public LigaTenis() {
        this.campeonatos = new ArrayList<>();
        this.jueces = new ArrayList<>();
        this.jugadores = new ArrayList<>();
    }
    
    public void addJuez(Juez juez){
        this.jueces.add(juez);
    }    
    
    public void addJugador(Jugador jugador){
        this.jugadores.add(jugador);
    }

    public void addCampeonato(Campeonato campeonato){
        this.campeonatos.add(campeonato);
    }

    public Campeonato getCampeonato(int i) {
        return this.campeonatos.get(i);
    }

    public Jugador getJugador(int i){
        return this.jugadores.get(i);
    }
    
    public Juez getJuez(int i){
        return this.jueces.get(i);
    }
}
