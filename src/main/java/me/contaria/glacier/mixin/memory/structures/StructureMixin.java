package me.contaria.glacier.mixin.memory.structures;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import me.contaria.glacier.Glacier;
import me.contaria.glacier.optimization.memory.structures.GlacierCompressionException;
import me.contaria.glacier.optimization.memory.structures.GlacierPalettedBlockInfoList;
import net.minecraft.structure.Structure;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;

import java.util.List;

// REVIEW DONE
// My IDE clearly doesn't like the @Coerce you are doing, pretty sure my stuff is updated, consider adding the suppress below

@Mixin(Structure.class)
public abstract class StructureMixin {

    @SuppressWarnings("InvalidInjectorMethodSignature")
    @WrapOperation(
            method = "loadPalettedBlockInfo",
            at = @At(
                    value = "NEW",
                    target = "Lnet/minecraft/structure/Structure$PalettedBlockInfoList;"
            )
    )
    private Structure.PalettedBlockInfoList compressPalettedBlockInfoList(List<Structure.StructureBlockInfo> infos, @Coerce Object arg, Operation<Structure.PalettedBlockInfoList> original) {
        try {
            return new GlacierPalettedBlockInfoList(infos);
        } catch (GlacierCompressionException e) {
            Glacier.LOGGER.warn("Failed to compress PalettedBlockInfoList!", e);
            return original.call(infos, arg);
        }
    }
}
