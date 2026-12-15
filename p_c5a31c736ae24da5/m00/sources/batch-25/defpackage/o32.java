package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o32 {
    public static final o32 c = new o32(0);
    public final qr6 a = new qr6(16);
    public boolean b;

    public o32(int i) {
        f();
    }

    public static int c(a58 a58Var, Object obj) {
        switch (a58Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return z40.r(((Long) obj).longValue());
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return z40.r(((Long) obj).longValue());
            case 4:
                return z40.n(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return z40.q(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e) {
                    a66.h("UTF-8 not supported.", e);
                    return 0;
                }
            case 9:
                return ((s3) obj).a();
            case 10:
                return z40.p((s3) obj);
            case 11:
                if (obj instanceof w80) {
                    w80 w80Var = (w80) obj;
                    return w80Var.size() + z40.q(w80Var.size());
                }
                byte[] bArr = (byte[]) obj;
                return z40.q(bArr.length) + bArr.length;
            case 12:
                return z40.q(((Integer) obj).intValue());
            case 13:
                return obj instanceof x63 ? z40.n(((x63) obj).a()) : z40.n(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return z40.q((iIntValue >> 31) ^ (iIntValue << 1));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return z40.r((jLongValue >> 63) ^ (jLongValue << 1));
            default:
                of7.n("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static int d(vl2 vl2Var, Object obj) {
        a58 a58Var = vl2Var.y;
        int i = vl2Var.x;
        if (!vl2Var.z) {
            int iS = z40.s(i);
            if (a58Var == a58.B) {
                iS *= 2;
            }
            return c(a58Var, obj) + iS;
        }
        int iC = 0;
        for (Object obj2 : (List) obj) {
            int iS2 = z40.s(i);
            if (a58Var == a58.B) {
                iS2 *= 2;
            }
            iC += c(a58Var, obj2) + iS2;
        }
        return iC;
    }

    public static boolean e(Map.Entry entry) {
        vl2 vl2Var = (vl2) entry.getKey();
        if (vl2Var.y.x != c58.G) {
            return true;
        }
        if (vl2Var.z) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((s3) it.next()).b()) {
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (!(value instanceof s3)) {
            p70.s("Wrong object type used with protocol message reflection.");
            return false;
        }
        if (((s3) value).b()) {
            return true;
        }
        return false;
    }

    public static Object h(rk0 rk0Var, a58 a58Var) {
        switch (a58Var.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(rk0Var.j()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(rk0Var.i()));
            case 2:
                return Long.valueOf(rk0Var.l());
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return Long.valueOf(rk0Var.l());
            case 4:
                return Integer.valueOf(rk0Var.k());
            case 5:
                return Long.valueOf(rk0Var.j());
            case 6:
                return Integer.valueOf(rk0Var.i());
            case 7:
                return Boolean.valueOf(rk0Var.l() != 0);
            case 8:
                int iK = rk0Var.k();
                int i = rk0Var.b;
                int i2 = rk0Var.d;
                if (iK > i - i2 || iK <= 0) {
                    return iK == 0 ? "" : new String(rk0Var.h(iK), "UTF-8");
                }
                String str = new String(rk0Var.a, i2, iK, "UTF-8");
                rk0Var.d += iK;
                return str;
            case 9:
                p70.s("readPrimitiveField() cannot handle nested groups.");
                return null;
            case 10:
                p70.s("readPrimitiveField() cannot handle embedded messages.");
                return null;
            case 11:
                return rk0Var.e();
            case 12:
                return Integer.valueOf(rk0Var.k());
            case 13:
                p70.s("readPrimitiveField() cannot handle enums.");
                return null;
            case 14:
                return Integer.valueOf(rk0Var.i());
            case 15:
                return Long.valueOf(rk0Var.j());
            case 16:
                int iK2 = rk0Var.k();
                return Integer.valueOf((-(iK2 & 1)) ^ (iK2 >>> 1));
            case 17:
                long jL = rk0Var.l();
                return Long.valueOf((-(jL & 1)) ^ (jL >>> 1));
            default:
                of7.n("There is no way to get here, but the compiler thinks otherwise.");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b */
    public static void j(a58 a58Var, Object obj) {
        obj.getClass();
        boolean z = true;
        boolean z2 = false;
        switch (a58Var.x.ordinal()) {
            case 0:
                z2 = obj instanceof Integer;
                break;
            case 1:
                z2 = obj instanceof Long;
                break;
            case 2:
                z2 = obj instanceof Float;
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                z2 = obj instanceof Double;
                break;
            case 4:
                z2 = obj instanceof Boolean;
                break;
            case 5:
                z2 = obj instanceof String;
                break;
            case 6:
                if (!(obj instanceof w80) && !(obj instanceof byte[])) {
                    z = false;
                }
                z2 = z;
                break;
            case 7:
                if (!(obj instanceof Integer) && !(obj instanceof x63)) {
                    z = false;
                }
                z2 = z;
                break;
            case 8:
                z2 = obj instanceof s3;
                break;
        }
        if (z2) {
            return;
        }
        p70.s("Wrong object type used with protocol message reflection.");
    }

    public static void k(z40 z40Var, a58 a58Var, Object obj) throws UnsupportedEncodingException {
        switch (a58Var.ordinal()) {
            case 0:
                double dDoubleValue = ((Double) obj).doubleValue();
                z40Var.getClass();
                z40Var.b0(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                z40Var.getClass();
                z40Var.a0(Float.floatToRawIntBits(fFloatValue));
                break;
            case 2:
                z40Var.d0(((Long) obj).longValue());
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                z40Var.d0(((Long) obj).longValue());
                break;
            case 4:
                z40Var.U(((Integer) obj).intValue());
                break;
            case 5:
                z40Var.b0(((Long) obj).longValue());
                break;
            case 6:
                z40Var.a0(((Integer) obj).intValue());
                break;
            case 7:
                z40Var.X(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 8:
                z40Var.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                z40Var.c0(bytes.length);
                z40Var.Z(bytes);
                break;
            case 9:
                z40Var.getClass();
                ((s3) obj).f(z40Var);
                break;
            case 10:
                z40Var.W((s3) obj);
                break;
            case 11:
                if (!(obj instanceof w80)) {
                    byte[] bArr = (byte[]) obj;
                    z40Var.getClass();
                    z40Var.c0(bArr.length);
                    z40Var.Z(bArr);
                } else {
                    w80 w80Var = (w80) obj;
                    z40Var.getClass();
                    z40Var.c0(w80Var.size());
                    z40Var.Y(w80Var);
                }
                break;
            case 12:
                z40Var.c0(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof x63)) {
                    z40Var.U(((Integer) obj).intValue());
                } else {
                    z40Var.U(((x63) obj).a());
                }
                break;
            case 14:
                z40Var.a0(((Integer) obj).intValue());
                break;
            case 15:
                z40Var.b0(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                z40Var.c0((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                z40Var.d0((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a(vl2 vl2Var, Object obj) {
        List arrayList;
        if (!vl2Var.z) {
            p70.s("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        j(vl2Var.y, obj);
        qr6 qr6Var = this.a;
        Object obj2 = qr6Var.get(vl2Var);
        if (obj2 == null) {
            arrayList = new ArrayList();
            qr6Var.put(vl2Var, arrayList);
        } else {
            arrayList = (List) obj2;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final o32 clone() {
        qr6 qr6Var;
        o32 o32Var = new o32();
        int i = 0;
        while (true) {
            qr6Var = this.a;
            if (i >= qr6Var.y.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) qr6Var.y.get(i);
            o32Var.i((vl2) entry.getKey(), entry.getValue());
            i++;
        }
        for (Map.Entry entry2 : qr6Var.c()) {
            o32Var.i((vl2) entry2.getKey(), entry2.getValue());
        }
        return o32Var;
    }

    public final void f() {
        if (this.b) {
            return;
        }
        qr6 qr6Var = this.a;
        if (!qr6Var.A) {
            for (int i = 0; i < qr6Var.y.size(); i++) {
                Map.Entry entry = (Map.Entry) qr6Var.y.get(i);
                if (((vl2) entry.getKey()).z) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : qr6Var.c()) {
                if (((vl2) entry2.getKey()).z) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!qr6Var.A) {
            qr6Var.z = qr6Var.z.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(qr6Var.z);
            qr6Var.A = true;
        }
        this.b = true;
    }

    public final void g(Map.Entry entry) {
        vl2 vl2Var = (vl2) entry.getKey();
        Object value = entry.getValue();
        boolean z = vl2Var.z;
        qr6 qr6Var = this.a;
        if (z) {
            Object arrayList = qr6Var.get(vl2Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) arrayList;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            qr6Var.put(vl2Var, arrayList);
            return;
        }
        if (vl2Var.y.x != c58.G) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            qr6Var.put(vl2Var, value);
            return;
        }
        Object obj2 = qr6Var.get(vl2Var);
        if (obj2 != null) {
            qr6Var.put(vl2Var, ((s3) obj2).e().e((xl2) ((s3) value)).a());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        qr6Var.put(vl2Var, value);
    }

    public final void i(vl2 vl2Var, Object obj) {
        boolean z = vl2Var.z;
        a58 a58Var = vl2Var.y;
        if (!z) {
            j(a58Var, obj);
        } else {
            if (!(obj instanceof List)) {
                p70.s("Wrong object type used with protocol message reflection.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j(a58Var, it.next());
            }
            obj = arrayList;
        }
        this.a.put(vl2Var, obj);
    }

    public o32() {
    }
}
