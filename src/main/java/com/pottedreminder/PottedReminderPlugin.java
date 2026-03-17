package com.pottedreminder;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.Skill;
import net.runelite.api.events.GameTick;
import lombok.extern.slf4j.Slf4j;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.api.ChatMessageType;
import net.runelite.api.GameState;
import net.runelite.api.events.GameStateChanged;

@Slf4j
@PluginDescriptor(
		name = "Potted Reminder"
)
public class PottedReminderPlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private PottedReminderOverlay overlay;

	@Inject
	private OverlayManager overlayManager;

	private boolean potted = false;

	@Override
	protected void startUp()
	{
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
	}

	@Subscribe
	public void onGameTick(GameTick tick)
	{
		int boosted = client.getBoostedSkillLevel(Skill.STRENGTH);
		int base = client.getRealSkillLevel(Skill.STRENGTH);

		potted = boosted > base;
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged gameStateChanged)
	{
		if (gameStateChanged.getGameState() == GameState.LOGGED_IN)
		{
			overlayManager.add(overlay);
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "", null);
		}
	}

	public boolean isPotted()
	{
		if (!potted) {
			client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "YOU ARE NOT POTTED. EXP WASTED.", null);
		}
		return potted;
	}
}