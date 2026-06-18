package admsgenter.no_more_meshes;

import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegisterEvent;
import thedarkcolour.exdeorum.client.ter.CompressedSieveRenderer;
import thedarkcolour.exdeorum.client.ter.SieveRenderer;
import thedarkcolour.exdeorum.recipe.RecipeUtil;
import thedarkcolour.exdeorum.recipe.sieve.CompressedSieveRecipe;
import thedarkcolour.exdeorum.recipe.sieve.SieveRecipe;
import thedarkcolour.exdeorum.registry.ECreativeTabs;
import thedarkcolour.exdeorum.registry.ERecipeTypes;

import java.util.List;
import java.util.function.Consumer;

@Mod(不再有筛网.MODID)
@Mod.EventBusSubscriber
public class 不再有筛网 {
    public static final String MODID = "no_more_meshes";
    static final Reference2ReferenceOpenHashMap<Item, List<SieveRecipe>> 配方缓存 = RR();
    static final Reference2ReferenceOpenHashMap<Item, List<CompressedSieveRecipe>> 压缩配方缓存 = RR();
    private static RecipeManager 配方管理器;

    public 不再有筛网(final FMLJavaModLoadingContext 信息) {
        IEventBus 事件总线 = 信息.getModEventBus();
        事件总线.addListener((final BuildCreativeModeTabContentsEvent 事件) -> {
            if(事件.getTab() == ECreativeTabs.MAIN.get()) {
                事件.accept(注册.筛子物品);
                事件.accept(注册.压缩筛子物品);
            }
        });
        事件总线.addListener((final EntityRenderersEvent.RegisterRenderers 事件) -> 注册渲染器());
        ResourceLocation 命名空间 = ResourceLocation.fromNamespaceAndPath(MODID, "sieve");
        ResourceLocation 压缩命名空间 = ResourceLocation.fromNamespaceAndPath(MODID, "compressed_sieve");
        事件总线.addListener((final RegisterEvent 事件) -> {
            事件.register(Registries.BLOCK, 命名空间, () -> 注册.筛子方块);
            事件.register(Registries.BLOCK, 压缩命名空间, () -> 注册.压缩筛子方块);
            事件.register(Registries.BLOCK_ENTITY_TYPE, 命名空间, () -> 注册.筛子实体);
            事件.register(Registries.BLOCK_ENTITY_TYPE, 压缩命名空间, () -> 注册.压缩筛子实体);
            事件.register(Registries.ITEM, 命名空间, () -> 注册.筛子物品);
            事件.register(Registries.ITEM, 压缩命名空间, () -> 注册.压缩筛子物品);
        });
    }

    @OnlyIn(Dist.CLIENT)
    private static void 注册渲染器() {
        BlockEntityRenderers.register(注册.筛子实体, 渲染信息 -> new SieveRenderer<>(.75F, 15F));
        BlockEntityRenderers.register(注册.压缩筛子实体, 渲染信息 -> new CompressedSieveRenderer<>(.5625F, 16F));
    }

    @SuppressWarnings("rawtypes")
    private static final Consumer 剪切函数 = (Consumer<ReferenceArrayList<SieveRecipe>>) ReferenceArrayList::trim;

    private static <K, V> Reference2ReferenceOpenHashMap<K, V> RR() { return new Reference2ReferenceOpenHashMap<>(10, .62506914F); }

    static void 构建配方() {
        if(配方管理器 != null) {
            配方缓存.clear();
            压缩配方缓存.clear();
            for(SieveRecipe 配方 : RecipeUtil.byType(配方管理器, ERecipeTypes.SIEVE.get()))
                for(ItemStack 输入 : 配方.getIngredient().getItems()) 配方缓存.computeIfAbsent(输入.getItem(), 物品 -> new ReferenceArrayList<>()).add(配方);
            for(CompressedSieveRecipe 配方 : RecipeUtil.byType(配方管理器, ERecipeTypes.COMPRESSED_SIEVE.get()))
                for(ItemStack 输入 : 配方.getIngredient().getItems()) 压缩配方缓存.computeIfAbsent(输入.getItem(), 物品 -> new ReferenceArrayList<>()).add(配方);
            配方缓存.values().forEach(剪切函数);
            压缩配方缓存.values().forEach(剪切函数);
            配方管理器 = null;
        }
    }

    @SubscribeEvent
    public static void 构建配方(final AddReloadListenerEvent 事件) { 配方管理器 = 事件.getServerResources().getRecipeManager(); }

    @SubscribeEvent
    public static void 保存世界(final ServerStoppedEvent 事件) { 配方缓存.clear(); }
}