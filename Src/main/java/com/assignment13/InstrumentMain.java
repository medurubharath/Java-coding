package com.assignment13;

abstract class Instrument {
    abstract void play();
    abstract void tune();
}

class Glockenspiel extends Instrument {
    @Override
    void play() {
        System.out.println("Playing the glockenspiel with mallets");
    }

    @Override
    void tune() {
        System.out.println("Checking the pitch of the glockenspiel bars");
    }
}

class Violin extends Instrument {
    @Override
    void play() {
        System.out.println("Playing the violin with a bow");
    }

    @Override
    void tune() {
        System.out.println("Tuning the violin strings");
    }
}

public class InstrumentMain {
    public static void main(String[] args) {
        Glockenspiel glockenspiel = new Glockenspiel();
        glockenspiel.play();
        glockenspiel.tune();

        Violin violin = new Violin();
        violin.play();
        violin.tune();
    }
}
