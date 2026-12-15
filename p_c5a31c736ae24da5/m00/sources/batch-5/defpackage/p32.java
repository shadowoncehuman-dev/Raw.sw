package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p32 {
    public static final /* synthetic */ int c = 0;
    public final rr6 a = rr6.f();
    public boolean b;

    static {
        new p32(0);
    }

    public p32(int i) {
        a();
        a();
    }

    public static void b(vk0 vk0Var, b58 b58Var, int i, Object obj) {
        if (b58Var == b58.A) {
            vk0Var.B(i, 3);
            ((t3) obj).b(vk0Var);
            vk0Var.B(i, 4);
        }
        vk0Var.B(i, b58Var.y);
        switch (b58Var.ordinal()) {
            case 0:
                vk0Var.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                vk0Var.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                vk0Var.F(((Long) obj).longValue());
                break;
            case 3:
                vk0Var.F(((Long) obj).longValue());
                break;
            case 4:
                vk0Var.w(((Integer) obj).intValue());
                break;
            case 5:
                vk0Var.u(((Long) obj).longValue());
                break;
            case 6:
                vk0Var.s(((Integer) obj).intValue());
                break;
            case 7:
                vk0Var.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof u80)) {
                    vk0Var.A((String) obj);
                } else {
                    vk0Var.q((u80) obj);
                }
                break;
            case 9:
                ((t3) obj).b(vk0Var);
                break;
            case 10:
                t3 t3Var = (t3) obj;
                vk0Var.D(((yl2) t3Var).a(null));
                t3Var.b(vk0Var);
                break;
            case 11:
                if (!(obj instanceof u80)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    vk0Var.D(length);
                    vk0Var.n(bArr, 0, length);
                } else {
                    vk0Var.q((u80) obj);
                }
                break;
            case 12:
                vk0Var.D(((Integer) obj).intValue());
                break;
            case 13:
                vk0Var.w(((Integer) obj).intValue());
                break;
            case 14:
                vk0Var.s(((Integer) obj).intValue());
                break;
            case 15:
                vk0Var.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                vk0Var.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                vk0Var.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        rr6 rr6Var = this.a;
        int size = rr6Var.x.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryC = rr6Var.c(i);
            if (entryC.getValue() instanceof yl2) {
                yl2 yl2Var = (yl2) entryC.getValue();
                yl2Var.getClass();
                rg5 rg5Var = rg5.c;
                rg5Var.getClass();
                rg5Var.a(yl2Var.getClass()).c(yl2Var);
                yl2Var.h();
            }
        }
        if (!rr6Var.z) {
            if (rr6Var.x.size() > 0) {
                rr6Var.c(0).getKey().getClass();
                q80.b();
                return;
            } else {
                Iterator it = rr6Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    q80.b();
                    return;
                }
            }
        }
        if (!rr6Var.z) {
            rr6Var.y = rr6Var.y.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(rr6Var.y);
            rr6Var.B = rr6Var.B.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(rr6Var.B);
            rr6Var.z = true;
        }
        this.b = true;
    }

    public final Object clone() {
        p32 p32Var = new p32();
        rr6 rr6Var = this.a;
        if (rr6Var.x.size() > 0) {
            Map.Entry entryC = rr6Var.c(0);
            if (entryC.getKey() != null) {
                q80.b();
                return null;
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = rr6Var.d().iterator();
        if (!it.hasNext()) {
            return p32Var;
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
        if (obj instanceof p32) {
            return this.a.equals(((p32) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public p32() {
    }
}
