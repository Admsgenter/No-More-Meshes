package admsgenter.no_more_meshes;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import thedarkcolour.exdeorum.blockentity.AbstractSieveBlockEntity;
import thedarkcolour.exdeorum.blockentity.logic.SieveLogic;

import java.util.function.Function;

public class 筛子实体 extends AbstractSieveBlockEntity {
    public 筛子实体(BlockEntityType<?> 类型, BlockPos 位置, BlockState 状态, float 间隔, Function<SieveLogic.Owner, SieveLogic> 构建器) { super(类型, 位置, 状态, 间隔, 构建器); }

    @Override
    protected boolean canUseSimultaneously() { return true; }

    @Override
    public InteractionResult use(Level 世界, Player 玩家, InteractionHand 主手) { return 玩家.isShiftKeyDown() && logic.getContents().isEmpty()? InteractionResult.sidedSuccess(世界.isClientSide):super.use(世界, 玩家, 主手); }
}