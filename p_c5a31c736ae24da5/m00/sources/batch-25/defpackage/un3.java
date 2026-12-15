package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Can't remove SSA var: r1v31 un3[], still in use, count: 1, list:
  (r1v31 un3[]) from 0x0236: CONSTRUCTOR (r2v9 ts1) = (r1v31 un3[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:567) call: ts1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class un3 {
    CLASS(true),
    ANNOTATION_CLASS(true),
    TYPE_PARAMETER(false),
    PROPERTY(true),
    FIELD(true),
    LOCAL_VARIABLE(true),
    VALUE_PARAMETER(true),
    CONSTRUCTOR(true),
    FUNCTION(true),
    PROPERTY_GETTER(true),
    PROPERTY_SETTER(true),
    TYPE(false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPRESSION(false),
    FILE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TYPEALIAS(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    /* JADX INFO: Fake field, exist only in values array */
    STAR_PROJECTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    CLASS_ONLY(false),
    OBJECT(false),
    STANDALONE_OBJECT(false),
    COMPANION_OBJECT(false),
    INTERFACE(false),
    ENUM_CLASS(false),
    ENUM_ENTRY(false),
    LOCAL_CLASS(false),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    BACKING_FIELD(true),
    /* JADX INFO: Fake field, exist only in values array */
    INITIALIZER(false),
    /* JADX INFO: Fake field, exist only in values array */
    DESTRUCTURING_DECLARATION(false),
    /* JADX INFO: Fake field, exist only in values array */
    LAMBDA_EXPRESSION(false),
    /* JADX INFO: Fake field, exist only in values array */
    ANONYMOUS_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT_LITERAL(false);

    public static final List A;
    public static final List B;
    public static final List C;
    public static final List D;
    public static final List E;
    public static final List F;
    public static final List G;
    public static final List H;
    public static final List I;
    public static final List J;
    public static final List K;
    public static final /* synthetic */ ts1 h0;
    public static final HashMap y;
    public static final List z;
    public final boolean x;

    static {
        ts1 ts1Var = new ts1(un3VarArr);
        h0 = ts1Var;
        y = new HashMap();
        a3 a3Var = new a3(0, ts1Var);
        while (a3Var.hasNext()) {
            un3 un3Var = (un3) a3Var.next();
            y.put(un3Var.name(), un3Var);
        }
        ts1 ts1Var2 = h0;
        ArrayList arrayList = new ArrayList();
        ts1Var2.getClass();
        a3 a3Var2 = new a3(0, ts1Var2);
        while (a3Var2.hasNext()) {
            Object next = a3Var2.next();
            if (((un3) next).x) {
                arrayList.add(next);
            }
        }
        gl0.f1(arrayList);
        gl0.f1(h0);
        un3 un3Var2 = ANNOTATION_CLASS;
        un3 un3Var3 = CLASS;
        z = hl0.T(new un3[]{un3Var2, un3Var3});
        A = hl0.T(new un3[]{LOCAL_CLASS, un3Var3});
        B = hl0.T(new un3[]{CLASS_ONLY, un3Var3});
        un3 un3Var4 = COMPANION_OBJECT;
        un3 un3Var5 = OBJECT;
        C = hl0.T(new un3[]{un3Var4, un3Var5, un3Var3});
        D = hl0.T(new un3[]{STANDALONE_OBJECT, un3Var5, un3Var3});
        E = hl0.T(new un3[]{INTERFACE, un3Var3});
        F = hl0.T(new un3[]{ENUM_CLASS, un3Var3});
        un3 un3Var6 = ENUM_ENTRY;
        un3 un3Var7 = PROPERTY;
        un3 un3Var8 = FIELD;
        G = hl0.T(new un3[]{un3Var6, un3Var7, un3Var8});
        un3 un3Var9 = PROPERTY_SETTER;
        H = hl0.S(un3Var9);
        un3 un3Var10 = PROPERTY_GETTER;
        I = hl0.S(un3Var10);
        J = hl0.S(FUNCTION);
        un3 un3Var11 = FILE;
        K = hl0.S(un3Var11);
        xc xcVar = xc.CONSTRUCTOR_PARAMETER;
        un3 un3Var12 = VALUE_PARAMETER;
        x14.U(new Pair(xcVar, un3Var12), new Pair(xc.FIELD, un3Var8), new Pair(xc.PROPERTY, un3Var7), new Pair(xc.FILE, un3Var11), new Pair(xc.PROPERTY_GETTER, un3Var10), new Pair(xc.PROPERTY_SETTER, un3Var9), new Pair(xc.RECEIVER, un3Var12), new Pair(xc.SETTER_PARAMETER, un3Var12), new Pair(xc.PROPERTY_DELEGATE_FIELD, un3Var8));
    }

    public un3(boolean z2) {
        super(str, i);
        this.x = z2;
    }

    public static un3 valueOf(String str) {
        return (un3) Enum.valueOf(un3.class, str);
    }

    public static un3[] values() {
        return (un3[]) g0.clone();
    }
}
