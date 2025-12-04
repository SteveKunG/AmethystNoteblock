package com.stevekung.amethystnoteblock;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSoundEvents
{
    public static final Holder.Reference<SoundEvent> NOTE_BLOCK_AMETHYST = registerForHolder("block.note_block.amethyst");

    public static void init()
    {

    }

    private static Holder.Reference<SoundEvent> registerForHolder(String name)
    {
        return registerForHolder(new ResourceLocation("amethystnoteblock", name));
    }

    private static Holder.Reference<SoundEvent> registerForHolder(ResourceLocation name)
    {
        return registerForHolder(name, name);
    }

    private static Holder.Reference<SoundEvent> registerForHolder(ResourceLocation name, ResourceLocation location)
    {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, name, SoundEvent.createVariableRangeEvent(location));
    }
}