package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.media3.ui.PlayerView;
import androidx.media3.ui.SubtitleView;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.github.penfeizhou.animation.io.Reader;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class q40 {
    public static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final Object c = new Object();

    public static xw A(n18 n18Var) {
        xw bp1Var;
        int iPosition = n18Var.position();
        int iA = n18Var.a();
        int iC = n18Var.c();
        if (ir7.f == iA) {
            bp1Var = new ir7();
        } else if (l.e == iA) {
            bp1Var = new l();
        } else if (m.j == iA) {
            bp1Var = new m();
        } else if (k.c == iA) {
            bp1Var = new k();
        } else if (gr7.c == iA) {
            bp1Var = new gr7();
        } else if (hr7.c == iA) {
            bp1Var = new hr7();
        } else if (uv2.c == iA) {
            bp1Var = new uv2();
        } else if (a78.c == iA) {
            bp1Var = new a78();
        } else {
            bp1Var = bp1.c == iA ? new bp1() : new xw();
        }
        bp1Var.a = iC;
        bp1Var.b = iPosition;
        int iAvailable = n18Var.available();
        bp1Var.b(n18Var);
        int iAvailable2 = iAvailable - n18Var.available();
        int i = bp1Var.a;
        int i2 = i + (i & 1);
        if (iAvailable2 > i2) {
            c82.l("Out of chunk area");
            return null;
        }
        if (iAvailable2 < i2) {
            n18Var.skip(i2 - iAvailable2);
        }
        return bp1Var;
    }

    public static final Object B(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static int C(Context context, int i) {
        context.getClass();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue.data;
        }
        Log.w("ColorUtils", "[RNScreens] Failed to resolve color attribute. Falling back to 0.");
        return 0;
    }

    public static um D(File file) {
        file.getClass();
        return new um(new FileOutputStream(file, false), 1, new nb7());
    }

    public static final vm E(InputStream inputStream) {
        inputStream.getClass();
        return new vm(inputStream, new nb7());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final void F(Throwable th, rt0 rt0Var) {
        jn3 jn3Var;
        if (rt0Var instanceof jn3) {
            jn3Var = (jn3) rt0Var;
            int i = jn3Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jn3Var.y = i - Integer.MIN_VALUE;
            } else {
                jn3Var = new jn3(rt0Var);
            }
        } else {
            jn3Var = new jn3(rt0Var);
        }
        Object obj = jn3Var.x;
        int i2 = jn3Var.y;
        if (i2 == 0) {
            tn2.C(obj);
            jn3Var.y = 1;
            xj1.a.dispatch(jn3Var.getContext(), new jl2(jn3Var, 12, th));
        } else if (i2 != 1) {
            a66.m("call to 'resume' before 'invoke' with coroutine");
        } else {
            tn2.C(obj);
            throw new pn3();
        }
    }

    public static byte[] G(o80 o80Var) throws IOException {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i = 0;
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i2 = 0;
            while (i2 < iMin2) {
                int i3 = o80Var.read(bArr, i2, iMin2 - i2);
                if (i3 == -1) {
                    return h(arrayDeque, i);
                }
                i2 += i3;
                i += i3;
            }
            long j = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            if (j > 2147483647L) {
                iMin = Integer.MAX_VALUE;
            } else {
                iMin = j < -2147483648L ? Integer.MIN_VALUE : (int) j;
            }
        }
        if (o80Var.read() == -1) {
            return h(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static final em5 H(hz4 hz4Var) {
        hz4Var.getClass();
        if (!(hz4Var instanceof fz4)) {
            if (hz4Var.equals(gz4.a)) {
                return dm5.a;
            }
            c82.b();
            return null;
        }
        if (!(hz4Var instanceof ez4)) {
            fz4 fz4Var = (fz4) hz4Var;
            return new cm5((Class) fz4Var.a.x, fz4Var.b, fz4Var.c);
        }
        ez4 ez4Var = (ez4) hz4Var;
        Class cls = (Class) ((fz4) ez4Var).a.x;
        boolean z = ((fz4) ez4Var).b;
        zy4 zy4Var = ((fz4) ez4Var).c;
        List list = ez4Var.d;
        ArrayList arrayList = new ArrayList(il0.j0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(H((hz4) it.next()));
        }
        return new bm5(cls, z, zy4Var, arrayList);
    }

    public static void I(String str, String str2) {
        synchronized (c) {
            Log.w(str, b(str2, null));
        }
    }

    public static void J(String str, String str2, Throwable th) {
        synchronized (c) {
            Log.w(str, b(str2, th));
        }
    }

    public static void K(int i, int i2) {
        String strS;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strS = l70.S("%s (%s) must not be negative", new Object[]{"index", Integer.valueOf(i)});
            } else {
                if (i2 < 0) {
                    p70.s(dr0.m(new StringBuilder(String.valueOf(i2).length() + 15), "negative size: ", i2));
                    return;
                }
                strS = l70.S("%s (%s) must be less than size (%s)", new Object[]{"index", Integer.valueOf(i), Integer.valueOf(i2)});
            }
            throw new IndexOutOfBoundsException(strS);
        }
    }

    public static void L(int i, int i2, int i3) {
        String strM;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM = M(i, i3, "start index");
            } else {
                strM = (i2 < 0 || i2 > i3) ? M(i2, i3, "end index") : l70.S("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(i2), Integer.valueOf(i)});
            }
            throw new IndexOutOfBoundsException(strM);
        }
    }

    public static String M(int i, int i2, String str) {
        if (i < 0) {
            return l70.S("%s (%s) must not be negative", new Object[]{str, Integer.valueOf(i)});
        }
        if (i2 >= 0) {
            return l70.S("%s (%s) must not be greater than size (%s)", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        p70.s(dr0.m(new StringBuilder(String.valueOf(i2).length() + 15), "negative size: ", i2));
        return null;
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        if (i == 1 || i == 2) {
            objArr[0] = "companionObject";
        } else if (i != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static String b(String str, Throwable th) {
        String strReplace;
        if (th == null) {
            strReplace = null;
        } else {
            synchronized (c) {
                Throwable cause = th;
                while (true) {
                    try {
                        if (cause == null) {
                            strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                            break;
                        }
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        StringBuilder sbO = pa3.o(str, "\n  ");
        sbO.append(strReplace.replace("\n", "\n  "));
        sbO.append('\n');
        return sbO.toString();
    }

    public static final Object c(xa0 xa0Var, rt0 rt0Var) {
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        xc0Var.w(new in3(xa0Var, 0));
        xa0Var.i(new jm4(20, xc0Var));
        return xc0Var.s();
    }

    public static final Object d(xa0 xa0Var, rt0 rt0Var) {
        xc0 xc0Var = new xc0(1, ej2.u(rt0Var));
        xc0Var.u();
        xc0Var.w(new in3(xa0Var, 1));
        xa0Var.i(new pm4(19, xc0Var));
        return xc0Var.s();
    }

    public static Typeface e(ByteBuffer byteBuffer) {
        FontFamily fontFamilyC;
        if (Build.VERSION.SDK_INT < 35) {
            fontFamilyC = null;
        } else {
            Font fontI = jd2.i(l16.j(byteBuffer));
            fontI.getClass();
            fontFamilyC = aj.c(l16.A(fontI));
        }
        if (fontFamilyC == null) {
            l63 l63VarB = pd2.b(byteBuffer);
            if (l63VarB == null) {
                fontFamilyC = null;
            } else {
                List listC = pd2.c(l63VarB);
                ArrayList arrayList = new ArrayList(il0.j0(listC, 10));
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    arrayList.add(l16.k(jd2.f(hh4.d(l16.j(byteBuffer), "'wght' " + iIntValue), iIntValue)));
                }
                l16.p();
                FontFamily.Builder builderL = l16.l(jd2.j(gl0.B0(arrayList)));
                Iterator it2 = gl0.x0(1, arrayList).iterator();
                while (it2.hasNext()) {
                    hh4.r(builderL, jd2.j(it2.next()));
                }
                fontFamilyC = l16.m(builderL);
            }
            if (fontFamilyC == null) {
                return null;
            }
        }
        Typeface typefaceG = l16.g(l16.e(l16.z(fontFamilyC)));
        typefaceG.getClass();
        return typefaceG;
    }

    public static byte[] f(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    public static Object g(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(q40.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static byte[] h(ArrayDeque arrayDeque, int i) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static void i(PlayerView playerView, Context context) {
        playerView.getClass();
        context.getClass();
        SubtitleView subtitleView = playerView.getSubtitleView();
        if (subtitleView != null) {
            subtitleView.setApplyEmbeddedStyles(false);
            subtitleView.setApplyEmbeddedFontSizes(false);
            Object systemService = context.getSystemService("captioning");
            CaptioningManager captioningManager = systemService instanceof CaptioningManager ? (CaptioningManager) systemService : null;
            CaptioningManager.CaptionStyle userStyle = captioningManager != null ? captioningManager.getUserStyle() : null;
            if (userStyle != null) {
                subtitleView.setStyle(dd0.a(userStyle));
                float fontScale = captioningManager.getFontScale() * 16.0f;
                Context context2 = subtitleView.getContext();
                float fApplyDimension = TypedValue.applyDimension(2, fontScale, (context2 == null ? Resources.getSystem() : context2.getResources()).getDisplayMetrics());
                subtitleView.z = 2;
                subtitleView.A = fApplyDimension;
                subtitleView.c();
            }
        }
    }

    public static void j(String str, String str2) {
        synchronized (c) {
            Log.d(str, b(str2, null));
        }
    }

    public static final bf1 k(gg5 gg5Var) {
        switch (gg5Var == null ? -1 : og5.b[gg5Var.ordinal()]) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                bf1 bf1Var = cf1.d;
                bf1Var.getClass();
                return bf1Var;
            case 2:
                bf1 bf1Var2 = cf1.a;
                bf1Var2.getClass();
                return bf1Var2;
            case 3:
                bf1 bf1Var3 = cf1.b;
                bf1Var3.getClass();
                return bf1Var3;
            case 4:
                bf1 bf1Var4 = cf1.c;
                bf1Var4.getClass();
                return bf1Var4;
            case 5:
                bf1 bf1Var5 = cf1.e;
                bf1Var5.getClass();
                return bf1Var5;
            case 6:
                bf1 bf1Var6 = cf1.f;
                bf1Var6.getClass();
                return bf1Var6;
            default:
                bf1 bf1Var7 = cf1.a;
                bf1Var7.getClass();
                return bf1Var7;
        }
    }

    public static void l(String str, String str2) {
        synchronized (c) {
            Log.e(str, b(str2, null));
        }
    }

    public static void m(String str, String str2, Throwable th) {
        synchronized (c) {
            Log.e(str, b(str2, th));
        }
    }

    public static int n(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List listQ;
        try {
            te2 te2Var = new te2();
            te2Var.m = je4.p("video/avc");
            ue2 ue2Var = new ue2(te2Var);
            String str = ue2Var.n;
            if (str != null) {
                List listE = s44.e(str, z, false);
                String strC = s44.c(ue2Var);
                Iterable iterableE = strC == null ? g06.B : s44.e(strC, z, false);
                b33 b33VarJ = e33.j();
                b33VarJ.e(listE);
                b33VarJ.e(iterableE);
                g06 g06VarG = b33VarJ.g();
                for (int i = 0; i < g06VarG.A; i++) {
                    if (((l44) g06VarG.get(i)).d != null && (videoCapabilities = ((l44) g06VarG.get(i)).d.getVideoCapabilities()) != null && (listQ = jd2.q(videoCapabilities)) != null && !listQ.isEmpty()) {
                        jd2.r();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointL = jd2.l();
                        for (int i2 = 0; i2 < listQ.size(); i2++) {
                            if (jd2.v(jd2.n(listQ.get(i2)), performancePointL)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (q44 unused) {
        }
        return 0;
    }

    public static ExpectedType o(aw0 aw0Var) {
        aw0Var.getClass();
        return new ExpectedType(new SingleType[]{new SingleType(aw0.M, new ExpectedType[]{new ExpectedType(new aw0[]{aw0Var})})});
    }

    public static FileInputStream p(ReactApplicationContext reactApplicationContext, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile("RequestBodyUtil", "temp", reactApplicationContext.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    qj8.f(readableByteChannelNewChannel, null);
                    qj8.f(inputStreamOpenStream, null);
                    fileOutputStream.close();
                    return fileInputStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(readableByteChannelNewChannel, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    qj8.f(inputStreamOpenStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                qj8.f(fileOutputStream, th5);
                throw th6;
            }
        }
    }

    public static final wv0 q(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode == 79599 ? !str.equals("PUT") : !(iHashCode == 2461856 ? str.equals("POST") : iHashCode == 75900968 && str.equals("PATCH"))) {
            return null;
        }
        j26 j26Var = k26.Companion;
        x80 x80Var = x80.A;
        j26Var.getClass();
        x80Var.getClass();
        return new wv0(null, 2, x80Var);
    }

    public static final InputStream r(ReactApplicationContext reactApplicationContext, String str) {
        List listS;
        Collection collectionX0;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme != null && u17.h0(scheme, "http", false)) {
                return p(reactApplicationContext, uri);
            }
            if (!u17.h0(str, "data:", false)) {
                return reactApplicationContext.getContentResolver().openInputStream(uri);
            }
            Pattern patternCompile = Pattern.compile(",");
            patternCompile.getClass();
            m17.B0(0);
            Matcher matcher = patternCompile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(iEnd, str.length()).toString());
                listS = arrayList;
            } else {
                listS = hl0.S(str.toString());
            }
            if (listS.isEmpty()) {
                collectionX0 = dr1.x;
            } else {
                ListIterator listIterator = listS.listIterator(listS.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collectionX0 = gl0.X0(listIterator.nextIndex() + 1, listS);
                    }
                }
                collectionX0 = dr1.x;
            }
            return new ByteArrayInputStream(Base64.decode(((String[]) collectionX0.toArray(new String[0]))[1], 0));
        } catch (Exception e) {
            g12.h("ReactNative", "Could not retrieve file for contentUri ".concat(str), e);
            return null;
        }
    }

    public static int s(be0 be0Var) throws b15 {
        int i = be0Var.i(4);
        if (i == 15) {
            if (be0Var.b() >= 24) {
                return be0Var.i(24);
            }
            throw b15.a(null, "AAC header insufficient data");
        }
        if (i < 13) {
            return a[i];
        }
        throw b15.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static final float t(ReadableArray readableArray, int i) {
        if (readableArray.isNull(i)) {
            return Float.NaN;
        }
        return ak4.E((float) readableArray.getDouble(i));
    }

    public static void u(String str, String str2) {
        synchronized (c) {
            Log.i(str, b(str2, null));
        }
    }

    public static boolean v(Reader reader) {
        n18 n18Var = reader instanceof n18 ? (n18) reader : new n18(reader);
        try {
            if (!n18Var.d("RIFF")) {
                return false;
            }
            n18Var.skip(4L);
            if (!n18Var.d("WEBP")) {
                return false;
            }
            while (n18Var.available() > 0) {
                xw xwVarA = A(n18Var);
                if (xwVarA instanceof ir7) {
                    return (((ir7) xwVarA).c & 2) == 2;
                }
            }
            return false;
        } catch (IOException e) {
            if (e instanceof m18) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ej6 w(Function2 function2) {
        ej6 ej6Var = new ej6();
        ej6Var.A = ((bx) function2).create(ej6Var, ej6Var);
        return ej6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [expo.modules.kotlin.jni.SingleType] */
    public static ExpectedType x(ExpectedType... expectedTypeArr) {
        ArrayList arrayList = new ArrayList();
        for (ExpectedType expectedType : expectedTypeArr) {
            SingleType[] singleTypeArr = expectedType.a;
            singleTypeArr.getClass();
            ml0.n0(arrayList, singleTypeArr.length == 0 ? dr1.x : new bl(0, singleTypeArr));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            aw0 aw0Var = ((SingleType) obj).a;
            Object arrayList2 = linkedHashMap.get(aw0Var);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(aw0Var, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            if (!it2.hasNext()) {
                c82.r("Empty collection can't be reduced.");
                return null;
            }
            Object next = it2.next();
            while (it2.hasNext()) {
                SingleType singleType = (SingleType) it2.next();
                next = (SingleType) next;
                next.getClass();
                singleType.getClass();
                aw0 aw0Var2 = next.a;
                aw0 aw0Var3 = singleType.a;
                if (aw0Var2 != aw0Var3) {
                    of7.k(aw0Var2, " and ", aw0Var3, "Cannot merge types with different CppType: ");
                    return null;
                }
                ExpectedType[] expectedTypeArr2 = next.b;
                ExpectedType[] expectedTypeArr3 = singleType.b;
                if (expectedTypeArr2 != null && expectedTypeArr3 != null) {
                    if (expectedTypeArr2.length != expectedTypeArr3.length) {
                        p70.q(bv0.f("Cannot merge types with different number of parameters: ", expectedTypeArr2.length, expectedTypeArr3.length, " and "));
                        return null;
                    }
                    l63 l63VarY = j93.Y(0, expectedTypeArr2.length);
                    ArrayList arrayList4 = new ArrayList(il0.j0(l63VarY, 10));
                    Iterator it3 = l63VarY.iterator();
                    while (true) {
                        k63 k63Var = (k63) it3;
                        if (!k63Var.z) {
                            break;
                        }
                        int iNextInt = k63Var.nextInt();
                        arrayList4.add(x(expectedTypeArr2[iNextInt], expectedTypeArr3[iNextInt]));
                    }
                    next = new SingleType(aw0Var2, (ExpectedType[]) arrayList4.toArray(new ExpectedType[0]));
                }
            }
            arrayList3.add((SingleType) next);
        }
        SingleType[] singleTypeArr2 = (SingleType[]) arrayList3.toArray(new SingleType[0]);
        return new ExpectedType((SingleType[]) Arrays.copyOf(singleTypeArr2, singleTypeArr2.length));
    }

    public static void y(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static u0 z(be0 be0Var, boolean z) throws b15 {
        int i = be0Var.i(5);
        if (i == 31) {
            i = be0Var.i(6) + 32;
        }
        int iS = s(be0Var);
        int i2 = be0Var.i(4);
        String strG = pa3.g(i, "mp4a.40.");
        if (i == 5 || i == 29) {
            iS = s(be0Var);
            int i3 = be0Var.i(5);
            if (i3 == 31) {
                i3 = be0Var.i(6) + 32;
            }
            i = i3;
            if (i == 22) {
                i2 = be0Var.i(4);
            }
        }
        if (z) {
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 6 && i != 7 && i != 17) {
                switch (i) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw b15.c("Unsupported audio object type: " + i);
                }
            }
            if (be0Var.h()) {
                I("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (be0Var.h()) {
                be0Var.t(14);
            }
            boolean zH = be0Var.h();
            if (i2 == 0) {
                p70.b();
                return null;
            }
            if (i == 6 || i == 20) {
                be0Var.t(3);
            }
            if (zH) {
                if (i == 22) {
                    be0Var.t(16);
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    be0Var.t(3);
                }
                be0Var.t(1);
            }
            switch (i) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i4 = be0Var.i(2);
                    if (i4 == 2 || i4 == 3) {
                        throw b15.c("Unsupported epConfig: " + i4);
                    }
                    break;
            }
        }
        int i5 = b[i2];
        if (i5 != -1) {
            return new u0(iS, i5, strG);
        }
        throw b15.a(null, null);
    }
}
