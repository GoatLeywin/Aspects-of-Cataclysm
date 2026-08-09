package net.goatmorreti.aspect_cataclysm.registry;

import com.github.L_Ender.cataclysm.init.ModEntities;
import com.github.L_Ender.cataclysm.init.ModItems;
import com.github.L_Ender.cataclysm.util.CMDamageTypes;
import net.goatmorreti.aspect_cataclysm.attributes.CataclysmicVeilAttribute;
import net.goatmorreti.aspect_cataclysm.attributes.IgnisEmberAttribute;
import net.goatmorreti.aspect_cataclysm.attributes.MonstrousHideAttribute;
import net.goatmorreti.aspect_cataclysm.aspects.ancient_remnant.AncientRemnantAspect;
import net.goatmorreti.aspect_cataclysm.aspects.drowned_herald.DrownedHeraldAspect;
import net.goatmorreti.aspect_cataclysm.aspects.ender_guardian.EnderGuardianAspect;
import net.goatmorreti.aspect_cataclysm.aspects.ignis.IgnisAspect;
import net.goatmorreti.aspect_cataclysm.aspects.netherite_monstrosity.NetheriteMonstrosityAspect;
import net.goatmorreti.aspect_cataclysm.aspects.phantom_prisoner.PhantomPrisonerAspect;
import net.goatmorreti.aspect_cataclysm.enchantments.active.MaledictioBoundEnchantment;
import net.goatmorreti.aspect_cataclysm.enchantments.on_attack.TidalWakeEnchantment;
import net.goatmorreti.aspect_cataclysm.enchantments.on_attack.VoidLaserEnchantment;
import net.goatmorreti.aspect_cataclysm.enchantments.passive.EmberboundEnchantment;
import net.goatmorreti.aspect_cataclysm.transformation.MaledictusHalberdSmashAbility;
import net.goatmorreti.aspect_cataclysm.skills.content.ancient_remnant.AncientRemnantContent;
import net.goatmorreti.aspect_cataclysm.skills.content.drowned_herald.DrownedHeraldContent;
import net.goatmorreti.aspect_cataclysm.skills.content.ender_guardian.EnderGuardianContent;
import net.goatmorreti.aspect_cataclysm.skills.content.ignis.IgnisContent;
import net.goatmorreti.aspect_cataclysm.skills.content.netherite_monstrosity.NetheriteMonstrosityContent;
import net.goatmorreti.aspect_cataclysm.skills.content.phantom_prisoner.PhantomPrisonerContent;
import net.goatmorreti.shadow_slave.api.AttributeAPI;
import net.goatmorreti.shadow_slave.api.EnchantmentAPI;
import net.goatmorreti.shadow_slave.api.MemoryAPI;
import net.goatmorreti.shadow_slave.api.SkillAPI;
import net.goatmorreti.shadow_slave.api.TransformationAPI;
import net.goatmorreti.shadow_slave.registry.BonusRegistry;
import net.minecraft.world.damagesource.DamageTypes;

public class AspectCataclysmRegistry {
    public static final String SOUND_VULNERABILITY = "sound_vulnerability";
    public static final String BLAST_VULNERABILITY = "blast_vulnerability";

    public static void registerAspects() {
        PhantomPrisonerAspect.register();
        DrownedHeraldAspect.register();
        IgnisAspect.register();
        EnderGuardianAspect.register();
        NetheriteMonstrosityAspect.register();
        AncientRemnantAspect.register();
    }

    public static void registerAbilties() {
        PhantomPrisonerContent.register(SkillAPI::register);
        DrownedHeraldContent.register(SkillAPI::register);
        IgnisContent.register(SkillAPI::register);
        EnderGuardianContent.register(SkillAPI::register);
        NetheriteMonstrosityContent.register(SkillAPI::register);
        AncientRemnantContent.register(SkillAPI::register);
    }

    public static void registerTransformationAbilities() {
        TransformationAPI.registerAbility(new MaledictusHalberdSmashAbility(), ModEntities.MALEDICTUS.get());
    }

    public static void registerBonuses() {
        BonusRegistry.addVulnerabilityType(AspectCataclysmRegistry.BLAST_VULNERABILITY, DamageTypes.EXPLOSION, DamageTypes.PLAYER_EXPLOSION, DamageTypes.FIREWORKS);
        BonusRegistry.addVulnerabilityType(AspectCataclysmRegistry.SOUND_VULNERABILITY, DamageTypes.SONIC_BOOM);

        BonusRegistry.addResistanceType(BonusRegistry.CORRUPTION_RESISTANCE,
                CMDamageTypes.ABYSSAL_BURN, CMDamageTypes.FLAME_STRIKE, CMDamageTypes.DEATHLASER, CMDamageTypes.LASER,
                CMDamageTypes.EMP, CMDamageTypes.SHREDDER, CMDamageTypes.SWORD_DANCE, CMDamageTypes.PENETRATE,
                CMDamageTypes.LIGHTNING, CMDamageTypes.STORM_BRINGER);
        BonusRegistry.addResistanceType(BonusRegistry.SOUL_RESISTANCE,
                CMDamageTypes.MALEDICTIO, CMDamageTypes.MALEDICTIO_ANIMA, CMDamageTypes.MALEDICTIO_SAGITTA, CMDamageTypes.MALEDICTIO_MAGICAE);
    }

    public static void registerAttributes() {
        AttributeAPI.register("cataclysmic_veil", CataclysmicVeilAttribute::new);
        AttributeAPI.register("monstrous_hide", MonstrousHideAttribute::new);
        AttributeAPI.register("ignis_ember", IgnisEmberAttribute::new);
    }

    public static void registerEnchantments() {
        EnchantmentAPI.register("void_laser_edge", VoidLaserEnchantment::new);
        EnchantmentAPI.register("emberbound", EmberboundEnchantment::new);
        EnchantmentAPI.register("maledictio_bound", MaledictioBoundEnchantment::new);
        EnchantmentAPI.register("tidal_wake", TidalWakeEnchantment::new);
    }

    /**
     * Wires Cataclysm's own real armor lines into MemoryAPI's plain-piece armor-set registry, so
     * randomly rolling any one piece from the memory_pool tags (see data/dots/tags/items/memory_pool)
     * is recognized as a full-set memory - summon/dismiss equips or removes every piece at once,
     * same as a rolled vanilla diamond/netherite piece already does. Ignitium's elytra chestplate
     * is a separate alternate-chestplate set sharing the same helmet/leggings/boots, not a 5th
     * piece of the normal set. Bone Reptile only registers as a 2-piece [helmet, chestplate] set -
     * Cataclysm never added matching leggings/boots for that line, and the set registry supports
     * any length rather than assuming a fixed 4.
     */
    public static void registerMemoryArmorSets() {
        MemoryAPI.registerArmorSetPieces(
                ModItems.IGNITIUM_HELMET.get(), ModItems.IGNITIUM_CHESTPLATE.get(),
                ModItems.IGNITIUM_LEGGINGS.get(), ModItems.IGNITIUM_BOOTS.get());
        MemoryAPI.registerArmorSetPieces(
                ModItems.IGNITIUM_HELMET.get(), ModItems.IGNITIUM_ELYTRA_CHESTPLATE.get(),
                ModItems.IGNITIUM_LEGGINGS.get(), ModItems.IGNITIUM_BOOTS.get());
        MemoryAPI.registerArmorSetPieces(
                ModItems.CURSIUM_HELMET.get(), ModItems.CURSIUM_CHESTPLATE.get(),
                ModItems.CURSIUM_LEGGINGS.get(), ModItems.CURSIUM_BOOTS.get());
        MemoryAPI.registerArmorSetPieces(
                ModItems.BONE_REPTILE_HELMET.get(), ModItems.BONE_REPTILE_CHESTPLATE.get());
    }
}
