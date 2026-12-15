package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class tr2 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;

    public /* synthetic */ tr2(g36 g36Var, long j) {
        this.x = 3;
        this.y = j;
    }

    public final Object invoke(Object obj) throws Exception {
        int i = this.x;
        long j = this.y;
        switch (i) {
            case 0:
                ((ii4) obj).c(ur2.b, Long.valueOf(j));
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("SELECT * FROM spans WHERE id > ? ORDER BY id ASC LIMIT ?");
                try {
                    j86VarB0.h(1, j);
                    j86VarB0.h(2, 512L);
                    int iN = qs5.n(j86VarB0, "id");
                    int iN2 = qs5.n(j86VarB0, "sessionId");
                    int iN3 = qs5.n(j86VarB0, "traceId");
                    int iN4 = qs5.n(j86VarB0, "spanId");
                    int iN5 = qs5.n(j86VarB0, "parentSpanId");
                    int iN6 = qs5.n(j86VarB0, "name");
                    int iN7 = qs5.n(j86VarB0, "kind");
                    int iN8 = qs5.n(j86VarB0, "startTimestampMs");
                    int iN9 = qs5.n(j86VarB0, "endTimestampMs");
                    int iN10 = qs5.n(j86VarB0, "statusCode");
                    int iN11 = qs5.n(j86VarB0, "statusMessage");
                    int iN12 = qs5.n(j86VarB0, "attributes");
                    int iN13 = qs5.n(j86VarB0, "events");
                    ArrayList arrayList = new ArrayList();
                    while (j86VarB0.v0()) {
                        int i2 = iN2;
                        arrayList.add(new ht6(j86VarB0.getLong(iN), j86VarB0.d0(iN2), j86VarB0.d0(iN3), j86VarB0.d0(iN4), j86VarB0.isNull(iN5) ? null : j86VarB0.d0(iN5), j86VarB0.d0(iN6), (int) j86VarB0.getLong(iN7), j86VarB0.getLong(iN8), j86VarB0.getLong(iN9), j86VarB0.isNull(iN10) ? null : Integer.valueOf((int) j86VarB0.getLong(iN10)), j86VarB0.isNull(iN11) ? null : j86VarB0.d0(iN11), j86VarB0.isNull(iN12) ? null : j86VarB0.d0(iN12), j86VarB0.isNull(iN13) ? null : j86VarB0.d0(iN13)));
                        iN2 = i2;
                        break;
                    }
                    return arrayList;
                } finally {
                    j86VarB0.close();
                }
            case 2:
                w76 w76Var2 = (w76) obj;
                w76Var2.getClass();
                j86 j86VarB1 = w76Var2.B0("DELETE FROM spans WHERE id <= ?");
                try {
                    j86VarB1.h(1, j);
                    j86VarB1.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB1.close();
                }
            default:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(g36.e(j, str));
        }
    }

    public /* synthetic */ tr2(long j, int i) {
        this.x = i;
        this.y = j;
    }
}
