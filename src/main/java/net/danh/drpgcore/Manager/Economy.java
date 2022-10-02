package net.danh.drpgcore.Manager;

import com.google.gson.JsonObject;
import net.danh.Manager.Bank;
import net.danh.drpgcore.DRPGCore;
import org.bukkit.entity.Player;

public class Economy {

    public void update(Player p) {
        updateBalanceDisplay(p, EnumBalanceType.CASH, true, (int) DRPGCore.getEcon().getBalance(p));
        updateBalanceDisplay(p, EnumBalanceType.BANK, true, Bank.getBankMoney(p));
    }

    /**
     * Just send this packet to update the value of the balance or to show/hide it
     */
    public void updateBalanceDisplay(Player player, EnumBalanceType type, boolean visible, int balance) {
        JsonObject economyObject = new JsonObject();
        JsonObject cashObject = new JsonObject();

        // Visibility
        cashObject.addProperty("visible", visible);

        // Amount
        cashObject.addProperty("balance", balance);

    /*
    // Icon (Optional)
    cashObject.addProperty( "icon", "<url to image>" );

    // Decimal number (Optional)
    JsonObject decimalObject = new JsonObject();
    decimalObject.addProperty("format", "##.##"); // Decimal format
    decimalObject.addProperty("divisor", 100); // The value that divides the balance
    cashObject.add( "decimal", decimalObject );
    */

        // The display type can be "cash" or "bank".
        economyObject.add(type.getKey(), cashObject);

        // Send to LabyMod using the API
        LabyModProtocol.sendLabyModMessage(player, "economy", economyObject);
    }

    public enum EnumBalanceType {
        CASH("cash"),
        BANK("bank");

        private final String key;

        EnumBalanceType(String key) {
            this.key = key;
        }

        public String getKey() {
            return this.key;
        }
    }
}
