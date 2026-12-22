package com.example.cdmod2;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

/**
 * A jukebox with its own look. It extends the vanilla jukebox, so storing a disc, playing it,
 * redstone output and dropping the disc when broken all work exactly the same.
 */
public class RetroJukeboxBlock extends JukeboxBlock {
    public RetroJukeboxBlock() {
        super(AbstractBlock.Properties.of(Material.WOOD).strength(2.0F, 6.0F).sound(SoundType.WOOD));
    }
}
