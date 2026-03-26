package owmii.lib;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import owmii.lib.api.IClient;
import owmii.lib.api.IMod;
import owmii.lib.network.Network;

@Mod(Lollipop.MOD_ID)
public class Lollipop implements IMod {
    public static final String MOD_ID = "lollipop";
    public static final Network NET = new Network(MOD_ID);
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public Lollipop() {
        loadListeners();
    }

    @Override
    public void setup(FMLCommonSetupEvent event) {
    }

    @Override
    public IClient getClient() {
        return FMLEnvironment.dist.isClient() ? event -> {
        } : null;
    }
}
