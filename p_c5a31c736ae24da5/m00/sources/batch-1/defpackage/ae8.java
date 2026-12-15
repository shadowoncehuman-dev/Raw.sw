package defpackage;

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ae8 extends uf2 implements cr3 {
    public static final WeakHashMap u0 = new WeakHashMap();
    public final qi2 t0 = new qi2();

    @Override // defpackage.uf2
    public final void A(int i, int i2, Intent intent) {
        super.A(i, i2, intent);
        this.t0.d0(i, i2, intent);
    }

    @Override // defpackage.uf2
    public final void C(Bundle bundle) {
        super.C(bundle);
        this.t0.c0(bundle);
    }

    @Override // defpackage.uf2
    public final void G() {
        this.c0 = true;
        qi2 qi2Var = this.t0;
        qi2Var.y = 5;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).d();
        }
    }

    @Override // defpackage.uf2
    public final void N() {
        this.c0 = true;
        qi2 qi2Var = this.t0;
        qi2Var.y = 3;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).e();
        }
    }

    @Override // defpackage.uf2
    public final void O(Bundle bundle) {
        this.t0.e0(bundle);
    }

    @Override // defpackage.uf2
    public final void P() {
        this.c0 = true;
        qi2 qi2Var = this.t0;
        qi2Var.y = 2;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).f();
        }
    }

    @Override // defpackage.uf2
    public final void Q() {
        this.c0 = true;
        qi2 qi2Var = this.t0;
        qi2Var.y = 4;
        Iterator it = ((Map) qi2Var.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).g();
        }
    }

    @Override // defpackage.cr3
    public final void c(String str, h98 h98Var) {
        this.t0.b0(str, h98Var);
    }

    @Override // defpackage.cr3
    public final h98 f(String str, Class cls) {
        return (h98) cls.cast(((Map) this.t0.z).get(str));
    }

    @Override // defpackage.uf2
    public final void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.m(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.t0.z).values().iterator();
        while (it.hasNext()) {
            ((h98) it.next()).getClass();
        }
    }
}
