package com.stevekung.amethystnoteblock.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

@Mixin(Blocks.class)
public class MixinBlocks
{
    @ModifyArg(method = "<clinit>", at = @At(
            value = "INVOKE",
            target = "net/minecraft/world/level/block/AmethystBlock.<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"),
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=amethyst_block")))
    private static BlockBehaviour.Properties amethystNoteblock$addAmethystInstrument1(BlockBehaviour.Properties properties)
    {
        return properties.instrument(NoteBlockInstrument.valueOf("AMETHYSTNOTEBLOCK_AMETHYST"));
    }

    @ModifyArg(method = "<clinit>", at = @At(
            value = "INVOKE",
            target = "net/minecraft/world/level/block/BuddingAmethystBlock.<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"),
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=budding_amethyst")))
    private static BlockBehaviour.Properties amethystNoteblock$addAmethystInstrument2(BlockBehaviour.Properties properties)
    {
        return properties.instrument(NoteBlockInstrument.valueOf("AMETHYSTNOTEBLOCK_AMETHYST"));
    }
}