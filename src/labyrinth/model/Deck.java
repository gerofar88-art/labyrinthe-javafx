package labyrinth.model;
import labyrinth.util.observable.ObservableList;
import labyrinth.util.observable.SimpleObservableList;
import labyrinth.service.serialization.DeckDTO;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private final SimpleObservableList<Integer> drawPile;
    private final SimpleObservableList<Integer> discardPile;

    public Deck() {
        this.drawPile = new SimpleObservableList<>();
        this.discardPile = new SimpleObservableList<>();
    }

    public List<Integer> getDrawPile() {return drawPile;}

    public ObservableList<Integer> drawPileProperty() {
        return drawPile.asReadOnly();
    }

    public List<Integer> getDiscardPile() {return discardPile;}

    public ObservableList<Integer> discardPileProperty() {
        return discardPile.asReadOnly();
    }


    //remplace le paquet de trésors par les trésors spécifiés
    public void init(List<Integer> treasures){
        drawPile.clear();
        discardPile.clear();
        drawPile.addAll(treasures);
    }
    //place la première carte du paquet de trésors dans la défausse
    public void discard(){
        if(!drawPile.isEmpty()){
            int Pcarte = drawPile.get(0); //premiere carte de la pioche
            drawPile.remove(0); //on la retire
            discardPile.add(Pcarte); //la met dans defausses
        }
    }

    public void updateFrom(DeckDTO dto) {
        drawPile.clear();
        drawPile.addAll(dto.getDrawPile());
        discardPile.clear();
        discardPile.addAll(dto.getDiscardPile());
    }

}