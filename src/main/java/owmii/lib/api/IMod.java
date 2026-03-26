package owmii.lib.api;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.function.Consumer;

public interface IMod {

    default void setup(FMLCommonSetupEvent event) {
    }

    default void modEnqueue(InterModEnqueueEvent event) {
    }

    default void loadComplete(FMLLoadCompleteEvent event) {
    }

    default <T extends Event> void addModListener(Consumer<T> consumer) {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(consumer);
    }

    default <T extends Event> void addEventListener(Consumer<T> consumer) {
        MinecraftForge.EVENT_BUS.addListener(consumer);
    }

    default void loadListeners() {
        addModListener(this::setup);
        addModListener(this::modEnqueue);
        addModListener(this::loadComplete);

        IClient mod = getClient();
        if (mod != null) {
            addModListener(mod::client);
            addModListener((Consumer<FMLClientSetupEvent>) event -> event.enqueueWork(() -> mod.syncClient(event)));
        }
    }

    IClient getClient();
}
