package net.goatmorreti.aspect_cataclysm.capabilities.components;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AutoRegisterCapability
public class AspectCataclysmComponent {
    private List<UUID> summonedEntities = new ArrayList<>();

    public void addSummon(UUID entityID) {
        if (!summonedEntities.contains(entityID)) {
            summonedEntities.add(entityID);
        }
    }

    public void removeSummon(UUID entityID) {
        summonedEntities.remove(entityID);
    }

    public boolean hasSummon(UUID entityID) {
        return summonedEntities.contains(entityID);
    }

    public List<UUID> getSummons() {
        return new ArrayList<>(summonedEntities);
    }

    public void clearSummons() {
        summonedEntities.clear();
    }

    // === NBT Handling ===
    public void saveNBTData(CompoundTag nbt) {
        nbt.put("AspectCataclysmData", writeToNBT());
    }

    public void loadNBTData(CompoundTag nbt) {
        if (nbt.contains("AspectCataclysmData")) {
            readFromNBT(nbt.getCompound("AspectCataclysmData"));
        }
    }

    public CompoundTag writeToNBT() {
        CompoundTag tag = new CompoundTag();

        ListTag summonList = new ListTag();
        for (UUID uuid : summonedEntities) {
            summonList.add(StringTag.valueOf(uuid.toString()));
        }
        tag.put("summonedEntities", summonList);

        return tag;
    }

    public void readFromNBT(CompoundTag tag) {
        summonedEntities.clear();
        if (tag.contains("summonedEntities", 9)) {
            ListTag summonList = tag.getList("summonedEntities", 8);
            for (int i = 0; i < summonList.size(); i++) {
                try {
                    summonedEntities.add(UUID.fromString(summonList.getString(i)));
                } catch (Exception ignored) {}
            }
        }
    }
}
