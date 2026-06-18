package admsgenter.no_more_meshes;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import thedarkcolour.exdeorum.block.CompressedSieveBlock;
import thedarkcolour.exdeorum.block.SieveBlock;

import java.util.Collections;

public interface 注册 {
    Block 筛子方块 = new 筛子方块(BlockBehaviour.Properties.of().strength(2F).sound(SoundType.WOOD), () -> 注册.筛子实体, SieveBlock.SHAPE);
    Block 压缩筛子方块 = new 筛子方块(BlockBehaviour.Properties.of().strength(2F).sound(SoundType.WOOD), () -> 注册.压缩筛子实体, CompressedSieveBlock.SHAPE);

    BlockEntityType<筛子实体> 筛子实体 = new BlockEntityType<>((位置, 状态) -> new 筛子实体(注册.筛子实体, 位置, 状态, .1F, 筛子 -> new 筛子逻辑<>(筛子, 不再有筛网.配方缓存)), Collections.singleton(筛子方块), null);
    BlockEntityType<筛子实体> 压缩筛子实体 = new BlockEntityType<>((位置, 状态) -> new 筛子实体(注册.压缩筛子实体, 位置, 状态, .075F, 筛子 -> new 筛子逻辑<>(筛子, 不再有筛网.压缩配方缓存)), Collections.singleton(压缩筛子方块), null);

    Item 筛子物品 = new 筛子物品(筛子方块, new Item.Properties());
    Item 压缩筛子物品 = new 筛子物品(压缩筛子方块, new Item.Properties());
}