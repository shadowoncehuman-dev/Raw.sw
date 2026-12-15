package defpackage;

import android.os.Looper;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kv2 extends ly {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kv2(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.ly
    public final void a() {
        boolean zRemove;
        ky kyVar;
        ArrayList arrayListJ;
        or1 or1Var;
        ArrayList arrayListL = null;
        switch (this.a) {
            case 0:
                if (((Future) this.b).cancel(false)) {
                    ((s58) this.c).o();
                    return;
                }
                return;
            case 1:
                synchronized (((bi4) this.c)) {
                    try {
                        zRemove = ((bi4) this.c).b.remove((Pair) this.b);
                        if (zRemove) {
                            boolean zIsEmpty = ((bi4) this.c).b.isEmpty();
                            bi4 bi4Var = (bi4) this.c;
                            if (zIsEmpty) {
                                kyVar = bi4Var.f;
                                arrayListJ = null;
                            } else {
                                ArrayList arrayListK = bi4Var.k();
                                arrayListL = ((bi4) this.c).l();
                                arrayListJ = ((bi4) this.c).j();
                                kyVar = null;
                                arrayListL = arrayListK;
                            }
                        } else {
                            kyVar = null;
                            arrayListJ = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                ky.c(arrayListL);
                ky.d(arrayListL);
                ky.b(arrayListJ);
                if (kyVar != null) {
                    kyVar.e();
                }
                if (zRemove) {
                    ((ax) ((Pair) this.b).first).a();
                    return;
                }
                return;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                qv5 qv5Var = (qv5) this.b;
                if (t73.d(Looper.myLooper(), Looper.getMainLooper())) {
                    ((dw4) this.c).h.execute(new lt1(28, qv5Var));
                    return;
                } else {
                    qv5Var.cancel();
                    return;
                }
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                h36 h36Var = (h36) this.c;
                dc3 dc3Var = h36Var.g;
                synchronized (dc3Var) {
                    or1Var = dc3Var.e;
                    dc3Var.e = null;
                    dc3Var.f = 0;
                    break;
                }
                or1.i(or1Var);
                h36Var.f = true;
                ((ax) this.b).a();
                return;
            default:
                ((nv3) this.b).a();
                ca7 ca7Var = (ca7) ((ba7) this.c).c;
                nv3 nv3Var = (nv3) this.b;
                synchronized (ca7Var) {
                    ((ArrayDeque) ca7Var.y).remove(nv3Var);
                }
                return;
        }
    }

    @Override // defpackage.ly
    public void b() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 1:
                ky.b(((bi4) obj).j());
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                h36 h36Var = (h36) obj;
                if (h36Var.e.f()) {
                    h36Var.g.c();
                }
                break;
        }
    }

    @Override // defpackage.ly
    public void c() {
        switch (this.a) {
            case 1:
                ky.c(((bi4) this.c).k());
                break;
        }
    }

    @Override // defpackage.ly
    public void d() {
        switch (this.a) {
            case 1:
                ky.d(((bi4) this.c).l());
                break;
        }
    }

    public /* synthetic */ kv2(Object obj, Object obj2, int i, boolean z) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }
}
