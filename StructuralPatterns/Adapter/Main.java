package StructuralPatterns.Adapter;

import StructuralPatterns.Adapter.adapter.SquarePegAdapter;
import StructuralPatterns.Adapter.hole.RoundHole;
import StructuralPatterns.Adapter.peg.RoundPeg;
import StructuralPatterns.Adapter.peg.SquarePag;

public class Main {
    public static void main(String[] args) {

        RoundHole hole = new RoundHole(5);
        RoundPeg smallRoundPeg = new RoundPeg(5);
        RoundPeg largeRoundPeg = new RoundPeg(10);

        System.out.println("Round peg r5 fits round hole r5: " + hole.fits(smallRoundPeg));
        System.out.println("Round peg r10 fits round hole r5: " + hole.fits(largeRoundPeg));

        SquarePag smallSquarePeg = new SquarePag(5);
        SquarePag largeSquarePeg = new SquarePag(10);

        // hole.fits(smallSquarePeg); // Error - incompatible types

        SquarePegAdapter smallSquarePegAdapter = new SquarePegAdapter(smallSquarePeg);
        SquarePegAdapter largeSquarePegAdapter = new SquarePegAdapter(largeSquarePeg);

        System.out.println("Square peg w5 fits round hole r5: " + hole.fits(smallSquarePegAdapter));
        System.out.println("Square peg w10 fits round hole r5: " + hole.fits(largeSquarePegAdapter));

    }
}
