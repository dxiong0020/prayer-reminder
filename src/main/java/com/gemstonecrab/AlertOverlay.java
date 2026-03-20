package com.gemstonecrab;

import javax.inject.Inject;
import java.awt.*;

import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayPosition;

public class AlertOverlay extends Overlay
{
    private final GemStoneCrabAfkPlugin plugin;
    private boolean flashState = false;
    private long lastFlash = 0;

    @Inject
    public AlertOverlay(GemStoneCrabAfkPlugin plugin)
    {
        this.plugin = plugin;
        setPosition(OverlayPosition.DYNAMIC);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        boolean potted = plugin.isPotted();
        boolean attackingCrab = plugin.playerIsAttackingStoneCrab();

        if (potted && attackingCrab)
        {
            plugin.setAlerted(false);
            plugin.setNotified(false);
            return null;
        }

        if (!potted) plugin.alertPlayer("YOU ARE NOT POTTED!!!");
        if (!attackingCrab) plugin.alertPlayer("YOU ARE NOT ATTACKING CRAB");
        plugin.setAlerted(true);

        long now = System.currentTimeMillis();
        if (now - lastFlash > 500)
        {
            flashState = !flashState;
            lastFlash = now;
        }

        if (flashState)
        {
            graphics.setColor(new Color(255, 0, 0, 80));
            graphics.fillRect(0, 0, 10000, 10000);
        }

        return null;
    }
}