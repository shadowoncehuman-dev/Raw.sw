package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lm0 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final jk6 a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final a33 e;
    public final boolean f;
    public final Object g;

    static {
        String str = sq7.a;
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        Integer.toString(3, 36);
        k = Integer.toString(4, 36);
        l = Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        m = Integer.toString(8, 36);
        n = Integer.toString(9, 36);
    }

    public lm0(jk6 jk6Var, int i2, int i3, Bundle bundle, boolean z, a33 a33Var, Object obj) {
        this.a = jk6Var;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = a33Var;
        this.g = obj;
    }

    public static Object a(int i2, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i2) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                t78.f("Parameter has incorrect type.", obj instanceof Long);
                return obj;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                t78.f("Parameter has incorrect type.", obj instanceof Integer);
                return obj;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                t78.f("Parameter has incorrect type.", obj instanceof Boolean);
                return obj;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                t78.f("Parameter has incorrect type.", obj instanceof Float);
                return obj;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                t78.f("Parameter has incorrect type.", obj instanceof sl5);
                return obj;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                t78.f("Parameter has incorrect type.", obj instanceof y54);
                return obj;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                t78.f("Parameter has incorrect type.", obj instanceof d64);
                return obj;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                t78.f("Parameter has incorrect type.", obj instanceof vd7);
                return obj;
            default:
                return null;
        }
    }

    public static boolean c(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((lm0) list.get(i3)).e.a(0) == i2) {
                return true;
            }
        }
        return false;
    }

    public static lm0 d(jk6 jk6Var) {
        String str = jk6Var.b;
        Bundle bundle = jk6Var.c;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int i2 = Integer.parseInt(str.substring(39));
            Object objH = h(i(i2), bundle);
            km0 km0Var = new km0();
            t78.f("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", km0Var.a == null);
            km0Var.b = i2;
            km0Var.g = a(i(i2), objH);
            return km0Var.a();
        }
        int i3 = Integer.parseInt(str.substring(40));
        Object objH2 = h(i3 == 40010 ? 5 : 0, bundle);
        km0 km0Var2 = new km0();
        jk6 jk6Var2 = new jk6(i3);
        t78.f("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", km0Var2.b == -1);
        km0Var2.a = jk6Var2;
        km0Var2.g = a(jk6Var2.a == 40010 ? 5 : 0, objH2);
        return km0Var2.a();
    }

    public static g06 g(List list) {
        int iA;
        if (list.isEmpty()) {
            c33 c33Var = e33.y;
            return g06.B;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            lm0 lm0Var = (lm0) list.get(i4);
            boolean z = lm0Var.f;
            a33 a33Var = lm0Var.e;
            if (z && lm0Var.b()) {
                for (int i5 = 0; i5 < a33Var.y && (iA = a33Var.a(i5)) != 6; i5++) {
                    if (i2 == -1 && iA == 2) {
                        i2 = i4;
                        break;
                    }
                    if (i3 == -1 && iA == 3) {
                        i3 = i4;
                        break;
                    }
                }
            }
        }
        b33 b33VarJ = e33.j();
        if (i2 != -1) {
            b33VarJ.c(((lm0) list.get(i2)).e(2));
        }
        if (i3 != -1) {
            b33VarJ.c(((lm0) list.get(i3)).e(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            lm0 lm0Var2 = (lm0) list.get(i6);
            if (lm0Var2.f && lm0Var2.b() && i6 != i2 && i6 != i3) {
                a33 a33Var2 = lm0Var2.e;
                a33Var2.getClass();
                int i7 = 0;
                while (true) {
                    if (i7 >= a33Var2.y) {
                        i7 = -1;
                        break;
                    }
                    if (a33Var2.x[i7] == 6) {
                        break;
                    }
                    i7++;
                }
                if (i7 >= 0) {
                    b33VarJ.c(lm0Var2.e(6));
                }
            }
        }
        return b33VarJ.g();
    }

    public static Object h(int i2, Bundle bundle) {
        if (!bundle.containsKey("androidx.media3.session.CUSTOM_COMMAND_PARAMETER")) {
            return null;
        }
        switch (i2) {
            case 1:
                return Long.valueOf(bundle.getLong("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return Integer.valueOf(bundle.getInt("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return Boolean.valueOf(bundle.getBoolean("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return Float.valueOf(bundle.getFloat("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                Bundle bundle2 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle2.getClass();
                return sl5.a(bundle2);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return y54.a(bundle3);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return d64.b(bundle4);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return vd7.b(bundle5);
            default:
                return null;
        }
    }

    public static int i(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 5) {
            return 1;
        }
        if (i2 == 10) {
            return 2;
        }
        if (i2 == 19) {
            return 7;
        }
        if (i2 == 24) {
            return 4;
        }
        if (i2 == 29) {
            return 8;
        }
        if (i2 == 31) {
            return 6;
        }
        switch (i2) {
            case 13:
                return 4;
            case 14:
                return 3;
            case 15:
                return 2;
            default:
                return 0;
        }
    }

    public static boolean j(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    public final boolean b() {
        Object obj = this.g;
        jk6 jk6Var = this.a;
        if (jk6Var != null) {
            int i2 = jk6Var.a;
            if (i2 != 0) {
                return i2 == 40010 && obj != null;
            }
            return true;
        }
        int i3 = this.b;
        if (i3 != 19) {
            if (i3 != 24) {
                if (i3 != 29 && i3 != 31) {
                    switch (i3) {
                        case 1:
                        case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                        case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                        case ma5.LONG_FIELD_NUMBER /* 4 */:
                        case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                        case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                            break;
                        case ma5.STRING_FIELD_NUMBER /* 5 */:
                        case 10:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        return obj != null;
    }

    public final lm0 e(int i2) {
        String str;
        jk6 jk6Var = this.a;
        if (jk6Var != null && jk6Var.a == 0) {
            a33 a33Var = new a33(new int[]{i2});
            if (this.e.equals(a33Var)) {
                return this;
            }
            return new lm0(this.a, this.b, this.c, new Bundle(this.d), this.f, a33Var, this.g);
        }
        Bundle bundle = Bundle.EMPTY;
        if (this.g != null) {
            bundle = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", bundle);
        }
        if (jk6Var != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + jk6Var.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new lm0(new jk6(str, bundle), -1, this.c, this.d, this.f, new a33(new int[]{i2}), null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm0)) {
            return false;
        }
        lm0 lm0Var = (lm0) obj;
        return Objects.equals(this.a, lm0Var.a) && this.b == lm0Var.b && this.c == lm0Var.c && TextUtils.equals("", "") && this.f == lm0Var.f && this.e.equals(lm0Var.e) && Objects.equals(this.g, lm0Var.g);
    }

    public final void f(q55 q55Var) {
        if (this.f) {
            Object obj = this.g;
            int i2 = this.b;
            if (i2 == 19) {
                if (obj != null) {
                    q55Var.i0((d64) obj);
                    return;
                }
                return;
            }
            if (i2 == 24) {
                if (obj != null) {
                    q55Var.P(((Float) obj).floatValue());
                    return;
                } else if (q55Var.y() == 0.0f) {
                    q55Var.X();
                    return;
                } else {
                    q55Var.C0();
                    return;
                }
            }
            if (i2 == 29) {
                if (obj != null) {
                    q55Var.J((vd7) obj);
                    return;
                }
                return;
            }
            if (i2 == 31) {
                if (obj != null) {
                    q55Var.q0((y54) obj);
                    return;
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (obj == null) {
                        q55Var.S(!q55Var.m());
                    } else {
                        q55Var.S(((Boolean) obj).booleanValue());
                    }
                    break;
                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    q55Var.b();
                    break;
                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                    q55Var.stop();
                    break;
                case ma5.LONG_FIELD_NUMBER /* 4 */:
                    q55Var.z();
                    break;
                case ma5.STRING_FIELD_NUMBER /* 5 */:
                    if (obj != null) {
                        q55Var.M(((Long) obj).longValue());
                    }
                    break;
                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    q55Var.x();
                    break;
                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                    q55Var.Q();
                    break;
                case ma5.BYTES_FIELD_NUMBER /* 8 */:
                    q55Var.a0();
                    break;
                case 9:
                    q55Var.K0();
                    break;
                case 10:
                    if (obj != null) {
                        q55Var.T(((Integer) obj).intValue());
                    }
                    break;
                case 11:
                    q55Var.N0();
                    break;
                case 12:
                    q55Var.L0();
                    break;
                case 13:
                    if (obj != null) {
                        q55Var.c(((Float) obj).floatValue());
                    }
                    break;
                case 14:
                    if (obj == null) {
                        q55Var.p(!q55Var.F0());
                    } else {
                        q55Var.p(((Boolean) obj).booleanValue());
                    }
                    break;
                case 15:
                    if (obj != null) {
                        q55Var.n0(((Integer) obj).intValue());
                    }
                    break;
            }
        }
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), 0, Integer.valueOf(this.c), "", Boolean.valueOf(this.f), null, this.e, this.g);
    }

    public final Bundle k() {
        Bundle bundle = new Bundle();
        jk6 jk6Var = this.a;
        if (jk6Var != null) {
            bundle.putBundle(h, jk6Var.a());
        }
        int i2 = this.b;
        if (i2 != -1) {
            bundle.putInt(i, i2);
        }
        int i3 = this.c;
        if (i3 != 0) {
            bundle.putInt(j, i3);
        }
        Bundle bundle2 = this.d;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(k, bundle2);
        }
        boolean z = this.f;
        if (!z) {
            bundle.putBoolean(l, z);
        }
        a33 a33Var = this.e;
        if (a33Var.y != 1 || a33Var.a(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(a33Var.x, 0, a33Var.y));
        }
        if (this.g != null) {
            l(n, bundle);
        }
        return bundle;
    }

    public final void l(String str, Bundle bundle) {
        int i2;
        jk6 jk6Var = this.a;
        if (jk6Var != null) {
            i2 = jk6Var.a == 40010 ? 5 : 0;
        } else {
            i2 = i(this.b);
        }
        Object obj = this.g;
        switch (i2) {
            case 1:
                bundle.putLong(str, ((Long) obj).longValue());
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                bundle.putInt(str, ((Integer) obj).intValue());
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                bundle.putFloat(str, ((Float) obj).floatValue());
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                bundle.putBundle(str, ((sl5) obj).c());
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                bundle.putBundle(str, ((y54) obj).c(false));
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                bundle.putBundle(str, ((d64) obj).c());
                break;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                bundle.putBundle(str, ((vd7) obj).c());
                break;
        }
    }
}
