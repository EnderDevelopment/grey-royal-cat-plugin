package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Cat;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("RoyalCat enabled - use /royalcat to summon a grey royal cat.");
    }

    @Override
    public void onDisable() {
        getLogger().info("RoyalCat disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can summon the royal cat.")
                    .color(NamedTextColor.RED));
            return true;
        }

        Location spawnLoc = player.getLocation().clone().add(
                player.getLocation().getDirection().normalize().setY(0).multiply(2));

        Cat cat = (Cat) player.getWorld().spawnEntity(spawnLoc, EntityType.CAT);

        // Grey cat: british shorthair is the classic grey breed, tamed with a purple collar.
        cat.setCatType(Cat.Type.BRITISH_SHORTHAIR);
        cat.setTamed(true);
        cat.setOwner(player);
        cat.setCollarColor(DyeColor.PURPLE);
        cat.setSitting(false);
        cat.setPersistent(true);
        cat.setRemoveWhenFarAway(false);
        cat.customName(Component.text("Royal Cat")
                .color(NamedTextColor.DARK_PURPLE)
                .decorate(TextDecoration.BOLD));
        cat.setCustomNameVisible(true);
        cat.setAgeLock(true);
        cat.setGlowing(true);

        cat.setTarget(null);
        var maxHealthAttr = cat.getAttribute(org.bukkit.attribute.Attribute.MAX_HEALTH);
        if (maxHealthAttr != null) {
            cat.setHealth(Math.min(maxHealthAttr.getValue(), 40.0));
        }

        player.sendMessage(Component.text("Your grey Royal Cat has been summoned!")
                .color(NamedTextColor.LIGHT_PURPLE));
        Bukkit.getConsoleSender().sendMessage(Component.text(player.getName() + " summoned a grey Royal Cat."));
        return true;
    }
}
