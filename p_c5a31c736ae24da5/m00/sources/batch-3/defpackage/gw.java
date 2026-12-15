package defpackage;

import com.facebook.soloader.c;
import com.facebook.soloader.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gw extends e {
    public final /* synthetic */ hw x;

    public gw(hw hwVar) {
        this.x = hwVar;
    }

    public final jm7[] i() {
        ArrayList arrayList = new ArrayList();
        for (z02 z02Var : this.x.e) {
            z02Var.getClass();
            c cVar = new c(z02Var, z02Var);
            try {
                y02[] y02VarArrQ = cVar.x;
                if (y02VarArrQ == null) {
                    y02VarArrQ = cVar.q();
                    cVar.x = y02VarArrQ;
                }
                arrayList.addAll(Arrays.asList(y02VarArrQ));
                cVar.close();
            } catch (Throwable th) {
                try {
                    cVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return (jm7[]) arrayList.toArray(new jm7[arrayList.size()]);
    }

    public final void p(File file) {
        for (z02 z02Var : this.x.e) {
            z02Var.getClass();
            c cVar = new c(z02Var, z02Var);
            try {
                cVar.p(file);
                cVar.close();
            } catch (Throwable th) {
                try {
                    cVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }
}
