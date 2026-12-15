package defpackage;

import com.google.firebase.datatransport.TransportRegistrar;
import com.razorpay.o_$O$0$$;
import java.io.IOException;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class of7 implements yn0, d12, uu1, bx4 {
    public final /* synthetic */ int x;

    public /* synthetic */ of7(int i) {
        this.x = i;
    }

    public static /* synthetic */ void c() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void f(int i, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append((Object) "serialized size must be non-negative, was ");
        sb.append(i2);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void g(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void h(Object obj, int i, Object obj2, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(i);
        sb.append((Object) " parameters found ");
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void i(Object obj, Object obj2, Object obj3, Object obj4) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        sb.append(obj4);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void l(Object obj, Object obj2, String str) throws IOException {
        throw new IOException(str + obj + obj2);
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new UnsupportedOperationException(str + obj);
    }

    public static /* synthetic */ void n(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void o() throws yv1 {
        throw new yv1();
    }

    public static /* synthetic */ void p(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void q(String str) throws lm8 {
        throw new lm8(str);
    }

    public void a(Exception exc) {
        o_$O$0$$.a(exc);
    }

    public vu1 b(qv5 qv5Var) {
        return vu1.a;
    }

    public Object d(sa6 sa6Var) {
        switch (this.x) {
            case 0:
                return TransportRegistrar.b(sa6Var);
            default:
                return TransportRegistrar.a(sa6Var);
        }
    }

    public a12[] e() {
        switch (this.x) {
            case 2:
                qb7 qb7Var = new qb7(0L);
                c33 c33Var = e33.y;
                return new a12[]{new hg7(1, 1, t27.n, qb7Var, new dc1(0, g06.B))};
            default:
                return new a12[]{new x08()};
        }
    }
}
