package defpackage;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Can't remove SSA var: r0v19 wj6[], still in use, count: 1, list:
  (r0v19 wj6[]) from 0x00d6: CONSTRUCTOR (r0v19 wj6[]) A[MD:(java.lang.Enum[]):void (s), WRAPPED] (LINE:215) call: ts1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wj6 {
    /* JADX INFO: Fake field, exist only in values array */
    Undefined(1),
    /* JADX INFO: Fake field, exist only in values array */
    Null(2),
    /* JADX INFO: Fake field, exist only in values array */
    Boolean(3),
    /* JADX INFO: Fake field, exist only in values array */
    Number(4),
    /* JADX INFO: Fake field, exist only in values array */
    BigInt(5),
    /* JADX INFO: Fake field, exist only in values array */
    String(6),
    /* JADX INFO: Fake field, exist only in values array */
    Object(7),
    /* JADX INFO: Fake field, exist only in values array */
    Array(8),
    /* JADX INFO: Fake field, exist only in values array */
    Map(9),
    /* JADX INFO: Fake field, exist only in values array */
    Set(10),
    Worklet(11),
    /* JADX INFO: Fake field, exist only in values array */
    RemoteFunction(12),
    /* JADX INFO: Fake field, exist only in values array */
    Handle(13),
    /* JADX INFO: Fake field, exist only in values array */
    HostObject(14),
    /* JADX INFO: Fake field, exist only in values array */
    HostFunction(15),
    /* JADX INFO: Fake field, exist only in values array */
    ArrayBuffer(16),
    /* JADX INFO: Fake field, exist only in values array */
    TurboModuleLike(17),
    /* JADX INFO: Fake field, exist only in values array */
    Import(18),
    /* JADX INFO: Fake field, exist only in values array */
    Synchronizable(19),
    /* JADX INFO: Fake field, exist only in values array */
    Custom(20);

    public static final /* synthetic */ ts1 A;
    public final int x;

    static {
        A = new ts1(wj6VarArr);
    }

    public wj6(int i) {
        super(str, i);
        this.x = i;
    }

    public static wj6 valueOf(String str) {
        return (wj6) Enum.valueOf(wj6.class, str);
    }

    public static wj6[] values() {
        return (wj6[]) z.clone();
    }
}
