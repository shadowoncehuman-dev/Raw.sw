package io.sentry.android.replay;

import android.os.Handler;
import defpackage.go3;
import io.sentry.android.core.n0;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o extends go3 implements Function1 {
    public final /* synthetic */ yx5 A;
    public final /* synthetic */ ReplayIntegration x;
    public final /* synthetic */ long y;
    public final /* synthetic */ io.sentry.protocol.w z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ReplayIntegration replayIntegration, long j, io.sentry.protocol.w wVar, yx5 yx5Var) {
        super(1);
        this.x = replayIntegration;
        this.y = j;
        this.z = wVar;
        this.A = yx5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Date date = (Date) obj;
        date.getClass();
        ReplayIntegration replayIntegration = this.x;
        io.sentry.d dVar = replayIntegration.L;
        n0 n0Var = new n0(replayIntegration, this.y, this.z, this.A, date);
        dVar.getClass();
        ((Handler) dVar.x).post(n0Var);
        return Unit.INSTANCE;
    }
}
