package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ax4 {
    public static final ax4 x;
    public static final /* synthetic */ ax4[] y;

    /* JADX INFO: Fake field, exist only in values array */
    ax4 EF0;

    static {
        ax4 ax4Var = new ax4("SKIP", 0);
        ax4 ax4Var2 = new ax4("TERMINATE", 1);
        x = ax4Var2;
        y = new ax4[]{ax4Var, ax4Var2};
    }

    public static ax4 valueOf(String str) {
        return (ax4) Enum.valueOf(ax4.class, str);
    }

    public static ax4[] values() {
        return (ax4[]) y.clone();
    }
}
