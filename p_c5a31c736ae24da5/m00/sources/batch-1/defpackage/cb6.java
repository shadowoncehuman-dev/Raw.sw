package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cb6 {
    public static final cb6 A;
    public static final HashMap B;
    public static final /* synthetic */ cb6[] C;
    public static final cb6 x;
    public static final cb6 y;
    public static final cb6 z;

    /* JADX INFO: Fake field, exist only in values array */
    cb6 EF1;

    static {
        cb6 cb6Var = new cb6("svg", 0);
        cb6 cb6Var2 = new cb6("a", 1);
        cb6 cb6Var3 = new cb6("circle", 2);
        cb6 cb6Var4 = new cb6("clipPath", 3);
        cb6 cb6Var5 = new cb6("defs", 4);
        cb6 cb6Var6 = new cb6("desc", 5);
        x = cb6Var6;
        cb6 cb6Var7 = new cb6("ellipse", 6);
        cb6 cb6Var8 = new cb6("g", 7);
        cb6 cb6Var9 = new cb6("image", 8);
        cb6 cb6Var10 = new cb6("line", 9);
        cb6 cb6Var11 = new cb6("linearGradient", 10);
        cb6 cb6Var12 = new cb6("marker", 11);
        cb6 cb6Var13 = new cb6("mask", 12);
        cb6 cb6Var14 = new cb6("path", 13);
        cb6 cb6Var15 = new cb6("pattern", 14);
        cb6 cb6Var16 = new cb6("polygon", 15);
        cb6 cb6Var17 = new cb6("polyline", 16);
        cb6 cb6Var18 = new cb6("radialGradient", 17);
        cb6 cb6Var19 = new cb6("rect", 18);
        cb6 cb6Var20 = new cb6("solidColor", 19);
        cb6 cb6Var21 = new cb6("stop", 20);
        cb6 cb6Var22 = new cb6("style", 21);
        cb6 cb6Var23 = new cb6("SWITCH", 22);
        y = cb6Var23;
        cb6 cb6Var24 = new cb6("symbol", 23);
        cb6 cb6Var25 = new cb6("text", 24);
        cb6 cb6Var26 = new cb6("textPath", 25);
        cb6 cb6Var27 = new cb6("title", 26);
        z = cb6Var27;
        cb6 cb6Var28 = new cb6("tref", 27);
        cb6 cb6Var29 = new cb6("tspan", 28);
        cb6 cb6Var30 = new cb6("use", 29);
        cb6 cb6Var31 = new cb6("view", 30);
        cb6 cb6Var32 = new cb6("UNSUPPORTED", 31);
        A = cb6Var32;
        C = new cb6[]{cb6Var, cb6Var2, cb6Var3, cb6Var4, cb6Var5, cb6Var6, cb6Var7, cb6Var8, cb6Var9, cb6Var10, cb6Var11, cb6Var12, cb6Var13, cb6Var14, cb6Var15, cb6Var16, cb6Var17, cb6Var18, cb6Var19, cb6Var20, cb6Var21, cb6Var22, cb6Var23, cb6Var24, cb6Var25, cb6Var26, cb6Var27, cb6Var28, cb6Var29, cb6Var30, cb6Var31, cb6Var32};
        B = new HashMap();
        for (cb6 cb6Var33 : values()) {
            if (cb6Var33 == y) {
                B.put("switch", cb6Var33);
            } else if (cb6Var33 != A) {
                B.put(cb6Var33.name(), cb6Var33);
            }
        }
    }

    public static cb6 valueOf(String str) {
        return (cb6) Enum.valueOf(cb6.class, str);
    }

    public static cb6[] values() {
        return (cb6[]) C.clone();
    }
}
