package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class jg5 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;
    public final Object d;

    public jg5(e66 e66Var) {
        e66Var.getClass();
        this.b = e66Var;
        this.c = new AtomicBoolean(false);
        this.d = new z47(new gf4(13, this));
    }

    public aj2 a() {
        e66 e66Var = (e66) this.b;
        e66Var.a();
        if (((AtomicBoolean) this.c).compareAndSet(false, true)) {
            return (aj2) ((z47) this.d).getValue();
        }
        String strB = b();
        e66Var.getClass();
        e66Var.a();
        e66Var.b();
        return e66Var.k().V().p(strB);
    }

    public abstract String b();

    public abstract nf2 c();

    public void d(aj2 aj2Var) {
        aj2Var.getClass();
        if (aj2Var == ((aj2) ((z47) this.d).getValue())) {
            ((AtomicBoolean) this.c).set(false);
        }
    }

    public String toString() {
        switch (this.a) {
            case BinaryTag.BOOLEAN /* 0 */:
                return getClass().getSimpleName() + ": " + c();
            default:
                return super.toString();
        }
    }

    public jg5(wi4 wi4Var, ki7 ki7Var, dt6 dt6Var) {
        this.b = wi4Var;
        this.c = ki7Var;
        this.d = dt6Var;
    }
}
