package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aw {
    public static final aw A;
    public static final /* synthetic */ aw[] B;
    public static final aw x;
    public static final aw y;
    public static final aw z;

    static {
        aw awVar = new aw("Repeat", 0);
        x = awVar;
        aw awVar2 = new aw("Space", 1);
        y = awVar2;
        aw awVar3 = new aw("Round", 2);
        z = awVar3;
        aw awVar4 = new aw("NoRepeat", 3);
        A = awVar4;
        B = new aw[]{awVar, awVar2, awVar3, awVar4};
    }

    public static aw valueOf(String str) {
        return (aw) Enum.valueOf(aw.class, str);
    }

    public static aw[] values() {
        return (aw[]) B.clone();
    }
}
