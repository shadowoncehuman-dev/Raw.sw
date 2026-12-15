package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import expo.modules.updates.reloadscreen.ImageResizeMode;
import expo.modules.updates.reloadscreen.ReloadScreenImageSource;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import expo.modules.updates.reloadscreen.SpinnerOptions;
import expo.modules.updates.reloadscreen.SpinnerSize;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class vv {
    public static ExecutorService a;
    public static final s50 b = new s50();
    public static final to4 c = new to4(21);
    public static final Object d = new Object();
    public static i08 e;
    public static final /* synthetic */ int f = 0;

    public static final void A(sc3 sc3Var, pj6 pj6Var) {
        pj6Var.getClass();
        sc3Var.getClass();
        t73.d(pj6Var.k(), w17.r);
    }

    public static vi4 B(vi4 vi4Var, String str, String str2, int i) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if (!vi4Var.y) {
            String strC = vi4Var.c();
            if (u17.h0(strC, str, false) && strC.length() != str.length() && ('a' > (cCharAt = strC.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return vi4.e(str2.concat(m17.z0(strC, str)));
                }
                if (!z) {
                    return vi4Var;
                }
                String strZ0 = m17.z0(strC, str);
                if (strZ0.length() != 0 && u53.u(0, strZ0)) {
                    if (strZ0.length() != 1 && u53.u(1, strZ0)) {
                        Iterator it = new l63(0, strZ0.length() - 1, 1).iterator();
                        do {
                            k63 k63Var = (k63) it;
                            if (!k63Var.z) {
                                next = null;
                                break;
                            }
                            next = k63Var.next();
                        } while (u53.u(((Number) next).intValue(), strZ0));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            strZ0 = u53.G(strZ0.substring(0, iIntValue)).concat(strZ0.substring(iIntValue));
                        } else {
                            strZ0 = u53.G(strZ0);
                        }
                    } else if (strZ0.length() != 0 && 'A' <= (cCharAt2 = strZ0.charAt(0)) && cCharAt2 < '[') {
                        strZ0 = Character.toLowerCase(cCharAt2) + strZ0.substring(1);
                    }
                }
                if (vi4.f(strZ0)) {
                    return vi4.e(strZ0);
                }
            }
        }
        return null;
    }

    public static final void C(double[] dArr) {
        dArr.getClass();
        dArr[14] = 0.0d;
        dArr[13] = 0.0d;
        dArr[12] = 0.0d;
        dArr[11] = 0.0d;
        dArr[9] = 0.0d;
        dArr[8] = 0.0d;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[4] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[15] = 1.0d;
        dArr[10] = 1.0d;
        dArr[5] = 1.0d;
        dArr[0] = 1.0d;
    }

    public static ArrayList D(ByteBuffer byteBuffer) {
        int iRemaining;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b2 = byteBufferAsReadOnlyBuffer.get();
                int i = (b2 >> 3) & 15;
                if (((b2 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                if (((b2 >> 1) & 1) != 0) {
                    iRemaining = 0;
                    for (int i2 = 0; i2 < 8; i2++) {
                        byte b3 = byteBufferAsReadOnlyBuffer.get();
                        iRemaining |= (b3 & 127) << (i2 * 7);
                        if ((b3 & 128) == 0) {
                            break;
                        }
                    }
                } else {
                    iRemaining = byteBufferAsReadOnlyBuffer.remaining();
                }
                if (byteBufferAsReadOnlyBuffer.position() + iRemaining > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                arrayList.add(new nv4(byteBufferDuplicate, i));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iRemaining);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    public static ComponentName E(Context context, Intent intent) {
        synchronized (d) {
            try {
                e(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    e.a();
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean F(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i = 0; i < bArr2.length; i++) {
                if (bArr[i] == bArr2[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public static ji7 G(List list, hi7 hi7Var, f51 f51Var, ArrayList arrayList) {
        if (hi7Var == null) {
            a(1);
            throw null;
        }
        if (f51Var == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        ji7 ji7VarH = H(list, hi7Var, f51Var, arrayList, null);
        if (ji7VarH != null) {
            return ji7VarH;
        }
        p70.g("Substitution failed");
        return null;
    }

    public static ji7 H(List list, hi7 hi7Var, f51 f51Var, List list2, boolean[] zArr) {
        if (hi7Var == null) {
            a(6);
            throw null;
        }
        if (f51Var == null) {
            a(7);
            throw null;
        }
        if (list2 == null) {
            a(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            ai7 ai7Var = (ai7) it.next();
            bi7 bi7VarL1 = bi7.l1(f51Var, ai7Var.getAnnotations(), ai7Var.v(), ai7Var.C(), ai7Var.getName(), i, ai7Var.R());
            map.put(ai7Var.o(), new xy6(bi7VarL1.Z()));
            map2.put(ai7Var, bi7VarL1);
            list2.add(bi7VarL1);
            i++;
        }
        yy6 yy6Var = new yy6(1, map);
        ji7 ji7VarE = ji7.e(hi7Var, yy6Var);
        ji7 ji7VarE2 = ji7.e(new jd0(hi7Var, 1), yy6Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ai7 ai7Var2 = (ai7) it2.next();
            bi7 bi7Var = (bi7) map2.get(ai7Var2);
            for (vn3 vn3Var : ai7Var2.getUpperBounds()) {
                li0 li0VarA = vn3Var.L().a();
                vn3 vn3VarH = (((li0VarA instanceof ai7) && ml6.y((ai7) li0VarA, null, 6)) ? ji7VarE : ji7VarE2).h(vn3Var, fs7.B);
                if (vn3VarH == null) {
                    return null;
                }
                if (vn3VarH != vn3Var && zArr != null) {
                    zArr[0] = true;
                }
                if (bi7Var.J) {
                    a66.m("Type parameter descriptor is already initialized: ".concat(bi7Var.n1()));
                    return null;
                }
                if (!a51.n(vn3VarH)) {
                    bi7Var.I.add(vn3VarH);
                }
            }
            if (bi7Var.J) {
                a66.m("Type parameter descriptor is already initialized: ".concat(bi7Var.n1()));
                return null;
            }
            bi7Var.J = true;
        }
        return ji7VarE;
    }

    public static final String I(int i) {
        if (i == 0) {
            return "0";
        }
        char[] cArr = to.b;
        int i2 = 0;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        g07.d(i2, 8, 8);
        return new String(cArr2, i2, 8 - i2);
    }

    public static n4 J(et3 et3Var, kk2 kk2Var) {
        n4 n4Var = new n4();
        et3Var.getClass();
        n4Var.E = et3Var;
        n4Var.F = kk2Var;
        et3Var.h(n4Var, zh1.x);
        return n4Var;
    }

    public static void L(double[] dArr, double[] dArr2, double d2) {
        dArr[0] = (dArr2[0] * d2) + (dArr[0] * 1.0d);
        dArr[1] = (dArr2[1] * d2) + (dArr[1] * 1.0d);
        dArr[2] = (d2 * dArr2[2]) + (1.0d * dArr[2]);
    }

    public static final double M(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        return (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
    }

    public static final double N(double[] dArr) {
        dArr.getClass();
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = (d3 * d3) + (d2 * d2);
        double d5 = dArr[2];
        return Math.sqrt((d5 * d5) + d4);
    }

    public static void O(double d2, double[] dArr) {
        double d3 = 1.0d / d2;
        dArr[0] = dArr[0] * d3;
        dArr[1] = dArr[1] * d3;
        dArr[2] = dArr[2] * d3;
    }

    public static Color P(float f2, float f3, float f4, float f5) {
        if (Build.VERSION.SDK_INT >= 26) {
            Color colorH = yx.h(f2, f3, f4, f5);
            colorH.getClass();
            return colorH;
        }
        float fG = j93.g(f2, 0.0f, 1.0f);
        float fG2 = j93.g(f3, 0.0f, 1.0f);
        float fG3 = j93.g(f4, 0.0f, 1.0f);
        Color.argb((int) ((j93.g(f5, 0.0f, 1.0f) * 255.0f) + 0.5f), (int) ((fG * 255.0f) + 0.5f), (int) ((fG2 * 255.0f) + 0.5f), (int) ((255.0f * fG3) + 0.5f));
        return new pl0(fG, fG2, fG3);
    }

    public static Color Q(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            Color colorI = yx.i(i);
            colorI.getClass();
            return colorI;
        }
        float fRed = Color.red(i) / 255.0f;
        float fGreen = Color.green(i) / 255.0f;
        float fBlue = Color.blue(i) / 255.0f;
        Color.alpha(i);
        return new pl0(fRed, fGreen, fBlue);
    }

    public static String R(el8 el8Var) {
        StringBuilder sb = new StringBuilder(el8Var.c());
        for (int i = 0; i < el8Var.c(); i++) {
            byte bA = el8Var.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case ma5.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ void a(int i) {
        String str = i != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 4 ? 3 : 2];
        switch (i) {
            case 1:
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "originalSubstitution";
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "newContainingDeclaration";
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "result";
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static final x43 b(ek3 ek3Var, String str) {
        return new x43(str, new y43(ek3Var));
    }

    public static void c(Appendable appendable, Object obj, Function1 function1) throws IOException {
        appendable.getClass();
        if (function1 != null) {
            appendable.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    public static final Bundle d(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.x;
            Object obj = pair.y;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        c82.g(34, componentType.getCanonicalName(), " for key \"", str, "Illegal value array type ");
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    c82.g(34, obj.getClass().getCanonicalName(), " for key \"", str, "Illegal value type ");
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static void e(Context context) {
        if (e == null) {
            i08 i08Var = new i08(context);
            e = i08Var;
            synchronized (i08Var.a) {
                i08Var.g = true;
            }
        }
    }

    public static final void f(int i, String str) {
        if (str.charAt(i) == '-') {
            return;
        }
        StringBuilder sbL = d37.l("Expected '-' (hyphen) at index ", i, ", but was '");
        sbL.append(str.charAt(i));
        sbL.append('\'');
        throw new IllegalArgumentException(sbL.toString().toString());
    }

    public static final void g(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbL = bv0.l(j, "size=", " offset=");
            sbL.append(j2);
            sbL.append(" byteCount=");
            sbL.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbL.toString());
        }
    }

    public static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static void i(Intent intent) {
        synchronized (d) {
            try {
                if (e != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    e.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] j(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static void k(sw1 sw1Var, tw1 tw1Var, int i) {
        byte[] bArr = new byte[8192];
        while (i > 0) {
            int iMin = Math.min(i, 8192);
            int i2 = sw1Var.read(bArr, 0, iMin);
            if (i2 != iMin) {
                c82.l("Failed to copy the given amount of bytes from the inputstream to the output stream.");
                return;
            } else {
                i -= i2;
                tw1Var.write(bArr, 0, i2);
            }
        }
    }

    public static void l(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static final void m(double[] dArr, r34 r34Var) {
        dArr.getClass();
        r34Var.getClass();
        sn2.a(dArr.length == 16);
        double[] dArr2 = r34Var.a;
        double[] dArr3 = r34Var.b;
        double[] dArr4 = r34Var.c;
        double[] dArr5 = r34Var.d;
        double[] dArr6 = r34Var.e;
        if (x(dArr[15])) {
            return;
        }
        double[] dArr7 = new double[16];
        double[] dArr8 = new double[16];
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = (i * 4) + i2;
                double d2 = dArr[i3] / dArr[15];
                dArr7[i3] = d2;
                if (i2 == 3) {
                    d2 = 0.0d;
                }
                dArr8[i3] = d2;
            }
        }
        dArr8[15] = 1.0d;
        if (x(n(dArr8))) {
            return;
        }
        if (x(dArr7[3]) && x(dArr7[7]) && x(dArr7[11])) {
            dArr2[0] = 0.0d;
            dArr2[1] = 0.0d;
            dArr2[2] = 0.0d;
            dArr2[3] = 1.0d;
        } else {
            double[] dArr9 = {dArr7[3], dArr7[7], dArr7[11], dArr7[15]};
            double dN = n(dArr8);
            if (!x(dN)) {
                double d3 = dArr8[0];
                double d4 = dArr8[1];
                double d5 = dArr8[2];
                double d6 = dArr8[3];
                double d7 = dArr8[4];
                double d8 = dArr8[5];
                double d9 = dArr8[6];
                double d10 = dArr8[7];
                double d11 = dArr8[8];
                double d12 = dArr8[9];
                double d13 = dArr8[10];
                double d14 = dArr8[11];
                double d15 = dArr8[12];
                double d16 = dArr8[13];
                double d17 = dArr8[14];
                double d18 = dArr8[15];
                double d19 = d9 * d14;
                double d20 = d10 * d13;
                double d21 = d10 * d12;
                double d22 = d8 * d14;
                double d23 = d9 * d12;
                double d24 = d8 * d13;
                double d25 = ((d24 * d18) + ((((d21 * d17) + ((d19 * d16) - (d20 * d16))) - (d22 * d17)) - (d23 * d18))) / dN;
                double d26 = d6 * d13;
                double d27 = d5 * d14;
                double d28 = d6 * d12;
                double d29 = d4 * d14;
                double d30 = d5 * d12;
                double d31 = (d30 * d18) + (d29 * d17) + (((d26 * d16) - (d27 * d16)) - (d28 * d17));
                double d32 = d4 * d13;
                double d33 = d5 * d10;
                double d34 = d6 * d9;
                double d35 = d6 * d8;
                double d36 = d4 * d10;
                double d37 = d5 * d8;
                double d38 = d4 * d9;
                double d39 = ((d38 * d18) + ((((d35 * d17) + ((d33 * d16) - (d34 * d16))) - (d36 * d17)) - (d37 * d18))) / dN;
                double d40 = (((d37 * d14) + ((d36 * d13) + (((d34 * d12) - (d33 * d12)) - (d35 * d13)))) - (d38 * d14)) / dN;
                double d41 = (d20 * d15) - (d19 * d15);
                double d42 = d10 * d11;
                double d43 = d7 * d14;
                double d44 = (d43 * d17) + (d41 - (d42 * d17));
                double d45 = d9 * d11;
                double d46 = (d45 * d18) + d44;
                double d47 = d7 * d13;
                double d48 = (d27 * d15) - (d26 * d15);
                double d49 = d6 * d11;
                double d50 = (d49 * d17) + d48;
                double d51 = d3 * d14;
                double d52 = d5 * d11;
                double d53 = d3 * d13;
                double d54 = ((d53 * d18) + ((d50 - (d51 * d17)) - (d52 * d18))) / dN;
                double d55 = d6 * d7;
                double d56 = d10 * d3;
                double d57 = d5 * d7;
                double d58 = d9 * d3;
                double d59 = (((d57 * d18) + ((d56 * d17) + (((d34 * d15) - (d33 * d15)) - (d55 * d17)))) - (d58 * d18)) / dN;
                double d60 = ((d58 * d14) + ((((d55 * d13) + ((d33 * d11) - (d34 * d11))) - (d56 * d13)) - (d57 * d14))) / dN;
                double d61 = ((d42 * d16) + ((d22 * d15) - (d21 * d15))) - (d43 * d16);
                double d62 = d8 * d11;
                double d63 = d7 * d12;
                double d64 = ((d63 * d18) + (d61 - (d62 * d18))) / dN;
                double d65 = d4 * d11;
                double d66 = (d65 * d18) + (d51 * d16) + (((d28 * d15) - (d29 * d15)) - (d49 * d16));
                double d67 = d3 * d12;
                double d68 = d4 * d7;
                double d69 = d3 * d8;
                dArr8 = new double[]{d25, (d31 - (d32 * d18)) / dN, d39, d40, (d46 - (d47 * d18)) / dN, d54, d59, d60, d64, (d66 - (d67 * d18)) / dN, ((d18 * d69) + ((((d55 * d16) + ((d36 * d15) - (d35 * d15))) - (d56 * d16)) - (d68 * d18))) / dN, (((d68 * d14) + ((d56 * d12) + (((d35 * d11) - (d36 * d11)) - (d55 * d12)))) - (d14 * d69)) / dN, (((d62 * d17) + ((d47 * d16) + (((d23 * d15) - (d24 * d15)) - (d45 * d16)))) - (d63 * d17)) / dN, ((d67 * d17) + ((((d52 * d16) + ((d32 * d15) - (d30 * d15))) - (d53 * d16)) - (d65 * d17))) / dN, (((d68 * d17) + ((d16 * d58) + (((d37 * d15) - (d15 * d38)) - (d57 * d16)))) - (d17 * d69)) / dN, ((d69 * d13) + ((((d57 * d12) + ((d38 * d11) - (d37 * d11))) - (d58 * d12)) - (d68 * d13))) / dN};
            }
            double[] dArr10 = {dArr8[0], dArr8[4], dArr8[8], dArr8[12], dArr8[1], dArr8[5], dArr8[9], dArr8[13], dArr8[2], dArr8[6], dArr8[10], dArr8[14], dArr8[3], dArr8[7], dArr8[11], dArr8[15]};
            double d70 = dArr9[0];
            double d71 = dArr9[1];
            double d72 = dArr9[2];
            double d73 = dArr9[3];
            dArr2[0] = (dArr10[12] * d73) + (dArr10[8] * d72) + (dArr10[4] * d71) + (dArr10[0] * d70);
            dArr2[1] = (dArr10[13] * d73) + (dArr10[9] * d72) + (dArr10[5] * d71) + (dArr10[1] * d70);
            dArr2[2] = (dArr10[14] * d73) + (dArr10[10] * d72) + (dArr10[6] * d71) + (dArr10[2] * d70);
            dArr2[3] = (d73 * dArr10[15]) + (d72 * dArr10[11]) + (d71 * dArr10[7]) + (d70 * dArr10[3]);
        }
        dArr5[0] = dArr7[12];
        dArr5[1] = dArr7[13];
        dArr5[2] = dArr7[14];
        double[][] dArr11 = new double[3][];
        for (int i4 = 0; i4 < 3; i4++) {
            dArr11[i4] = new double[3];
        }
        for (int i5 = 0; i5 < 3; i5++) {
            double[] dArr12 = dArr11[i5];
            int i6 = i5 * 4;
            dArr12[0] = dArr7[i6];
            dArr12[1] = dArr7[i6 + 1];
            dArr12[2] = dArr7[i6 + 2];
        }
        double dN2 = N(dArr11[0]);
        dArr3[0] = dN2;
        O(dN2, dArr11[0]);
        double dM = M(dArr11[0], dArr11[1]);
        dArr4[0] = dM;
        L(dArr11[1], dArr11[0], -dM);
        double dN3 = N(dArr11[1]);
        dArr3[1] = dN3;
        O(dN3, dArr11[1]);
        dArr4[0] = dArr4[0] / dN3;
        double dM2 = M(dArr11[0], dArr11[2]);
        dArr4[1] = dM2;
        L(dArr11[2], dArr11[0], -dM2);
        double dM3 = M(dArr11[1], dArr11[2]);
        dArr4[2] = dM3;
        L(dArr11[2], dArr11[1], -dM3);
        double dN4 = N(dArr11[2]);
        dArr3[2] = dN4;
        O(dN4, dArr11[2]);
        dArr4[1] = dArr4[1] / dN4;
        dArr4[2] = dArr4[2] / dN4;
        double[] dArr13 = dArr11[1];
        double[] dArr14 = dArr11[2];
        dArr13.getClass();
        dArr14.getClass();
        double d74 = dArr13[1];
        double d75 = dArr14[2];
        double d76 = dArr13[2];
        double d77 = dArr14[1];
        double d78 = dArr14[0];
        double d79 = dArr13[0];
        if (M(dArr11[0], new double[]{(d74 * d75) - (d76 * d77), (d76 * d78) - (d75 * d79), (d79 * d77) - (d74 * d78)}) < 0.0d) {
            for (int i7 = 0; i7 < 3; i7++) {
                dArr3[i7] = dArr3[i7] * (-1.0d);
                double[] dArr15 = dArr11[i7];
                dArr15[0] = dArr15[0] * (-1.0d);
                dArr15[1] = dArr15[1] * (-1.0d);
                dArr15[2] = dArr15[2] * (-1.0d);
            }
        }
        double[] dArr16 = dArr11[2];
        dArr6[0] = Math.round((-Math.atan2(dArr16[1], dArr16[2])) * 57.29577951308232d * 1000.0d) * 0.001d;
        double[] dArr17 = dArr11[2];
        double d80 = -dArr17[0];
        double d81 = dArr17[1];
        double d82 = dArr17[2];
        dArr6[1] = Math.round((-Math.atan2(d80, Math.sqrt((d82 * d82) + (d81 * d81)))) * 57.29577951308232d * 1000.0d) * 0.001d;
        dArr6[2] = Math.round((-Math.atan2(dArr11[1][0], dArr11[0][0])) * 57.29577951308232d * 1000.0d) * 0.001d;
    }

    public static final double n(double[] dArr) {
        double d2 = dArr[0];
        double d3 = dArr[1];
        double d4 = dArr[2];
        double d5 = dArr[3];
        double d6 = dArr[4];
        double d7 = dArr[5];
        double d8 = dArr[6];
        double d9 = dArr[7];
        double d10 = dArr[8];
        double d11 = dArr[9];
        double d12 = dArr[10];
        double d13 = dArr[11];
        double d14 = dArr[12];
        double d15 = dArr[13];
        double d16 = dArr[14];
        double d17 = dArr[15];
        double d18 = d5 * d8;
        double d19 = d4 * d9;
        double d20 = d5 * d7;
        double d21 = d3 * d9;
        double d22 = (d21 * d12 * d14) + ((((d18 * d11) * d14) - ((d19 * d11) * d14)) - ((d20 * d12) * d14));
        double d23 = d4 * d7;
        double d24 = (d23 * d13 * d14) + d22;
        double d25 = d3 * d8;
        double d26 = d5 * d6;
        double d27 = d9 * d2;
        double d28 = d4 * d6;
        double d29 = ((((d26 * d12) * d15) + (((d19 * d10) * d15) + ((d24 - ((d25 * d13) * d14)) - ((d18 * d10) * d15)))) - ((d27 * d12) * d15)) - ((d28 * d13) * d15);
        double d30 = d8 * d2;
        double d31 = d27 * d11 * d16;
        double d32 = d3 * d6;
        double d33 = d2 * d7;
        double d34 = d25 * d10 * d17;
        double d35 = d28 * d11 * d17;
        return (d33 * d12 * d17) + (((d35 + (d34 + (((((d32 * d13) * d16) + (d31 + (((((d20 * d10) * d16) + (((d30 * d13) * d15) + d29)) - ((d21 * d10) * d16)) - ((d26 * d11) * d16)))) - ((d13 * d33) * d16)) - ((d23 * d10) * d17)))) - ((d30 * d11) * d17)) - ((d32 * d12) * d17));
    }

    public static rc o(cd cdVar, nf2 nf2Var) {
        Object next;
        nf2Var.getClass();
        Iterator it = cdVar.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (t73.d(((rc) next).f(), nf2Var)) {
                return (rc) next;
            }
        }
        next = null;
        return (rc) next;
    }

    public static final void p(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = es2.a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    public static u06 q(ReloadScreenOptions reloadScreenOptions) {
        String backgroundColor;
        ImageResizeMode imageResizeMode;
        String color;
        SpinnerSize size;
        SpinnerOptions spinner;
        SpinnerOptions spinner2;
        SpinnerOptions spinner3;
        Boolean enabled;
        Boolean fade;
        Boolean imageFullScreen;
        boolean zBooleanValue = true;
        boolean z = (reloadScreenOptions != null ? reloadScreenOptions.getImage() : null) != null;
        if (reloadScreenOptions == null || (backgroundColor = reloadScreenOptions.getBackgroundColor()) == null) {
            backgroundColor = "#ffffff";
        }
        int color2 = Color.parseColor(backgroundColor);
        ReloadScreenImageSource image = reloadScreenOptions != null ? reloadScreenOptions.getImage() : null;
        if (reloadScreenOptions == null || (imageResizeMode = reloadScreenOptions.getImageResizeMode()) == null) {
            imageResizeMode = ImageResizeMode.CONTAIN;
        }
        ImageResizeMode imageResizeMode2 = imageResizeMode;
        boolean zBooleanValue2 = (reloadScreenOptions == null || (imageFullScreen = reloadScreenOptions.getImageFullScreen()) == null) ? false : imageFullScreen.booleanValue();
        boolean zBooleanValue3 = (reloadScreenOptions == null || (fade = reloadScreenOptions.getFade()) == null) ? false : fade.booleanValue();
        if (reloadScreenOptions != null && (spinner3 = reloadScreenOptions.getSpinner()) != null && (enabled = spinner3.getEnabled()) != null) {
            zBooleanValue = enabled.booleanValue();
        } else if (z) {
            zBooleanValue = false;
        }
        if (reloadScreenOptions == null || (spinner2 = reloadScreenOptions.getSpinner()) == null || (color = spinner2.getColor()) == null) {
            color = "#007aff";
        }
        int color3 = Color.parseColor(color);
        if (reloadScreenOptions == null || (spinner = reloadScreenOptions.getSpinner()) == null || (size = spinner.getSize()) == null) {
            size = SpinnerSize.MEDIUM;
        }
        return new u06(color2, image, imageResizeMode2, zBooleanValue2, zBooleanValue3, new pu6(zBooleanValue, color3, size));
    }

    public static synchronized Executor r() {
        try {
            if (a == null) {
                String str = sq7.a;
                a = Executors.newSingleThreadExecutor(new ap0("ExoPlayer:BackgroundExecutor", 1));
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static Object s(Future future) {
        Object obj;
        if (!future.isDone()) {
            a66.m(to.y("Future was expected to be done: %s", new Object[]{future}));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final int t(pj6 pj6Var, sc3 sc3Var, String str) {
        pj6Var.getClass();
        sc3Var.getClass();
        str.getClass();
        A(sc3Var, pj6Var);
        int iC = pj6Var.c(str);
        if (iC != -3 || !sc3Var.a.f) {
            return iC;
        }
        xe1 xe1Var = sc3Var.c;
        kh khVar = new kh(pj6Var, 7, sc3Var);
        xe1Var.getClass();
        ConcurrentHashMap concurrentHashMap = xe1Var.a;
        Map map = (Map) concurrentHashMap.get(pj6Var);
        to4 to4Var = c;
        Object obj = map != null ? map.get(to4Var) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = khVar.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(pj6Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(pj6Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(to4Var, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static boolean u(cd cdVar, nf2 nf2Var) {
        nf2Var.getClass();
        return cdVar.w(nf2Var) != null;
    }

    public static final boolean v(sc3 sc3Var, pj6 pj6Var) {
        pj6Var.getClass();
        sc3Var.getClass();
        if (sc3Var.a.a) {
            return true;
        }
        List annotations = pj6Var.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof xd3) {
                return true;
            }
        }
        return false;
    }

    public static u23 w(Object obj) {
        return obj == null ? u23.y : new u23(obj);
    }

    public static boolean x(double d2) {
        return d2 > -1.0E-5d && d2 < 1.0E-5d;
    }

    public static boolean y(rn7 rn7Var, JSONObject jSONObject) throws Exception {
        JSONObject jSONObject2;
        rn7Var.getClass();
        if (jSONObject != null) {
            JSONObject jSONObject3 = rn7Var.e;
            if (jSONObject3.has("releaseId")) {
                throw new Exception("Legacy manifests are no longer supported");
            }
            JSONObject jSONObject4 = (JSONObject) ((ko8) (jSONObject3.has("metadata") ? new yp1(10, jSONObject3) : new yp1(10, jSONObject3))).y;
            if (!jSONObject4.has("metadata")) {
                jSONObject2 = null;
            } else if (JSONObject.class.equals(String.class)) {
                Object string = jSONObject4.getString("metadata");
                if (string == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return false;
                }
                jSONObject2 = (JSONObject) string;
            } else if (JSONObject.class.equals(Double.class)) {
                jSONObject2 = (JSONObject) Double.valueOf(jSONObject4.getDouble("metadata"));
            } else if (JSONObject.class.equals(Integer.class)) {
                jSONObject2 = (JSONObject) Integer.valueOf(jSONObject4.getInt("metadata"));
            } else if (JSONObject.class.equals(Long.class)) {
                jSONObject2 = (JSONObject) Long.valueOf(jSONObject4.getLong("metadata"));
            } else if (JSONObject.class.equals(Boolean.class)) {
                jSONObject2 = (JSONObject) Boolean.valueOf(jSONObject4.getBoolean("metadata"));
            } else if (JSONObject.class.equals(JSONArray.class)) {
                Object jSONArray = jSONObject4.getJSONArray("metadata");
                if (jSONArray == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return false;
                }
                jSONObject2 = (JSONObject) jSONArray;
            } else if (JSONObject.class.equals(JSONObject.class)) {
                jSONObject2 = jSONObject4.getJSONObject("metadata");
                if (jSONObject2 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return false;
                }
            } else {
                Object obj = jSONObject4.get("metadata");
                if (obj == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return false;
                }
                jSONObject2 = (JSONObject) obj;
            }
            if (jSONObject2 != null) {
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        next.getClass();
                        String lowerCase = next.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        jSONObject5.put(lowerCase, jSONObject2.get(next));
                    }
                    Iterator<String> itKeys2 = jSONObject.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        if (jSONObject5.has(next2) && !t73.d(jSONObject.get(next2), jSONObject5.get(next2))) {
                            return false;
                        }
                    }
                } catch (Exception e2) {
                    Log.e("vv", "Error filtering manifest using server data", e2);
                    return true;
                }
            }
        }
        return true;
    }

    public static final void z(double[] dArr, double[] dArr2, double[] dArr3) {
        dArr.getClass();
        dArr2.getClass();
        double d2 = dArr2[0];
        double d3 = dArr2[1];
        double d4 = dArr2[2];
        double d5 = dArr2[3];
        double d6 = dArr2[4];
        double d7 = dArr2[5];
        double d8 = dArr2[6];
        double d9 = dArr2[7];
        double d10 = dArr2[8];
        double d11 = dArr2[9];
        double d12 = dArr2[10];
        double d13 = dArr2[11];
        double d14 = dArr2[12];
        double d15 = dArr2[13];
        double d16 = dArr2[14];
        double d17 = dArr2[15];
        double d18 = dArr3[0];
        double d19 = dArr3[1];
        double d20 = dArr3[2];
        double d21 = dArr3[3];
        dArr[0] = (d21 * d14) + (d20 * d10) + (d19 * d6) + (d18 * d2);
        dArr[1] = (d21 * d15) + (d20 * d11) + (d19 * d7) + (d18 * d3);
        dArr[2] = (d21 * d16) + (d20 * d12) + (d19 * d8) + (d18 * d4);
        double d22 = d20 * d13;
        double d23 = d21 * d17;
        dArr[3] = d23 + d22 + (d19 * d9) + (d18 * d5);
        double d24 = dArr3[4];
        double d25 = dArr3[5];
        double d26 = dArr3[6];
        double d27 = dArr3[7];
        dArr[4] = (d27 * d14) + (d26 * d10) + (d25 * d6) + (d24 * d2);
        dArr[5] = (d27 * d15) + (d26 * d11) + (d25 * d7) + (d24 * d3);
        dArr[6] = (d27 * d16) + (d26 * d12) + (d25 * d8) + (d24 * d4);
        double d28 = d26 * d13;
        double d29 = d27 * d17;
        dArr[7] = d29 + d28 + (d25 * d9) + (d24 * d5);
        double d30 = dArr3[8];
        double d31 = dArr3[9];
        double d32 = dArr3[10];
        double d33 = dArr3[11];
        dArr[8] = (d33 * d14) + (d32 * d10) + (d31 * d6) + (d30 * d2);
        dArr[9] = (d33 * d15) + (d32 * d11) + (d31 * d7) + (d30 * d3);
        dArr[10] = (d33 * d16) + (d32 * d12) + (d31 * d8) + (d30 * d4);
        double d34 = d32 * d13;
        double d35 = d33 * d17;
        dArr[11] = d35 + d34 + (d31 * d9) + (d30 * d5);
        double d36 = dArr3[12];
        double d37 = dArr3[13];
        double d38 = dArr3[14];
        double d39 = dArr3[15];
        double d40 = d10 * d38;
        double d41 = d14 * d39;
        dArr[12] = d41 + d40 + (d6 * d37) + (d2 * d36);
        double d42 = d11 * d38;
        double d43 = d15 * d39;
        dArr[13] = d43 + d42 + (d7 * d37) + (d3 * d36);
        double d44 = d12 * d38;
        double d45 = d16 * d39;
        dArr[14] = d45 + d44 + (d8 * d37) + (d4 * d36);
        double d46 = d38 * d13;
        double d47 = d39 * d17;
        dArr[15] = d47 + d46 + (d37 * d9) + (d36 * d5);
    }

    public abstract u56 K(ch7 ch7Var, zn3 zn3Var);
}
