package com.gemstonecrab;

import javax.inject.Inject;

import net.runelite.api.*;
import net.runelite.api.events.GameTick;
import lombok.extern.slf4j.Slf4j;
import net.runelite.client.Notifier;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.api.events.GameStateChanged;
import net.runelite.client.ui.ClientUI;

import java.util.Objects;

@Slf4j
@PluginDescriptor(
		name = "GemStone Crab Afk Plugin"
)
public class GemStoneCrabAfkPlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private AlertOverlay alertOverLay;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private Notifier notifier;

	@Inject
	private ClientUI clientUI;

	private boolean alerted = false;
	private boolean notified = false;

	@Override
	protected void startUp()
	{
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(alertOverLay);
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged)
	{
		if (gameStateChanged.getGameState() == GameState.LOGGED_IN)
		{
			overlayManager.add(alertOverLay);
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "Potted Reminder Plugin is turned on", null);
		}
	}

	@Subscribe
	public void onGameTick(GameTick tick)
	{
	}

	public boolean playerIsAttackingStoneCrab()
	{
		Player player = client.getLocalPlayer();
		if (!player.isInteracting()) return false;

		Actor otherActor = client.getLocalPlayer().getInteracting();
		return Objects.equals(otherActor.getName(), "Gemstone Crab");
    }

	public boolean isPotted()
	{
		int boosted = client.getBoostedSkillLevel(Skill.STRENGTH);
		int base = client.getRealSkillLevel(Skill.STRENGTH);
		return boosted > base;
	}

	public void alertPlayer(String message)
	{
		if (!alerted) {
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "ALERT PLUGIN", message, "ALERT PLUGIN");
		}

		if (!clientUI.isFocused() && !notified) {
			notifier.notify("ALERT!!!");
			this.setNotified(true);
		}
	}

	public void setAlerted(boolean isAlerted)
	{
		alerted = isAlerted;
	}

	public void setNotified(boolean isNotified)
	{
		notified = isNotified;
	}
}