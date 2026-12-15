package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ff3 {
    public static final nf2 a;
    public static final uh0 b;

    static {
        nf2 nf2Var = new nf2("kotlin.jvm.JvmField");
        a = nf2Var;
        yh7.L(nf2Var);
        yh7.L(new nf2("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        b = yh7.l("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String str) {
        str.getClass();
        return b(str) ? str : "get".concat(u53.f(str));
    }

    public static final boolean b(String str) {
        str.getClass();
        if (u17.h0(str, "is", false) && str.length() != 2) {
            char cCharAt = str.charAt(2);
            if (t73.g(97, cCharAt) > 0 || t73.g(cCharAt, 122) > 0) {
                return true;
            }
        }
        return false;
    }
}
