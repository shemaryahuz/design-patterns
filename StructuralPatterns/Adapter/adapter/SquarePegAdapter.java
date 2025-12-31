package StructuralPatterns.Adapter.adapter;

import StructuralPatterns.Adapter.peg.RoundPeg;
import StructuralPatterns.Adapter.peg.SquarePag;

public class SquarePegAdapter extends RoundPeg {
    private SquarePag squarePeg;

    public SquarePegAdapter(SquarePag squarePeg) {
        this.squarePeg = squarePeg;
    }

    @Override
    public double getRadius() {
        return squarePeg.getWidth() * Math.sqrt(2) / 2;
    }
}
