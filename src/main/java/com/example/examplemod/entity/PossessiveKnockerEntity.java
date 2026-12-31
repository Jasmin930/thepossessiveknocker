
package com.example.examplemod.entity;

import com.example.examplemod.item.ModItems;
import com.example.examplemod.reputation.KnockerReputationManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.UUID;

public class PossessiveKnockerEntity extends PathfinderMob implements GeoEntity {

    private final AnimatableInstanceCache geoCache =
            GeckoLibUtil.createInstanceCache(this);

    private static final String PROTECTED_PLAYER = "KnockerProtectedPlayer";
    private static final String FOLLOWING = "KnockerFollowing";
    private static final String HELP_UNTIL = "KnockerHelpUntil";
    private static final String STOLEN_ITEM = "KnockerStolenItem";
    private static final String NEXT_LORE_NOTE = "KnockerNextLoreNote";
    private static final String KNOCKER_SLEEPING = "KnockerSleeping";
    private static final String KNOCKER_SLEEP_BED = "KnockerSleepBed";
    private static final String KNOCKER_SLEEP_MESSAGE = "KnockerSleepMessage";
    private static final String KNOCKER_SLEEP_MESSAGE_PENDING = "KnockerSleepMessagePending";
    private static final String SPAWN_EFFECT_PLAYED = "KnockerSpawnEffectPlayed";
    private static final String DIALOGUE_COOLDOWN = "KnockerDialogueCooldown";
    private static final String HURT_DIALOGUE_COOLDOWN = "KnockerHurtDialogueCooldown";
    private static final String LAST_DIALOGUE_TIME = "KnockerLastDialogueTime";
    private static final String FIRST_ENCOUNTER_ESCAPE = "KnockerFirstEncounterEscape";
    private static final String FIRST_ENCOUNTER_ESCAPE_TIME = "KnockerFirstEncounterEscapeTime";
    private static final String JOURNAL_GIVEN = "KnockerJournalGiven";
    private static final String PROVOKED_PLAYER = "KnockerProvokedPlayer";
    private static final String PROVOKED_ENTITY = "KnockerProvokedEntity";

    private UUID protectedPlayerUUID = null;
    private UUID provokedPlayerUUID = null;
    private UUID provokedEntityUUID = null;

    private boolean followingPlayer = false;
    private long helpUntil = 0L;
    private ItemStackHolder stolenItemHolder = new ItemStackHolder();
    private int nextLoreNote = 0;
    private boolean knockerSleeping = false;
    private BlockPos knockerSleepBed = null;
    private boolean sleepMessagePending = false;
    private boolean firstEncounterEscape = false;

    public PossessiveKnockerEntity(
            EntityType<? extends PathfinderMob> entityType,
            Level level
    ) {
        super(entityType, level);
    }

    private static class ItemStackHolder {
        private ItemStack stack = ItemStack.EMPTY;
    }

    private ItemStack stolenItem() {
        return stolenItemHolder.stack;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(
                5,
                new WaterAvoidingRandomStrollGoal(this, 1.0D)
        );
        this.goalSelector.addGoal(
                3,
                new LookAtPlayerGoal(this, Player.class, 8.0F)
        );
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    public void setFirstEncounterEscape(boolean value) {
        this.firstEncounterEscape = value;
        this.getPersistentData().putBoolean(FIRST_ENCOUNTER_ESCAPE, value);

        if (value) {
            this.getPersistentData().putLong(
                    FIRST_ENCOUNTER_ESCAPE_TIME,
                    this.level().getGameTime() + 20L * 12L
            );
        }
    }

    public boolean isFirstEncounterEscape() {
        return firstEncounterEscape;
    }

    @Override
    public void onAddedToWorld() {
        super.onAddedToWorld();

        if (this.level().isClientSide) {
            return;
        }

        if (!this.getPersistentData().getBoolean(SPAWN_EFFECT_PLAYED)) {
            playSpawnEffect();
            this.getPersistentData().putBoolean(SPAWN_EFFECT_PLAYED, true);
        }
    }

    private void playSpawnEffect() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        serverLevel.playSound(
                null,
                this.blockPosition(),
                SoundEvents.ENDERMAN_TELEPORT,
                SoundSource.HOSTILE,
                0.8F,
                0.65F
        );

        serverLevel.sendParticles(
                ParticleTypes.PORTAL,
                this.getX(),
                this.getY() + 1.0D,
                this.getZ(),
                25,
                0.45D,
                0.8D,
                0.45D,
                0.05D
        );

        serverLevel.sendParticles(
                ParticleTypes.SMOKE,
                this.getX(),
                this.getY() + 0.8D,
                this.getZ(),
                8,
                0.3D,
                0.5D,
                0.3D,
                0.02D
        );
    }

    public ItemStack getStolenItem() {
        return stolenItemHolder.stack;
    }

    public void setStolenItem(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            stolenItemHolder.stack = ItemStack.EMPTY;
        } else {
            stolenItemHolder.stack = stack.copy();
        }
    }

    public int getNextLoreNote() {
        return nextLoreNote;
    }

    public void setNextLoreNote(int value) {
        nextLoreNote = Math.max(0, value);
    }

    private boolean canSpeak() {
        long cooldown = this.getPersistentData().getLong(DIALOGUE_COOLDOWN);
        return this.level().getGameTime() >= cooldown;
    }

    private boolean canReactToHit() {
        long cooldown = this.getPersistentData().getLong(HURT_DIALOGUE_COOLDOWN);
        return this.level().getGameTime() >= cooldown;
    }

    private void setDialogueCooldown(long ticks) {
        this.getPersistentData().putLong(
                DIALOGUE_COOLDOWN,
                this.level().getGameTime() + ticks
        );

        this.getPersistentData().putLong(
                LAST_DIALOGUE_TIME,
                this.level().getGameTime()
        );
    }

    private void setHurtDialogueCooldown(long ticks) {
        this.getPersistentData().putLong(
                HURT_DIALOGUE_COOLDOWN,
                this.level().getGameTime() + ticks
        );
    }

    private void say(ServerPlayer player, String message) {
        if (player == null || !canSpeak()) {
            return;
        }

        player.sendSystemMessage(
                Component.literal("Knocker: \"" + message + "\"")
        );

        setDialogueCooldown(300L);
    }

    // =========================================================
    // ПРОВОКАЦИЯ ИГРОКОМ
    // =========================================================

    private void setProvokedPlayer(ServerPlayer player) {
        if (player == null) {
            return;
        }

        this.provokedPlayerUUID = player.getUUID();
        this.getPersistentData().putUUID(PROVOKED_PLAYER, player.getUUID());
    }

    private boolean wasProvokedBy(ServerPlayer player) {
        if (player == null) {
            return false;
        }

        if (provokedPlayerUUID == null) {
            CompoundTag data = this.getPersistentData();

            if (data.hasUUID(PROVOKED_PLAYER)) {
                provokedPlayerUUID = data.getUUID(PROVOKED_PLAYER);
            }
        }

        return provokedPlayerUUID != null
                && provokedPlayerUUID.equals(player.getUUID());
    }

    private void clearProvokedPlayer() {
        provokedPlayerUUID = null;
        this.getPersistentData().remove(PROVOKED_PLAYER);
    }

    // =========================================================
    // ПРОВОКАЦИЯ МОДОВОЙ СУЩНОСТЬЮ
    // =========================================================

    private void setProvokedEntity(LivingEntity entity) {
        if (entity == null || entity == this) {
            return;
        }

        this.provokedEntityUUID = entity.getUUID();
        this.getPersistentData().putUUID(PROVOKED_ENTITY, entity.getUUID());
    }

    private boolean wasProvokedByEntity(LivingEntity entity) {
        if (entity == null || entity == this) {
            return false;
        }

        if (provokedEntityUUID == null) {
            CompoundTag data = this.getPersistentData();

            if (data.hasUUID(PROVOKED_ENTITY)) {
                provokedEntityUUID = data.getUUID(PROVOKED_ENTITY);
            }
        }

        return provokedEntityUUID != null
                && provokedEntityUUID.equals(entity.getUUID());
    }

    private void clearProvokedEntity() {
        provokedEntityUUID = null;
        this.getPersistentData().remove(PROVOKED_ENTITY);
    }

    private boolean isModdedEntity(LivingEntity entity) {
        if (entity == null) {
            return false;
        }

        return !"minecraft".equals(
                EntityType.getKey(entity.getType()).getNamespace()
        );
    }

    private LivingEntity getProvokedEntity() {
        if (this.level().getServer() == null) {
            return null;
        }

        if (provokedEntityUUID == null) {
            CompoundTag data = this.getPersistentData();

            if (data.hasUUID(PROVOKED_ENTITY)) {
                provokedEntityUUID = data.getUUID(PROVOKED_ENTITY);
            }
        }

        if (provokedEntityUUID == null) {
            return null;
        }

        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return null;
        }

        for (LivingEntity entity : serverLevel.getEntitiesOfClass(
                LivingEntity.class,
                this.getBoundingBox().inflate(128.0D)
        )) {
            if (entity.getUUID().equals(provokedEntityUUID)) {
                return entity;
            }
        }

        return null;
    }

    // =========================================================
    // УДАР ПО KNOCKER
    // =========================================================

    @Override
    public boolean hurt(
            net.minecraft.world.damagesource.DamageSource source,
            float amount
    ) {
        if (source.getEntity() instanceof ServerPlayer player) {
            int reputation = KnockerReputationManager.getReputation(player);

            if (reputation >= 40) {
                boolean damaged = super.hurt(source, amount);

                if (damaged) {
                    this.setTarget(null);

                    if (wasProvokedBy(player)) {
                        clearProvokedPlayer();
                    }

                    if (canReactToHit()) {
                        String message;

                        if (reputation >= 100) {
                            message = randomForgivingMessage100();
                        } else if (reputation >= 80) {
                            message = randomForgivingMessage80();
                        } else if (reputation >= 60) {
                            message = randomForgivingMessage60();
                        } else {
                            message = randomForgivingMessage40();
                        }

                        player.sendSystemMessage(
                                Component.literal("Knocker: \"" + message + "\"")
                        );

                        setHurtDialogueCooldown(100L);
                    }

                    return true;
                }

                return false;
            }

            boolean damaged = super.hurt(source, amount);

            if (damaged) {
                KnockerReputationManager.recordAttack(player, Math.max(4, Math.round(amount)));
                setProvokedPlayer(player);
                this.setTarget(player);

                if (canReactToHit()) {
                    player.sendSystemMessage(
                            Component.literal(
                                    "Knocker: \"" + getHostileResponse(reputation) + "\""
                            )
                    );

                    setHurtDialogueCooldown(100L);
                }
            }

            return damaged;
        }

        if (source.getEntity() instanceof LivingEntity attacker
                && attacker != this
                && isModdedEntity(attacker)) {

            boolean damaged = super.hurt(source, amount);

            if (damaged) {
                setProvokedEntity(attacker);
                clearProvokedPlayer();
                this.setTarget(attacker);
            }

            return damaged;
        }

        return super.hurt(source, amount);
    }

    private String getHostileResponse(int reputation) {
        String[] messages = {
                "You attacked me.",
                "Don't touch me again.",
                "Why would you do that?",
                "You should not have done that.",
                "Back away from me.",
                "Try that again.",
                "You want a fight?",
                "I warned you.",
                "Don't make me angry.",
                "You really shouldn't have done that.",
                "I won't forgive that.",
                "You had your chance.",
                "Stay away from me.",
                "You chose this.",
                "Now leave me alone."
        };

        return messages[this.random.nextInt(messages.length)];
    }

    private String randomForgivingMessage40() {
        String[] messages = {
                "That hurt... But I'll forgive you.",
                "Please don't do that again.",
                "I know you didn't mean it.",
                "You hurt me... but I'm not angry.",
                "It's okay. I won't hold it against you.",
                "I suppose I deserved worse once.",
                "I'm not going to fight you.",
                "Just... be careful next time.",
                "I know you didn't mean to hurt me.",
                "It's fine. I'm still here."
        };

        return messages[this.random.nextInt(messages.length)];
    }

    private String randomForgivingMessage60() {
        String[] messages = {
                "That hurt... but I forgive you.",
                "I know you didn't mean it.",
                "You could never make me hate you.",
                "I'm not going to fight you.",
                "It's fine. Just... don't make a habit of it.",
                "Even now, I still trust you.",
                "I know your heart better than that.",
                "I won't hold this against you.",
                "You don't have to be afraid of me.",
                "We're still okay."
        };

        return messages[this.random.nextInt(messages.length)];
    }

    private String randomForgivingMessage80() {
        String[] messages = {
                "That hurt... I know you didn't mean it.",
                "I forgive you. I always seem to.",
                "You don't have to be afraid of me.",
                "Even if you hurt me, I won't hurt you back.",
                "I know you better than that.",
                "It's okay. I'm still here.",
                "I could never stay angry with you.",
                "You mean more to me than a little pain.",
                "I know you didn't mean to do that.",
                "It's alright. Come here."
        };

        return messages[this.random.nextInt(messages.length)];
    }

    private String randomForgivingMessage100() {
        String[] messages = {
                "...That hurt. But I could never hold it against you. Not you.",
                "You could break me apart and I'd still forgive you.",
                "I know your heart. You wouldn't hurt me on purpose.",
                "Even if everyone else turned against you, I wouldn't.",
                "I trust you completely.",
                "You don't have to apologize. I'm not angry.",
                "I'd rather be hurt by you than abandoned again.",
                "You could hurt me a hundred times. I'd still come back.",
                "I know you. That's enough for me.",
                "I could never hate you.",
                "Even your worst moments don't scare me away.",
                "I forgive you. Always."
        };

        return messages[this.random.nextInt(messages.length)];
    }

    // =========================================================
    // ЗАЩИЩАЕМЫЙ ИГРОК
    // =========================================================

    public void setProtectedPlayer(ServerPlayer player) {
        if (player == null) {
            return;
        }

        this.protectedPlayerUUID = player.getUUID();
        this.getPersistentData().putUUID(PROTECTED_PLAYER, player.getUUID());
    }

    public ServerPlayer getProtectedPlayer() {
        if (this.level().getServer() == null) {
            return null;
        }

        if (this.protectedPlayerUUID == null) {
            CompoundTag data = this.getPersistentData();

            if (data.hasUUID(PROTECTED_PLAYER)) {
                this.protectedPlayerUUID = data.getUUID(PROTECTED_PLAYER);
            }
        }

        if (this.protectedPlayerUUID == null) {
            return null;
        }

        return this.level().getServer()
                .getPlayerList()
                .getPlayer(this.protectedPlayerUUID);
    }

    // =========================================================
    // ПОМОЩЬ
    // =========================================================

    public void callForHelp(ServerPlayer player) {
        if (player == null) {
            return;
        }

        if (KnockerReputationManager.getReputation(player) < 40) {
            return;
        }

        setProtectedPlayer(player);

        this.helpUntil = this.tickCount + 20L * 30L;
        this.getPersistentData().putLong(HELP_UNTIL, this.helpUntil);
        this.setTarget(null);

        this.getNavigation().moveTo(player, 1.25D);
    }

    // =========================================================
    // СЛЕДОВАНИЕ
    // =========================================================

    private void tryStartFollowing() {
        if (this.level().isClientSide || this.tickCount % 100 != 0 || followingPlayer) {
            return;
        }

        ServerPlayer nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        for (ServerPlayer player : this.level().getEntitiesOfClass(
                ServerPlayer.class,
                this.getBoundingBox().inflate(24.0D)
        )) {
            int reputation = KnockerReputationManager.getReputation(player);

            if (reputation < 40) {
                continue;
            }

            double distance = this.distanceToSqr(player);

            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearest = player;
            }
        }

        if (nearest == null) {
            return;
        }

        int reputation = KnockerReputationManager.getReputation(nearest);
        int chance;

        if (reputation >= 90) {
            chance = 45;
        } else if (reputation >= 80) {
            chance = 35;
        } else if (reputation >= 70) {
            chance = 25;
        } else if (reputation >= 60) {
            chance = 15;
        } else {
            chance = 7;
        }

        if (this.random.nextInt(100) < chance) {
            protectedPlayerUUID = nearest.getUUID();
            followingPlayer = true;

            this.getPersistentData().putUUID(PROTECTED_PLAYER, nearest.getUUID());
            this.getPersistentData().putBoolean(FOLLOWING, true);
        }
    }

    // =========================================================
    // ПОИСК ВРАГА ДЛЯ ЗАЩИТЫ
    // =========================================================

    private LivingEntity findEnemyForPlayer(ServerPlayer player) {
        if (player == null) {
            return null;
        }

        LivingEntity attacker = player.getLastHurtByMob();

        if (attacker != null
                && attacker.isAlive()
                && attacker != this
                && attacker != player
                && attacker.distanceToSqr(player) <= 24.0D) {

            if (isModdedEntity(attacker) || attacker instanceof Enemy) {
                return attacker;
            }
        }

        LivingEntity nearestEnemy = null;
        double nearestDistance = Double.MAX_VALUE;

        for (LivingEntity entity : this.level().getEntitiesOfClass(
                LivingEntity.class,
                player.getBoundingBox().inflate(16.0D)
        )) {
            if (entity == this || entity == player || !entity.isAlive()) {
                continue;
            }

            if (isModdedEntity(entity) || !(entity instanceof Enemy)) {
                continue;
            }

            double distance = entity.distanceToSqr(player);

            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestEnemy = entity;
            }
        }

        return nearestEnemy;
    }

    // =========================================================
    // СОН
    // =========================================================

    private void trySleepWithPlayer(ServerPlayer player) {
        if (player == null
                || KnockerReputationManager.getReputation(player) < 80
                || knockerSleeping
                || !player.isSleeping()
                || this.isDeadOrDying()) {
            return;
        }

        BlockPos playerPos = player.blockPosition();
        BlockPos playerBed = null;

        for (BlockPos pos : BlockPos.betweenClosed(
                playerPos.offset(-3, -2, -3),
                playerPos.offset(3, 2, 3)
        )) {
            if (this.level().getBlockState(pos).getBlock() instanceof BedBlock) {
                playerBed = pos.immutable();
                break;
            }
        }

        if (playerBed == null) {
            return;
        }

        BlockPos bestBed = null;
        double bestDistance = Double.MAX_VALUE;

        for (BlockPos pos : BlockPos.betweenClosed(
                playerBed.offset(-5, -2, -5),
                playerBed.offset(5, 2, 5)
        )) {
            if (pos.equals(playerBed)) {
                continue;
            }

            if (!(this.level().getBlockState(pos).getBlock() instanceof BedBlock)) {
                continue;
            }

            double distance = this.distanceToSqr(
                    pos.getX() + 0.5D,
                    pos.getY(),
                    pos.getZ() + 0.5D
            );

            if (distance < bestDistance) {
                bestDistance = distance;
                bestBed = pos.immutable();
            }
        }

        if (bestBed == null) {
            return;
        }

        double bedX = bestBed.getX() + 0.5D;
        double bedY = bestBed.getY();
        double bedZ = bestBed.getZ() + 0.5D;

        double distance = this.distanceToSqr(bedX, bedY, bedZ);

        if (distance > 2.25D) {
            this.getNavigation().moveTo(bedX, bedY, bedZ, 1.0D);
            this.getLookControl().setLookAt(
                    bedX,
                    bedY + 0.5D,
                    bedZ,
                    30.0F,
                    30.0F
            );
            return;
        }

        this.getNavigation().stop();
        this.setTarget(null);
        this.setPos(bedX, bedY, bedZ);
        this.setDeltaMovement(0.0D, 0.0D, 0.0D);
        this.startSleeping(bestBed);

        if (this.isSleeping()) {
            this.knockerSleeping = true;
            this.knockerSleepBed = bestBed;

            this.getPersistentData().putBoolean(KNOCKER_SLEEPING, true);
            this.getPersistentData().putLong(KNOCKER_SLEEP_BED, bestBed.asLong());
            this.getPersistentData().putLong(
                    KNOCKER_SLEEP_MESSAGE,
                    this.level().getGameTime() + 10L
            );

            this.sleepMessagePending = true;
            this.getPersistentData().putBoolean(KNOCKER_SLEEP_MESSAGE_PENDING, true);
        }
    }

    private void checkKnockerWakeUp(ServerPlayer player) {
        if (!knockerSleeping || (player != null && player.isSleeping())) {
            return;
        }

        if (this.isSleeping()) {
            this.stopSleeping();
        }

        knockerSleeping = false;
        knockerSleepBed = null;

        this.getPersistentData().putBoolean(KNOCKER_SLEEPING, false);
        this.getPersistentData().remove(KNOCKER_SLEEP_BED);

        sleepMessagePending = true;
        this.getPersistentData().putBoolean(KNOCKER_SLEEP_MESSAGE_PENDING, true);
        this.getPersistentData().putLong(
                KNOCKER_SLEEP_MESSAGE,
                this.level().getGameTime() + 10L
        );
    }

    private String randomSleepMessage() {
        String[] messages = {
                "I slept better than I expected.",
                "You were quiet. I liked that.",
                "I forgot what it felt like to sleep beside someone.",
                "Don't get used to waking up alone.",
                "For a moment... everything felt normal.",
                "I haven't slept that peacefully in a long time.",
                "It was nice having someone nearby.",
                "I almost forgot where I was.",
                "You make this place feel less empty.",
                "I think I actually rested."
        };

        return messages[this.random.nextInt(messages.length)];
    }

    private void sendSleepMessageIfReady(ServerPlayer player) {
        if (!sleepMessagePending) {
            return;
        }

        long messageTime = this.getPersistentData().getLong(KNOCKER_SLEEP_MESSAGE);

        if (this.level().getGameTime() < messageTime) {
            return;
        }

        sleepMessagePending = false;
        this.getPersistentData().putBoolean(KNOCKER_SLEEP_MESSAGE_PENDING, false);

        if (KnockerReputationManager.getReputation(player) >= 80) {
            if (!canSpeak()) {
                return;
            }

            player.sendSystemMessage(
                    Component.literal("Knocker: \"" + randomSleepMessage() + "\"")
            );

            setDialogueCooldown(300L);
        }
    }

    // =========================================================
    // ПЕРВЫЙ ЭНКАУНТЕР
    // =========================================================

    private boolean handleFirstEncounterEscape() {
        if (!firstEncounterEscape) {
            return false;
        }

        long escapeTime = this.getPersistentData().getLong(FIRST_ENCOUNTER_ESCAPE_TIME);

        if (escapeTime <= 0L) {
            escapeTime = this.level().getGameTime() + 20L * 12L;
            this.getPersistentData().putLong(FIRST_ENCOUNTER_ESCAPE_TIME, escapeTime);
        }

        if (this.level().getGameTime() >= escapeTime) {
            firstEncounterEscape = false;
            this.getPersistentData().putBoolean(FIRST_ENCOUNTER_ESCAPE, false);
            return false;
        }

        ServerPlayer nearest = null;
        double nearestDistance = Double.MAX_VALUE;

        for (ServerPlayer player : this.level().getEntitiesOfClass(
                ServerPlayer.class,
                this.getBoundingBox().inflate(20.0D)
        )) {
            double distance = this.distanceToSqr(player);

            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearest = player;
            }
        }

        if (nearest == null) {
            return true;
        }

        double dx = this.getX() - nearest.getX();
        double dz = this.getZ() - nearest.getZ();
        double length = Math.sqrt(dx * dx + dz * dz);

        if (length > 0.01D) {
            double targetX = this.getX() + (dx / length) * 6.0D;
            double targetZ = this.getZ() + (dz / length) * 6.0D;

            this.getNavigation().moveTo(
                    targetX,
                    this.getY(),
                    targetZ,
                    1.25D
            );
        }

        this.getLookControl().setLookAt(nearest, 30.0F, 30.0F);
        this.setTarget(null);
        return true;
    }

    // =========================================================
    // THE WEIGHT OF BEING — ВЫДАЧА КНИГИ ОДИН РАЗ НА ИГРОКА
    // =========================================================

    private void tryGiveJournalToNearbyPlayer() {
        if (this.level().isClientSide
                || !(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        ServerPlayer nearestPlayer = null;
        double nearestDistance = Double.MAX_VALUE;

        for (ServerPlayer player : serverLevel.getEntitiesOfClass(
                ServerPlayer.class,
                this.getBoundingBox().inflate(6.0D)
        )) {
            if (!player.isAlive()) {
                continue;
            }

            if (KnockerReputationManager.getReputation(player) < 80) {
                continue;
            }

            if (player.getPersistentData().getBoolean(JOURNAL_GIVEN)) {
                continue;
            }

            double distance = this.distanceToSqr(player);

            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestPlayer = player;
            }
        }

        if (nearestPlayer == null) {
            return;
        }

        double dx = nearestPlayer.getX() - this.getX();
        double dz = nearestPlayer.getZ() - this.getZ();
        double length = Math.sqrt(dx * dx + dz * dz);

        if (length < 0.001D) {
            dx = 0.0D;
            dz = 1.0D;
            length = 1.0D;
        }

        dx /= length;
        dz /= length;

        ItemStack journal = new ItemStack(ModItems.KNOCKER_JOURNAL.get());

        ItemEntity bookEntity = new ItemEntity(
                serverLevel,
                this.getX() + dx * 0.8D,
                this.getY() + 0.8D,
                this.getZ() + dz * 0.8D,
                journal
        );

        bookEntity.setPickUpDelay(10);
        bookEntity.setDeltaMovement(dx * 0.22D, 0.18D, dz * 0.22D);

        if (serverLevel.addFreshEntity(bookEntity)) {
            nearestPlayer.getPersistentData().putBoolean(JOURNAL_GIVEN, true);

            nearestPlayer.sendSystemMessage(
                    Component.literal(
                            "Knocker: \"I thought you should read this.\""
                    )
            );
        }
    }

    // =========================================================
    // AI
    // =========================================================

    @Override
    public void aiStep() {
        super.aiStep();

        if (this.level().isClientSide) {
            return;
        }

        if (handleFirstEncounterEscape()) {
            return;
        }

        KnockerWorldBehavior.tick(this);

        // Книга выдаётся один раз, если репутация игрока достигла 80.
        tryGiveJournalToNearbyPlayer();

        if (this.tickCount % 100 == 0) {
            KnockerWorldBehavior.tryGiveStolenItem(this);
        }

        LivingEntity currentTarget = this.getTarget();

        if (currentTarget instanceof ServerPlayer targetPlayer) {
            int targetReputation =
                    KnockerReputationManager.getReputation(targetPlayer);

            if (targetReputation >= 40) {
                this.setTarget(null);

                if (wasProvokedBy(targetPlayer)) {
                    clearProvokedPlayer();
                }
            } else if (!wasProvokedBy(targetPlayer)) {
                this.setTarget(null);
            }
        }

        currentTarget = this.getTarget();

        if (currentTarget != null
                && !(currentTarget instanceof ServerPlayer)
                && isModdedEntity(currentTarget)
                && !wasProvokedByEntity(currentTarget)) {
            this.setTarget(null);
        }

        currentTarget = this.getTarget();

        if (currentTarget instanceof ServerPlayer targetPlayer) {
            int targetReputation =
                    KnockerReputationManager.getReputation(targetPlayer);

            if (targetReputation < 40 && wasProvokedBy(targetPlayer)) {
                if (targetPlayer.isAlive()) {
                    this.getNavigation().moveTo(targetPlayer, 1.25D);
                    this.getLookControl().setLookAt(targetPlayer, 30.0F, 30.0F);

                    if (this.distanceToSqr(targetPlayer) <= 6.25D
                            && this.tickCount % 20 == 0) {
                        this.swing(InteractionHand.MAIN_HAND);
                        targetPlayer.hurt(
                                this.damageSources().mobAttack(this),
                                8.0F
                        );
                    }
                } else {
                    this.setTarget(null);
                    clearProvokedPlayer();
                }

                return;
            } else {
                this.setTarget(null);
            }
        }

        ServerPlayer player = getProtectedPlayer();

        if (player == null) {
            tryStartFollowing();
            player = getProtectedPlayer();
        }

        if (player == null) {
            if (this.getTarget() instanceof ServerPlayer) {
                this.setTarget(null);
            }
            return;
        }

        if (KnockerReputationManager.getReputation(player) >= 80) {
            if (player.isSleeping()) {
                trySleepWithPlayer(player);
            } else {
                checkKnockerWakeUp(player);
            }

            sendSleepMessageIfReady(player);
        }

        if (knockerSleeping) {
            return;
        }

        if (!player.isAlive()) {
            this.setTarget(null);
            followingPlayer = false;
            this.getPersistentData().putBoolean(FOLLOWING, false);
            return;
        }

        tryStartFollowing();

        int reputation = KnockerReputationManager.getReputation(player);

        if (reputation >= 40) {
            LivingEntity attacker = findEnemyForPlayer(player);

            if (attacker != null
                    && attacker.isAlive()
                    && attacker != this
                    && attacker != player) {
                if (isModdedEntity(attacker)) {
                    setProvokedEntity(attacker);
                }

                this.setTarget(attacker);
            }
        }

        if (helpUntil > this.tickCount) {
            this.getNavigation().moveTo(player, 1.25D);
            this.getLookControl().setLookAt(player, 30.0F, 30.0F);
        } else if (followingPlayer && reputation >= 40) {
            double distance = this.distanceToSqr(player);

            if (distance > 25.0D && this.tickCount % 10 == 0) {
                this.getNavigation().moveTo(player, 1.2D);
                this.getLookControl().setLookAt(player, 30.0F, 30.0F);
            }

            // Keep a chunk-loaded companion from getting permanently stranded.
            if (distance > 1600.0D && this.tickCount % 40 == 0) {
                double angle = this.random.nextDouble() * Math.PI * 2.0D;
                double x = player.getX() + Math.cos(angle) * 2.0D;
                double z = player.getZ() + Math.sin(angle) * 2.0D;
                this.randomTeleport(x, player.getY(), z, false);
            }
        }

        LivingEntity target = this.getTarget();

        if (target != null) {
            if (target instanceof ServerPlayer targetPlayer) {
                int targetReputation =
                        KnockerReputationManager.getReputation(targetPlayer);

                if (targetReputation >= 40 || !wasProvokedBy(targetPlayer)) {
                    this.setTarget(null);
                    return;
                }
            }

            if (isModdedEntity(target) && !wasProvokedByEntity(target)) {
                this.setTarget(null);
                return;
            }

            if (!target.isAlive()) {
                this.setTarget(null);

                if (isModdedEntity(target)) {
                    clearProvokedEntity();
                }

                return;
            }

            if (target == player) {
                this.setTarget(null);
                return;
            }

            this.getNavigation().moveTo(target, 1.2D);
            this.getLookControl().setLookAt(target, 30.0F, 30.0F);

            if (this.distanceToSqr(target) <= 6.25D
                    && this.tickCount % 20 == 0) {
                this.swing(InteractionHand.MAIN_HAND);
                target.hurt(
                        this.damageSources().mobAttack(this),
                        8.0F
                );
            }
        }
    }

    // =========================================================
    // NBT SAVE
    // =========================================================

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);

        if (protectedPlayerUUID != null) {
            tag.putUUID(PROTECTED_PLAYER, protectedPlayerUUID);
        }

        if (provokedPlayerUUID != null) {
            tag.putUUID(PROVOKED_PLAYER, provokedPlayerUUID);
        }

        if (provokedEntityUUID != null) {
            tag.putUUID(PROVOKED_ENTITY, provokedEntityUUID);
        }

        tag.putBoolean(FOLLOWING, followingPlayer);
        tag.putLong(HELP_UNTIL, helpUntil);

        if (!stolenItem().isEmpty()) {
            tag.put(STOLEN_ITEM, stolenItem().save(new CompoundTag()));
        }

        tag.putInt(NEXT_LORE_NOTE, nextLoreNote);
        tag.putBoolean(KNOCKER_SLEEPING, knockerSleeping);

        if (knockerSleepBed != null) {
            tag.putLong(KNOCKER_SLEEP_BED, knockerSleepBed.asLong());
        }

        tag.putLong(
                KNOCKER_SLEEP_MESSAGE,
                this.getPersistentData().getLong(KNOCKER_SLEEP_MESSAGE)
        );

        tag.putBoolean(KNOCKER_SLEEP_MESSAGE_PENDING, sleepMessagePending);

        tag.putLong(
                DIALOGUE_COOLDOWN,
                this.getPersistentData().getLong(DIALOGUE_COOLDOWN)
        );

        tag.putLong(
                HURT_DIALOGUE_COOLDOWN,
                this.getPersistentData().getLong(HURT_DIALOGUE_COOLDOWN)
        );

        tag.putLong(
                LAST_DIALOGUE_TIME,
                this.getPersistentData().getLong(LAST_DIALOGUE_TIME)
        );

        tag.putBoolean(
                SPAWN_EFFECT_PLAYED,
                this.getPersistentData().getBoolean(SPAWN_EFFECT_PLAYED)
        );

        tag.putBoolean(FIRST_ENCOUNTER_ESCAPE, firstEncounterEscape);

        tag.putLong(
                FIRST_ENCOUNTER_ESCAPE_TIME,
                this.getPersistentData().getLong(FIRST_ENCOUNTER_ESCAPE_TIME)
        );
    }

    // =========================================================
    // NBT LOAD
    // =========================================================

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);

        if (tag.hasUUID(PROTECTED_PLAYER)) {
            protectedPlayerUUID = tag.getUUID(PROTECTED_PLAYER);
        }

        if (tag.hasUUID(PROVOKED_PLAYER)) {
            provokedPlayerUUID = tag.getUUID(PROVOKED_PLAYER);
        }

        if (tag.hasUUID(PROVOKED_ENTITY)) {
            provokedEntityUUID = tag.getUUID(PROVOKED_ENTITY);
        }

        followingPlayer = tag.getBoolean(FOLLOWING);
        helpUntil = tag.getLong(HELP_UNTIL);

        if (tag.contains(STOLEN_ITEM)) {
            stolenItemHolder.stack = ItemStack.of(tag.getCompound(STOLEN_ITEM));
        } else {
            stolenItemHolder.stack = ItemStack.EMPTY;
        }

        nextLoreNote = tag.getInt(NEXT_LORE_NOTE);
        knockerSleeping = tag.getBoolean(KNOCKER_SLEEPING);

        if (tag.contains(KNOCKER_SLEEP_BED)) {
            knockerSleepBed = BlockPos.of(tag.getLong(KNOCKER_SLEEP_BED));
        }

        if (tag.contains(KNOCKER_SLEEP_MESSAGE)) {
            this.getPersistentData().putLong(
                    KNOCKER_SLEEP_MESSAGE,
                    tag.getLong(KNOCKER_SLEEP_MESSAGE)
            );
        }

        sleepMessagePending = tag.getBoolean(KNOCKER_SLEEP_MESSAGE_PENDING);
        this.getPersistentData().putBoolean(
                KNOCKER_SLEEP_MESSAGE_PENDING,
                sleepMessagePending
        );

        if (tag.contains(DIALOGUE_COOLDOWN)) {
            this.getPersistentData().putLong(
                    DIALOGUE_COOLDOWN,
                    tag.getLong(DIALOGUE_COOLDOWN)
            );
        }

        if (tag.contains(HURT_DIALOGUE_COOLDOWN)) {
            this.getPersistentData().putLong(
                    HURT_DIALOGUE_COOLDOWN,
                    tag.getLong(HURT_DIALOGUE_COOLDOWN)
            );
        }

        if (tag.contains(LAST_DIALOGUE_TIME)) {
            this.getPersistentData().putLong(
                    LAST_DIALOGUE_TIME,
                    tag.getLong(LAST_DIALOGUE_TIME)
            );
        }

        if (tag.getBoolean(SPAWN_EFFECT_PLAYED)) {
            this.getPersistentData().putBoolean(SPAWN_EFFECT_PLAYED, true);
        }

        firstEncounterEscape = tag.getBoolean(FIRST_ENCOUNTER_ESCAPE);
        this.getPersistentData().putBoolean(
                FIRST_ENCOUNTER_ESCAPE,
                firstEncounterEscape
        );

        if (tag.contains(FIRST_ENCOUNTER_ESCAPE_TIME)) {
            this.getPersistentData().putLong(
                    FIRST_ENCOUNTER_ESCAPE_TIME,
                    tag.getLong(FIRST_ENCOUNTER_ESCAPE_TIME)
            );
        }
    }

    // =========================================================
    // ATTRIBUTES
    // =========================================================

    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D);
    }

    // =========================================================
    // GECKOLIB
    // =========================================================

    @Override
    public void registerControllers(
            AnimatableManager.ControllerRegistrar controllers
    ) {
        controllers.add(
                new AnimationController<>(
                        this,
                        "knocker_controller",
                        5,
                        state -> {
                            if (this.knockerSleeping) {
                                return state.setAndContinue(
                                        RawAnimation.begin()
                                                .thenLoop("animation.knocker.idle")
                                );
                            }

                            if (this.getTarget() != null && state.isMoving()) {
                                return state.setAndContinue(
                                        RawAnimation.begin()
                                                .thenLoop("animation.knocker.run")
                                );
                            }

                            if (state.isMoving()) {
                                return state.setAndContinue(
                                        RawAnimation.begin()
                                                .thenLoop("animation.knocker.walk")
                                );
                            }

                            return state.setAndContinue(
                                    RawAnimation.begin()
                                            .thenLoop("animation.knocker.idle")
                            );
                        }
                )
        );
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }
}
