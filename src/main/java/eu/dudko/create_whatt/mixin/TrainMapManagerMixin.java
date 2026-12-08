package eu.dudko.create_whatt.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.compat.trainmap.TrainMapManager;
import com.simibubi.create.compat.trainmap.TrainMapSync;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.foundation.utility.CreateLang;
import eu.dudko.create_whatt.CreateWhaTTClient;
import eu.dudko.create_whatt.config.CClient;
import eu.dudko.create_whatt.config.WhattConfigs;
import eu.dudko.create_whatt.foundation.ProfileManager;
import eu.dudko.create_whatt.foundation.WhattData;
import eu.dudko.create_whatt.foundation.data.StoredNames;
import net.createmod.catnip.lang.LangBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.time.Instant;
import java.util.List;

@Mixin(TrainMapManager.class)
public abstract class TrainMapManagerMixin {

    @Inject(method = "listTrainDetails",
            at = @At(value = "INVOKE", target = "Ljava/lang/String;isBlank()Z", ordinal = 0))
    private static void create_whatt$offlineOwnerDetails(Train train, CallbackInfoReturnable<List<FormattedText>> cir, @Local(
            name = "trainEntry") TrainMapSync.TrainMapSyncEntry trainEntry, @Local(name = "output") List<FormattedText> output) {

        CClient config = WhattConfigs.client();
        if (!config.showOfflineOwners.get()) return;

        String toSave = trainEntry.ownerName;

        if (toSave.isBlank()) {
            StoredNames.Entry stored = WhattData.STORED_NAMES.getEntry(train.owner);
            Component component = null;
            boolean shouldFetch = true;
            if (stored != null) {
                component = Component.literal(stored.name());
                shouldFetch = stored.expires().isBefore(Instant.now());
            }

            if (shouldFetch) {
                ProfileManager.Result ownerProfileResult = ProfileManager.INSTANCE.getProfileResult(train.owner);
                if (ownerProfileResult.isSuccess()) {
                    toSave = ownerProfileResult.playerName();
                    assert toSave != null;
                }
                if (component == null) {
                    component = ownerProfileResult.getName();
                }
            }

            boolean showIcon = config.showOfflineOwnerIcon.get();
            int color = config.offlineOwnerNameColor.get();

            LangBuilder builder = CreateLang.translate("train_map.train_owned_by", component);
            if (showIcon) builder.add(Component.literal(" \uEF23"));
            builder.color(color);
            builder.addTo(output);
        }
        if (WhattConfigs.client().storeTrainOwnerNames.get() && !toSave.isBlank()) {
            WhattData.STORED_NAMES.saveName(train.owner, toSave);
        }
    }

    @Inject(method = "listTrainDetails", at = @At(value = "RETURN"))
    private static void create_whatt$trainUUID(Train train, CallbackInfoReturnable<List<FormattedText>> cir, @Local(name = "output") List<FormattedText> output) {

        CClient config = WhattConfigs.client();
        if (!config.showTrainUuid.get()) return;

        //noinspection DataFlowIssue
        CreateLang.text(train.id.toString()).color(ChatFormatting.DARK_GRAY.getColor()).addTo(output);
    }

    @Inject(method = "renderAndPick", at = @At("RETURN"))
    private static void create_whatt$passHoveredTrain(GuiGraphics graphics, int mouseX, int mouseY, boolean linearFiltering, Rect2i bounds, CallbackInfoReturnable<List<FormattedText>> cir, @Local(
            name = "hoveredElement") Object hoveredElement) {
        if (hoveredElement instanceof Train train) {
            CreateWhaTTClient.HOVERED_TRAIN = train;
        }
        else {
            CreateWhaTTClient.HOVERED_TRAIN = null;
        }
    }
}
