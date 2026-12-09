package eu.dudko.create_whatt.foundation.scheduler;

import eu.dudko.create_whatt.CreateWhaTT;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

import java.util.HashMap;
import java.util.Map;

@EventBusSubscriber(modid = CreateWhaTT.ID)
public class Scheduler {

    public static final Scheduler INSTANCE = new Scheduler();

    private final Map<ResourceLocation, RepeatingTask> tasks = new HashMap<>();
    private final Map<ResourceLocation, Integer> times = new HashMap<>();

    public void addTask(ResourceLocation id, RepeatingTask task) {
        tasks.put(id, task);
        times.put(id, 0);
    }

    public boolean hasTask(ResourceLocation id) {
        return tasks.containsKey(id) && times.containsKey(id);
    }

    public void removeTask(ResourceLocation id) {
        tasks.remove(id);
        times.remove(id);
    }

    private void tick() {
        Map.copyOf(times).forEach((key, tick) -> {
            RepeatingTask task = tasks.get(key);
            if (task != null && task.getInterval() <= tick) {
                times.put(key, 0);
                task.run();
            }
            else {
                times.compute(key, (k, v) -> ++v);
            }
        });
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        INSTANCE.tick();
    }

}
