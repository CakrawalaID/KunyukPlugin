package id.kunyuk.plugin;

import com.ticxo.modelengine.api.ModelEngineAPI;
import com.ticxo.modelengine.api.model.ActiveModel;
import com.ticxo.modelengine.api.model.ModeledEntity;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class KunyukPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("KunyukPlugin berhasil aktif!");
    }

    @EventHandler
    public void onKunyukTarget(EntityTargetLivingEntityEvent event) {
        if (event.getEntity().getScoreboardTags().contains("mob_kunyuk")) {
            event.setCancelled(true);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("spawnkunyuk")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("Command ini hanya bisa dipakai oleh pemain!");
                return true;
            }

            spawnKunyuk(player.getLocation());
            player.sendMessage("§aKunyuk berhasil di-spawn!");
            return true;
        }
        return false;
    }

    public void spawnKunyuk(Location loc) {
        Zombie kunyuk = (Zombie) loc.getWorld().spawnEntity(loc, EntityType.ZOMBIE);
        kunyuk.setBaby(true);
        kunyuk.setSilent(true);
        kunyuk.setShouldBurnInDay(false);
        kunyuk.setInvisible(true);
        kunyuk.addScoreboardTag("mob_kunyuk");

        if (kunyuk.getAttribute(Attribute.MOVEMENT_SPEED) != null) {
            kunyuk.getAttribute(Attribute.MOVEMENT_SPEED).setBaseValue(0.20);
        }
        if (kunyuk.getAttribute(Attribute.ATTACK_DAMAGE) != null) {
            kunyuk.getAttribute(Attribute.ATTACK_DAMAGE).setBaseValue(1.0);
        }

        ModeledEntity modeledEntity = ModelEngineAPI.createModeledEntity(kunyuk);
        ActiveModel activeModel = ModelEngineAPI.createActiveModel("kunyuk_1");
        modeledEntity.addModel(activeModel, true);
    }
}
