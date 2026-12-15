package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class iw3 {
    public static final String d;
    public static final aw3 e;
    public final yp6 a;
    public final o71 b;
    public final String c;

    static {
        String canonicalName = iw3.class.getCanonicalName();
        canonicalName.getClass();
        int iV0 = m17.v0(canonicalName, 0, 6, ".");
        d = iV0 == -1 ? "" : canonicalName.substring(0, iV0);
        e = new aw3("NO_LOCKS", to4.A);
    }

    public iw3(String str) {
        this(str, new z98(13, new ReentrantLock()));
    }

    public static void e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (i < length) {
            if (!stackTrace[i].getClassName().startsWith(d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i++;
        }
        i = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    public final gw3 a(pj2 pj2Var) {
        return new gw3(this, pj2Var);
    }

    public final dw3 b(Function1 function1) {
        return new dw3(this, new ConcurrentHashMap(3, 1.0f, 2), function1, 1);
    }

    public final t52 c(Function1 function1) {
        return new t52(this, new ConcurrentHashMap(3, 1.0f, 2), function1, 1);
    }

    public b40 d(Object obj, String str) {
        StringBuilder sb = new StringBuilder("Recursion detected ");
        sb.append(str);
        sb.append(obj == null ? "" : pa3.h(obj, "on input: "));
        sb.append(" under ");
        sb.append(this);
        AssertionError assertionError = new AssertionError(sb.toString());
        e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return bv0.j(sb, this.c, ")");
    }

    public iw3(String str, yp6 yp6Var) {
        o71 o71Var = o71.H;
        this.a = yp6Var;
        this.b = o71Var;
        this.c = str;
    }
}
