package javaminxIHM.helpers;

import java.awt.*;
import java.util.ArrayList;

public class PolygonBuilder {

    public Polygon build(int[][] coords){
        ArrayList<Integer> xs = new ArrayList<>();
        ArrayList<Integer> ys = new ArrayList<>();
        for(int[] pt : coords){
            xs.add(pt[0]);
            ys.add(pt[1]);
        }
        int[] x = xs.stream().mapToInt(Integer::intValue).toArray();
        int[] y = ys.stream().mapToInt(Integer::intValue).toArray();
        return new Polygon(x, y, coords.length);
    }
    
}
