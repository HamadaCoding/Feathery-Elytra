package com.example.recipe;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SmeltingRecipe;
import net.minecraft.recipe.book.CookingRecipeCategory;
import net.minecraft.recipe.input.SingleStackRecipeInput;
import net.minecraft.registry.RegistryWrapper;

public class ShockedElytraSmeltingRecipe extends SmeltingRecipe {
  public static RecipeSerializer<SmeltingRecipe> serializer;
  
  public ShockedElytraSmeltingRecipe(
    String group,
    CookingRecipeCategory category,
    Ingredient input,
    ItemStack output,
    float experience,
    int cookingTime
  ) {
    super(group, category, input, output, experience, cookingTime);
  }

  @Override
  public RecipeSerializer<SmeltingRecipe> getSerializer() {
    return serializer;
  }

  @Override
  public ItemStack craft(SingleStackRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
    ItemStack outputStack = super.craft(input, lookup);
    ItemStack inputStack = input.item();
    outputStack.set(DataComponentTypes.DAMAGE, inputStack.getOrDefault(DataComponentTypes.DAMAGE, 0));
    if (inputStack.contains(DataComponentTypes.ENCHANTMENTS)) {
      outputStack.set(DataComponentTypes.ENCHANTMENTS, inputStack.get(DataComponentTypes.ENCHANTMENTS));
    }
    return outputStack;
  }
}