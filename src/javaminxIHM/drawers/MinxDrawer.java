package javaminxIHM.drawers;
// @author: LucaGoubelle

import javaminxIHM.helpers.PolygonBuilder;
import javaminxIHM.helpers.StickerDrawer;

public class MinxDrawer {
    protected StickerDrawer stickerDrawer;
    protected PolygonBuilder polygonBuilder;

    public MinxDrawer(){
        this.stickerDrawer = new StickerDrawer();
        this.polygonBuilder = new PolygonBuilder();
    }

}
