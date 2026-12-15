package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cb8 extends Exception {
    public final xp0 x;

    public cb8(xp0 xp0Var) {
        lq7.f("ResolvableConnectionException can only be created with a connection result containing a resolution.", (xp0Var.y == 0 || xp0Var.z == null) ? false : true);
        this.x = xp0Var;
    }
}
