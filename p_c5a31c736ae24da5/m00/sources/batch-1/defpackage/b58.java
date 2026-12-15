package defpackage;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Init of enum field 'EF2' uses external variables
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
public class b58 {
    public static final v48 A;
    public static final x48 B;
    public static final /* synthetic */ b58[] C;
    public static final t48 z;
    public final d58 x;
    public final int y;

    /* JADX INFO: Fake field, exist only in values array */
    b58 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    b58 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    b58 EF2;

    static {
        b58 b58Var = new b58("DOUBLE", 0, d58.B, 1);
        b58 b58Var2 = new b58("FLOAT", 1, d58.A, 5);
        d58 d58Var = d58.z;
        b58 b58Var3 = new b58("INT64", 2, d58Var, 0);
        b58 b58Var4 = new b58("UINT64", 3, d58Var, 0);
        d58 d58Var2 = d58.y;
        b58 b58Var5 = new b58("INT32", 4, d58Var2, 0);
        b58 b58Var6 = new b58("FIXED64", 5, d58Var, 1);
        b58 b58Var7 = new b58("FIXED32", 6, d58Var2, 5);
        b58 b58Var8 = new b58("BOOL", 7, d58.C, 0);
        t48 t48Var = new t48("STRING", 8, d58.D, 2);
        z = t48Var;
        d58 d58Var3 = d58.G;
        v48 v48Var = new v48("GROUP", 9, d58Var3, 3);
        A = v48Var;
        x48 x48Var = new x48("MESSAGE", 10, d58Var3, 2);
        B = x48Var;
        C = new b58[]{b58Var, b58Var2, b58Var3, b58Var4, b58Var5, b58Var6, b58Var7, b58Var8, t48Var, v48Var, x48Var, new z48("BYTES", 11, d58.E, 2), new b58("UINT32", 12, d58Var2, 0), new b58("ENUM", 13, d58.F, 0), new b58("SFIXED32", 14, d58Var2, 5), new b58("SFIXED64", 15, d58Var, 1), new b58("SINT32", 16, d58Var2, 0), new b58("SINT64", 17, d58Var, 0)};
    }

    public b58(String str, int i, d58 d58Var, int i2) {
        super(str, i);
        this.x = d58Var;
        this.y = i2;
    }

    public static b58 valueOf(String str) {
        return (b58) Enum.valueOf(b58.class, str);
    }

    public static b58[] values() {
        return (b58[]) C.clone();
    }
}
