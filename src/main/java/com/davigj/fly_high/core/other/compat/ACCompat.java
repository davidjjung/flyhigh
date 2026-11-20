package com.davigj.fly_high.core.other.compat;

import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class ACCompat {
    public static boolean flyTrapCase(BlockState state) {
        return state.is(ACBlockRegistry.FLYTRAP.get()) || state.is(ACBlockRegistry.POTTED_FLYTRAP.get());
    }

    public static boolean isOpen(BlockState state) {
        for (Property<?> property : state.getProperties()) {
            if (property.getName().equals("open") && property instanceof BooleanProperty boolProp) {
                return state.getValue(boolProp);
            }
        }
        return false;
    }
}
