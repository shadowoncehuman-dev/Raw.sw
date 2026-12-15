package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i45 {
    public static final na a;
    public static final kl4 b;
    public static final uo4 c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            a = null;
            b = new kl4(4);
            c = new uo4(15);
        } else if (property.equals("Dalvik")) {
            a = new na(0);
            b = new hz5(0);
            c = new x60(15);
        } else {
            a = null;
            b = new hz5(1);
            c = new x60(15);
        }
    }
}
