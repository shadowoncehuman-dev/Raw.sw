package defpackage;

import io.sentry.android.replay.capture.c;
import io.sentry.android.replay.j;
import io.sentry.s6;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sv5 extends go3 implements pj2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sv5(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    public final Object invoke() {
        int i = this.x;
        Object obj = this.A;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                ak4 ak4Var = ((he0) this.y).b;
                ak4Var.getClass();
                return ak4Var.h(((u8) obj).i.d, ((sq2) obj2).a());
            case 1:
                Integer num = (Integer) obj2;
                j jVar = ((c) obj).h;
                if (jVar != null) {
                    jVar.q("segment.id", String.valueOf(num));
                }
                return Unit.INSTANCE;
            case 2:
                s6 s6Var = (s6) obj2;
                j jVar2 = ((c) obj).h;
                if (jVar2 != null) {
                    jVar2.q("replay.type", String.valueOf(s6Var));
                }
                return Unit.INSTANCE;
            default:
                Boolean bool = (Boolean) obj2;
                j jVar3 = ((c) obj).h;
                if (jVar3 != null) {
                    jVar3.q("replay.flushed", String.valueOf(bool));
                }
                return Unit.INSTANCE;
        }
    }
}
