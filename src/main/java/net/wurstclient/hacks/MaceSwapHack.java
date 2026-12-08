/*
 * Copyright (c) 2014-2026 Wurst-Imperium and contributors.
 *
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 * file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */
package net.wurstclient.hacks;

import net.minecraft.world.item.Items;
import net.minecraft.world.phys.EntityHitResult;
import net.wurstclient.Category;
import net.wurstclient.SearchTags;
import net.wurstclient.events.LeftClickListener;
import net.wurstclient.events.UpdateListener;
import net.wurstclient.hack.Hack;

@SearchTags({"mace swap"})
public final class MaceSwapHack extends Hack
	implements LeftClickListener, UpdateListener
{
	private int oldSlot = -1;

	public MaceSwapHack()
	{
		super("MaceSwap");
		setCategory(Category.COMBAT);
	}

	@Override
	protected void onEnable()
	{
		EVENTS.add(LeftClickListener.class, this);
		EVENTS.add(UpdateListener.class, this);
	}

	@Override
	protected void onDisable()
	{
		EVENTS.remove(LeftClickListener.class, this);
		EVENTS.remove(UpdateListener.class, this);
		restore();
	}

	@Override
	public void onLeftClick(LeftClickEvent event)
	{
		if(!(MC.hitResult instanceof EntityHitResult))
			return;

		int mace = findMace();
		if(mace == -1)
			return;

		if(oldSlot == -1)
			oldSlot = MC.player.getInventory().getSelectedSlot();

		MC.player.getInventory().setSelectedSlot(mace);
	}

	@Override
	public void onUpdate()
	{
		restore();
	}

	private void restore()
	{
		if(oldSlot == -1)
			return;

		MC.player.getInventory().setSelectedSlot(oldSlot);
		oldSlot = -1;
	}

	private int findMace()
	{
		for(int i = 0; i < 9; i++)
			if(MC.player.getInventory().getItem(i).is(Items.MACE))
				return i;
		return -1;
	}
}
