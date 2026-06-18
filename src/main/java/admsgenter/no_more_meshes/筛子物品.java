package admsgenter.no_more_meshes;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;

public class 筛子物品 extends BlockItem {
    public 筛子物品(Block 方块, Properties 属性) { super(方块, 属性); }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack 物品组, Enchantment 附魔) { return 附魔 == Enchantments.BLOCK_EFFICIENCY || 附魔 == Enchantments.BLOCK_FORTUNE; }

    @Override
    public int getEnchantmentValue() { return 10; }

    @Override
    public boolean isEnchantable(ItemStack 物品组) { return true; }
}