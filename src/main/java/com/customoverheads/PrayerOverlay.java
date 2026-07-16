package com.customoverheads;

import com.google.inject.Inject;
import net.runelite.api.*;
import net.runelite.api.Point;
import net.runelite.api.coords.LocalPoint;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class PrayerOverlay extends Overlay {

    private final Client client;
    private final BufferedImage magicIcon;

    @Inject
    public PrayerOverlay(Client client) throws IOException
    {
        this.client = client;

        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.ABOVE_SCENE);

        magicIcon = ImageIO.read(
                Objects.requireNonNull(getClass().getResourceAsStream("/protect_from_magic.png")));
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        for (Player player : client.getTopLevelWorldView().players())
        {
            if (player == null || player.getOverheadIcon() != HeadIcon.MAGIC)
            {
                continue;
            }

            LocalPoint localLocation = player.getLocalLocation();

            if (localLocation == null)
            {
                continue;
            }

            // Height used by overhead icons
            int height = player.getLogicalHeight() + 30;

            Point point = Perspective.localToCanvas(
                    client,
                    player.getLocalLocation(),
                    player.getWorldView().getPlane(),
                    player.getLogicalHeight() + 30
            );

            if (point == null)
            {
                continue;
            }

            graphics.drawImage(
                    magicIcon,
                    point.getX() - magicIcon.getWidth() / 2,
                    point.getY() - magicIcon.getHeight(),
                    null
            );
        }
            return null;
    }
}