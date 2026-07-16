package com.customoverheads;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class CustomOverheadsTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(CustomOverheadsPlugin.class);
		RuneLite.main(args);
	}
}