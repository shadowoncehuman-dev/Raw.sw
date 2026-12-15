package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class dw4 extends v05 {
    public final yv4 g;
    public final ExecutorService h;
    public final aa0 i;

    public dw4(yv4 yv4Var) {
        ExecutorService executorServiceE = yv4Var.x.e();
        this.g = yv4Var;
        this.h = executorServiceE;
        this.i = new aa0(false, true, -1, -1, false, false, false, -1, -1, false, false, false, null);
    }

    public static final void d0(dw4 dw4Var, ya0 ya0Var, Exception exc, s58 s58Var) {
        if (((qv5) ya0Var).M) {
            s58Var.o();
        } else {
            s58Var.p(exc);
        }
    }

    @Override // defpackage.v05
    public final b32 H(ax axVar, ky kyVar) {
        axVar.getClass();
        kyVar.getClass();
        return new cw4(axVar, kyVar);
    }

    @Override // defpackage.v05
    public final Map P(b32 b32Var, int i) {
        cw4 cw4Var = (cw4) b32Var;
        cw4Var.getClass();
        return x14.U(new Pair[]{new Pair("queue_time", String.valueOf(cw4Var.g - cw4Var.f)), new Pair("fetch_time", String.valueOf(cw4Var.h - cw4Var.g)), new Pair("total_time", String.valueOf(cw4Var.h - cw4Var.f)), new Pair("image_size", String.valueOf(i))});
    }

    @Override // defpackage.v05
    public final void U(b32 b32Var) {
        cw4 cw4Var = (cw4) b32Var;
        cw4Var.getClass();
        cw4Var.h = SystemClock.elapsedRealtime();
    }

    @Override // defpackage.v05
    /* JADX INFO: renamed from: e0, reason: from bridge method before code generation */
    public void N(cw4 cw4Var, s58 s58Var) {
        cw4Var.getClass();
        cw4Var.f = SystemClock.elapsedRealtime();
        ky kyVar = ((b32) cw4Var).b;
        Uri uri = kyVar.a.b;
        uri.getClass();
        try {
            nc1 nc1Var = new nc1(5);
            nc1Var.r(uri.toString());
            nc1Var.m("GET", null);
            aa0 aa0Var = this.i;
            if (aa0Var != null) {
                nc1Var.f(aa0Var);
            }
            z80 z80Var = kyVar.a.j;
            if (z80Var != null) {
                z47 z47Var = z80.c;
                nc1Var.a("Range", String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{to4.l(z80Var.a), to4.l(z80Var.b)}, 2)));
            }
            f0(cw4Var, s58Var, nc1Var.c());
        } catch (Exception e) {
            s58Var.p(e);
        }
    }

    public final void f0(cw4 cw4Var, s58 s58Var, sa6 sa6Var) {
        cw4Var.getClass();
        yv4 yv4Var = this.g;
        yv4Var.getClass();
        qv5 qv5Var = new qv5(yv4Var, sa6Var, false);
        ((b32) cw4Var).b.a(new kv2(qv5Var, 2, this));
        qv5Var.d(new zu4(cw4Var, this, s58Var, 2));
    }
}
