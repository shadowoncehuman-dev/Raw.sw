package defpackage;

import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class rq7 {
    public static final byte[] a;
    public static final fr2 b = un2.J(new String[0]);
    public static final wv5 c;
    public static final gy4 d;
    public static final TimeZone e;
    public static final wz5 f;
    public static final String g;

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        v50 v50Var = new v50();
        v50Var.m29write(bArr, 0, 0);
        c = new wv5(null, 0L, v50Var, 1);
        j26.d(k26.Companion, bArr, null, 0, 7);
        x80 x80Var = x80.A;
        d = bj2.n(new x80[]{pr2.h("efbbbf"), pr2.h("feff"), pr2.h("fffe"), pr2.h("0000ffff"), pr2.h("ffff0000")});
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        e = timeZone;
        f = new wz5("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = m17.A0(m17.z0(yv4.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(jv2 jv2Var, jv2 jv2Var2) {
        jv2Var.getClass();
        jv2Var2.getClass();
        return t73.d(jv2Var.d, jv2Var2.d) && jv2Var.e == jv2Var2.e && t73.d(jv2Var.a, jv2Var2.a);
    }

    public static final int b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            of7.g("timeout".concat(" < 0"));
            return 0;
        }
        if (timeUnit == null) {
            a66.m("unit == null");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            p70.q("timeout".concat(" too large."));
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        p70.q("timeout".concat(" too small."));
        return 0;
    }

    public static final void c(Closeable closeable) {
        closeable.getClass();
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void d(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!t73.d(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(String str, char c2, int i, int i2) {
        str.getClass();
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int f(String str, int i, int i2, String str2) {
        str.getClass();
        while (i < i2) {
            if (m17.k0(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int g(String str, char c2, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return e(str, c2, i, i2);
    }

    public static final String h(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr.getClass();
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                int i = 0;
                while (true) {
                    if (i < strArr2.length) {
                        int i2 = i + 1;
                        try {
                            if (comparator.compare(str, strArr2[i]) == 0) {
                                return true;
                            }
                            i = i2;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            a66.k(e2.getMessage());
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long j(m46 m46Var) {
        String strA = m46Var.C.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(hl0.T(Arrays.copyOf(objArr2, objArr2.length)));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (t73.g(cCharAt, 31) <= 0 || t73.g(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(int i, int i2, String str) {
        str.getClass();
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(int i, int i2, String str) {
        str.getClass();
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3--;
                }
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        strArr2.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String str) {
        str.getClass();
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int q(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset r(q60 q60Var, Charset charset) {
        q60Var.getClass();
        charset.getClass();
        int iH = q60Var.H(d);
        if (iH == -1) {
            return charset;
        }
        if (iH == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            charset2.getClass();
            return charset2;
        }
        if (iH == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            charset3.getClass();
            return charset3;
        }
        if (iH == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            charset4.getClass();
            return charset4;
        }
        if (iH == 3) {
            Charset charset5 = qf0.a;
            Charset charset6 = qf0.d;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            charsetForName.getClass();
            qf0.d = charsetForName;
            return charsetForName;
        }
        if (iH != 4) {
            throw new AssertionError();
        }
        Charset charset7 = qf0.a;
        Charset charset8 = qf0.c;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        charsetForName2.getClass();
        qf0.c = charsetForName2;
        return charsetForName2;
    }

    public static final int s(q60 q60Var) {
        q60Var.getClass();
        return (q60Var.readByte() & 255) | ((q60Var.readByte() & 255) << 16) | ((q60Var.readByte() & 255) << 8);
    }

    public static final boolean t(at6 at6Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = at6Var.timeout().e() ? at6Var.timeout().c() - jNanoTime : Long.MAX_VALUE;
        at6Var.timeout().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            v50 v50Var = new v50();
            while (at6Var.read(v50Var, 8192L) != -1) {
                v50Var.e();
            }
            if (jC == Long.MAX_VALUE) {
                at6Var.timeout().a();
                return true;
            }
            at6Var.timeout().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                at6Var.timeout().a();
                return false;
            }
            at6Var.timeout().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                at6Var.timeout().a();
            } else {
                at6Var.timeout().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final fr2 u(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cr2 cr2Var = (cr2) it.next();
            x80 x80Var = cr2Var.a;
            x80 x80Var2 = cr2Var.b;
            String strK = x80Var.k();
            String strK2 = x80Var2.k();
            arrayList.add(strK);
            arrayList.add(m17.O0(strK2).toString());
        }
        return new fr2((String[]) arrayList.toArray(new String[0]));
    }

    public static final String v(jv2 jv2Var, boolean z) {
        int i;
        jv2Var.getClass();
        int i2 = jv2Var.e;
        String strI = jv2Var.d;
        if (m17.j0(strI, ":", false)) {
            strI = d37.i(']', "[", strI);
        }
        if (!z) {
            String str = jv2Var.a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strI;
            }
        }
        return strI + ':' + i2;
    }

    public static final List w(List list) {
        list.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final int x(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
