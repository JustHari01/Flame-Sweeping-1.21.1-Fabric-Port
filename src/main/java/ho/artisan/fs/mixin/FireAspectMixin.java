package ho.artisan.fs.mixin;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.text.TranslatableTextContent;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Enchantment.class)
public abstract class FireAspectMixin {
    @ModifyReturnValue(method = "getMaxLevel", at = @At("RETURN"))
    private int flameSweepingMaxLevel(int original) {
        Enchantment enchantment = (Enchantment)(Object)this;
        if (enchantment.description().getContent() instanceof TranslatableTextContent text
                && "enchantment.minecraft.fire_aspect".equals(text.getKey())) {
            return Math.max(original, 5);
        }
        return original;
    }
}
