package pl.jobsarmorrestrictions.mixin;

import com.daqem.itemrestrictions.data.RestrictionResult;
import com.daqem.itemrestrictions.data.RestrictionType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * Item Restrictions 9.0.0 przekazuje do RestrictionResult własną listę typów,
 * a następnie modyfikuje ją podczas łączenia wyników. W rezultacie np.
 * restrykcja craftingu Smitha może przejąć hurt_entity z restrykcji Łowcy.
 *
 * Kopia defensywna sprawia, że łączenie wyników nie zmienia definicji
 * restrykcji przechowywanych przez ItemRestrictionManager.
 */
@Mixin(value = RestrictionResult.class, remap = false)
public abstract class RestrictionResultMixin {

    @Shadow
    @Final
    @Mutable
    private List<RestrictionType> restrictedBy;

    @Inject(
            method = "<init>(Ljava/util/List;)V",
            at = @At("RETURN")
    )
    private void jobsarmorrestrictions$copyRestrictionTypes(
            List<RestrictionType> restrictionTypes,
            CallbackInfo callbackInfo
    ) {
        this.restrictedBy = new ArrayList<>(restrictionTypes);
    }
}
