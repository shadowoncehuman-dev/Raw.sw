package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pf7 {
    public static volatile m11 e;
    public final ck4 a;
    public final ck4 b;
    public final sa1 c;
    public final yh d;

    public pf7(ck4 ck4Var, ck4 ck4Var2, sa1 sa1Var, yh yhVar, fk6 fk6Var) {
        this.a = ck4Var;
        this.b = ck4Var2;
        this.c = sa1Var;
        this.d = yhVar;
        ((Executor) fk6Var.x).execute(new ex7(5, fk6Var));
    }

    public static pf7 a() {
        m11 m11Var = e;
        if (m11Var != null) {
            return (pf7) m11Var.D.get();
        }
        a66.m("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (pf7.class) {
                try {
                    if (e == null) {
                        l11 l11Var = new l11();
                        context.getClass();
                        l11Var.a = context;
                        e = l11Var.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final mf7 c(b90 b90Var) {
        Set setUnmodifiableSet = b90Var instanceof b90 ? Collections.unmodifiableSet(b90.d) : Collections.singleton(new yr1("proto"));
        n21 n21VarA = pu.a();
        b90Var.getClass();
        n21VarA.x = "cct";
        String str = b90Var.a;
        String str2 = b90Var.b;
        if (str2 == null) {
            str2 = "";
        }
        n21VarA.y = pa3.l("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        return new mf7(setUnmodifiableSet, n21VarA.q(), this);
    }
}
