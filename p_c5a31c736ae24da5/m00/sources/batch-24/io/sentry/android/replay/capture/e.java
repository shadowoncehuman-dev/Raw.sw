package io.sentry.android.replay.capture;

import defpackage.go3;
import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends go3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ f y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(f fVar, int i) {
        super(1);
        this.x = i;
        this.y = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.x;
        f fVar = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                k kVar = (k) obj;
                kVar.getClass();
                if (kVar instanceof i) {
                    fVar.y.add(kVar);
                    fVar.l(fVar.f() + 1);
                }
                break;
            default:
                k kVar2 = (k) obj;
                kVar2.getClass();
                if (kVar2 instanceof i) {
                    fVar.y.add(kVar2);
                    fVar.l(fVar.f() + 1);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
