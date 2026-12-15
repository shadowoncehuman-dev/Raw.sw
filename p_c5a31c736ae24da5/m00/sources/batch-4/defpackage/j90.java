package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j90 {
    public static final j90 A;
    public static final HashMap B;
    public static final /* synthetic */ j90[] C;
    public static final j90 x;
    public static final j90 y;
    public static final j90 z;

    /* JADX INFO: Fake field, exist only in values array */
    j90 EF1;

    static {
        j90 j90Var = new j90("target", 0);
        j90 j90Var2 = new j90("root", 1);
        j90 j90Var3 = new j90("nth_child", 2);
        x = j90Var3;
        j90 j90Var4 = new j90("nth_last_child", 3);
        j90 j90Var5 = new j90("nth_of_type", 4);
        y = j90Var5;
        j90 j90Var6 = new j90("nth_last_of_type", 5);
        z = j90Var6;
        j90 j90Var7 = new j90("first_child", 6);
        j90 j90Var8 = new j90("last_child", 7);
        j90 j90Var9 = new j90("first_of_type", 8);
        j90 j90Var10 = new j90("last_of_type", 9);
        j90 j90Var11 = new j90("only_child", 10);
        j90 j90Var12 = new j90("only_of_type", 11);
        j90 j90Var13 = new j90("empty", 12);
        j90 j90Var14 = new j90("not", 13);
        j90 j90Var15 = new j90("lang", 14);
        j90 j90Var16 = new j90("link", 15);
        j90 j90Var17 = new j90("visited", 16);
        j90 j90Var18 = new j90("hover", 17);
        j90 j90Var19 = new j90("active", 18);
        j90 j90Var20 = new j90("focus", 19);
        j90 j90Var21 = new j90("enabled", 20);
        j90 j90Var22 = new j90("disabled", 21);
        j90 j90Var23 = new j90("checked", 22);
        j90 j90Var24 = new j90("indeterminate", 23);
        j90 j90Var25 = new j90("UNSUPPORTED", 24);
        A = j90Var25;
        C = new j90[]{j90Var, j90Var2, j90Var3, j90Var4, j90Var5, j90Var6, j90Var7, j90Var8, j90Var9, j90Var10, j90Var11, j90Var12, j90Var13, j90Var14, j90Var15, j90Var16, j90Var17, j90Var18, j90Var19, j90Var20, j90Var21, j90Var22, j90Var23, j90Var24, j90Var25};
        B = new HashMap();
        for (j90 j90Var26 : values()) {
            if (j90Var26 != A) {
                B.put(j90Var26.name().replace('_', '-'), j90Var26);
            }
        }
    }

    public static j90 valueOf(String str) {
        return (j90) Enum.valueOf(j90.class, str);
    }

    public static j90[] values() {
        return (j90[]) C.clone();
    }
}
