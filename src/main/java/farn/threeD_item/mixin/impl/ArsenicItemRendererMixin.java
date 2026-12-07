package farn.threeD_item.mixin.impl;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import farn.threeD_item.Dropped3DItem;
import farn.threeD_item.handler.StapiItemRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.client.texture.Sprite;
import net.modificationstation.stationapi.api.client.texture.SpriteAtlasTexture;
import net.modificationstation.stationapi.impl.client.arsenic.renderer.render.ArsenicItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(ArsenicItemRenderer.class)
public class ArsenicItemRendererMixin {

    @Definition(id="index", local = @Local(type=int.class, ordinal = 1))
    @Definition(id="renderedAmount", local = @Local(type=byte.class, argsOnly = true))
    @Expression("index < renderedAmount")
    @WrapOperation(method="renderVanilla", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    public boolean item3d_replaceLoop(
            int left, int right, Operation<Boolean> original,
            ItemEntity item, float x, float y, float z,
            float delta, ItemStack var10, float var11, float var12,
            byte renderedAmount, SpriteAtlasTexture atlas,
            @Local(type=Tessellator.class) Tessellator tessellator,
            @Local(type=Sprite.class) Sprite sprite
    ) {
        if(Dropped3DItem.enabled) {
            StapiItemRenderer.onRenderLoop(item, tessellator, sprite, atlas, renderedAmount, delta);
            return false;
        }
        return original.call(left, right);
    }

    @ModifyArg(method="renderModel", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glRotatef(FFFF)V", ordinal = 1), index = 0)
    public float item3d_rotateJsonRender(float angle, @Local(ordinal = 0, argsOnly = true) ItemEntity item, @Local(ordinal = 4, argsOnly = true) float delta) {
        if(StapiItemRenderer.jsonRender)
            return (((float)item.age + delta) / 20.0F + item.initialRotationAngle) * 57.2957795131F;
        return angle;
    }

    @Inject(method="renderModel", at = @At("HEAD"))
    public void item3d_renderJsonHead(CallbackInfo ci) {
        StapiItemRenderer.jsonRender = Dropped3DItem.enabled;
    }

    @Inject(method="renderModel", at = @At("RETURN"))
    public void item3d_renderJsonTail(CallbackInfo ci) {
        StapiItemRenderer.jsonRender = false;
    }
}
