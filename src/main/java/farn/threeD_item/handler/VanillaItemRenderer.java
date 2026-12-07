package farn.threeD_item.handler;

import net.minecraft.client.render.Tessellator;
import net.minecraft.entity.ItemEntity;
import org.lwjgl.opengl.GL11;

public class VanillaItemRenderer {

    public static void renderLoop(ItemEntity item, Tessellator tessellator, float minU, float maxU, float minV, float maxV, float yaw, int renderedAmount) {
        GL11.glPushMatrix();
        GL11.glRotatef((((float)item.age + yaw) / 20.0F + item.initialRotationAngle) * 57.295776F, 0.0F, 1.0F, 0.0F);
        GL11.glTranslatef(-0.5F, -0.25F, -(0.084375F * (float) renderedAmount / 2.0F));
        for(int loopIndex = 0; loopIndex < renderedAmount; ++loopIndex) {
            GL11.glTranslatef(0.0F, 0.0F, 0.084375F);
            VanillaItemRenderer.render3DItem(tessellator, maxU, minV, minU, maxV, 256, 256, 0.0625F);
        }
        GL11.glPopMatrix();
    }

    public static void render3DItem(
            Tessellator tess,
            float maxU,
            float minV,
            float minU,
            float maxV,
            int atlasWidth,
            int atlasHeight,
            float bleed
    ) {
        tess.startQuads();
        tess.normal(0.0F, 0.0F, 1.0F);
        tess.vertex(0.0D, 0.0D, 0.0D, maxU, maxV);
        tess.vertex(1.0D, 0.0D, 0.0D, minU, maxV);
        tess.vertex(1.0D, 1.0D, 0.0D, minU, minV);
        tess.vertex(0.0D, 1.0D, 0.0D, maxU, minV);
        tess.draw();
        tess.startQuads();
        tess.normal(0.0F, 0.0F, -1.0F);
        tess.vertex(0.0D, 1.0D, (0.0F - bleed), maxU, minV);
        tess.vertex(1.0D, 1.0D, (0.0F - bleed), minU, minV);
        tess.vertex(1.0D, 0.0D, (0.0F - bleed), minU, maxV);
        tess.vertex(0.0D, 0.0D, (0.0F - bleed), maxU, maxV);
        tess.draw();
        float width = (float)atlasWidth * (maxU - minU);
        float height = (float)atlasHeight * (maxV - minV);
        tess.startQuads();
        tess.normal(-1.0F, 0.0F, 0.0F);

        for(int column = 0; (float)column < width; ++column) {
            float normal = (float)column / width;
            float interpolate = maxU + (minU - maxU) * normal - 0.5F / (float)atlasWidth;
            tess.vertex(normal, 0.0D, (0.0F - bleed), interpolate, maxV);
            tess.vertex(normal, 0.0D, 0.0D, interpolate, maxV);
            tess.vertex(normal, 1.0D, 0.0D, interpolate, minV);
            tess.vertex(normal, 1.0D, (0.0F - bleed), interpolate, minV);
        }

        tess.draw();
        tess.startQuads();
        tess.normal(1.0F, 0.0F, 0.0F);

        for(int column = 0; (float)column < width; ++column) {
            float normal = (float)column / width;
            float interpolate = maxU + (minU - maxU) * normal - 0.5F / (float)atlasWidth;
            float normal2 = normal + 1.0F / width;
            tess.vertex(normal2, 1.0D, (0.0F - bleed), interpolate, minV);
            tess.vertex(normal2, 1.0D, 0.0D, interpolate, minV);
            tess.vertex(normal2, 0.0D, 0.0D, interpolate, maxV);
            tess.vertex(normal2, 0.0D, (0.0F - bleed), interpolate, maxV);
        }

        tess.draw();
        tess.startQuads();
        tess.normal(0.0F, 1.0F, 0.0F);

        for(int column = 0; (float)column < height; ++column) {
            float normal = (float)column / height;
            float interpolate = maxV + (minV - maxV) * normal - 0.5F / (float)atlasHeight;
            float normal2 = normal + 1.0F / height;
            tess.vertex(0.0D, normal2, 0.0D, maxU, interpolate);
            tess.vertex(1.0D, normal2, 0.0D, minU, interpolate);
            tess.vertex(1.0D, normal2, (0.0F - bleed), minU, interpolate);
            tess.vertex(0.0D, normal2, (0.0F - bleed), maxU, interpolate);
        }

        tess.draw();
        tess.startQuads();
        tess.normal(0.0F, -1.0F, 0.0F);

        for(int column = 0; (float)column < height; ++column) {
            float normal = (float)column / height;
            float interpolate = maxV + (minV - maxV) * normal - 0.5F / (float)atlasHeight;
            tess.vertex(1.0D, normal, 0.0D, minU, interpolate);
            tess.vertex(0.0D, normal, 0.0D, maxU, interpolate);
            tess.vertex(0.0D, normal, (0.0F - bleed), maxU, interpolate);
            tess.vertex(1.0D, normal, (0.0F - bleed), minU, interpolate);
        }

        tess.draw();
    }

}
