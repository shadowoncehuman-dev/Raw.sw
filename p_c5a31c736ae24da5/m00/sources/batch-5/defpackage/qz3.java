package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qz3 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public Object f = new ArrayList();
    public Object g = new ArrayList();

    public qz3() {
        d(0.0f, 270.0f, 0.0f);
    }

    public void a(float f) {
        float f2 = this.d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.b;
        float f5 = this.c;
        om6 om6Var = new om6(f4, f5, f4, f5);
        om6Var.f = this.d;
        om6Var.g = f3;
        ((ArrayList) this.g).add(new mm6(om6Var));
        this.d = f;
    }

    public void b(Matrix matrix, Path path) {
        ArrayList arrayList = (ArrayList) this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qm6) arrayList.get(i)).a(matrix, path);
        }
    }

    public void c(float f, float f2) {
        pm6 pm6Var = new pm6();
        pm6Var.b = f;
        pm6Var.c = f2;
        ((ArrayList) this.f).add(pm6Var);
        nm6 nm6Var = new nm6(pm6Var, this.b, this.c);
        float fB = nm6Var.b() + 270.0f;
        float fB2 = nm6Var.b() + 270.0f;
        a(fB);
        ((ArrayList) this.g).add(nm6Var);
        this.d = fB2;
        this.b = f;
        this.c = f2;
    }

    public void d(float f, float f2, float f3) {
        this.a = f;
        this.b = 0.0f;
        this.c = f;
        this.d = f2;
        this.e = (f2 + f3) % 360.0f;
        ((ArrayList) this.f).clear();
        ((ArrayList) this.g).clear();
    }
}
