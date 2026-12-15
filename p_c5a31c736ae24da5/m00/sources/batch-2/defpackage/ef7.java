package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ef7 extends af7 {
    public final /* synthetic */ int a;
    public ze7 b;

    public /* synthetic */ ef7(ze7 ze7Var, int i) {
        this.a = i;
        this.b = ze7Var;
    }

    public void a(ze7 ze7Var) {
        switch (this.a) {
            case 1:
                ff7 ff7Var = (ff7) this.b;
                if (!ff7Var.f0) {
                    ff7Var.O();
                    ff7Var.f0 = true;
                }
                break;
        }
    }

    public void c(ze7 ze7Var) {
        switch (this.a) {
            case 1:
                ff7 ff7Var = (ff7) this.b;
                int i = ff7Var.e0 - 1;
                ff7Var.e0 = i;
                if (i == 0) {
                    ff7Var.f0 = false;
                    ff7Var.n();
                }
                ze7Var.C(this);
                break;
            case 2:
                this.b.F();
                ze7Var.C(this);
                break;
        }
    }

    public void g(ze7 ze7Var) {
        switch (this.a) {
            case 0:
                ff7 ff7Var = (ff7) this.b;
                ff7Var.c0.remove(ze7Var);
                if (!ff7Var.u()) {
                    ff7Var.z(ff7Var, a66.A, false);
                    ((ze7) ff7Var).P = true;
                    ff7Var.z(ff7Var, a66.z, false);
                }
                break;
        }
    }

    public /* synthetic */ ef7() {
        this.a = 1;
    }
}
