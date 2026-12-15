package defpackage;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uq3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ uq3[] $VALUES;
    public static final sq3 Companion;
    public static final uq3 ON_ANY;
    public static final uq3 ON_CREATE;
    public static final uq3 ON_DESTROY;
    public static final uq3 ON_PAUSE;
    public static final uq3 ON_RESUME;
    public static final uq3 ON_START;
    public static final uq3 ON_STOP;

    static {
        uq3 uq3Var = new uq3("ON_CREATE", 0);
        ON_CREATE = uq3Var;
        uq3 uq3Var2 = new uq3("ON_START", 1);
        ON_START = uq3Var2;
        uq3 uq3Var3 = new uq3("ON_RESUME", 2);
        ON_RESUME = uq3Var3;
        uq3 uq3Var4 = new uq3("ON_PAUSE", 3);
        ON_PAUSE = uq3Var4;
        uq3 uq3Var5 = new uq3("ON_STOP", 4);
        ON_STOP = uq3Var5;
        uq3 uq3Var6 = new uq3("ON_DESTROY", 5);
        ON_DESTROY = uq3Var6;
        uq3 uq3Var7 = new uq3("ON_ANY", 6);
        ON_ANY = uq3Var7;
        uq3[] uq3VarArr = {uq3Var, uq3Var2, uq3Var3, uq3Var4, uq3Var5, uq3Var6, uq3Var7};
        $VALUES = uq3VarArr;
        $ENTRIES = new ts1(uq3VarArr);
        Companion = new sq3();
    }

    public static uq3 valueOf(String str) {
        return (uq3) Enum.valueOf(uq3.class, str);
    }

    public static uq3[] values() {
        return (uq3[]) $VALUES.clone();
    }

    public final vq3 a() {
        switch (tq3.a[ordinal()]) {
            case 1:
            case 2:
                return vq3.z;
            case 3:
            case 4:
                return vq3.A;
            case 5:
                return vq3.B;
            case 6:
                return vq3.x;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                c82.b();
                return null;
        }
    }
}
