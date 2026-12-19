package javaminxIHM.helpers;
// @author: LucaGoubelle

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
        return new Polygon(
            xs.stream().mapToInt(Integer::intValue).toArray(),
            ys.stream().mapToInt(Integer::intValue).toArray(),
            coords.length
        );
    }
    
}
