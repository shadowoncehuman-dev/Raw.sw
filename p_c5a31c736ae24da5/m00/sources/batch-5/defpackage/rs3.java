package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class rs3 {
    public static final qs3 a;
    public static final qs3 b;

    static {
        rg5 rg5Var = rg5.c;
        qs3 qs3Var = null;
        try {
            qs3Var = (qs3) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = qs3Var;
        b = new qs3();
    }
}
