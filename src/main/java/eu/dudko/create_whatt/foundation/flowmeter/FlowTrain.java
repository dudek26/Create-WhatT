package eu.dudko.create_whatt.foundation.flowmeter;

import java.time.Instant;

import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.compat.trainmap.TrainMapSync;

import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.phys.Vec3;

public class FlowTrain {

	private final TrainMapSync.SignalState signalState;
	private final Instant time;
	private final Vec3 position;
	private boolean notified = false;

	public static final Codec<TrainMapSync.SignalState> SIGNAL_STATE_CODEC = Codec.stringResolver(state -> state.toString()
			.toLowerCase(), string -> TrainMapSync.SignalState.valueOf(string.toUpperCase()));

	public static final Codec<FlowTrain> CODEC = RecordCodecBuilder.create(instance -> instance.group(SIGNAL_STATE_CODEC.fieldOf(
							"signal_state").forGetter(FlowTrain::getSignalState),
					ExtraCodecs.INSTANT_ISO8601.fieldOf("time").forGetter(FlowTrain::getTime),
					Vec3.CODEC.fieldOf("position").forGetter(FlowTrain::getPosition))
			.apply(instance, FlowTrain::new));

	public FlowTrain(TrainMapSync.SignalState signalState, Instant time, Vec3 position) {
		this.signalState = signalState;
		this.time = time;
		this.position = position;
	}

	public JsonElement toJson() {
		return CODEC.encodeStart(JsonOps.INSTANCE, this).getPartialOrThrow();
	}

	public static FlowTrain fromJson(JsonElement json) {
		return CODEC.decode(JsonOps.INSTANCE, json).getPartialOrThrow().getFirst();
	}

	public boolean isNotified() {
		return notified;
	}

	public void setNotified(boolean notified) {
		this.notified = notified;
	}

	public TrainMapSync.SignalState getSignalState() {
		return signalState;
	}

	public Instant getTime() {
		return time;
	}

	public Vec3 getPosition() {
		return position;
	}
}
