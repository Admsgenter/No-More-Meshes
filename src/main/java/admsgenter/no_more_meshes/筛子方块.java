package admsgenter.no_more_meshes;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import thedarkcolour.exdeorum.block.SieveBlock;

import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

public class 筛子方块 extends SieveBlock {
    private final VoxelShape 形状;

    public 筛子方块(Properties 属性, Supplier<? extends BlockEntityType<?>> 类型, VoxelShape 形状) {
        super(属性, 类型);
        this.形状 = 形状;
    }

    private static void 设置标签(ItemStack 物品组, CompoundTag 标签) { 物品组.setTag(标签 == null? null:标签.copy()); }

    private ItemStack 获取物品(BlockEntity 实体) {
        ItemStack 物品组 = new ItemStack(this);
        if(实体 instanceof 筛子实体 筛子) 设置标签(物品组, 筛子.getLogic().getMesh().getTag());
        return 物品组;
    }

    @Override
    public ItemStack getCloneItemStack(BlockState 状态, HitResult 结果, BlockGetter 世界, BlockPos 位置, Player 玩家) { return 获取物品(世界.getBlockEntity(位置)); }

    @Override
    public List<ItemStack> getDrops(BlockState 状态, LootParams.Builder 构建器) { return Collections.singletonList(获取物品(构建器.getOptionalParameter(LootContextParams.BLOCK_ENTITY))); }

    @Override
    public VoxelShape getShape(BlockState 状态, BlockGetter 世界, BlockPos 位置, CollisionContext 信息) { return 形状; }

    @Override
    public void onRemove(BlockState 状态, Level 世界, BlockPos 位置, BlockState 新状态, boolean 推动) { if(!状态.is(新状态.getBlock()) || !新状态.hasBlockEntity()) 世界.removeBlockEntity(位置); }

    @Override
    public void setPlacedBy(Level 世界, BlockPos 位置, BlockState 状态, LivingEntity 生物, ItemStack 物品组) { if(世界.getBlockEntity(位置) instanceof 筛子实体 筛子) 设置标签(筛子.getLogic().getMesh(), 物品组.getTag()); }
}