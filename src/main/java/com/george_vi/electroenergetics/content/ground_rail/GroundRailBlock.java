package com.george_vi.electroenergetics.content.ground_rail;

import com.george_vi.electroenergetics.CEESimulatedDevices;
import com.george_vi.electroenergetics.devices.device.DeviceBlock;
import com.george_vi.electroenergetics.devices.device.SimulatedDeviceType;
import net.minecraft.world.level.block.RailBlock;

/**
 * A rail that looks and behaves exactly like a normal rail, but acts as an electrical ground.
 * Any connector placed against it (clicking the rail and placing the connector on the clicked face)
 * is treated as grounded, see {@link GroundRailDevice}.
 * <p>
 * Implementing {@link DeviceBlock} is enough for the mod's LevelChunk mixin to create and remove the device automatically.
 */
public class GroundRailBlock extends RailBlock implements DeviceBlock<GroundRailDevice> {

    public GroundRailBlock(Properties properties) {
        super(properties);
    }

    @Override
    public SimulatedDeviceType<GroundRailDevice> getDevice() {
        return CEESimulatedDevices.GROUND_RAIL.get();
    }
}
