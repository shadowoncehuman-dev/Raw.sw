package io.sentry.android.replay;

import defpackage.go3;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.t6;
import java.io.File;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends go3 implements Function1 {
    public final /* synthetic */ Serializable A;
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(long j, Object obj, Serializable serializable, int i) {
        super(1);
        this.x = i;
        this.y = j;
        this.z = obj;
        this.A = serializable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.x;
        Serializable serializable = this.A;
        long j = this.y;
        Object obj2 = this.z;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                k kVar = (k) obj;
                kVar.getClass();
                if (kVar.b < j) {
                    ((j) obj2).i(kVar.a);
                    return Boolean.TRUE;
                }
                yx5 yx5Var = (yx5) serializable;
                if (yx5Var.x == null) {
                    yx5Var.x = kVar.c;
                }
                return Boolean.FALSE;
            default:
                io.sentry.android.replay.capture.i iVar = (io.sentry.android.replay.capture.i) obj;
                io.sentry.android.replay.capture.f fVar = (io.sentry.android.replay.capture.f) obj2;
                iVar.getClass();
                t6 t6Var = iVar.a;
                if (t6Var.R.getTime() >= j) {
                    return Boolean.FALSE;
                }
                fVar.l(fVar.f() - 1);
                File file = t6Var.M;
                r6 r6Var = fVar.v;
                if (file != null) {
                    try {
                        if (!file.delete()) {
                            r6Var.getLogger().t(r5.ERROR, "Failed to delete replay segment: %s", file.getAbsolutePath());
                        }
                    } catch (Throwable th) {
                        r6Var.getLogger().k(r5.ERROR, th, "Failed to delete replay segment: %s", file.getAbsolutePath());
                    }
                    break;
                }
                ((vx5) serializable).x = true;
                return Boolean.TRUE;
        }
    }
}
