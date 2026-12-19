package javaminxIHM.listeners;
// @author: LucaGoubelle

import javaminx.move.mega.MegaminxMover;
import javaminxIHM.components.MinxComponent;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MegaminxKeyListener extends MinxKeyListener implements KeyListener {
    private final MegaminxMover megaminxMover;

    public MegaminxKeyListener(MinxComponent minxComponent){
        super(minxComponent);
        this.megaminxMover = new MegaminxMover();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println(e.getKeyCode());
        this.minxComponent.repaint();
    }

}
