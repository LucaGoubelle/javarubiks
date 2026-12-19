package javaminx.move.mega;
// @author: LucaGoubelle

import javaminx.data.models.Megaminx;
import javaminx.data.models.Minx;
import javaminx.move.MinxMover;

public class MegaminxMover extends MinxMover {
    private final MegaAxisMoves axisMoves;
    private final MegaULRFMoves ulrfMoves;

    public MegaminxMover(){
        this.axisMoves = new MegaAxisMoves();
        this.ulrfMoves = new MegaULRFMoves();
    }

    @Override
    public Minx simpleMove(Minx minx, String mv) {
        return switch (mv) {
            case "U" -> this.ulrfMoves.moveU((Megaminx) minx);
            case "U'" -> this.ulrfMoves.moveUPrime((Megaminx) minx);
            case "U2" -> this.ulrfMoves.moveU2((Megaminx) minx);

            case "F" -> this.ulrfMoves.moveF((Megaminx) minx);
            case "F'" -> this.ulrfMoves.moveFPrime((Megaminx) minx);
            case "F2" -> this.ulrfMoves.moveF2((Megaminx) minx);

            case "L" -> this.ulrfMoves.moveL((Megaminx) minx);
            case "L'" -> this.ulrfMoves.moveLPrime((Megaminx) minx);
            case "L2" -> this.ulrfMoves.moveL2((Megaminx) minx);

            case "R" -> this.ulrfMoves.moveR((Megaminx) minx);
            case "R'" -> this.ulrfMoves.moveRPrime((Megaminx) minx);
            case "R2" -> this.ulrfMoves.moveR2((Megaminx) minx);

            case "DL" -> minx;
            case "DL'" -> minx;
            case "DL2" -> minx;

            case "DR" -> minx;
            case "DR'" -> minx;
            case "DR2" -> minx;

            case "y" -> this.axisMoves.moveY((Megaminx) minx);
            case "y'" -> this.axisMoves.moveYPrime((Megaminx) minx);
            case "y2" -> this.axisMoves.moveY2((Megaminx) minx);

            case "z" -> this.axisMoves.moveZ((Megaminx) minx);
            case "z'" -> this.axisMoves.moveZPrime((Megaminx) minx);
            case "z2" -> this.axisMoves.moveZ2((Megaminx) minx);

            default -> minx;
        };
    }

}
