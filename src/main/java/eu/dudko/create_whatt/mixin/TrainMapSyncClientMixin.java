package eu.dudko.create_whatt.mixin;

import com.simibubi.create.compat.trainmap.TrainMapSyncClient;
import com.simibubi.create.compat.trainmap.TrainMapSyncPacket;
import eu.dudko.create_whatt.foundation.flowmeter.Flowmeter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TrainMapSyncClient.class)
public abstract class TrainMapSyncClientMixin {

    @Inject(method = "receive", at = @At("TAIL"))
    private static void create_whatt$receive(TrainMapSyncPacket packet, CallbackInfo ci) {
        Flowmeter.update();
    }
}
