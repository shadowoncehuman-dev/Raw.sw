package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yg8 extends lj8 {
    public char A;
    public long B;
    public String C;
    public final a20 D;
    public final a20 E;
    public final a20 F;
    public final a20 G;
    public final a20 H;
    public final a20 I;
    public final a20 J;
    public final a20 K;
    public final a20 L;

    public yg8(ni8 ni8Var) {
        super(ni8Var);
        this.A = (char) 0;
        this.B = -1L;
        this.D = new a20(6, this, false, false);
        this.E = new a20(6, this, true, false);
        this.F = new a20(6, this, false, true);
        this.G = new a20(5, this, false, false);
        this.H = new a20(5, this, true, false);
        this.I = new a20(5, this, false, true);
        this.J = new a20(4, this, false, false);
        this.K = new a20(3, this, false, false);
        this.L = new a20(2, this, false, false);
    }

    public static wg8 o1(String str) {
        if (str == null) {
            return null;
        }
        return new wg8(str);
    }

    public static String r1(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String strS1 = s1(obj, z);
        String strS2 = s1(obj2, z);
        String strS3 = s1(obj3, z);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strS1)) {
            sb.append(str2);
            sb.append(strS1);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strS2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strS2);
        }
        if (!TextUtils.isEmpty(strS3)) {
            sb.append(str3);
            sb.append(strS3);
        }
        return sb.toString();
    }

    public static String s1(Object obj, boolean z) {
        int iLastIndexOf;
        String className;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(jRound2).length());
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof wg8) {
                return ((wg8) obj).a;
            }
            return z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String canonicalName = ni8.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf2)).equals(strSubstring)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb2.toString();
    }

    public final boolean h1() {
        return false;
    }

    public final a20 k1() {
        return this.D;
    }

    public final a20 l1() {
        return this.G;
    }

    public final a20 m1() {
        return this.K;
    }

    public final a20 n1() {
        return this.L;
    }

    public final void p1(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(q1(), i)) {
            Log.println(i, q1(), r1(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        lq7.l(str);
        ii8 ii8Var = ((ni8) ((ko8) this).y).D;
        if (ii8Var == null) {
            Log.println(6, q1(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!((lj8) ii8Var).z) {
                Log.println(6, q1(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i >= 9) {
                i = 8;
            }
            ii8Var.p1(new ug8(this, i, str, obj, obj2, obj3));
        }
    }

    public final String q1() {
        String str;
        synchronized (this) {
            try {
                if (this.C == null) {
                    ((ni8) ((ko8) ((ni8) ((ko8) this).y).A).y).getClass();
                    this.C = "FA";
                }
                lq7.l(this.C);
                str = this.C;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
