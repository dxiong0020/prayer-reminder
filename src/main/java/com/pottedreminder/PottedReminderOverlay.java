package com.pottedreminder;

import javax.inject.Inject;
import java.awt.*;

import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayPosition;

public class PottedReminderOverlay extends Overlay
{
    private final PottedReminderPlugin plugin;
    private boolean flashState = false;
    private long lastFlash = 0;

    @Inject
    public PottedReminderOverlay(PottedReminderPlugin plugin)
    {
        this.plugin = plugin;
        setPosition(OverlayPosition.DYNAMIC);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        if (plugin.isPotted())
        {
            return null;
        }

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