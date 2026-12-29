package net.yigitguven.create_shared.neoforge;

import com.reveltechnologies.revel_lib.api.BlockPos;
import com.reveltechnologies.revel_lib.api.Direction;
import com.reveltechnologies.revel_lib.api.InteractionResult;
import com.reveltechnologies.revel_lib.api.ResourceId;
import com.reveltechnologies.revel_lib.api.Vec3;
import com.reveltechnologies.revel_lib.api.block.BlockStateProperty;
import com.reveltechnologies.revel_lib.api.block.BlockStateSnapshot;
import com.reveltechnologies.revel_lib.api.blockentity.BlockEntityInstance;
import com.reveltechnologies.revel_lib.api.data.DataTag;
import com.reveltechnologies.revel_lib.api.fluid.FluidStackData;
import com.reveltechnologies.revel_lib.api.item.EquipmentSlot;
import com.reveltechnologies.revel_lib.api.item.ItemStackData;
import com.reveltechnologies.revel_lib.api.item.StatusEffectSpec;
import com.reveltechnologies.revel_lib.api.world.PlayerAccess;
import com.reveltechnologies.revel_lib.api.world.RayFilter;
import com.reveltechnologies.revel_lib.api.world.RayHitResult;
import com.reveltechnologies.revel_lib.api.world.WorldAccess;
import com.mojang.serialization.DataResult;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.yigitguven.create_shared.api.interaction.TooltipLine;
import net.yigitguven.create_shared.api.interaction.TooltipStyle;
import net.yigitguven.create_shared.api.kinetic.Axis;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class CreateSharedTypeConverters {
    public static final String COMPONENTS_SNBT_KEY = "__revel_components_snbt";
    private static Supplier<HolderLookup.Provider> clientRegistryAccess = () -> null;

    private CreateSharedTypeConverters() {
    }

    public static void setClientRegistryAccess(Supplier<HolderLookup.Provider> supplier) {
        clientRegistryAccess = supplier != null ? supplier : () -> null;
    }

    public static HolderLookup.Provider getClientRegistryAccess() {
        return clientRegistryAccess.get();
    }

    public static HolderLookup.Provider resolveRegistryAccess() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) {
            return server.registryAccess();
        }
        HolderLookup.Provider clientAccess = getClientRegistryAccess();
        if (clientAccess != null) {
            return clientAccess;
        }
        return RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY);
    }

    public static ResourceLocation toMcId(ResourceId id) {
        return ResourceLocation.fromNamespaceAndPath(id.namespace(), id.path());
    }

    public static ResourceId fromMcId(ResourceLocation id) {
        return ResourceId.of(id.getNamespace(), id.getPath());
    }

    public static net.minecraft.core.BlockPos toMcPos(BlockPos pos) {
        return new net.minecraft.core.BlockPos(pos.x(), pos.y(), pos.z());
    }

    public static BlockPos fromMcPos(net.minecraft.core.BlockPos pos) {
        return new BlockPos(pos.getX(), pos.getY(), pos.getZ());
    }

    public static net.minecraft.core.Direction toMcDirection(Direction dir) {
        return switch (dir) {
            case DOWN -> net.minecraft.core.Direction.DOWN;
            case UP -> net.minecraft.core.Direction.UP;
            case NORTH -> net.minecraft.core.Direction.NORTH;
            case SOUTH -> net.minecraft.core.Direction.SOUTH;
            case WEST -> net.minecraft.core.Direction.WEST;
            case EAST -> net.minecraft.core.Direction.EAST;
        };
    }

    public static Direction fromMcDirection(net.minecraft.core.Direction dir) {
        return switch (dir) {
            case DOWN -> Direction.DOWN;
            case UP -> Direction.UP;
            case NORTH -> Direction.NORTH;
            case SOUTH -> Direction.SOUTH;
            case WEST -> Direction.WEST;
            case EAST -> Direction.EAST;
        };
    }

    public static net.minecraft.core.Direction.Axis toMcAxis(Axis axis) {
        return switch (axis) {
            case X -> net.minecraft.core.Direction.Axis.X;
            case Y -> net.minecraft.core.Direction.Axis.Y;
            case Z -> net.minecraft.core.Direction.Axis.Z;
        };
    }

    public static Axis fromMcAxis(net.minecraft.core.Direction.Axis axis) {
        return switch (axis) {
            case X -> Axis.X;
            case Y -> Axis.Y;
            case Z -> Axis.Z;
        };
    }

    public static net.minecraft.world.phys.Vec3 toMcVec3(Vec3 vec) {
        return new net.minecraft.world.phys.Vec3(vec.x(), vec.y(), vec.z());
    }

    public static Vec3 fromMcVec3(net.minecraft.world.phys.Vec3 vec) {
        return new Vec3(vec.x, vec.y, vec.z);
    }

    public static net.minecraft.world.InteractionResult toMcInteractionResult(InteractionResult result) {
        return switch (result) {
            case SUCCESS -> net.minecraft.world.InteractionResult.SUCCESS;
            case CONSUME -> net.minecraft.world.InteractionResult.CONSUME;
            case FAIL -> net.minecraft.world.InteractionResult.FAIL;
            case PASS -> net.minecraft.world.InteractionResult.PASS;
        };
    }

    private static String toCanonicalSnbt(Tag tag) {
        if (tag == null) {
            return "";
        }
        if (tag instanceof CompoundTag ct) {
            List<String> keys = new ArrayList<>(ct.getAllKeys());
            Collections.sort(keys);
            StringBuilder sb = new StringBuilder("{");
            for (int i = 0; i < keys.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                String k = keys.get(i);
                sb.append(StringTag.quoteAndEscape(k)).append(':').append(toCanonicalSnbt(ct.get(k)));
            }
            sb.append('}');
            return sb.toString();
        }
        if (tag instanceof ListTag lt) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < lt.size(); i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(toCanonicalSnbt(lt.get(i)));
            }
            sb.append(']');
            return sb.toString();
        }
        if (tag instanceof StringTag st) {
            return StringTag.quoteAndEscape(st.getAsString());
        }
        return tag.toString();
    }

    private static boolean valuesEqual(Object a, Object b) {
        if (a == b) {
            return true;
        }
        if (a instanceof DataTag da && b instanceof DataTag db) {
            Map<String, Object> ma = da.asMap();
            Map<String, Object> mb = db.asMap();
            if (ma.size() != mb.size()) {
                return false;
            }
            for (Map.Entry<String, Object> entry : ma.entrySet()) {
                if (!mb.containsKey(entry.getKey()) || !valuesEqual(entry.getValue(), mb.get(entry.getKey()))) {
                    return false;
                }
            }
            return true;
        }
        if (a instanceof List<?> la && b instanceof List<?> lb) {
            if (la.size() != lb.size()) {
                return false;
            }
            for (int i = 0; i < la.size(); i++) {
                if (!valuesEqual(la.get(i), lb.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return Objects.equals(a, b);
    }

    public static ItemStack toMcItemStack(ItemStackData data) {
        return toMcItemStack(data, resolveRegistryAccess());
    }

    public static ItemStack toMcItemStack(ItemStackData data, HolderLookup.Provider registries) {
        if (data == null || data.isEmpty()) {
            return ItemStack.EMPTY;
        }
        Item item = BuiltInRegistries.ITEM.get(toMcId(data.itemId()));
        if (item == null) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = new ItemStack(item, data.count());
        DataTag topLevel = (data.data() != null && !data.data().isEmpty()) ? data.data().copy() : new DataTag();
        String snbt = topLevel.contains(COMPONENTS_SNBT_KEY) ? topLevel.getString(COMPONENTS_SNBT_KEY, "") : "";
        topLevel.remove(COMPONENTS_SNBT_KEY);

        boolean patchApplied = false;
        if (!snbt.isEmpty()) {
            try {
                CompoundTag parsed = TagParser.parseTag(snbt);
                HolderLookup.Provider lookup = registries != null ? registries : resolveRegistryAccess();
                var decoded = DataComponentPatch.CODEC.parse(RegistryOps.create(NbtOps.INSTANCE, lookup), parsed).result();
                if (decoded.isPresent()) {
                    stack.applyComponents(decoded.get());
                    patchApplied = true;
                }
            } catch (Exception ignored) {
            }
        }

        if (!patchApplied) {
            if (!topLevel.isEmpty()) {
                stack.set(DataComponents.CUSTOM_DATA, CustomData.of(toCompoundTag(topLevel)));
            }
        } else {
            CustomData existingCd = stack.get(DataComponents.CUSTOM_DATA);
            DataTag existingTop = existingCd != null ? fromCompoundTag(existingCd.copyTag()) : new DataTag();
            existingTop.remove(COMPONENTS_SNBT_KEY);
            if (!valuesEqual(existingTop, topLevel)) {
                if (topLevel.isEmpty()) {
                    stack.remove(DataComponents.CUSTOM_DATA);
                } else {
                    CompoundTag merged = existingCd != null ? existingCd.copyTag() : new CompoundTag();
                    for (String oldKey : existingTop.keys()) {
                        if (!topLevel.contains(oldKey)) {
                            merged.remove(oldKey);
                        }
                    }
                    Map<String, Object> existingMap = existingTop.asMap();
                    for (Map.Entry<String, Object> entry : topLevel.asMap().entrySet()) {
                        String key = entry.getKey();
                        if (!valuesEqual(existingMap.get(key), entry.getValue())) {
                            putDataTagEntry(merged, key, entry.getValue());
                        }
                    }
                    stack.set(DataComponents.CUSTOM_DATA, CustomData.of(merged));
                }
            }
        }
        return stack;
    }

    public static ItemStackData fromMcItemStack(ItemStack stack) {
        return fromMcItemStack(stack, resolveRegistryAccess());
    }

    public static ItemStackData fromMcItemStack(ItemStack stack, HolderLookup.Provider registries) {
        if (stack == null || stack.isEmpty()) {
            return ItemStackData.EMPTY;
        }
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
        DataTag data = customData != null ? fromCompoundTag(customData.copyTag()) : new DataTag();
        data.remove(COMPONENTS_SNBT_KEY);

        DataComponentPatch patch = stack.getComponentsPatch();
        if (!patch.isEmpty()) {
            HolderLookup.Provider lookup = registries != null ? registries : resolveRegistryAccess();
            DataResult<Tag> encoded = DataComponentPatch.CODEC.encodeStart(RegistryOps.create(NbtOps.INSTANCE, lookup), patch);
            encoded.result().ifPresent(tag -> {
                if (tag instanceof CompoundTag ct && !ct.isEmpty()) {
                    data.putString(COMPONENTS_SNBT_KEY, toCanonicalSnbt(ct));
                }
            });
        }
        return new ItemStackData(fromMcId(id), stack.getCount(), data);
    }

    public static FluidStack toMcFluidStack(FluidStackData data) {
        if (data == null || data.isEmpty()) {
            return FluidStack.EMPTY;
        }
        Fluid fluid = BuiltInRegistries.FLUID.get(toMcId(data.fluidId()));
        return new FluidStack(fluid, data.amountMb());
    }

    public static DataTag fromCompoundTag(CompoundTag tag) {
        DataTag data = new DataTag();
        if (tag == null) {
            return data;
        }
        for (String key : tag.getAllKeys()) {
            byte type = tag.getTagType(key);
            switch (type) {
                case Tag.TAG_BYTE -> data.putBoolean(key, tag.getBoolean(key));
                case Tag.TAG_INT, Tag.TAG_SHORT -> data.putInt(key, tag.getInt(key));
                case Tag.TAG_LONG -> data.putLong(key, tag.getLong(key));
                case Tag.TAG_FLOAT -> data.putFloat(key, tag.getFloat(key));
                case Tag.TAG_DOUBLE -> data.putDouble(key, tag.getDouble(key));
                case Tag.TAG_STRING -> data.putString(key, tag.getString(key));
                case Tag.TAG_COMPOUND -> data.putTag(key, fromCompoundTag(tag.getCompound(key)));
                case Tag.TAG_LIST -> {
                    ListTag list = tag.getList(key, Tag.TAG_STRING);
                    if (!list.isEmpty()) {
                        List<String> strings = new ArrayList<>(list.size());
                        for (int i = 0; i < list.size(); i++) {
                            strings.add(list.getString(i));
                        }
                        data.putStringList(key, strings);
                    } else {
                        ListTag tagList = tag.getList(key, Tag.TAG_COMPOUND);
                        List<DataTag> tags = new ArrayList<>(tagList.size());
                        for (int i = 0; i < tagList.size(); i++) {
                            tags.add(fromCompoundTag(tagList.getCompound(i)));
                        }
                        data.putTagList(key, tags);
                    }
                }
                default -> {
                }
            }
        }
        return data;
    }

    public static CompoundTag toCompoundTag(DataTag data) {
        CompoundTag tag = new CompoundTag();
        if (data == null) {
            return tag;
        }
        for (Map.Entry<String, Object> entry : data.asMap().entrySet()) {
            putDataTagEntry(tag, entry.getKey(), entry.getValue());
        }
        return tag;
    }

    private static void putDataTagEntry(CompoundTag tag, String key, Object value) {
        if (value instanceof Boolean b) {
            tag.putBoolean(key, b);
        } else if (value instanceof Integer i) {
            tag.putInt(key, i);
        } else if (value instanceof Long l) {
            tag.putLong(key, l);
        } else if (value instanceof Float f) {
            tag.putFloat(key, f);
        } else if (value instanceof Double d) {
            tag.putDouble(key, d);
        } else if (value instanceof String s) {
            tag.putString(key, s);
        } else if (value instanceof DataTag nested) {
            tag.put(key, toCompoundTag(nested));
        } else if (value instanceof List<?> list) {
            ListTag listTag = new ListTag();
            for (Object elem : list) {
                if (elem instanceof String s) {
                    listTag.add(StringTag.valueOf(s));
                } else if (elem instanceof DataTag dt) {
                    listTag.add(toCompoundTag(dt));
                }
            }
            tag.put(key, listTag);
        }
    }

    public static BlockStateSnapshot toSnapshot(BlockState state) {
        Map<String, Object> values = new LinkedHashMap<>();
        for (Property<?> prop : state.getProperties()) {
            values.put(prop.getName(), state.getValue(prop));
        }
        return new BlockStateSnapshot(values);
    }

    public static MutableComponent toTooltipComponent(TooltipLine line) {
        String indent = " ".repeat(line.indent() * 2);
        MutableComponent comp = line.translatable()
                ? Component.translatable(line.text(), line.args().toArray())
                : Component.literal(line.text());
        comp = Component.literal(indent).append(comp);
        ChatFormatting fmt = switch (line.style()) {
            case DEFAULT -> null;
            case GRAY -> ChatFormatting.GRAY;
            case DARK_GRAY -> ChatFormatting.DARK_GRAY;
            case WHITE -> ChatFormatting.WHITE;
            case GOLD -> ChatFormatting.GOLD;
            case YELLOW -> ChatFormatting.YELLOW;
            case GREEN -> ChatFormatting.GREEN;
            case RED -> ChatFormatting.RED;
            case AQUA -> ChatFormatting.AQUA;
            case BLUE -> ChatFormatting.BLUE;
            case LIGHT_PURPLE -> ChatFormatting.LIGHT_PURPLE;
        };
        if (fmt != null) {
            comp = comp.withStyle(fmt);
        }
        return comp;
    }

    private static final Map<Class<?>, Optional<Field>> LEVEL_FIELD_CACHE = new ConcurrentHashMap<>();
    private static final Map<Class<?>, Optional<Field>> PLAYER_FIELD_CACHE = new ConcurrentHashMap<>();

    public static WorldAccess wrapLevel(Level level) {
        return new LevelWorldBridge(level);
    }

    public static PlayerAccess wrapPlayer(Player player) {
        return new SimplePlayerAccess(player);
    }

    public static Level unwrapLevel(WorldAccess world) {
        if (world == null) {
            return null;
        }
        if (world instanceof LevelWorldBridge bridge) {
            return bridge.level();
        }
        return findFieldOfType(world, Level.class, LEVEL_FIELD_CACHE);
    }

    public static Player unwrapPlayer(PlayerAccess player) {
        if (player == null) {
            return null;
        }
        if (player instanceof SimplePlayerAccess spa) {
            return spa.player();
        }
        return findFieldOfType(player, Player.class, PLAYER_FIELD_CACHE);
    }

    @SuppressWarnings("unchecked")
    private static <T> T findFieldOfType(Object target, Class<T> fieldType, Map<Class<?>, Optional<Field>> cache) {
        Optional<Field> opt = cache.computeIfAbsent(target.getClass(), cls -> {
            Class<?> current = cls;
            while (current != null && current != Object.class) {
                for (Field f : current.getDeclaredFields()) {
                    if (fieldType.isAssignableFrom(f.getType())) {
                        f.setAccessible(true);
                        return Optional.of(f);
                    }
                }
                current = current.getSuperclass();
            }
            return Optional.empty();
        });
        if (opt.isEmpty()) {
            return null;
        }
        try {
            return (T) opt.get().get(target);
        } catch (IllegalAccessException ignored) {
            return null;
        }
    }

    public static final class LevelWorldBridge implements WorldAccess {
        private final Level level;

        public LevelWorldBridge(Level level) {
            this.level = level;
        }

        public Level level() {
            return level;
        }

        @Override public boolean isClientSide() { return level.isClientSide; }
        @Override public long getGameTime() { return level.getGameTime(); }
        @Override public long getDayTime() { return level.getDayTime(); }
        @Override public boolean isDay() { return level.isDay(); }
        @Override public boolean isNight() { return level.isNight(); }
        @Override public boolean isRaining() { return level.isRaining(); }
        @Override public boolean isThundering() { return level.isThundering(); }
        @Override public float getSunAngle() { return level.getSunAngle(1.0f); }
        @Override public boolean canSeeSky(BlockPos pos) { return level.canSeeSky(toMcPos(pos)); }
        @Override public int getSkyLight(BlockPos pos) { return level.getMaxLocalRawBrightness(toMcPos(pos)); }
        @Override public int getBlockLight(BlockPos pos) { return level.getRawBrightness(toMcPos(pos), 0); }
        @Override public int getRedstoneSignal(BlockPos pos) { return level.getBestNeighborSignal(toMcPos(pos)); }
        @Override public ResourceId getBlockId(BlockPos pos) { return fromMcId(BuiltInRegistries.BLOCK.getKey(level.getBlockState(toMcPos(pos)).getBlock())); }
        @Override public boolean isAir(BlockPos pos) { return level.getBlockState(toMcPos(pos)).isAir(); }
        @Override public boolean isBlockSolid(BlockPos pos) { return level.getBlockState(toMcPos(pos)).isSolid(); }
        @Override public boolean isBlockOpaque(BlockPos pos) { return level.getBlockState(toMcPos(pos)).canOcclude(); }
        @Override public RayHitResult raycast(Vec3 origin, Vec3 direction, double maxDistance, RayFilter filter) {
            return RayHitResult.miss(origin.add(direction.scale(maxDistance)), maxDistance);
        }
        @Override public Optional<BlockEntityInstance> getBlockEntity(BlockPos pos) {
            if (level.getBlockEntity(toMcPos(pos)) instanceof CreateSharedKineticBlockEntity be) {
                return Optional.ofNullable(be.getInstance());
            }
            return Optional.empty();
        }
        @Override public <T> Optional<T> getCapability(BlockPos pos, ResourceId capabilityId, Direction side) {
            return getBlockEntity(pos).map(be -> be.getCapability(capabilityId, side));
        }
        @Override public Set<BlockPos> findConnectedBlocks(BlockPos start, Predicate<ResourceId> blockFilter, int maxNodes) { return Set.of(); }
        @Override public void setBlock(BlockPos pos, ResourceId blockId) {
            Block block = BuiltInRegistries.BLOCK.get(toMcId(blockId));
            level.setBlock(toMcPos(pos), block.defaultBlockState(), Block.UPDATE_ALL);
        }
        @Override public BlockStateSnapshot getBlockState(BlockPos pos) { return toSnapshot(level.getBlockState(toMcPos(pos))); }
        @Override public void markDirty(BlockPos pos) {
            var be = level.getBlockEntity(toMcPos(pos));
            if (be != null) be.setChanged();
        }
        @Override public void syncBlockEntity(BlockPos pos) {
            var mcPos = toMcPos(pos);
            level.sendBlockUpdated(mcPos, level.getBlockState(mcPos), level.getBlockState(mcPos), Block.UPDATE_ALL);
        }
        @Override public void playSound(BlockPos pos, ResourceId soundId, float volume, float pitch) {}
        @Override public void spawnParticle(ResourceId particleId, double x, double y, double z, double vx, double vy, double vz) {}
    }

    public static final class SimplePlayerAccess implements PlayerAccess {
        private final Player player;

        public SimplePlayerAccess(Player player) {
            this.player = player;
        }

        public Player player() {
            return player;
        }

        @Override public java.util.UUID uuid() { return player.getUUID(); }
        @Override public String name() { return player.getName().getString(); }
        @Override public Vec3 position() { return fromMcVec3(player.position()); }
        @Override public Vec3 eyePosition() { return fromMcVec3(player.getEyePosition()); }
        @Override public Vec3 lookVector() { return fromMcVec3(player.getLookAngle()); }
        @Override public boolean isSneaking() { return player.isCrouching(); }
        @Override public boolean isCreative() { return player.isCreative(); }
        @Override public boolean isSpectator() { return player.isSpectator(); }
        @Override public float health() { return player.getHealth(); }
        @Override public float maxHealth() { return player.getMaxHealth(); }
        @Override public int foodLevel() { return player.getFoodData().getFoodLevel(); }
        @Override public int experienceLevel() { return player.experienceLevel; }
        @Override public ResourceId dimensionId() { return fromMcId(player.level().dimension().location()); }
        @Override public ItemStackData mainHand() { return fromMcItemStack(player.getMainHandItem()); }
        @Override public ItemStackData offHand() { return fromMcItemStack(player.getOffhandItem()); }
        @Override public ItemStackData equipment(EquipmentSlot slot) {
            net.minecraft.world.entity.EquipmentSlot mcSlot = switch (slot) {
                case HEAD -> net.minecraft.world.entity.EquipmentSlot.HEAD;
                case CHEST -> net.minecraft.world.entity.EquipmentSlot.CHEST;
                case LEGS -> net.minecraft.world.entity.EquipmentSlot.LEGS;
                case FEET -> net.minecraft.world.entity.EquipmentSlot.FEET;
                case MAINHAND -> net.minecraft.world.entity.EquipmentSlot.MAINHAND;
                case OFFHAND -> net.minecraft.world.entity.EquipmentSlot.OFFHAND;
                case BODY -> net.minecraft.world.entity.EquipmentSlot.BODY;
            };
            return fromMcItemStack(player.getItemBySlot(mcSlot));
        }
        @Override public boolean giveItem(ItemStackData stack) { return player.getInventory().add(toMcItemStack(stack)); }
        @Override public void sendMessage(String text) { player.sendSystemMessage(Component.literal(text)); }
        @Override public void sendActionBar(String text) { player.displayClientMessage(Component.literal(text), true); }
        @Override public void addEffect(StatusEffectSpec effect) {}
        @Override public void removeEffect(ResourceId effectId) {}
        @Override public void teleport(ResourceId dimensionId, Vec3 target) { player.teleportTo(target.x(), target.y(), target.z()); }
        @Override public boolean hasPermission(int level) { return player.hasPermissions(level); }
    }
}
