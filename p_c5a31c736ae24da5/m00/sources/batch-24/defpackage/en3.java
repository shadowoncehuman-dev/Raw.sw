package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class en3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ gn3 y;

    public /* synthetic */ en3(gn3 gn3Var, int i) {
        this.x = i;
        this.y = gn3Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        gn3 gn3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return Arrays.asList(gn3Var.l().e0(vy6.l), gn3Var.l().e0(vy6.n), gn3Var.l().e0(vy6.o), gn3Var.l().e0(vy6.m));
            default:
                EnumMap enumMap = new EnumMap(db5.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (db5 db5Var : db5.values()) {
                    String strB = db5Var.x.b();
                    if (strB == null) {
                        gn3.a(47);
                        throw null;
                    }
                    bq6 bq6VarZ = gn3Var.k(strB).Z();
                    if (bq6VarZ == null) {
                        gn3.a(48);
                        throw null;
                    }
                    String strB2 = db5Var.y.b();
                    if (strB2 == null) {
                        gn3.a(47);
                        throw null;
                    }
                    bq6 bq6VarZ2 = gn3Var.k(strB2).Z();
                    if (bq6VarZ2 == null) {
                        gn3.a(48);
                        throw null;
                    }
                    enumMap.put(db5Var, bq6VarZ2);
                    map.put(bq6VarZ, bq6VarZ2);
                    map2.put(bq6VarZ2, bq6VarZ);
                }
                return new fn3(enumMap, map, map2);
        }
    }
}
