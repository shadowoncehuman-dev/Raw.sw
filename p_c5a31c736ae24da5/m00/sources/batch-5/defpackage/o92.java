package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class o92 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ p92 y;

    public /* synthetic */ o92(p92 p92Var, int i) {
        this.x = i;
        this.y = p92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ju juVarU;
        ju juVarG;
        int i = this.x;
        p92 p92Var = this.y;
        switch (i) {
            case 0:
                p92Var.a();
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object obj = p92.m;
                synchronized (obj) {
                    try {
                        l92 l92Var = p92Var.a;
                        l92Var.a();
                        ba5 ba5VarI0 = ba5.i0(l92Var.a);
                        try {
                            juVarU = p92Var.c.u();
                            if (ba5VarI0 != null) {
                                ba5VarI0.X0();
                            }
                        } catch (Throwable th) {
                            if (ba5VarI0 != null) {
                                ba5VarI0.X0();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    int i2 = juVarU.b;
                    if (i2 == 5) {
                        juVarG = p92Var.g(juVarU);
                    } else {
                        if (i2 == 3) {
                            juVarG = p92Var.g(juVarU);
                        } else if (!p92Var.d.a(juVarU)) {
                            return;
                        } else {
                            juVarG = p92Var.b(juVarU);
                        }
                    }
                    synchronized (obj) {
                        try {
                            l92 l92Var2 = p92Var.a;
                            l92Var2.a();
                            ba5 ba5VarI1 = ba5.i0(l92Var2.a);
                            try {
                                p92Var.c.r(juVarG);
                                if (ba5VarI1 != null) {
                                    ba5VarI1.X0();
                                }
                            } catch (Throwable th3) {
                                if (ba5VarI1 != null) {
                                    ba5VarI1.X0();
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    synchronized (p92Var) {
                        try {
                            if (p92Var.k.size() != 0 && !TextUtils.equals(juVarU.a, juVarG.a)) {
                                Iterator it = p92Var.k.iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    if (juVarG.b == 4) {
                        String str = juVarG.a;
                        synchronized (p92Var) {
                            p92Var.j = str;
                        }
                    }
                    int i3 = juVarG.b;
                    if (i3 == 5) {
                        p92Var.h(new r92());
                        return;
                    } else if (i3 == 2 || i3 == 1) {
                        p92Var.h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        p92Var.i(juVarG);
                        return;
                    }
                } catch (r92 e) {
                    p92Var.h(e);
                    return;
                }
            default:
                p92Var.a();
                return;
        }
    }
}
