package javaminxIHM.listeners;
// @author: LucaGoubelle

import javaminx.move.mk.MasterKilominxMover;
import javaminxIHM.components.MinxComponent;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MasterKilominxKeyListener extends MinxKeyListener implements KeyListener {

    private final MasterKilominxMover mkMover;

    public MasterKilominxKeyListener(MinxComponent minxComponent){
        super(minxComponent);
        this.mkMover = new MasterKilominxMover();
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        System.out.println(keyEvent.getKeyCode());
        this.minxComponent.repaint();
    }

}
