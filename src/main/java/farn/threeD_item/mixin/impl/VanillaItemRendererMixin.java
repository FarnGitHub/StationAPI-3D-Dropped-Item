package farn.threeD_item.mixin.impl;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import farn.threeD_item.Dropped3DItem;
import farn.threeD_item.handler.VanillaItemRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemRenderer.class)
public class VanillaItemRendererMixin {

    @Definition(id="index", local = @Local(type=int.class, ordinal = 2))
    @Definition(id="renderedAmount", local = @Local(type=int.class, ordinal = 0))
    @Expression("index < renderedAmount")
    @WrapOperation(method="render(Lnet/minecraft/entity/ItemEntity;DDDFF)V", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    public boolean item3d_modifyRenderLoop(
            int left, int right, Operation<Boolean> original,
            ItemEntity item, double x, double y, double z, float yaw, float pitch,
            @Local(type=float.class, ordinal = 4) float minU,
            @Local(type=float.class, ordinal = 5) float maxU,
            @Local(type=float.class, ordinal = 6) float minV,
            @Local(type=float.class, ordinal = 7) float maxV,
            @Local(type= Tessellator.class) Tessellator tessellator,
            @Local(type=int.class, ordinal = 0) int renderedAmount
    ) {
        if(Dropped3DItem.enabled) {
            VanillaItemRenderer.renderLoop(item, tessellator, minU, maxU, minV, maxV, yaw, renderedAmount);
            return false;
        }
        return original.call(left, right);
    }

}
