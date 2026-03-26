package owmii.lib.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

@SuppressWarnings("unchecked")
public class Registry<T> {
    private final LinkedHashMap<ResourceLocation, List<RegistryObject<? extends T>>> objects;
    private final Class<T> clazz;
    private final String id;
    private final DeferredRegister<T> register;
    private boolean frozen;

    public Registry(Class<T> clazz, String id) {
        this(clazz, new LinkedHashMap<>(), id);
    }

    public Registry(Class<T> clazz, Registry<T> registry, String id) {
        this(clazz, registry.objects, id);
    }

    public Registry(Class<T> clazz, LinkedHashMap<ResourceLocation, List<RegistryObject<? extends T>>> objects, String id) {
        this.clazz = clazz;
        this.id = id;
        this.objects = new LinkedHashMap<>(objects);
        this.register = createDeferredRegister();
    }

    public <E extends Entity> RegistryObject<EntityType<E>> register(String name, EntityType.EntityFactory<E> factory, MobCategory category, float width, float height, int updateInterval, int range, boolean sendVelocity) {
        ResourceLocation key = new ResourceLocation(this.id, name);
        DeferredRegister<EntityType<?>> entityRegister = (DeferredRegister<EntityType<?>>) (DeferredRegister<?>) this.register;
        RegistryObject<EntityType<E>> object = (RegistryObject<EntityType<E>>) (RegistryObject<?>) entityRegister.register(name, () -> EntityType.Builder.of(factory, category)
                .sized(width, height)
                .updateInterval(updateInterval)
                .clientTrackingRange(range)
                .setShouldReceiveVelocityUpdates(sendVelocity)
                .build(name));
        this.objects.put(key, List.of((RegistryObject<? extends T>) (RegistryObject<?>) object));
        return object;
    }

    public <E extends BlockEntity> RegistryObject<BlockEntityType<E>> register(String name, Supplier<? extends E> factory, Block... blocks) {
        ResourceLocation key = new ResourceLocation(this.id, name);
        DeferredRegister<BlockEntityType<?>> blockEntityRegister = (DeferredRegister<BlockEntityType<?>>) (DeferredRegister<?>) this.register;
        RegistryObject<BlockEntityType<E>> object = (RegistryObject<BlockEntityType<E>>) (RegistryObject<?>) blockEntityRegister.register(name, () -> (BlockEntityType<E>) BlockEntityType.Builder.of((pos, state) -> factory.get(), blocks).build(null));
        this.objects.put(key, List.of((RegistryObject<? extends T>) (RegistryObject<?>) object));
        return object;
    }

    public <O extends T> RegistryObject<O> register(String name, Supplier<? extends O> supplier) {
        ResourceLocation key = new ResourceLocation(this.id, name);
        RegistryObject<O> object = this.register.register(name, supplier);
        this.objects.put(key, List.of(object));
        return object;
    }

    public List<RegistryObject<? extends T>> getSiblings(String name) {
        return getSiblings(new ResourceLocation(this.id, name));
    }

    public List<RegistryObject<? extends T>> getSiblings(ResourceLocation key) {
        return this.objects.getOrDefault(key, new ArrayList<>());
    }

    public void init() {
        if (this.frozen) {
            return;
        }
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        this.register.register(bus);
        this.frozen = true;
    }

    public Registry<Item> getBlockItems(CreativeModeTab ignoredTab) {
        Registry<Item> reg = new Registry<>(Item.class, this.id);
        for (Map.Entry<ResourceLocation, List<RegistryObject<? extends T>>> entry : this.objects.entrySet()) {
            for (RegistryObject<? extends T> object : entry.getValue()) {
                if (Block.class.isAssignableFrom(this.clazz)) {
                    reg.register(entry.getKey().getPath(), () -> new BlockItem((Block) object.get(), new Item.Properties()));
                }
            }
        }
        return reg;
    }

    public void forEach(Consumer<T> action) {
        this.objects.values().forEach(values -> values.forEach(value -> action.accept(value.get())));
    }

    public LinkedHashMap<ResourceLocation, List<RegistryObject<? extends T>>> getObjects() {
        return this.objects;
    }

    public String getId() {
        return this.id;
    }

    private DeferredRegister<T> createDeferredRegister() {
        if (this.clazz == (Class<?>) Block.class) {
            return (DeferredRegister<T>) DeferredRegister.create(ForgeRegistries.BLOCKS, this.id);
        }
        if (this.clazz == (Class<?>) Item.class) {
            return (DeferredRegister<T>) DeferredRegister.create(ForgeRegistries.ITEMS, this.id);
        }
        if (this.clazz == (Class<?>) EntityType.class) {
            return (DeferredRegister<T>) DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, this.id);
        }
        if (this.clazz == (Class<?>) BlockEntityType.class) {
            return (DeferredRegister<T>) DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, this.id);
        }
        if (this.clazz == (Class<?>) SoundEvent.class) {
            return (DeferredRegister<T>) DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, this.id);
        }
        throw new IllegalStateException("Unsupported registry class: " + this.clazz.getName());
    }
}
