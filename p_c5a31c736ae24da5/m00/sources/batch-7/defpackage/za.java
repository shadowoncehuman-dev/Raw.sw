package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class za implements fb {
    public final ArrayList x;

    public za(int i) {
        switch (i) {
            case 2:
                this.x = new ArrayList();
                break;
            default:
                this.x = new ArrayList();
                break;
        }
    }

    public void a(Path path) {
        ArrayList arrayList = this.x;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            yf7 yf7Var = (yf7) arrayList.get(size);
            Matrix matrix = cr7.a;
            if (yf7Var != null && !yf7Var.a) {
                cr7.a(path, yf7Var.d.l() / 100.0f, yf7Var.e.l() / 100.0f, yf7Var.f.l() / 360.0f);
            }
        }
    }

    public tx k0() {
        ArrayList arrayList = this.x;
        return ((gl3) arrayList.get(0)).c() ? new hp2(1, arrayList) : new u15(arrayList);
    }

    public List r0() {
        return this.x;
    }

    public boolean t0() {
        ArrayList arrayList = this.x;
        return arrayList.size() == 1 && ((gl3) arrayList.get(0)).c();
    }

    public za(ArrayList arrayList) {
        this.x = arrayList;
    }
}
