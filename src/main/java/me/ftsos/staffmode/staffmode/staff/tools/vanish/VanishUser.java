package me.ftsos.staffmode.staffmode.staff.tools.vanish;

import me.ftsos.staffmode.staffmode.staff.Staff;

public class VanishUser {
    private Staff staffPlayer;

    public VanishUser(Staff staffPlayer) {
        this.staffPlayer = staffPlayer;
        staffPlayer.getPlayer().hidePlayer(staffPlayer.getPlayer());
    }

    public Staff getStaffPlayer() {
        return staffPlayer;
    }
}
