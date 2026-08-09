package net.goatmorreti.aspect_cataclysm.enchantments.on_attack;

import com.github.L_Ender.cataclysm.init.ModEntities;
import net.goatmorreti.shadow_slave.enchantments.AbstractEnchantment;
import net.goatmorreti.shadow_slave.helpers.MemoryHelper.MemoryType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.EnumSet;
import java.util.Set;

/**
 * On-attack weapon enchant themed after the Sunken City's ocean bosses - always a little extra
 * bite while the wielder is in water, and a much heavier drag (Mining Fatigue) on the specific
 * Cataclysm ocean bosses (The Leviathan, Scylla, Coralssus) it was actually forged to hunt.
 */
public class TidalWakeEnchantment extends AbstractEnchantment {
    private static final String NAME = "[Tidal Wake]";
    private static final String ID = "tidal_wake";
    private static final EnchantmentType TYPE = EnchantmentType.ON_ATTACK;

    private static final float IN_WATER_BONUS_DAMAGE = 1.5F;

    public String getID() { return ID; }
    public String getName() { return NAME; }
    public String getDescription() {
        return "Forged to hunt what lives in the Sunken City - bites harder in water, and drags "
                + "the Leviathan, Scylla or Coralssus down like the tide itself.";
    }
    public EnchantmentType getType() { return TYPE; }

    @Override
    public Set<MemoryType> getApplicableMemoryTypes() { return EnumSet.of(MemoryType.WEAPON); }

    public boolean canActivate(LivingEntity user, ItemStack stack) {
        return true;
    }

    public void activate(LivingEntity user, ItemStack stack) { }

    public void onAttack(LivingEntity attacker, LivingEntity target, ItemStack stack) {
        if (attacker.isInWater()) {
            target.hurt(target.damageSources().mobAttack(attacker), IN_WATER_BONUS_DAMAGE);
        }

        if (isOceanBoss(target.getType())) {
            target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 100, 2));
        }
    }

    private static boolean isOceanBoss(EntityType<?> type) {
        return type == ModEntities.THE_LEVIATHAN.get()
                || type == ModEntities.SCYLLA.get()
                || type == ModEntities.CORALSSUS.get();
    }
}
