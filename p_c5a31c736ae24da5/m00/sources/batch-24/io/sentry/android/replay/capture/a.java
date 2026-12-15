package io.sentry.android.replay.capture;

import defpackage.go3;
import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.android.replay.b0;
import java.util.Date;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends go3 implements pj2 {
    public final /* synthetic */ c A;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Object obj2, c cVar, int i) {
        super(0);
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = cVar;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        Object obj = this.y;
        c cVar = this.A;
        Object obj2 = this.z;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                io.sentry.android.replay.j jVar = cVar.h;
                if (jVar != null) {
                    jVar.q("replay.id", String.valueOf(obj2));
                }
                break;
            case 1:
                b0 b0Var = (b0) obj2;
                if (b0Var != null) {
                    io.sentry.android.replay.j jVar2 = cVar.h;
                    if (jVar2 != null) {
                        jVar2.q("config.height", String.valueOf(b0Var.b));
                    }
                    io.sentry.android.replay.j jVar3 = cVar.h;
                    if (jVar3 != null) {
                        jVar3.q("config.width", String.valueOf(b0Var.a));
                    }
                    io.sentry.android.replay.j jVar4 = cVar.h;
                    if (jVar4 != null) {
                        jVar4.q("config.frame-rate", String.valueOf(b0Var.e));
                    }
                    io.sentry.android.replay.j jVar5 = cVar.h;
                    if (jVar5 != null) {
                        jVar5.q("config.bit-rate", String.valueOf(b0Var.f));
                    }
                }
                break;
            case BinaryTag.INT /* 2 */:
                Date date = (Date) obj2;
                io.sentry.android.replay.j jVar6 = cVar.h;
                if (jVar6 != null) {
                    jVar6.q("segment.timestamp", date == null ? null : io.sentry.config.a.v(date.getTime()));
                }
                break;
            default:
                io.sentry.android.replay.j jVar7 = cVar.h;
                if (jVar7 != null) {
                    jVar7.q("replay.screen-at-start", String.valueOf(obj2));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
