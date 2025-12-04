package com.stevekung.amethystnoteblock.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.stevekung.amethystnoteblock.ModSoundEvents;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

@Mixin(SoundEvents.class)
public class MixinSoundEvents
{
    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void amethystNoteblock$addAmethystInstrument2(CallbackInfo info)
    {
        ModSoundEvents.init();
    }
}