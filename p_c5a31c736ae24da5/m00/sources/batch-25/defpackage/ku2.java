package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ku2 extends r77 {
    public final /* synthetic */ int e;
    public final /* synthetic */ ou2 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ku2(String str, ou2 ou2Var, int i, int i2, int i3) {
        super(str, true);
        this.e = i3;
        this.f = ou2Var;
        this.g = i;
        this.h = i2;
    }

    public final long a() {
        switch (this.e) {
            case 0:
                ou2 ou2Var = this.f;
                try {
                    ou2Var.T.B(this.g, this.h, true);
                    break;
                } catch (IOException e) {
                    ou2Var.e(2, 2, e);
                }
                return -1L;
            case 1:
                wo4 wo4Var = this.f.H;
                int i = this.h;
                wo4Var.getClass();
                if (i == 0) {
                    throw null;
                }
                synchronized (this.f) {
                    this.f.V.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                ou2 ou2Var2 = this.f;
                try {
                    int i2 = this.g;
                    int i3 = this.h;
                    if (i3 == 0) {
                        throw null;
                    }
                    ou2Var2.T.G(i2, i3);
                    return -1L;
                } catch (IOException e2) {
                    ou2Var2.e(2, 2, e2);
                }
                break;
        }
    }
}
