package defpackage;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Can't remove SSA var: r0v1 vh0[], still in use, count: 1, list:
  (r0v1 vh0[]) from 0x0044: CONSTRUCTOR (r0v1 vh0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: ts1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at Oo00oo0OoO0o00.O0oooooOOOo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
	at Oo00oo0OoO0o00.OOoOo000o000o.ooOOOOOOOO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
	at Oo00oo0OoO0o00.OOoOo000o000o.OOoOo000o000o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:22)
	at Oo00oo0OoO0o00.OOoOo000o000o.OOOOOo0o000oO00(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
	at Oo00oo0OoO0o00.OOoOo000o000o.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
	at Oo00oo0OoO0o00.oOO00Oo0ooo0Oo.accept(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
	at java.util.ArrayList.forEach(ArrayList.java:1621)
	at Oo00oo0OoO0o00.OOoOo000o000o.oOO00Oo0ooo0Oo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:16)
	at Oo00oo0OoO0o00.OOoOo000o000o.OooO0o0O00OOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
	at jadx.core.dex.visitors.EnumVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:275)
	at jadx.core.dex.visitors.EnumVisitor.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vh0 {
    /* JADX INFO: Fake field, exist only in values array */
    CLASS(0),
    /* JADX INFO: Fake field, exist only in values array */
    INTERFACE(1),
    /* JADX INFO: Fake field, exist only in values array */
    ENUM_CLASS(2),
    /* JADX INFO: Fake field, exist only in values array */
    ENUM_ENTRY(3),
    /* JADX INFO: Fake field, exist only in values array */
    ANNOTATION_CLASS(4),
    OBJECT(5),
    COMPANION_OBJECT(6);

    public static final /* synthetic */ ts1 B;
    public final a5 x;

    static {
        B = new ts1(vh0VarArr);
    }

    public vh0(int i) {
        super(str, i);
        wa2 wa2Var = ya2.f;
        wa2Var.getClass();
        this.x = new a5(wa2Var, i);
    }

    public static vh0 valueOf(String str) {
        return (vh0) Enum.valueOf(vh0.class, str);
    }

    public static vh0[] values() {
        return (vh0[]) A.clone();
    }
}
