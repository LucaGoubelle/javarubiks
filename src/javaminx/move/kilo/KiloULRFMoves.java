package javaminx.move.kilo;
// @author: LucaGoubelle

import javaminx.data.models.Kilominx;

public class KiloULRFMoves extends KilominxMoves {

    public KiloULRFMoves(){
        super();
    }

    public Kilominx moveU(Kilominx minx){
        minx.up = this.rotateUtils.rotate(minx.up);

        String[] newLeft = this.rotateUtils.genEmptyFace();
        String[] newFront = this.rotateUtils.genEmptyFace();
        String[] newRight = this.rotateUtils.genEmptyFace();
        String[] newBackLeft = this.rotateUtils.genEmptyFace();
        String[] newBackRight = this.rotateUtils.genEmptyFace();

        for(int i = 0; i < 2; i++){
            newLeft[i] = minx.front[i];
            newRight[i] = minx.backRight[i];
            newFront[i] = minx.right[i];
            newBackLeft[i] = minx.left[i];
            newBackRight[i] = minx.backLeft[i];
        }

        minx.left = this.rotateUtils.transfert(minx.left, newLeft);
        minx.right = this.rotateUtils.transfert(minx.right, newRight);
        minx.front = this.rotateUtils.transfert(minx.front, newFront);
        minx.backLeft = this.rotateUtils.transfert(minx.backLeft, newBackLeft);
        minx.backRight = this.rotateUtils.transfert(minx.backRight, newBackRight);

        return minx;
    }

    public Kilominx moveUPrime(Kilominx minx){
        for(int i=0;i<4;i++)
            minx = this.moveU(minx);
        return minx;
    }

    public Kilominx moveU2(Kilominx minx){
        for(int i=0;i<2;i++)
            minx = this.moveU(minx);
        return minx;
    }

    public Kilominx moveL(Kilominx minx){
        minx.left = this.rotateUtils.rotate(minx.left);

        String[] newUp = this.rotateUtils.copyFace(minx.up);
        String[] newFront = this.rotateUtils.copyFace(minx.front);
        String[] newDL = this.rotateUtils.copyFace(minx.downLeft);
        String[] newBL = this.rotateUtils.copyFace(minx.backLeft);
        String[] newAL = this.rotateUtils.copyFace(minx.absLeft);

        minx.front[0] = newUp[4];
        minx.front[4] = newUp[3];

        minx.up[3] = newBL[1];
        minx.up[4] = newBL[2];

        minx.downLeft[0] = newFront[0];
        minx.downLeft[4] = newFront[4];

        minx.absLeft[0] = newDL[4];
        minx.absLeft[1] = newDL[0];

        minx.backLeft[1] = newAL[0];
        minx.backLeft[2] = newAL[1];

        return minx;
    }

    public Kilominx moveLPrime(Kilominx minx){
        for(int i=0;i<4;i++)
            minx = this.moveL(minx);
        return minx;
    }

    public Kilominx moveL2(Kilominx minx){
        for(int i=0;i<2;i++)
            minx = this.moveL(minx);
        return minx;
    }

    public Kilominx moveR(Kilominx minx){
        //TODO: implement this
        return minx;
    }

    public Kilominx moveRPrime(Kilominx minx){
        for(int i=0;i<4;i++)
            minx = this.moveR(minx);
        return minx;
    }

    public Kilominx moveR2(Kilominx minx){
        for(int i=0;i<2;i++)
            minx = this.moveR(minx);
        return minx;
    }

    public Kilominx moveF(Kilominx minx){
        //TODO: implement this
        return minx;
    }

    public Kilominx moveFPrime(Kilominx minx){
        for(int i=0;i<4;i++)
            minx = this.moveF(minx);
        return minx;
    }

    public Kilominx moveF2(Kilominx minx){
        for(int i=0;i<2;i++)
            minx = this.moveF(minx);
        return minx;
    }

}
