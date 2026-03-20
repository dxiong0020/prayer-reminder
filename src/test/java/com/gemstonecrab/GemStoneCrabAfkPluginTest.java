package com.gemstonecrab;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class GemStoneCrabAfkPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(GemStoneCrabAfkPlugin.class);
		RuneLite.main(args);
	}
}