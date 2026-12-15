package defpackage;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qv6 extends rg7 {
    public static final uk c = new uk(5);
    public final /* synthetic */ int a;
    public final rg7 b;

    public /* synthetic */ qv6(rg7 rg7Var, int i) {
        this.a = i;
        this.b = rg7Var;
    }

    public final Object a(re3 re3Var) throws IOException {
        int i = this.a;
        rg7 rg7Var = this.b;
        switch (i) {
            case 0:
                Date date = (Date) rg7Var.a(re3Var);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return new AtomicLong(((Number) rg7Var.a(re3Var)).longValue());
            case 2:
                ArrayList arrayList = new ArrayList();
                re3Var.t0();
                while (re3Var.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) rg7Var.a(re3Var)).longValue()));
                }
                re3Var.n0();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i2 = 0; i2 < size; i2++) {
                    atomicLongArray.set(i2, ((Long) arrayList.get(i2)).longValue());
                }
                return atomicLongArray;
            default:
                if (re3Var.o0() != 9) {
                    return rg7Var.a(re3Var);
                }
                re3Var.K();
                return null;
        }
    }

    public final void b(df3 df3Var, Object obj) {
        int i = this.a;
        rg7 rg7Var = this.b;
        switch (i) {
            case 0:
                rg7Var.b(df3Var, (Timestamp) obj);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                rg7Var.b(df3Var, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 2:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                df3Var.t0();
                int length = atomicLongArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    rg7Var.b(df3Var, Long.valueOf(atomicLongArray.get(i2)));
                }
                df3Var.n0();
                break;
            default:
                if (obj == null) {
                    df3Var.w();
                } else {
                    rg7Var.b(df3Var, obj);
                }
                break;
        }
    }
}
