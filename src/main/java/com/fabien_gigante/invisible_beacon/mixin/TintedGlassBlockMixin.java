package com.fabien_gigante.invisible_beacon.mixin;

import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.block.BeaconBeamBlock;
import net.minecraft.world.level.block.TintedGlassBlock;

@Mixin(TintedGlassBlock.class)
public class TintedGlassBlockMixin implements BeaconBeamBlock {
    @Override
    public int getColor() { return 0x00ffffff; }
}