package javaminxIHM.helpers;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PolygonBuilder {

    public Polygon build(int[][] coords){
        List<Integer> xs = new ArrayList<>();
        List<Integer> ys = new ArrayList<>();
        for(int[] pt : coords){
            xs.add(pt[0]);
            ys.add(pt[1]);
        }
        int[] x = xs.stream().mapToInt(Integer::intValue).toArray();
        int[] y = ys.stream().mapToInt(Integer::intValue).toArray();
        return new Polygon(x, y, coords.length);
    }
    
}
