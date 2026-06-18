package admsgenter.no_more_meshes;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import thedarkcolour.exdeorum.blockentity.logic.SieveLogic;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;
import thedarkcolour.exdeorum.registry.EItems;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class 筛子逻辑<类型 extends SieveRecipe> extends SieveLogic {
    private final Map<Item, List<类型>> 配方表;

    public 筛子逻辑(Owner 实体, Map<Item, List<类型>> 配方表) {
        super(实体, false);
        this.配方表 = 配方表;
        setMesh(new ItemStack(EItems.STRING_MESH.get()));
    }

    @Override
    protected List<类型> getDropsFor(ItemStack 物品组) {
        不再有筛网.构建配方();
        return 配方表.getOrDefault(物品组.getItem(), Collections.emptyList());
    }

    @Override
    public boolean isValidMesh(ItemStack 物品组) { return false; }
}