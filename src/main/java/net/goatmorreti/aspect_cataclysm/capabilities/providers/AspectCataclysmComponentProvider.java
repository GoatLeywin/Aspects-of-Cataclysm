package net.goatmorreti.aspect_cataclysm.capabilities.providers;

import net.goatmorreti.aspect_cataclysm.capabilities.components.AspectCataclysmComponent;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityProvider;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.util.LazyOptional;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class AspectCataclysmComponentProvider extends CapabilityProvider<AspectCataclysmComponentProvider> {

    // Register the capability
    public static Capability<AspectCataclysmComponent> ASPECT_CATACLYSM = CapabilityManager.get(new CapabilityToken<>() {});

    private final AspectCataclysmComponent component = new AspectCataclysmComponent();
    private final LazyOptional<AspectCataclysmComponent> lazyOptional = LazyOptional.of(() -> component);

    public AspectCataclysmComponentProvider() {
        super(AspectCataclysmComponentProvider.class);
    }

    @Nonnull
    @Override
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        if (cap == ASPECT_CATACLYSM) {
            return lazyOptional.cast();
        }
        return super.getCapability(cap, side);
    }

    // NBT save/load forwarding
    public void saveNBTData(CompoundTag nbt) {
        component.saveNBTData(nbt);
    }

    public void loadNBTData(CompoundTag nbt) {
        component.loadNBTData(nbt);
    }
}
