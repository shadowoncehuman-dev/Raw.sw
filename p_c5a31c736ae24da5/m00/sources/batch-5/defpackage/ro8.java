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
public final class ro8 {
    public static final ro8 A;
    public static final /* synthetic */ ro8[] B;
    public static final ro8 z;
    public final to8 x;
    public final int y;

    /* JADX INFO: Fake field, exist only in values array */
    ro8 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    ro8 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    ro8 EF0;

    static {
        ro8 ro8Var = new ro8("DOUBLE", 0, to8.A, 1);
        ro8 ro8Var2 = new ro8("FLOAT", 1, to8.z, 5);
        to8 to8Var = to8.y;
        ro8 ro8Var3 = new ro8("INT64", 2, to8Var, 0);
        ro8 ro8Var4 = new ro8("UINT64", 3, to8Var, 0);
        to8 to8Var2 = to8.x;
        ro8 ro8Var5 = new ro8("INT32", 4, to8Var2, 0);
        ro8 ro8Var6 = new ro8("FIXED64", 5, to8Var, 1);
        ro8 ro8Var7 = new ro8("FIXED32", 6, to8Var2, 5);
        ro8 ro8Var8 = new ro8("BOOL", 7, to8.B, 0);
        ro8 ro8Var9 = new ro8("STRING", 8, to8.C, 2);
        z = ro8Var9;
        to8 to8Var3 = to8.F;
        ro8 ro8Var10 = new ro8("GROUP", 9, to8Var3, 3);
        A = ro8Var10;
        B = new ro8[]{ro8Var, ro8Var2, ro8Var3, ro8Var4, ro8Var5, ro8Var6, ro8Var7, ro8Var8, ro8Var9, ro8Var10, new ro8("MESSAGE", 10, to8Var3, 2), new ro8("BYTES", 11, to8.D, 2), new ro8("UINT32", 12, to8Var2, 0), new ro8("ENUM", 13, to8.E, 0), new ro8("SFIXED32", 14, to8Var2, 5), new ro8("SFIXED64", 15, to8Var, 1), new ro8("SINT32", 16, to8Var2, 0), new ro8("SINT64", 17, to8Var, 0)};
    }

    public ro8(String str, int i, to8 to8Var, int i2) {
        super(str, i);
        this.x = to8Var;
        this.y = i2;
    }

    public static ro8[] values() {
        return (ro8[]) B.clone();
    }
}
