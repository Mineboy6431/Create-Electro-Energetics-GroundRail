package com.george_vi.electroenergetics.content.ground_rail;

import com.george_vi.electroenergetics.content.connector.ConnectorBlock;
import com.george_vi.electroenergetics.content.connector.DoubleConnectorBlock;
import com.george_vi.electroenergetics.content.connector.QuadConnectorBlock;
import com.george_vi.electroenergetics.content.connector.TripleConnectorBlock;
import com.george_vi.electroenergetics.devices.device.DevicesSavedData;
import com.george_vi.electroenergetics.devices.device.SimulatedDeviceType;
import com.george_vi.electroenergetics.foundation.device.ElectricalDeviceBlock;
import com.george_vi.electroenergetics.foundation.device.SimpleElectricalDevice;
import com.george_vi.electroenergetics.foundation.nodes.InWorldNode;
import com.george_vi.electroenergetics.simulation.BridgeCollector;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/**
 * Grounds every connector that is attached to this rail.
 * <p>
 * A connector is "attached" when it sits in a neighbouring block and its FACING points away from the rail
 * (this is what happens when you click the rail and place the connector on the clicked face).
 * All nodes of such a connector are connected to ground with the same conductance as a ground rod.
 */
public class GroundRailDevice extends SimpleElectricalDevice {
    private static final double GROUND_CONDUCTANCE = 1;

    public GroundRailDevice(Level level, BlockPos pos, DevicesSavedData deviceSD, SimulatedDeviceType<?> type) {
        super(level, pos, deviceSD, type);
    }

    @Override
    public void preTick(BridgeCollector bridges) {
        if (!level.isLoaded(pos))
            return;

        for (Direction direction : Direction.values()) {
            BlockPos connectorPos = pos.relative(direction);
            if (!level.isLoaded(connectorPos))
                continue;

            BlockState state = level.getBlockState(connectorPos);
            Block block = state.getBlock();
            if (!isConnector(block) || !(block instanceof ElectricalDeviceBlock<?> deviceBlock))
                continue;
            if (state.getValue(BlockStateProperties.FACING) != direction)
                continue;

            for (int nodeId : deviceBlock.getNodePositions(level, connectorPos, state).keySet())
                bridges.ground(new InWorldNode(nodeId, connectorPos), GROUND_CONDUCTANCE);
        }
    }

    private static boolean isConnector(Block block) {
        return block instanceof ConnectorBlock
                || block instanceof DoubleConnectorBlock
                || block instanceof TripleConnectorBlock
                || block instanceof QuadConnectorBlock;
    }
}
