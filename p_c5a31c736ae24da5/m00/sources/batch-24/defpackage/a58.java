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
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a58 {
    public static final a58 A;
    public static final u48 B;
    public static final w48 C;
    public static final a58 D;
    public static final /* synthetic */ a58[] E;
    public static final a58 z;
    public final c58 x;
    public final int y;

    /* JADX INFO: Fake field, exist only in values array */
    a58 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    a58 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    a58 EF2;

    static {
        a58 a58Var = new a58("DOUBLE", 0, c58.B, 1);
        a58 a58Var2 = new a58("FLOAT", 1, c58.A, 5);
        c58 c58Var = c58.z;
        a58 a58Var3 = new a58("INT64", 2, c58Var, 0);
        a58 a58Var4 = new a58("UINT64", 3, c58Var, 0);
        c58 c58Var2 = c58.y;
        a58 a58Var5 = new a58("INT32", 4, c58Var2, 0);
        z = a58Var5;
        a58 a58Var6 = new a58("FIXED64", 5, c58Var, 1);
        a58 a58Var7 = new a58("FIXED32", 6, c58Var2, 5);
        a58 a58Var8 = new a58("BOOL", 7, c58.C, 0);
        A = a58Var8;
        s48 s48Var = new s48("STRING", 8, c58.D, 2);
        c58 c58Var3 = c58.G;
        u48 u48Var = new u48("GROUP", 9, c58Var3, 3);
        B = u48Var;
        w48 w48Var = new w48("MESSAGE", 10, c58Var3, 2);
        C = w48Var;
        y48 y48Var = new y48("BYTES", 11, c58.E, 2);
        a58 a58Var9 = new a58("UINT32", 12, c58Var2, 0);
        a58 a58Var10 = new a58("ENUM", 13, c58.F, 0);
        D = a58Var10;
        E = new a58[]{a58Var, a58Var2, a58Var3, a58Var4, a58Var5, a58Var6, a58Var7, a58Var8, s48Var, u48Var, w48Var, y48Var, a58Var9, a58Var10, new a58("SFIXED32", 14, c58Var2, 5), new a58("SFIXED64", 15, c58Var, 1), new a58("SINT32", 16, c58Var2, 0), new a58("SINT64", 17, c58Var, 0)};
    }

    public a58(String str, int i, c58 c58Var, int i2) {
        super(str, i);
        this.x = c58Var;
        this.y = i2;
    }

    public static a58 valueOf(String str) {
        return (a58) Enum.valueOf(a58.class, str);
    }

    public static a58[] values() {
        return (a58[]) E.clone();
    }

    public boolean a() {
        return !(this instanceof s48);
    }
}
