package org.walruslab.betterpeace;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static org.walruslab.betterpeace.Betterpeace.MODID;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class TrialSpawnerOnlyHandler {
    @SubscribeEvent
    public static void onMobFinalizeSpawn(MobSpawnEvent.FinalizeSpawn event) {
        if (event.getLevel().isClientSide()) {
            return;
        }

        if (!(event.getEntity() instanceof Mob mob)) {
            return;
        }

        if (mob instanceof Enemy) {
            MobSpawnType spawnType = event.getSpawnType();

            if (spawnType == MobSpawnType.TRIAL_SPAWNER)
                return;

            if (spawnType == MobSpawnType.PATROL)
                return;

            if (spawnType == MobSpawnType.EVENT)
                return;

            event.setSpawnCancelled(true);
        }
    }
}
