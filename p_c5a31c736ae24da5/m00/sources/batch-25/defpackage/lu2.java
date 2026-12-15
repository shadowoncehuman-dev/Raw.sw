package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lu2 extends r77 {
    public final /* synthetic */ ou2 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ v50 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu2(String str, ou2 ou2Var, int i, v50 v50Var, int i2, boolean z) {
        super(str, true);
        this.e = ou2Var;
        this.f = i;
        this.g = v50Var;
        this.h = i2;
    }

    public final long a() {
        try {
            wo4 wo4Var = this.e.H;
            v50 v50Var = this.g;
            int i = this.h;
            wo4Var.getClass();
            v50Var.skip(i);
            this.e.T.G(this.f, 9);
            synchronized (this.e) {
                this.e.V.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
