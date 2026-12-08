import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;

private int oldSlot = -1;

@Override
public void onUpdate()
{
	boolean attacking = MC.options.attackKey.isPressed()
		&& MC.crosshairTarget instanceof EntityHitResult;

	if(attacking)
	{
		int mace = findMace();
		if(mace != -1)
		{
			if(oldSlot == -1)
				oldSlot = MC.player.getInventory().selectedSlot;
			MC.player.getInventory().selectedSlot = mace;
		}
	}else if(oldSlot != -1)
	{
		MC.player.getInventory().selectedSlot = oldSlot;
		oldSlot = -1;
	}
}

private int findMace()
{
	for(int i = 0; i < 9; i++)
		if(MC.player.getInventory().getStack(i).isOf(Items.MACE))
			return i;
	return -1;
}