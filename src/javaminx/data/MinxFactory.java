package javaminx.data;
// @author: LucaGoubelle

import javaminx.data.builders.KilominxBuilder;
import javaminx.data.builders.MasterKilominxBuilder;
import javaminx.data.builders.MegaminxBuilder;
import javaminx.data.models.Minx;
import javaminx.exceptions.MinxBuilderException;

public class MinxFactory {

    /**
    * return a specific minx builder instance based on the puzzleType argument
    */
    public Minx make(String puzzleType) throws MinxBuilderException {
        return switch (puzzleType) {
            case "kilominx" -> new KilominxBuilder().build();
            case "megaminx" -> new MegaminxBuilder().build();
            case "masterKilominx" -> new MasterKilominxBuilder().build();
            default -> new MegaminxBuilder().build();
        };
    }

}
