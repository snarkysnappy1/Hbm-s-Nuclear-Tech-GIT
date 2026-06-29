package com.hbm.tileentity.machine;

import com.hbm.tileentity.TileEntityMachineBase;

import net.minecraft.util.AxisAlignedBB;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class TileEntityMachineSeparator extends TileEntityMachineBase {

	public TileEntityMachineSeparator() {
		super(0);
	}

	@Override
	public String getName() {
		return "container.machineSeparator";
	}

	@Override
	public void updateEntity() {
	}

	@Override
	public AxisAlignedBB getRenderBoundingBox() {
		if(bb == null) bb = AxisAlignedBB.getBoundingBox(xCoord - 1, yCoord, zCoord - 3, xCoord + 2, yCoord + 3, zCoord + 4);
		return bb;
	}

	AxisAlignedBB bb = null;

	@Override
	@SideOnly(Side.CLIENT)
	public double getMaxRenderDistanceSquared() {
		return 65536.0D;
	}
}
