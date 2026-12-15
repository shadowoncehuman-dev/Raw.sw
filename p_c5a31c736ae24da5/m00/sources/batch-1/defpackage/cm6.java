package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cm6 implements q15, qx, zk3 {
    public final String b;
    public final boolean c;
    public final oz3 d;
    public final jm6 e;
    public boolean f;
    public final Path a = new Path();
    public final za g = new za(1);

    public cm6(oz3 oz3Var, ux uxVar, sm6 sm6Var) {
        this.b = sm6Var.a;
        this.c = sm6Var.d;
        this.d = oz3Var;
        jm6 jm6Var = new jm6((List) sm6Var.c.y);
        this.e = jm6Var;
        uxVar.e(jm6Var);
        jm6Var.a(this);
    }

    @Override // defpackage.qx
    public final void a() {
        this.f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028 */
    /* JADX WARN: Code duplicated, block: B:12:0x002c */
    /* JADX WARN: Code duplicated, block: B:13:0x002e */
    /* JADX WARN: Code duplicated, block: B:21:0x003d */
    @Override // defpackage.hs0
    public final void b(List list, List list2) {
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i >= arrayList2.size()) {
                this.e.m = arrayList;
                return;
            }
            hs0 hs0Var = (hs0) arrayList2.get(i);
            if (hs0Var instanceof yf7) {
                yf7 yf7Var = (yf7) hs0Var;
                if (yf7Var.c == 1) {
                    this.g.x.add(yf7Var);
                    yf7Var.c(this);
                } else if (!(hs0Var instanceof c76)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    c76 c76Var = (c76) hs0Var;
                    c76Var.b.a(this);
                    arrayList.add(c76Var);
                }
            } else if (!(hs0Var instanceof c76)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                c76 c76Var2 = (c76) hs0Var;
                c76Var2.b.a(this);
                arrayList.add(c76Var2);
            }
            i++;
        }
    }

    @Override // defpackage.yk3
    public final void c(xk3 xk3Var, int i, ArrayList arrayList, xk3 xk3Var2) {
        le4.g(xk3Var, i, arrayList, xk3Var2, this);
    }

    @Override // defpackage.yk3
    public final void f(s58 s58Var, Object obj) {
        if (obj == uz3.N) {
            this.e.j(s58Var);
        }
    }

    @Override // defpackage.q15
    public final Path g() {
        boolean z = this.f;
        jm6 jm6Var = this.e;
        Path path = this.a;
        if (z && ((tx) jm6Var).e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f = true;
            return path;
        }
        Path path2 = (Path) jm6Var.e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.g.a(path);
        this.f = true;
        return path;
    }

    @Override // defpackage.hs0
    public final String getName() {
        return this.b;
    }
}
