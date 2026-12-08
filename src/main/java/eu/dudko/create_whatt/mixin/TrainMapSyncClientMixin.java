package eu.dudko.create_whatt.mixin;

import com.simibubi.create.CreateClient;
import com.simibubi.create.compat.trainmap.TrainMapSync;
import com.simibubi.create.compat.trainmap.TrainMapSyncClient;
import com.simibubi.create.compat.trainmap.TrainMapSyncPacket;
import eu.dudko.create_whatt.foundation.flowmeter.Flowmeter;
import com.simibubi.create.content.trains.entity.Train;
import eu.dudko.create_whatt.config.WhattConfigs;
import eu.dudko.create_whatt.foundation.WhattData;
import net.createmod.catnip.data.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(TrainMapSyncClient.class)
public abstract class TrainMapSyncClientMixin {

    @Inject(method = "receive", at = @At("TAIL"))
    private static void create_whatt$receive(TrainMapSyncPacket packet, CallbackInfo ci) {
        Flowmeter.update();
        if (WhattConfigs.client().storeTrainOwnerNames.get()) {
            for (Pair<UUID, TrainMapSync.TrainMapSyncEntry> pair : packet.entries) {
                UUID uuid = pair.getFirst();
                Train train = CreateClient.RAILWAYS.trains.get(uuid);
                if (train == null) return;
                TrainMapSync.TrainMapSyncEntry entry = pair.getSecond();
                if (!entry.ownerName.isBlank()) {
                    WhattData.STORED_NAMES.saveName(train.owner, entry.ownerName);
                }
            }
        }
    }
}
