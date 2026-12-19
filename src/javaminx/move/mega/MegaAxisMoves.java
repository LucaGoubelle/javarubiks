package javaminx.move.mega;
// @author: LucaGoubelle

import javaminx.data.models.Megaminx;
import javaminx.data.models.Minx;

public class MegaAxisMoves extends MegaminxMoves {

    public MegaAxisMoves(){
        super();
    }

    public Megaminx moveY(Megaminx minx){
        minx.up = this.rotateUtils.rotate(minx.up);
        minx.down = this.rotateUtils.rotateAsync(minx.down);

        String[][] newFront = this.rotateUtils.copyFace(minx.right);
        String[][] newLeft = this.rotateUtils.copyFace(minx.front);
        String[][] newRight = this.rotateUtils.copyFace(minx.backRight);
        String[][] newBackLeft = this.rotateUtils.copyFace(minx.left);
        String[][] newBackRight = this.rotateUtils.copyFace(minx.backLeft);

        String[][] newDownLeft = this.rotateUtils.copyFace(minx.downRight);
        String[][] newDownRight = this.rotateUtils.copyFace(minx.absRight);
        String[][] newAbsRight = this.rotateUtils.copyFace(minx.back);
        String[][] newBack = this.rotateUtils.copyFace(minx.absLeft);
        String[][] newAbsLeft = this.rotateUtils.copyFace(minx.downLeft);

        minx.front = this.rotateUtils.transfert(minx.front, newFront);
        minx.right = this.rotateUtils.transfert(minx.right, newRight);
        minx.left = this.rotateUtils.transfert(minx.left, newLeft);
        minx.backLeft = this.rotateUtils.transfert(minx.backLeft, newBackLeft);
        minx.backRight = this.rotateUtils.transfert(minx.backRight, newBackRight);

        minx.downLeft = this.rotateUtils.transfert(minx.downLeft, newDownLeft);
        minx.downRight = this.rotateUtils.transfert(minx.downRight, newDownRight);
        minx.back = this.rotateUtils.transfert(minx.back, newBack);
        minx.absLeft = this.rotateUtils.transfert(minx.absLeft, newAbsLeft);
        minx.absRight = this.rotateUtils.transfert(minx.absRight, newAbsRight);

        return minx;
    }

    public Megaminx moveYPrime(Megaminx minx){
        for(int i=0;i<4;i++)
            minx = this.moveY(minx);
        return minx;
    }

    public Minx moveY2(Megaminx minx) {
        for(int i=0;i<2;i++)
            minx = this.moveY(minx);
        return minx;
    }

    public Megaminx moveZ(Megaminx minx){
        //todo: implement this
        return minx;
    }

    public Megaminx moveZPrime(Megaminx minx){
        for(int i=0;i<4;i++)
            minx = this.moveZ(minx);
        return minx;
    }

    public Minx moveZ2(Megaminx minx) {
        for(int i=0;i<2;i++)
            minx = this.moveZ(minx);
        return minx;
    }

    public Megaminx moveXL(Megaminx minx){
        //todo: implement this
        return minx;
    }

    public Megaminx moveXLPrime(Megaminx minx){
        for(int i=0;i<4;i++)
            minx = this.moveXL(minx);
        return minx;
    }

    public Megaminx moveXR(Megaminx minx){
        //todo: implement this
        return minx;
    }

    public Megaminx moveXRPrime(Megaminx minx){
        for(int i=0;i<4;i++)
            minx = this.moveXR(minx);
        return minx;
    }

}
