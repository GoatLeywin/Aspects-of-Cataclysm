package net.goatmorreti.aspect_cataclysm.enchantments.active;

import com.github.L_Ender.cataclysm.util.CMDamageTypes;
import net.goatmorreti.shadow_slave.enchantments.AbstractEnchantment;
import net.goatmorreti.shadow_slave.helpers.MemoryHelper.MemoryType;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;

import java.util.EnumSet;
import java.util.Set;

/**
 * Active enchant themed after Maledictus's own curse magic (CMDamageTypes.MALEDICTIO) - unleashes
 * a burst of that same damage type on everything nearby the wielder.
 */
public class MaledictioBoundEnchantment extends AbstractEnchantment {
    private static final String NAME = "[Maledictio Bound]";
    private static final String ID = "maledictio_bound";
    private static final EnchantmentType TYPE = EnchantmentType.ACTIVE;

    private static final double RADIUS = 4.0;
    private static final float DAMAGE = 6.0F;

    public String getID() { return ID; }
    public String getName() { return NAME; }
    public String getDescription() {
        return "Echoes Maledictus's own curse - unleashes a burst of Maledictio damage on everything nearby.";
    }
    public EnchantmentType getType() { return TYPE; }

    @Override
    public Set<MemoryType> getApplicableMemoryTypes() { return EnumSet.of(MemoryType.WEAPON, MemoryType.CHARM); }

    @Override
    public float getSoulEssenceCost() {
        return 40f;
    }

    @Override
    public int getCooldownTicks() {
        return 200;
    }

    public boolean canActivate(LivingEntity user, ItemStack stack) {
        return true;
    }

    public void activate(LivingEntity user, ItemStack stack) {
        if (!(user.level() instanceof ServerLevel serverLevel)) return;

        DamageSource curse = CMDamageTypes.causeMaledictioDamage(user);
        AABB range = user.getBoundingBox().inflate(RADIUS);

        for (LivingEntity nearby : serverLevel.getEntitiesOfClass(LivingEntity.class, range, e -> e != user && e.isAlive())) {
            nearby.hurt(curse, DAMAGE);
        }

        serverLevel.sendParticles(ParticleTypes.SOUL, user.getX(), user.getY() + 1, user.getZ(), 40, RADIUS / 2, 0.5, RADIUS / 2, 0.02);

        if (user instanceof ServerPlayer player) {
            player.displayClientMessage(Component.literal("The curse answers your call.").withStyle(ChatFormatting.DARK_PURPLE), true);
        }
    }
}
