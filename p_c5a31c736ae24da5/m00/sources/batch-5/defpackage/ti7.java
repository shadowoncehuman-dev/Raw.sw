package defpackage;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Can't remove SSA var: r0v1 ti7[], still in use, count: 1, list:
  (r0v1 ti7[]) from 0x0063: CONSTRUCTOR (r0v1 ti7[]) A[MD:(java.lang.Enum[]):void (s), WRAPPED] (LINE:100) call: ts1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ti7 {
    /* JADX INFO: Fake field, exist only in values array */
    Int8Array,
    /* JADX INFO: Fake field, exist only in values array */
    Int16Array,
    /* JADX INFO: Fake field, exist only in values array */
    Int32Array,
    /* JADX INFO: Fake field, exist only in values array */
    Uint8Array,
    /* JADX INFO: Fake field, exist only in values array */
    Uint8ClampedArray,
    /* JADX INFO: Fake field, exist only in values array */
    Uint16Array,
    /* JADX INFO: Fake field, exist only in values array */
    Uint32Array,
    /* JADX INFO: Fake field, exist only in values array */
    Float32Array,
    /* JADX INFO: Fake field, exist only in values array */
    Float64Array,
    /* JADX INFO: Fake field, exist only in values array */
    BigInt64Array,
    /* JADX INFO: Fake field, exist only in values array */
    BigUint64Array;

    public static final /* synthetic */ ts1 z;
    public final int x;

    static {
        z = new ts1(ti7VarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti7() {
        super(str, i);
        int i = zj4.d;
        zj4.d = i + 1;
        this.x = i;
    }

    public static ti7 valueOf(String str) {
        return (ti7) Enum.valueOf(ti7.class, str);
    }

    public static ti7[] values() {
        return (ti7[]) y.clone();
    }
}
