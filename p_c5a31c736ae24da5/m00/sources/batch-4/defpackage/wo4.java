package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class wo4 implements n85, t40, g28, x93, q48, oc1, x70, ev0, c15, dw5, st1, t21, u37 {
    public static wo4 y;
    public final /* synthetic */ int x;
    public static final wo4 z = new wo4(1);
    public static final wo4 A = new wo4(2);
    public static final wo4 B = new wo4(3);
    public static final String[] C = new String[0];
    public static final wo4 D = new wo4(5);
    public static final wo4 E = new wo4(6);
    public static final wo4 F = new wo4(7);
    public static final wo4 G = new wo4(9);
    public static final wo4 H = new wo4(10);
    public static final wo4 I = new wo4(11);
    public static final wo4 J = new wo4(12);

    public /* synthetic */ wo4(int i) {
        this.x = i;
    }

    public static ArrayList A(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iP0 = m17.p0(str, '&', i, 4);
            if (iP0 == -1) {
                iP0 = str.length();
            }
            int iP1 = m17.p0(str, '=', i, 4);
            if (iP1 == -1 || iP1 > iP0) {
                arrayList.add(str.substring(i, iP0));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iP1));
                arrayList.add(str.substring(iP1 + 1, iP0));
            }
            i = iP0 + 1;
        }
        return arrayList;
    }

    public static void B(StringBuilder sb, List list) {
        list.getClass();
        j63 j63VarW = j93.W(2, j93.Y(0, list.size()));
        int i = j63VarW.x;
        int i2 = j63VarW.y;
        int i3 = j63VarW.z;
        if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i);
            String str2 = (String) list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i == i2) {
                return;
            } else {
                i += i3;
            }
        }
    }

    public static String C(fh3 fh3Var) {
        fh3Var.getClass();
        if (fh3Var instanceof ch3) {
            return "[".concat(C(((ch3) fh3Var).i));
        }
        if (fh3Var instanceof eh3) {
            jg3 jg3Var = ((eh3) fh3Var).i;
            return jg3Var != null ? jg3Var.z : "V";
        }
        if (fh3Var instanceof dh3) {
            return d37.k(new StringBuilder("L"), ((dh3) fh3Var).i, ';');
        }
        c82.b();
        return null;
    }

    public static String i(String str, int i, int i2, String str2, int i3) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z2 = (i3 & 8) == 0;
        boolean z3 = (i3 & 16) == 0;
        boolean z4 = (i3 & 32) == 0;
        boolean z5 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z5) || m17.k0(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z2 || (z3 && !v(iCharCount, length, str)))) || (iCodePointAt == 43 && z4)))) {
                v50 v50Var = new v50();
                v50Var.K0(i4, iCharCount, str);
                v50 v50Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z2 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z4) {
                            v50Var.L0(z2 ? "+" : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z5) || m17.k0(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z2 || (z3 && !v(iCharCount, length, str)))))) {
                            if (v50Var2 == null) {
                                v50Var2 = new v50();
                            }
                            v50Var2.M0(iCodePointAt2);
                            while (!v50Var2.F()) {
                                byte b = v50Var2.readByte();
                                v50Var.F0(37);
                                char[] cArr = jv2.k;
                                v50Var.F0(cArr[((b & 255) >> 4) & 15]);
                                v50Var.F0(cArr[b & 15]);
                            }
                        } else {
                            v50Var.M0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                    i6 = 32;
                }
                return v50Var.u0();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static fh3 k(String str) {
        jg3 jg3Var;
        char cCharAt = str.charAt(0);
        jg3[] jg3VarArrValues = jg3.values();
        int length = jg3VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                jg3Var = null;
                break;
            }
            jg3Var = jg3VarArrValues[i];
            if (jg3Var.z.charAt(0) == cCharAt) {
                break;
            }
            i++;
        }
        if (jg3Var != null) {
            return new eh3(jg3Var);
        }
        if (cCharAt == 'V') {
            return new eh3(null);
        }
        if (cCharAt == '[') {
            return new ch3(k(str.substring(1)));
        }
        if (cCharAt == 'L') {
            m17.n0(str, ';');
        }
        return new dh3(str.substring(1, str.length() - 1));
    }

    public static synchronized wo4 s() {
        try {
            if (y == null) {
                y = new wo4(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return y;
    }

    public static long u(sw swVar) {
        for (Throwable cause = (IOException) swVar.z; cause != null; cause = cause.getCause()) {
            if ((cause instanceof b15) || (cause instanceof FileNotFoundException) || (cause instanceof xu2) || (cause instanceof mu3)) {
                return -9223372036854775807L;
            }
            if ((cause instanceof z21) && ((z21) cause).x == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((swVar.y - 1) * 1000, 5000);
    }

    public static boolean v(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && rq7.q(str.charAt(i + 1)) != -1 && rq7.q(str.charAt(i3)) != -1;
    }

    public static et3 w(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((y54) it.next()).b == null) {
                UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
                t23 t23Var = new t23();
                t23Var.l(unsupportedOperationException);
                return t23Var;
            }
        }
        return vv.w(list);
    }

    public static String y(String str, int i, int i2, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z2 = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z2)) {
                v50 v50Var = new v50();
                v50Var.K0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iQ = rq7.q(str.charAt(iCharCount + 1));
                        int iQ2 = rq7.q(str.charAt(i4));
                        if (iQ == -1 || iQ2 == -1) {
                            v50Var.M0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            v50Var.F0((iQ << 4) + iQ2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z2) {
                        v50Var.F0(32);
                        iCharCount++;
                    } else {
                        v50Var.M0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return v50Var.u0();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    @Override // defpackage.x93
    public Object S(Object obj) {
        switch (this.x) {
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                double[] dArr = (double[]) obj;
                if (dArr == null) {
                    return null;
                }
                WritableArray writableArrayCreateArray = Arguments.createArray();
                for (double d : dArr) {
                    writableArrayCreateArray.pushDouble(d);
                }
                return writableArrayCreateArray;
            default:
                return obj;
        }
    }

    public boolean a(SSLSocket sSLSocket) {
        return u17.h0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.x70
    public Class b() {
        return ByteBuffer.class;
    }

    @Override // defpackage.q48
    public m48 c(Activity activity, ud1 ud1Var) {
        ud1Var.getClass();
        t40.b.getClass();
        return new m48(new r40(s40.a().d(activity)), ud1Var.a(activity));
    }

    @Override // defpackage.t40
    public Rect d(Activity activity) throws Exception {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            objInvoke.getClass();
            return new Rect((Rect) objInvoke);
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            t40.b.getClass();
            Log.w(s40.b, e);
            return vo4.z.d(activity);
        }
    }

    public v37 e(ip6 ip6Var) {
        return new yi2((Context) ip6Var.c, (String) ip6Var.d, (w50) ip6Var.e, ip6Var.a, ip6Var.b);
    }

    public ls6 f(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                p70.g(pa3.i("No OpenSSLSocketImpl superclass of socket of type ", cls));
                return null;
            }
        }
        return new sa(superclass);
    }

    @Override // defpackage.x93
    public i56 getReturnType() {
        switch (this.x) {
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return i56.J;
            default:
                return i56.G;
        }
    }

    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public vn3 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public String[] h() {
        return C;
    }

    public WebViewProviderBoundaryInterface j(oi5 oi5Var) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public void l(File file) {
        file.getClass();
        if (file.delete() || !file.exists()) {
            return;
        }
        c82.l(dr0.h(file, "failed to delete "));
    }

    public w21 m() {
        return new u32(false);
    }

    public void n(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            c82.l(dr0.h(file, "not a readable directory: "));
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                n(file2);
            }
            if (!file2.delete()) {
                c82.l(dr0.h(file2, "failed to delete "));
                return;
            }
        }
    }

    public boolean o(File file) {
        file.getClass();
        return file.exists();
    }

    public x53 p(zt3 zt3Var, sw swVar) {
        IOException iOException = (IOException) swVar.z;
        if (!(iOException instanceof av2)) {
            return null;
        }
        int i = ((av2) iOException).z;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (zt3Var.a(1)) {
            return new x53(1, 300000L);
        }
        if (zt3Var.a(2)) {
            return new x53(2, 60000L);
        }
        return null;
    }

    public void q(fb0 fb0Var) {
        if (fb0Var == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1", "reportCannotInferVisibility"));
        }
    }

    public Object r(Uri uri, a31 a31Var) {
        return Long.valueOf(sq7.R(new BufferedReader(new InputStreamReader(a31Var)).readLine()));
    }

    public int t(int i) {
        return i == 7 ? 6 : 3;
    }

    public String toString() {
        switch (this.x) {
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return "FileSystem.SYSTEM";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.x70
    public Object x(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    public void z(File file, File file2) throws IOException {
        file.getClass();
        file2.getClass();
        l(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }

    public void g(if4 if4Var, ArrayList arrayList) {
    }
}
