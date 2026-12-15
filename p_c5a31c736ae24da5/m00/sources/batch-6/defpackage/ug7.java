package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ug7 extends rg7 {
    public final /* synthetic */ int a;

    public /* synthetic */ ug7(int i) {
        this.a = i;
    }

    public final Object a(re3 re3Var) {
        switch (this.a) {
            case 0:
                return new AtomicBoolean(re3Var.G());
            default:
                try {
                    return new AtomicInteger(re3Var.nextInt());
                } catch (NumberFormatException e) {
                    throw new te3(e);
                }
        }
    }

    public final void b(df3 df3Var, Object obj) {
        switch (this.a) {
            case 0:
                df3Var.o0(((AtomicBoolean) obj).get());
                break;
            default:
                df3Var.K(((AtomicInteger) obj).get());
                break;
        }
    }
}
