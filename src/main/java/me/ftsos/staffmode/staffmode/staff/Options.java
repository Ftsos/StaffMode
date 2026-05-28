package me.ftsos.staffmode.staffmode.staff;

public class Options {
    private boolean canBuild;
    private boolean canBreak;
    private boolean canHit;

    public Options(boolean canBuild, boolean canBreak, boolean canHit) {
        this.canBuild = canBuild;
        this.canBreak = canBreak;
        this.canHit = canHit;
    }

    public boolean canBuild() {
        return canBuild;
    }

    public boolean canBreak() {
        return canBreak;
    }

    public boolean canHit() {
        return canHit;
    }

    public void toogleBuild() {
        this.canBuild = !this.canBuild;
    }

    public void toogleBreak() {
        this.canBreak = !this.canBreak;
    }

    public void toogleHit() {
        this.canHit = !this.canHit;
    }
}
