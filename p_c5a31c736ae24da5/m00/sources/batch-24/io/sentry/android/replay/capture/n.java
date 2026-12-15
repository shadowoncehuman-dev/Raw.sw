package io.sentry.android.replay.capture;

import defpackage.go3;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.p2;
import io.sentry.r5;
import io.sentry.r6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends go3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ o y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i) {
        super(1);
        this.x = i;
        this.y = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.x;
        o oVar = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                k kVar = (k) obj;
                kVar.getClass();
                if (kVar instanceof i) {
                    i iVar = (i) kVar;
                    i.a(iVar, oVar.w);
                    oVar.l(oVar.f() + 1);
                    oVar.n(iVar.a.R);
                    b bVar = oVar.p;
                    wj3 wj3Var = c.u[6];
                    Boolean bool = Boolean.TRUE;
                    bVar.getClass();
                    wj3Var.getClass();
                    Object andSet = bVar.b.getAndSet(bool);
                    if (!t73.d(andSet, bool)) {
                        sv5 sv5Var = new sv5(andSet, bool, bVar.d, 3);
                        c cVar = bVar.c;
                        r6 r6Var = cVar.a;
                        if (r6Var.getThreadChecker().c()) {
                            cVar.e.submit(new io.sentry.android.replay.util.i(new p2(4, sv5Var), "CaptureStrategy.runInBackground"));
                        } else {
                            try {
                                sv5Var.invoke();
                            } catch (Throwable th) {
                                r6Var.getLogger().m(r5.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                            }
                        }
                    }
                }
                break;
            case 1:
                k kVar2 = (k) obj;
                kVar2.getClass();
                if (kVar2 instanceof i) {
                    i iVar2 = (i) kVar2;
                    i.a(iVar2, oVar.w);
                    oVar.l(oVar.f() + 1);
                    oVar.n(iVar2.a.R);
                }
                break;
            default:
                k kVar3 = (k) obj;
                kVar3.getClass();
                if (kVar3 instanceof i) {
                    i.a((i) kVar3, oVar.w);
                    oVar.l(oVar.f() + 1);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
