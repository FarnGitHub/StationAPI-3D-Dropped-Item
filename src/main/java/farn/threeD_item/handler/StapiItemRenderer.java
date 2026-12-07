package farn.threeD_item.handler;

import net.minecraft.client.render.Tessellator;
import net.minecraft.entity.ItemEntity;
import net.modificationstation.stationapi.api.client.texture.Sprite;
import net.modificationstation.stationapi.api.client.texture.SpriteAtlasTexture;
import org.lwjgl.opengl.GL11;

public class StapiItemRenderer {
    public static boolean jsonRender = true;

    public static void onRenderLoop(ItemEntity item, Tessellator tessellator, Sprite sprite, SpriteAtlasTexture atlas, byte renderedAmount, float delta) {
        GL11.glPushMatrix();
        GL11.glRotatef((((float)item.age + delta) / 20.0F + item.initialRotationAngle) * 57.295776F, 0.0F, 1.0F, 0.0F);
        GL11.glTranslatef(-0.5F, -0.25F, -(0.084375F * (float) renderedAmount / 2.0F));
        float minU = sprite.getMinU();
        float maxU = sprite.getMaxU();
        float minV = sprite.getMinV();
        float maxV = sprite.getMaxV();
        for(int loopIndex = 0; loopIndex < renderedAmount; ++loopIndex) {
            GL11.glTranslatef(0.0F, 0.0F, 0.084375F);
            VanillaItemRenderer.render3DItem(tessellator, maxU, minV, minU, maxV, atlas.getWidth(), atlas.getHeight(), 0.0625F);
        }
        GL11.glPopMatrix();
    }
}
