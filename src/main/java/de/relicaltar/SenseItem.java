package de.relicaltar;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/** The Scythe: sword damage + axe shield break + mace smash. Base item: netherite sword. */
final class SenseItem {

    private final RelicAltarPlugin plugin;
    private final NamespacedKey idKey;

    SenseItem(RelicAltarPlugin plugin) {
        this.plugin = plugin;
        this.idKey = NamespacedKey.fromString("relicaltar:sense");
    }

    ItemStack create() {
        ItemStack item = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Ui.c("&5&lScythe"));
        meta.getPersistentDataContainer().set(idKey, PersistentDataType.BYTE, (byte) 1);
        int dur = plugin.getConfig().getInt("sense.durability", 500);
        if (dur > 0 && meta instanceof Damageable dm) dm.setMaxDamage(dur);
        if (plugin.getConfig().getBoolean("sense.use-custom-model", true)) {
            meta.setItemModel(NamespacedKey.fromString("sensepack:sense"));
        }
        item.setItemMeta(meta);
        return item;
    }

    boolean isSense(ItemStack stack) {
        if (stack == null || stack.getType() != Material.NETHERITE_SWORD || !stack.hasItemMeta()) return false;
        return stack.getItemMeta().getPersistentDataContainer().has(idKey, PersistentDataType.BYTE);
    }
}
