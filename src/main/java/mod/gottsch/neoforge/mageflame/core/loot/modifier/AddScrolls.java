/*
 * This file is part of  Mage Flame.
 * Copyright (c) 2025 Mark Gottschling (gottsch)
 *
 * Mage Flame is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Mage Flame is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Mage Flame.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */
package mod.gottsch.neoforge.mageflame.core.loot.modifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import mod.gottsch.neoforge.mageflame.core.MageFlame;
import mod.gottsch.neoforge.mageflame.core.item.ModItems;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

/**
 * 
 * @author Mark Gottschling Feb 2, 2025
 *
 */
public class AddScrolls extends LootModifier {


	public static final MapCodec<AddScrolls> CODEC =
//			Suppliers.memoize(()
//			-> RecordCodecBuilder.create(inst -> codecStart(inst)
//			.apply(inst, AddScrolls::new)));
			RecordCodecBuilder.mapCodec(inst ->
			LootModifier.codecStart(inst)
					.and(Codec.BOOL.optionalFieldOf("single", false).forGetter(modifier -> modifier.single))
					.apply(inst, AddScrolls::new)
		);

	/** add one item at most, instead of rolling for each of them */
	private final boolean single;

	protected AddScrolls(LootItemCondition[] conditionsIn, boolean single) {
		super(conditionsIn);
		this.single = single;
	}

	@Override
	public MapCodec<? extends IGlobalLootModifier> codec() {
		return CODEC;
	}

	@Override
	protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
		MageFlame.LOGGER.debug("executing AddScrolls");

		// the fishing sub-tables never reach a global loot modifier by themselves: only the top-level
		// table does. so gameplay/fishing is listed, and junk and treasure are the catches that aren't fish.
		if (BuiltInLootTables.FISHING.location().equals(context.getQueriedLootTableId())
				&& generatedLoot.stream().anyMatch(stack -> stack.is(ItemTags.FISHES))) {
			return generatedLoot;
		}

		RandomSource random = context.getRandom();
		if (single) {
			generatedLoot.add(new ItemStack(pickOne(random)));
			return generatedLoot;
		}

		if (random.nextInt(100) < 75) {
			generatedLoot.add(new ItemStack(ModItems.MAGE_FLAME_SCROLL.get(), random.nextInt(3) + 1));
		}
		if (random.nextInt(100) < 55) {
			generatedLoot.add(new ItemStack(ModItems.LESSER_REVELATION_SCROLL.get(), random.nextInt(3) + 1));
		}
		if (random.nextInt(100) < 35) {
			generatedLoot.add(new ItemStack(ModItems.GREATER_REVELATION_SCROLL.get(), random.nextInt(2) + 1));
		}
		if (random.nextInt(100) < 15) {
			generatedLoot.add(new ItemStack(ModItems.WINGED_TORCH_SCROLL.get()));
		}
		if (random.nextInt(100) < 15) {
			generatedLoot.add(new ItemStack(ModItems.EMBER_HOUND_SCROLL.get()));
		}
		if (random.nextInt(100) < 25) {
			generatedLoot.add(new ItemStack(ModItems.BUBBLE_FLAME_SCROLL.get()));
		}
		if (random.nextInt(100) < 75) {
			generatedLoot.add(new ItemStack(ModItems.GLOWGLOB_BALL.get(), random.nextInt(4) + 2));
		}
		return generatedLoot;
	}

	/**
	 * Picks one item, weighted by the same chances as the full roll.
	 */
	private static Item pickOne(RandomSource random) {
		int roll = random.nextInt(295);
		if ((roll -= 75) < 0) return ModItems.MAGE_FLAME_SCROLL.get();
		if ((roll -= 55) < 0) return ModItems.LESSER_REVELATION_SCROLL.get();
		if ((roll -= 35) < 0) return ModItems.GREATER_REVELATION_SCROLL.get();
		if ((roll -= 15) < 0) return ModItems.WINGED_TORCH_SCROLL.get();
		if ((roll -= 15) < 0) return ModItems.EMBER_HOUND_SCROLL.get();
		if ((roll -= 25) < 0) return ModItems.BUBBLE_FLAME_SCROLL.get();
		return ModItems.GLOWGLOB_BALL.get();
	}
}
