package me.contaria.glacier.mixin.allocation.blockpos.gen.feature;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.feature.BasaltPillarFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// REVIEW DONE

@Mixin(BasaltPillarFeature.class)
public abstract class BasaltPillarFeatureMixin {

    @Redirect(
            method = "generate(Lnet/minecraft/world/ServerWorldAccess;Lnet/minecraft/world/gen/StructureAccessor;Lnet/minecraft/world/gen/chunk/ChunkGenerator;Ljava/util/Random;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/gen/feature/DefaultFeatureConfig;)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/math/BlockPos$Mutable;add(III)Lnet/minecraft/util/math/BlockPos;"
            )
    )
    private BlockPos useMutableBlockPos(BlockPos.Mutable mutable, int x, int y, int z, @Local(ordinal = 2) BlockPos.Mutable mutable3) {
        return mutable3.set(mutable, x, y, z);
    }


    // I think this would be turning mutable3.set(mutable.add(i, 0, j)) into mutable3.set(mutable3.set(mutable, i, 0, j))
    // which is an improvement in terms of allocs, but would it be possible or productive to redirect the original
    // mutable3.set into a no op?
}
