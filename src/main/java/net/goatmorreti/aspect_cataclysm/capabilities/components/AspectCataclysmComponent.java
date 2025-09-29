package net.goatmorreti.aspect_cataclysm.capabilities.components;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AutoRegisterCapability
public class AspectCataclysmComponent {

    public static class SummonPair {
        private final UUID summon;
        private final UUID controller;

        public SummonPair(UUID summon, UUID controller) {
            this.summon = summon;
            this.controller = controller;
        }

        public UUID getSummon() {
            return summon;
        }

        public UUID getController() {
            return controller;
        }
    }

    private final List<SummonPair> summonedEntities = new ArrayList<>();

    // === Pair Management ===
    public void addSummon(UUID summonID, UUID controllerID) {
        summonedEntities.add(new SummonPair(summonID, controllerID));
    }

    public void removeSummon(UUID summonID) {
        summonedEntities.removeIf(pair -> pair.getSummon().equals(summonID));
    }

    public boolean hasSummon(UUID summonID) {
        return summonedEntities.stream().anyMatch(pair -> pair.getSummon().equals(summonID));
    }

    public List<SummonPair> getSummons() {
        return summonedEntities;
    }


    public void clearSummons() {
        summonedEntities.clear();
    }

    public UUID getControllerOf(UUID summonID) {
        return summonedEntities.stream()
                .filter(pair -> pair.getSummon().equals(summonID))
                .map(SummonPair::getController)
                .findFirst()
                .orElse(null);
    }

    public UUID getSummonOf(UUID controllerID) {
        return summonedEntities.stream()
                .filter(pair -> pair.getController().equals(controllerID))
                .map(SummonPair::getSummon)
                .findFirst()
                .orElse(null);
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

        for (SummonPair pair : summonedEntities) {
            CompoundTag entry = new CompoundTag();
            entry.putString("summon", pair.getSummon().toString());
            entry.putString("controller", pair.getController().toString());
            summonList.add(entry);
        }

        tag.put("summonedEntities", summonList);
        return tag;
    }

    public void readFromNBT(CompoundTag tag) {
        summonedEntities.clear();

        if (tag.contains("summonedEntities", 9)) { // 9 = ListTag
            ListTag summonList = tag.getList("summonedEntities", 10); // 10 = CompoundTag
            for (int i = 0; i < summonList.size(); i++) {
                CompoundTag entry = summonList.getCompound(i);

                try {
                    UUID summon = UUID.fromString(entry.getString("summon"));
                    UUID controller = UUID.fromString(entry.getString("controller"));
                    summonedEntities.add(new SummonPair(summon, controller));
                } catch (Exception ignored) {}
            }
        }
    }
}
