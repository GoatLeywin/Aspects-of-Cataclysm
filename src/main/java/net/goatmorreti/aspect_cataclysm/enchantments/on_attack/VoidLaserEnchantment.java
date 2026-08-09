package net.goatmorreti.aspect_cataclysm.enchantments.on_attack;

import com.github.L_Ender.cataclysm.util.CMDamageTypes;
import net.goatmorreti.shadow_slave.enchantments.AbstractEnchantment;
import net.goatmorreti.shadow_slave.helpers.MemoryHelper.MemoryType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.EnumSet;
import java.util.Set;

/**
 * On-attack weapon enchant themed after the Ender Guardian's/The Watcher's void-laser arsenal -
 * every hit also burns the target with real Cataclysm LASER damage (CMDamageTypes.LASER), the
 * same damage type those bosses' beam attacks use.
 */
public class VoidLaserEnchantment extends AbstractEnchantment {
    private static final String NAME = "[Void Laser Edge]";
    private static final String ID = "void_laser_edge";
    private static final EnchantmentType TYPE = EnchantmentType.ON_ATTACK;
    private static final float LASER_DAMAGE = 2.0F;

    public String getID() { return ID; }
    public String getName() { return NAME; }
    public String getDescription() {
        return "A shard of the Altar of Void is bound into the edge - every strike also burns the "
                + "target with a thin lance of the same light the Ender Guardian fires.";
    }
    public EnchantmentType getType() { return TYPE; }

    @Override
    public Set<MemoryType> getApplicableMemoryTypes() { return EnumSet.of(MemoryType.WEAPON); }

    public boolean canActivate(LivingEntity user, ItemStack stack) {
        return true;
    }

    public void activate(LivingEntity user, ItemStack stack) { }

    public void onAttack(LivingEntity attacker, LivingEntity target, ItemStack stack) {
        if (!(target.level() instanceof ServerLevel serverLevel)) return;

        DamageSource laser = CMDamageTypes.causeLaserDamage(attacker, attacker);
        target.hurt(laser, LASER_DAMAGE);

        serverLevel.sendParticles(ParticleTypes.END_ROD,
                target.getX(), target.getY(1.0), target.getZ(), 6, 0.2, 0.3, 0.2, 0.01);
    }
}
