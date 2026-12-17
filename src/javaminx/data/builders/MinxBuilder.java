package javaminx.data.builders;
// @author: LucaGoubelle

import javaminx.data.models.Minx;
import javaminx.exceptions.MinxBuilderException;

public abstract class MinxBuilder {
    // generalisation of builder
    public abstract Minx build() throws MinxBuilderException;

}
