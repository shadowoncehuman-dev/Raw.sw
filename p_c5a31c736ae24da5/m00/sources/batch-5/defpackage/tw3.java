package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class tw3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ long y;
    public final /* synthetic */ int z;

    public /* synthetic */ tw3(int i, int i2, long j) {
        this.x = i2;
        this.y = j;
        this.z = i;
    }

    public final Object invoke(Object obj) throws Exception {
        int i = this.x;
        int i2 = this.z;
        long j = this.y;
        w76 w76Var = (w76) obj;
        switch (i) {
            case 0:
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("SELECT * FROM logs WHERE id > ? ORDER BY id ASC LIMIT ?");
                try {
                    j86VarB0.h(1, j);
                    j86VarB0.h(2, i2);
                    int iN = qs5.n(j86VarB0, "id");
                    int iN2 = qs5.n(j86VarB0, "sessionId");
                    int iN3 = qs5.n(j86VarB0, "timestamp");
                    int iN4 = qs5.n(j86VarB0, "name");
                    int iN5 = qs5.n(j86VarB0, "body");
                    int iN6 = qs5.n(j86VarB0, "severity");
                    int iN7 = qs5.n(j86VarB0, "attributes");
                    int iN8 = qs5.n(j86VarB0, "droppedAttributesCount");
                    ArrayList arrayList = new ArrayList();
                    while (j86VarB0.v0()) {
                        arrayList.add(new ex3(j86VarB0.getLong(iN), j86VarB0.d0(iN2), j86VarB0.d0(iN3), j86VarB0.d0(iN4), j86VarB0.isNull(iN5) ? null : j86VarB0.d0(iN5), j86VarB0.d0(iN6), j86VarB0.isNull(iN7) ? null : j86VarB0.d0(iN7), (int) j86VarB0.getLong(iN8)));
                        break;
                    }
                    return arrayList;
                } finally {
                    j86VarB0.close();
                }
            default:
                w76Var.getClass();
                j86 j86VarB1 = w76Var.B0("SELECT * FROM metrics WHERE id > ? ORDER BY id ASC LIMIT ?");
                try {
                    j86VarB1.h(1, j);
                    j86VarB1.h(2, i2);
                    int iN9 = qs5.n(j86VarB1, "id");
                    int iN10 = qs5.n(j86VarB1, "sessionId");
                    int iN11 = qs5.n(j86VarB1, "timestamp");
                    int iN12 = qs5.n(j86VarB1, "category");
                    int iN13 = qs5.n(j86VarB1, "name");
                    int iN14 = qs5.n(j86VarB1, "value");
                    int iN15 = qs5.n(j86VarB1, "routeName");
                    int iN16 = qs5.n(j86VarB1, "updateId");
                    int iN17 = qs5.n(j86VarB1, "params");
                    ArrayList arrayList2 = new ArrayList();
                    while (j86VarB1.v0()) {
                        arrayList2.add(new zd4(j86VarB1.getLong(iN9), j86VarB1.d0(iN10), j86VarB1.d0(iN11), j86VarB1.d0(iN12), j86VarB1.d0(iN13), j86VarB1.getDouble(iN14), j86VarB1.isNull(iN15) ? null : j86VarB1.d0(iN15), j86VarB1.isNull(iN16) ? null : j86VarB1.d0(iN16), j86VarB1.isNull(iN17) ? null : j86VarB1.d0(iN17)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    j86VarB1.close();
                }
        }
    }
}
