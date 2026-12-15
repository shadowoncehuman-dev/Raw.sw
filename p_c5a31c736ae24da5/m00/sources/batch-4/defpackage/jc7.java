package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jc7 extends ej2 {
    public final /* synthetic */ int j;
    public boolean k;
    public int l;
    public final /* synthetic */ Object m;

    public jc7(x52 x52Var) {
        this.j = 1;
        this.m = x52Var;
        this.k = false;
        this.l = 0;
    }

    public void a() {
        switch (this.j) {
            case 0:
                this.k = true;
                break;
        }
    }

    public final void b() {
        int i = this.j;
        Object obj = this.m;
        switch (i) {
            case 0:
                ((kc7) obj).a.setVisibility(0);
                break;
            default:
                if (!this.k) {
                    this.k = true;
                    dy7 dy7Var = (dy7) ((x52) obj).B;
                    if (dy7Var != null) {
                        dy7Var.b();
                    }
                    break;
                }
                break;
        }
    }

    public final void c() {
        int i = this.j;
        Object obj = this.m;
        switch (i) {
            case 0:
                if (!this.k) {
                    ((kc7) obj).a.setVisibility(this.l);
                }
                break;
            default:
                int i2 = this.l + 1;
                this.l = i2;
                x52 x52Var = (x52) obj;
                if (i2 == ((ArrayList) x52Var.z).size()) {
                    dy7 dy7Var = (dy7) x52Var.B;
                    if (dy7Var != null) {
                        dy7Var.c();
                    }
                    this.l = 0;
                    this.k = false;
                    x52Var.y = false;
                }
                break;
        }
    }

    public jc7(kc7 kc7Var, int i) {
        this.j = 0;
        this.m = kc7Var;
        this.l = i;
        this.k = false;
    }
}
