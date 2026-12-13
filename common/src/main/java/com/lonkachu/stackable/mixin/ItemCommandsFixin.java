package com.lonkachu.stackable.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.lonkachu.stackable.StackableMod;
import com.mojang.brigadier.arguments.ArgumentType;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.server.commands.item.ItemCommands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/*
@ItemCommandsFixin
Author: Lonk
Oddly enough, mojang added this 1,99 cap in 26.1, this should never impact anything in vanilla as items cannot be above 99 bc of another codec iirc.
 */

@Mixin(ItemCommands.class)
public class ItemCommandsFixin
{
    @ModifyExpressionValue(
            method = "lambda$wrapSetItems$0",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/commands/arguments/IntegerArgument;integer(II)Lcom/mojang/brigadier/arguments/ArgumentType;")
    )
    private static ArgumentType<Integer> ReplaceIntegerArgType(ArgumentType<Integer> original)
    {
        return IntegerArgument.integer(1, StackableMod.MAX_STACK);
    }
}
