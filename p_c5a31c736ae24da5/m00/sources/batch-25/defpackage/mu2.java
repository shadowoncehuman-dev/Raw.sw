package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mu2 extends r77 {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ ou2 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ List h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu2(String str, ou2 ou2Var, int i, List list, boolean z) {
        super(str, true);
        this.f = ou2Var;
        this.g = i;
        this.h = list;
    }

    public final long a() {
        switch (this.e) {
            case 0:
                this.f.H.getClass();
                try {
                    this.f.T.G(this.g, 9);
                    synchronized (this.f) {
                        this.f.V.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.H.getClass();
                try {
                    this.f.T.G(this.g, 9);
                    synchronized (this.f) {
                        this.f.V.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu2(String str, ou2 ou2Var, int i, List list) {
        super(str, true);
        this.f = ou2Var;
        this.g = i;
        this.h = list;
    }
}
