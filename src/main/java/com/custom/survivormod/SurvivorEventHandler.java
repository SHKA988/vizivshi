package com.custom.survivormod;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Делает зомби и разбойников агрессивными к Выжившим без конфликтов с другими модами.
 */
public class SurvivorEventHandler {

    @SubscribeEvent
    public void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;

        Entity entity = event.getEntity();
        if (entity instanceof Zombie zombie) {
            addSurvivorTargetGoal(zombie, 3);
        } else if (entity instanceof Pillager pillager) {
            addSurvivorTargetGoal(pillager, 3);
        }
    }

    private void addSurvivorTargetGoal(Mob mob, int priority) {
        for (WrappedGoal wrapped : mob.targetSelector.getAvailableGoals()) {
            if (wrapped.getGoal() instanceof TargetSurvivorGoal) {
                return;
            }
        }
        mob.targetSelector.addGoal(priority, new TargetSurvivorGoal(mob));
    }

    private static class TargetSurvivorGoal extends NearestAttackableTargetGoal<SurvivorEntity> {
        public TargetSurvivorGoal(Mob mob) {
            super(mob, SurvivorEntity.class, true);
        }
    }
}
