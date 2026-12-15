package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fp4 extends l1 implements wb3 {
    public static final fp4 x = new fp4(so4.G);

    @Override // defpackage.wb3
    public final CancellationException B() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.wb3
    public final ck1 G(boolean z, boolean z2, d70 d70Var) {
        return gp4.x;
    }

    @Override // defpackage.wb3
    public final ck1 Z(Function1 function1) {
        return gp4.x;
    }

    @Override // defpackage.wb3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.wb3
    public final Object m0(tt0 tt0Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.wb3
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.wb3
    public final cg0 w(hc3 hc3Var) {
        return gp4.x;
    }

    @Override // defpackage.wb3
    public final void i(CancellationException cancellationException) {
    }
}
