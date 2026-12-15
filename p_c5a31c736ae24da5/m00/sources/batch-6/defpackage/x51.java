package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x51 extends ly {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x51(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                break;
            case 1:
                ((AtomicBoolean) obj).set(true);
                break;
            case 2:
                ((lv3) obj).a();
                break;
            case 3:
                ((nv3) obj).a();
                break;
            case 4:
                ((pv3) obj).a();
                break;
            case 5:
                ((nv3) obj).a();
                break;
            default:
                h95 h95Var = (h95) obj;
                if (h95Var.j()) {
                    ((ad1) h95Var).b.a();
                }
                break;
        }
    }

    public void b() {
        switch (this.a) {
            case 0:
                y51 y51Var = (y51) this.b;
                if (y51Var.c.f()) {
                    y51Var.h.c();
                }
                break;
        }
    }

    private final void e() {
    }
}
