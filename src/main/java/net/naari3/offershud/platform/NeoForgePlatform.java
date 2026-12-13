//? if neoforge {
/*package net.naari3.offershud.platform;

import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.ClientTickEvent;
//? if >=26.4 {
/^import net.neoforged.neoforge.client.event.RenderHudLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaHudLayers;
^///?} else {
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
//?}

public class NeoForgePlatform implements Platform {
    public static final NeoForgePlatform INSTANCE = new NeoForgePlatform();

    private NeoForgePlatform() {}

    @Override
    public void sendPacketToServer(Packet<?> packet) {
        var connection = Minecraft.getInstance().getConnection();
        if (connection != null) {
            connection.send(packet);
        }
    }

    @Override
    public void registerClientTickHandler(Runnable handler) {
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> {
            var mc = Minecraft.getInstance();
            if (mc.level != null) {
                handler.run();
            }
        });
    }

    @Override
    public void registerHudRenderer(HudRenderer renderer) {
        //? if >=26.4 {
        /^NeoForge.EVENT_BUS.addListener(RenderHudLayerEvent.Post.class, event -> {
            if (event.getName().equals(VanillaHudLayers.HOTBAR)) {
                renderer.extractRenderState(event.getGuiGraphics());
        ^///?} else {
        NeoForge.EVENT_BUS.addListener(RenderGuiLayerEvent.Post.class, event -> {
            if (event.getName().equals(VanillaGuiLayers.HOTBAR)) {
                //? if >= 26.1 {
                renderer.extractRenderState(event.getGuiGraphics(), event.getPartialTick());
                //?} else {
                /^renderer.render(event.getGuiGraphics(), event.getPartialTick());
                ^///?}
        //?}
            }
        });
    }
}
*///?}
