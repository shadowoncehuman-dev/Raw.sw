package defpackage;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sl8 {
    public static final /* synthetic */ int c = 0;
    public final un8 a = new un8();
    public boolean b;

    static {
        new sl8(0);
    }

    public sl8(int i) {
        a();
        a();
    }

    public static void b(hl8 hl8Var, ro8 ro8Var, int i, Object obj) {
        if (ro8Var == ro8.A) {
            Charset charset = jm8.a;
            hl8Var.c(i, 3);
            ((bm8) ((uk8) obj)).d(hl8Var);
            hl8Var.c(i, 4);
            return;
        }
        hl8Var.c(i, ro8Var.y);
        to8 to8Var = to8.x;
        switch (ro8Var.ordinal()) {
            case 0:
                hl8Var.o(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                hl8Var.m(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                hl8Var.n(((Long) obj).longValue());
                break;
            case 3:
                hl8Var.n(((Long) obj).longValue());
                break;
            case 4:
                hl8Var.k(((Integer) obj).intValue());
                break;
            case 5:
                hl8Var.o(((Long) obj).longValue());
                break;
            case 6:
                hl8Var.m(((Integer) obj).intValue());
                break;
            case 7:
                hl8Var.j(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof el8)) {
                    hl8Var.q((String) obj);
                } else {
                    hl8Var.i((el8) obj);
                }
                break;
            case 9:
                ((bm8) ((uk8) obj)).d(hl8Var);
                break;
            case 10:
                bm8 bm8Var = (bm8) ((uk8) obj);
                hl8Var.l(bm8Var.j());
                bm8Var.d(hl8Var);
                break;
            case 11:
                if (!(obj instanceof el8)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    hl8Var.l(length);
                    hl8Var.p(bArr, length);
                } else {
                    hl8Var.i((el8) obj);
                }
                break;
            case 12:
                hl8Var.l(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof em8)) {
                    hl8Var.k(((Integer) obj).intValue());
                } else {
                    hl8Var.k(((em8) obj).a());
                }
                break;
            case 14:
                hl8Var.m(((Integer) obj).intValue());
                break;
            case 15:
                hl8Var.o(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                hl8Var.l((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                hl8Var.n((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        un8 un8Var = this.a;
        int i = un8Var.y;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = un8Var.a(i2).y;
            if (obj instanceof bm8) {
                bm8 bm8Var = (bm8) obj;
                ln8.c.a(bm8Var.getClass()).g(bm8Var);
                bm8Var.f();
            }
        }
        Iterator it = un8Var.b().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof bm8) {
                bm8 bm8Var2 = (bm8) value;
                ln8.c.a(bm8Var2.getClass()).g(bm8Var2);
                bm8Var2.f();
            }
        }
        if (!un8Var.A) {
            if (un8Var.y > 0) {
                un8Var.a(0).x.getClass();
                q80.b();
                return;
            } else {
                Iterator it2 = un8Var.b().iterator();
                if (it2.hasNext()) {
                    ((Map.Entry) it2.next()).getKey().getClass();
                    q80.b();
                    return;
                }
            }
        }
        if (!un8Var.A) {
            un8Var.z = un8Var.z.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(un8Var.z);
            un8Var.C = un8Var.C.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(un8Var.C);
            un8Var.A = true;
        }
        this.b = true;
    }

    public final Object clone() {
        sl8 sl8Var = new sl8();
        un8 un8Var = this.a;
        if (un8Var.y > 0) {
            un8Var.a(0).x.getClass();
            q80.b();
            return null;
        }
        Iterator it = un8Var.b().iterator();
        if (!it.hasNext()) {
            return sl8Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            q80.b();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sl8) {
            return this.a.equals(((sl8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public sl8() {
    }
}
