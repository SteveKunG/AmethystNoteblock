package com.stevekung.amethystnoteblock.mixin;

import java.util.ArrayList;
import java.util.Arrays;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.stevekung.amethystnoteblock.ModSoundEvents;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

@Mixin(NoteBlockInstrument.class)
public class MixinNoteBlockInstrument
{
    @Shadow
    @Final
    @Mutable
    @SuppressWarnings("target")
    static NoteBlockInstrument[] $VALUES;

    @SuppressWarnings({"unused", "SameParameterValue"})
    @Invoker("<init>")
    static NoteBlockInstrument newNoteBlockInstrument(String internalName, int internalId, String name, Holder<SoundEvent> soundEvent, NoteBlockInstrument.Type type)
    {
        throw new AssertionError();
    }

    @Inject(method = "<clinit>", at = @At(
            value = "FIELD",
            target = "net/minecraft/world/level/block/state/properties/NoteBlockInstrument.$VALUES:[Lnet/minecraft/world/level/block/state/properties/NoteBlockInstrument;",
            shift = At.Shift.AFTER))
    private static void amethystNoteblock$addNewInstrument(CallbackInfo info)
    {
        var instruments = new ArrayList<>(Arrays.asList($VALUES));
        var last = instruments.getLast();
        instruments.add(newNoteBlockInstrument("AMETHYSTNOTEBLOCK_AMETHYST", last.ordinal() + 1, "amethyst", SoundEvents.NOTE_BLOCK_FLUTE, NoteBlockInstrument.Type.BASE_BLOCK));
        $VALUES = instruments.toArray(NoteBlockInstrument[]::new);
    }
}