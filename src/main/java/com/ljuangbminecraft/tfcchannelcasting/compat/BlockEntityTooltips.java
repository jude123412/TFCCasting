package com.ljuangbminecraft.tfcchannelcasting.compat;

import com.ljuangbminecraft.tfcchannelcasting.common.blockentities.MoldBlockEntity;
import com.ljuangbminecraft.tfcchannelcasting.common.blocks.MoldBlock;
import java.util.Optional;
import net.dries007.tfc.common.capabilities.MoldLike;
import net.dries007.tfc.compat.jade.common.BlockEntityTooltip;
import net.dries007.tfc.compat.jade.common.RegisterCallback;
import net.dries007.tfc.config.TFCConfig;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.Block;

public class BlockEntityTooltips
{

    public static void register(RegisterCallback<BlockEntityTooltip, Block> callback)
    {
        callback.register("mold_table", MOLD_TABLE, MoldBlock.class);
    }

    public static final BlockEntityTooltip MOLD_TABLE = (level, state, pos, entity, tooltip) -> {
        if (entity instanceof MoldBlockEntity mold)
        {
            Optional.ofNullable(mold.getInventory().getStackInSlot(MoldBlockEntity.MOLD_SLOT))
                    .ifPresent(drainStack -> Optional.ofNullable(MoldLike.get(drainStack)).ifPresent(moldItem -> {
                        float temperature = moldItem.getTemperature();
                        final MutableComponent heat = TFCConfig.CLIENT.heatTooltipStyle.get().formatColored(temperature);
                        if (heat != null)
                        {
                            tooltip.accept(heat);
                        }
                    }));
        }
    };
}
