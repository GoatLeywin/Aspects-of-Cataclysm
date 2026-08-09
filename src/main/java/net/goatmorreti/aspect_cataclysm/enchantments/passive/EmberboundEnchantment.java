package net.goatmorreti.aspect_cataclysm.enchantments.passive;

import net.goatmorreti.shadow_slave.enchantments.AbstractEnchantment;
import net.goatmorreti.shadow_slave.helpers.BonusHelper;
import net.goatmorreti.shadow_slave.helpers.MemoryHelper.MemoryType;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.EnumSet;
import java.util.Set;

/**
 * Passive armor enchant themed after Ignis - taps the same CORRUPTION_RESISTANCE bucket
 * AspectCataclysmRegistry#registerBonuses widened to cover Cataclysm's FLAME_STRIKE/ABYSSAL_BURN
 * damage types, so wearing it genuinely dulls a Cataclysm boss's own fire magic.
 */
public class EmberboundEnchantment extends AbstractEnchantment {
    private static final String NAME = "[Emberbound]";
    private static final String ID = "emberbound";
    private static final EnchantmentType TYPE = EnchantmentType.PASSIVE;

    public String getID() { return ID; }
    public String getName() { return NAME; }
    public String getDescription() {
        return "Wraps the wearer in a memory of Ignis's own heat - Cataclysm's fire and abyssal magic bites shallower.";
    }
    public EnchantmentType getType() { return TYPE; }

    @Override
    public Set<MemoryType> getApplicableMemoryTypes() { return EnumSet.of(MemoryType.ARMOR, MemoryType.GARMENT, MemoryType.CHARM); }

    public boolean canActivate(LivingEntity user, ItemStack stack) {
        return true;
    }

    public void activate(LivingEntity user, ItemStack stack) {
        BonusHelper.addResistance(user, BonusRegistry.CORRUPTION_RESISTANCE, 0.25F);
    }
}
