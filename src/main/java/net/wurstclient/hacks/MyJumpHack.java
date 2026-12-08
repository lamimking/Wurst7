/*
 * Copyright (c) 2014-2026 Wurst-Imperium and contributors.
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 * file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */
package net.wurstclient.hacks;

import net.wurstclient.Category;
import net.wurstclient.SearchTags;
import net.wurstclient.events.UpdateListener;
import net.wurstclient.hack.Hack;

@SearchTags({"my jump", "auto jump"})
public final class MyJumpHack extends Hack implements UpdateListener
{
	public MyJumpHack()
	{
		super("MyJump");
		setCategory(Category.MOVEMENT);
	}

	@Override
	protected void onEnable()
	{
		EVENTS.add(UpdateListener.class, this);
	}

	@Override
	protected void onDisable()
	{
		EVENTS.remove(UpdateListener.class, this);
	}

	@Override
	public void onUpdate()
	{
		if(MC.player.onGround())
			MC.player.jumpFromGround();
	}
}github.com/lamimking/Wurst7/edit/mc1-21-11/src/main/java/net/wurstclient/hacks/MaceSwapHack.java
