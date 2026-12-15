package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mc {
    public static final mc x;
    public static final mc y;
    public static final /* synthetic */ mc[] z;

    static {
        mc mcVar = new mc("CALL_BY_NAME", 0);
        x = mcVar;
        mc mcVar2 = new mc("POSITIONAL_CALL", 1);
        y = mcVar2;
        z = new mc[]{mcVar, mcVar2};
    }

    public static mc valueOf(String str) {
        return (mc) Enum.valueOf(mc.class, str);
    }

    public static mc[] values() {
        return (mc[]) z.clone();
    }
}
