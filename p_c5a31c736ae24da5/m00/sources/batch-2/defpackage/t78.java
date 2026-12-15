package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import com.bumptech.glide.load.ImageHeaderParser;
import com.github.penfeizhou.animation.gif.io.GifReader;
import com.github.penfeizhou.animation.io.Reader;
import com.razorpay.rn.RazorpayModuleImpl;
import expo.modules.clipboard.ClipboardFileProvider;
import io.sentry.a2;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class t78 {
    public static final d31 y = new d31(2);
    public static boolean z;
    public final /* synthetic */ int x;

    public /* synthetic */ t78(int i) {
        this.x = i;
    }

    public static int A(List list, InputStream inputStream, c71 c71Var) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new rw5(inputStream, c71Var);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                int iC = ((vz2) list.get(i)).c(inputStream, c71Var);
                inputStream.reset();
                if (iC != -1) {
                    return iC;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return -1;
    }

    public static yi0 B(Context context, String str) {
        yi0 yi0VarL;
        HashMap map = ClipboardFileProvider.A;
        synchronized (map) {
            try {
                yi0VarL = (yi0) map.get(str);
                if (yi0VarL == null) {
                    try {
                        try {
                            yi0VarL = L(context, str);
                            map.put(str, yi0VarL);
                        } catch (IOException e) {
                            throw new IllegalArgumentException("Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data", e);
                        }
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return yi0VarL;
    }

    public static final Bundle C(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        p70.s(dr0.j("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    public static ImageHeaderParser.ImageType E(ByteBuffer byteBuffer, List list) {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser.ImageType imageTypeA = ((vz2) list.get(i)).a(byteBuffer);
                AtomicReference atomicReference = k80.a;
                if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                    return imageTypeA;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = k80.a;
                throw th;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static ImageHeaderParser.ImageType F(List list, InputStream inputStream, c71 c71Var) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new rw5(inputStream, c71Var);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser.ImageType imageTypeE = ((vz2) list.get(i)).e(inputStream);
                inputStream.reset();
                if (imageTypeE != ImageHeaderParser.ImageType.UNKNOWN) {
                    return imageTypeE;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static tp6 G(Exception exc) {
        tp6 tp6Var = new tp6();
        exc.getClass();
        tp6Var.i(exc, null);
        return tp6Var;
    }

    public static int H(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int I(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i3 == 1) {
            return H(b, bArr[i]);
        }
        if (i3 != 2) {
            throw new AssertionError();
        }
        byte b2 = bArr[i];
        byte b3 = bArr[i + 1];
        if (b > -12 || b2 > -65 || b3 > -65) {
            return -1;
        }
        return (b3 << 16) ^ ((b2 << 8) ^ b);
    }

    public static boolean J(Reader reader) {
        try {
            m(reader instanceof GifReader ? (GifReader) reader : new GifReader(reader));
            return true;
        } catch (IOException e) {
            if (e instanceof mn2) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    public static yi0 L(Context context, String str) throws XmlPullParserException, IOException {
        File filesDir;
        yi0 yi0Var = new yi0(str);
        PackageManager packageManager = context.getPackageManager();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 128);
        if (providerInfoResolveContentProvider == null) {
            p70.s("Couldn't find meta-data for provider with authority ".concat(str));
            return null;
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(packageManager, "expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData == null) {
            p70.s("Missing expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data");
            return null;
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                return yi0Var;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                name.getClass();
                switch (name) {
                    case "files-path":
                        filesDir = context.getFilesDir();
                        break;
                    case "external-cache-path":
                        File[] externalCacheDirs = context.getExternalCacheDirs();
                        externalCacheDirs.getClass();
                        if (externalCacheDirs.length == 0) {
                            externalCacheDirs = null;
                        }
                        filesDir = externalCacheDirs == null ? null : externalCacheDirs[0];
                        break;
                    case "root-path":
                        filesDir = ClipboardFileProvider.z;
                        break;
                    case "external-path":
                        filesDir = Environment.getExternalStorageDirectory();
                        break;
                    case "cache-path":
                        filesDir = context.getCacheDir();
                        break;
                    case "external-files-path":
                        File[] externalFilesDirs = context.getExternalFilesDirs(null);
                        externalFilesDirs.getClass();
                        if (externalFilesDirs.length == 0) {
                            externalFilesDirs = null;
                        }
                        filesDir = externalFilesDirs == null ? null : externalFilesDirs[0];
                        break;
                    default:
                        filesDir = null;
                        break;
                }
                if (filesDir != null) {
                    String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, RazorpayModuleImpl.MAP_KEY_WALLET_NAME);
                    String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "path");
                    File file = ClipboardFileProvider.z;
                    String str2 = new String[]{attributeValue2}[0];
                    if (str2 != null) {
                        filesDir = new File(filesDir, str2);
                    }
                    if (attributeValue == null || TextUtils.isEmpty(attributeValue)) {
                        p70.s("Name must not be empty");
                        return null;
                    }
                    try {
                        yi0Var.b.put(attributeValue, filesDir.getCanonicalFile());
                    } catch (IOException e) {
                        throw new IllegalArgumentException(dr0.h(filesDir, "Failed to resolve canonical path for "), e);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static int N(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                i = i3;
            } else if (b < -32) {
                if (i3 >= i2) {
                    return b;
                }
                if (b < -62) {
                    return -1;
                }
                i += 2;
                if (bArr[i3] > -65) {
                    return -1;
                }
            } else if (b < -16) {
                if (i3 >= i2 - 1) {
                    return I(bArr, i3, i2);
                }
                int i4 = i + 2;
                byte b2 = bArr[i3];
                if (b2 > -65) {
                    return -1;
                }
                if (b == -32 && b2 < -96) {
                    return -1;
                }
                if (b == -19 && b2 >= -96) {
                    return -1;
                }
                i += 3;
                if (bArr[i4] > -65) {
                    return -1;
                }
            } else {
                if (i3 >= i2 - 2) {
                    return I(bArr, i3, i2);
                }
                int i5 = i + 2;
                byte b3 = bArr[i3];
                if (b3 > -65) {
                    return -1;
                }
                if ((((b3 + 112) + (b << 28)) >> 30) != 0) {
                    return -1;
                }
                int i6 = i + 3;
                if (bArr[i5] > -65) {
                    return -1;
                }
                i += 4;
                if (bArr[i6] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public static int P(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 0 : 5;
        }
        return 4;
    }

    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return to.y("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return to.y("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        p70.s(pa3.g(i2, "negative size: "));
        return null;
    }

    public static final void b(int i) {
        new Integer(i);
    }

    public static void c(long j, String str, boolean z2) {
        if (z2) {
            return;
        }
        p70.s(to.y(str, Long.valueOf(j)));
    }

    public static void d(String str, int i, int i2, boolean z2) {
        if (z2) {
            return;
        }
        p70.s(to.y(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void e(String str, int i, boolean z2) {
        if (z2) {
            return;
        }
        p70.s(to.y(str, Integer.valueOf(i)));
    }

    public static void f(String str, boolean z2) {
        if (z2) {
            return;
        }
        p70.s(str);
    }

    public static void g(boolean z2) {
        if (z2) {
            return;
        }
        a66.i();
    }

    public static void i(boolean z2, String str, long j, long j2) {
        if (z2) {
            return;
        }
        p70.s(to.y(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void j(boolean z2, String str, Object obj) {
        if (z2) {
            return;
        }
        p70.s(to.y(str, obj));
    }

    public static void k(boolean z2, String str, Object obj, Comparable comparable) {
        if (z2) {
            return;
        }
        p70.s(to.y(str, obj, comparable));
    }

    public static void l(int i, int i2) {
        String strY;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strY = to.y("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    p70.s(pa3.g(i2, "negative size: "));
                    return;
                }
                strY = to.y("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strY);
        }
    }

    public static void m(GifReader gifReader) throws mn2 {
        byte bPeek;
        if (gifReader.peek() != 71 || gifReader.peek() != 73 || gifReader.peek() != 70 || gifReader.peek() != 56 || (((bPeek = gifReader.peek()) != 55 && bPeek != 57) || gifReader.peek() != 97)) {
            throw new mn2();
        }
    }

    public static void n(l64 l64Var) {
        l64Var.getClass();
    }

    public static void o(Object obj, String str) {
        if (obj != null) {
            return;
        }
        of7.p(str);
    }

    public static void p(int i, int i2) {
        if (i < 0 || i > i2) {
            jf4.k(a(i, i2, "index"));
        }
    }

    public static void q(int i, int i2, int i3) {
        String strA;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strA = a(i, i3, "start index");
            } else {
                strA = (i2 < 0 || i2 > i3) ? a(i2, i3, "end index") : to.y("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void r(String str, boolean z2) {
        if (z2) {
            return;
        }
        a66.m(str);
    }

    public static void s(boolean z2) {
        if (z2) {
            return;
        }
        a2.f();
    }

    public static final String t(Enum r7) throws IllegalAccessException {
        Class<?> cls = r7.getClass();
        Field[] declaredFields = cls.getDeclaredFields();
        declaredFields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                arrayList.add(field);
            }
        }
        if (arrayList.isEmpty()) {
            return r7.name();
        }
        if (arrayList.size() != 1) {
            of7.g(pa3.k("Can't convert ", " to string", cls));
            return null;
        }
        Field field2 = (Field) gl0.B0(arrayList);
        field2.setAccessible(true);
        Object obj = field2.get(r7);
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            return str;
        }
        p70.s("The enum parameter has to be a string.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a */
    /* JADX WARN: Code duplicated, block: B:13:0x0030 */
    public static final cy5 w(Annotation[] annotationArr, nf2 nf2Var) {
        annotationArr.getClass();
        nf2Var.getClass();
        for (Annotation annotation : annotationArr) {
            if (t73.d(by5.a(yh7.q(yh7.m(annotation))).a(), nf2Var)) {
                if (annotation != null) {
                    return new cy5(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new cy5(annotation);
        }
        return null;
    }

    public static final ArrayList x(Annotation[] annotationArr) {
        annotationArr.getClass();
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new cy5(annotation));
        }
        return arrayList;
    }

    public static final ArrayList z(nh3 nh3Var) {
        nh3Var.getClass();
        gz5 gz5Var = ((rh3) ((uh3) nh3Var).z.getValue()).m;
        wj3 wj3Var = rh3.o[13];
        Object objInvoke = gz5Var.invoke();
        objInvoke.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Collection) objInvoke) {
            mh3 mh3Var = (mh3) obj;
            if (!(mh3Var.r().U() != null) && (mh3Var instanceof oj3)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public j7 D(xf2 xf2Var, Object obj) {
        return null;
    }

    public abstract Rect K();

    public abstract Object M(int i, Intent intent);

    public abstract Object O(cj2 cj2Var, rt0 rt0Var);

    public String toString() {
        switch (this.x) {
            case 8:
                return v().toString();
            default:
                return super.toString();
        }
    }

    public abstract Intent u(xf2 xf2Var, Object obj);

    public abstract Object v();

    public abstract String y();
}
