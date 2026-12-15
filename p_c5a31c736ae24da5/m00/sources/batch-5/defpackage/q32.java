package defpackage;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Init of enum field 'EF0' uses external variables
	at oO0oooOO000.o0o0oOO0O00O00o.OooO0o0O00OOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
	at jadx.core.dex.visitors.EnumVisitor.O0Oo00Oo00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:133)
	at jadx.core.dex.visitors.EnumVisitor.OOoo0Oooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:80)
	at jadx.core.dex.visitors.EnumVisitor.O0o0o00o0ooo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
	at jadx.core.dex.visitors.EnumVisitor.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:46)
	at jadx.core.dex.visitors.EnumVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:139)
	at jadx.core.dex.visitors.EnumVisitor.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q32 {
    public static final q32[] A;
    public static final /* synthetic */ q32[] B;
    public static final q32 y;
    public static final q32 z;
    public final int x;

    /* JADX INFO: Fake field, exist only in values array */
    q32 EF0;

    static {
        hb3 hb3Var = hb3.C;
        q32 q32Var = new q32("DOUBLE", 0, 0, 1, hb3Var);
        hb3 hb3Var2 = hb3.B;
        q32 q32Var2 = new q32("FLOAT", 1, 1, 1, hb3Var2);
        hb3 hb3Var3 = hb3.A;
        q32 q32Var3 = new q32("INT64", 2, 2, 1, hb3Var3);
        q32 q32Var4 = new q32("UINT64", 3, 3, 1, hb3Var3);
        hb3 hb3Var4 = hb3.z;
        q32 q32Var5 = new q32("INT32", 4, 4, 1, hb3Var4);
        q32 q32Var6 = new q32("FIXED64", 5, 5, 1, hb3Var3);
        q32 q32Var7 = new q32("FIXED32", 6, 6, 1, hb3Var4);
        hb3 hb3Var5 = hb3.D;
        q32 q32Var8 = new q32("BOOL", 7, 7, 1, hb3Var5);
        hb3 hb3Var6 = hb3.E;
        q32 q32Var9 = new q32("STRING", 8, 8, 1, hb3Var6);
        hb3 hb3Var7 = hb3.H;
        q32 q32Var10 = new q32("MESSAGE", 9, 9, 1, hb3Var7);
        hb3 hb3Var8 = hb3.F;
        q32 q32Var11 = new q32("BYTES", 10, 10, 1, hb3Var8);
        q32 q32Var12 = new q32("UINT32", 11, 11, 1, hb3Var4);
        hb3 hb3Var9 = hb3.G;
        q32 q32Var13 = new q32("ENUM", 12, 12, 1, hb3Var9);
        q32 q32Var14 = new q32("SFIXED32", 13, 13, 1, hb3Var4);
        q32 q32Var15 = new q32("SFIXED64", 14, 14, 1, hb3Var3);
        q32 q32Var16 = new q32("SINT32", 15, 15, 1, hb3Var4);
        q32 q32Var17 = new q32("SINT64", 16, 16, 1, hb3Var3);
        q32 q32Var18 = new q32("GROUP", 17, 17, 1, hb3Var7);
        q32 q32Var19 = new q32("DOUBLE_LIST", 18, 18, 2, hb3Var);
        q32 q32Var20 = new q32("FLOAT_LIST", 19, 19, 2, hb3Var2);
        q32 q32Var21 = new q32("INT64_LIST", 20, 20, 2, hb3Var3);
        q32 q32Var22 = new q32("UINT64_LIST", 21, 21, 2, hb3Var3);
        q32 q32Var23 = new q32("INT32_LIST", 22, 22, 2, hb3Var4);
        q32 q32Var24 = new q32("FIXED64_LIST", 23, 23, 2, hb3Var3);
        q32 q32Var25 = new q32("FIXED32_LIST", 24, 24, 2, hb3Var4);
        q32 q32Var26 = new q32("BOOL_LIST", 25, 25, 2, hb3Var5);
        q32 q32Var27 = new q32("STRING_LIST", 26, 26, 2, hb3Var6);
        q32 q32Var28 = new q32("MESSAGE_LIST", 27, 27, 2, hb3Var7);
        q32 q32Var29 = new q32("BYTES_LIST", 28, 28, 2, hb3Var8);
        q32 q32Var30 = new q32("UINT32_LIST", 29, 29, 2, hb3Var4);
        q32 q32Var31 = new q32("ENUM_LIST", 30, 30, 2, hb3Var9);
        q32 q32Var32 = new q32("SFIXED32_LIST", 31, 31, 2, hb3Var4);
        q32 q32Var33 = new q32("SFIXED64_LIST", 32, 32, 2, hb3Var3);
        q32 q32Var34 = new q32("SINT32_LIST", 33, 33, 2, hb3Var4);
        q32 q32Var35 = new q32("SINT64_LIST", 34, 34, 2, hb3Var3);
        q32 q32Var36 = new q32("DOUBLE_LIST_PACKED", 35, 35, 3, hb3Var);
        y = q32Var36;
        q32 q32Var37 = new q32("FLOAT_LIST_PACKED", 36, 36, 3, hb3Var2);
        q32 q32Var38 = new q32("INT64_LIST_PACKED", 37, 37, 3, hb3Var3);
        q32 q32Var39 = new q32("UINT64_LIST_PACKED", 38, 38, 3, hb3Var3);
        q32 q32Var40 = new q32("INT32_LIST_PACKED", 39, 39, 3, hb3Var4);
        q32 q32Var41 = new q32("FIXED64_LIST_PACKED", 40, 40, 3, hb3Var3);
        q32 q32Var42 = new q32("FIXED32_LIST_PACKED", 41, 41, 3, hb3Var4);
        q32 q32Var43 = new q32("BOOL_LIST_PACKED", 42, 42, 3, hb3Var5);
        q32 q32Var44 = new q32("UINT32_LIST_PACKED", 43, 43, 3, hb3Var4);
        q32 q32Var45 = new q32("ENUM_LIST_PACKED", 44, 44, 3, hb3Var9);
        q32 q32Var46 = new q32("SFIXED32_LIST_PACKED", 45, 45, 3, hb3Var4);
        q32 q32Var47 = new q32("SFIXED64_LIST_PACKED", 46, 46, 3, hb3Var3);
        q32 q32Var48 = new q32("SINT32_LIST_PACKED", 47, 47, 3, hb3Var4);
        q32 q32Var49 = new q32("SINT64_LIST_PACKED", 48, 48, 3, hb3Var3);
        z = q32Var49;
        B = new q32[]{q32Var, q32Var2, q32Var3, q32Var4, q32Var5, q32Var6, q32Var7, q32Var8, q32Var9, q32Var10, q32Var11, q32Var12, q32Var13, q32Var14, q32Var15, q32Var16, q32Var17, q32Var18, q32Var19, q32Var20, q32Var21, q32Var22, q32Var23, q32Var24, q32Var25, q32Var26, q32Var27, q32Var28, q32Var29, q32Var30, q32Var31, q32Var32, q32Var33, q32Var34, q32Var35, q32Var36, q32Var37, q32Var38, q32Var39, q32Var40, q32Var41, q32Var42, q32Var43, q32Var44, q32Var45, q32Var46, q32Var47, q32Var48, q32Var49, new q32("GROUP_LIST", 49, 49, 2, hb3Var7), new q32("MAP", 50, 50, 4, hb3.y)};
        q32[] q32VarArrValues = values();
        A = new q32[q32VarArrValues.length];
        for (q32 q32Var50 : q32VarArrValues) {
            A[q32Var50.x] = q32Var50;
        }
    }

    public q32(String str, int i, int i2, int i3, hb3 hb3Var) {
        super(str, i);
        this.x = i2;
        int iY = bv0.y(i3);
        if (iY == 1 || iY == 3) {
            hb3Var.getClass();
        }
        if (i3 == 1) {
            hb3Var.ordinal();
        }
    }

    public static q32 valueOf(String str) {
        return (q32) Enum.valueOf(q32.class, str);
    }

    public static q32[] values() {
        return (q32[]) B.clone();
    }
}
