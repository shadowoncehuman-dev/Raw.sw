package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.github.penfeizhou.animation.io.Reader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Provider;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j18 implements WebMessageListenerBoundaryInterface, yb4, jb, jv4, Reader, l27, sc0, qg7, f46, ph, oa4, dt6, s24, ac5, jb0, n12 {
    public static j18 A;
    public static int B;
    public static final Object z = new Object();
    public final /* synthetic */ int x;
    public Object y;

    public j18(int i) {
        Throwable e;
        Handler handler;
        this.x = i;
        switch (i) {
            case 12:
                Looper mainLooper = Looper.getMainLooper();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = lt0.b(mainLooper);
                } else {
                    try {
                        handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
                    } catch (IllegalAccessException e2) {
                        e = e2;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (InstantiationException e3) {
                        e = e3;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (NoSuchMethodException e4) {
                        e = e4;
                        Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                        handler = new Handler(mainLooper);
                    } catch (InvocationTargetException e5) {
                        Throwable cause = e5.getCause();
                        if (cause instanceof RuntimeException) {
                            throw ((RuntimeException) cause);
                        }
                        if (cause instanceof Error) {
                            throw ((Error) cause);
                        }
                        c82.o(cause);
                        throw null;
                    }
                }
                this.y = handler;
                return;
            case 17:
                this.y = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
                byte[] bArr = new byte[128];
                int i2 = 0;
                for (int i3 = 0; i3 < 128; i3++) {
                    bArr[i3] = -1;
                }
                while (true) {
                    byte[] bArr2 = (byte[]) this.y;
                    if (i2 >= bArr2.length) {
                        bArr[65] = bArr[97];
                        bArr[66] = bArr[98];
                        bArr[67] = bArr[99];
                        bArr[68] = bArr[100];
                        bArr[69] = bArr[101];
                        bArr[70] = bArr[102];
                        return;
                    }
                    bArr[bArr2[i2]] = (byte) i2;
                    i2++;
                }
                break;
            default:
                this.y = new HashMap();
                return;
        }
    }

    public static j18 v() {
        synchronized (z) {
            try {
                j18 j18Var = A;
                int i = 1;
                if (j18Var == null) {
                    return new j18(i, false);
                }
                A = (j18) j18Var.y;
                j18Var.y = null;
                B--;
                return j18Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void A(Object obj, String str) {
        HashMap map = (HashMap) this.y;
        if (obj == null) {
            map.put(str, null);
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
            map.put(str, obj);
            return;
        }
        int i = 0;
        if (cls == boolean[].class) {
            boolean[] zArr = (boolean[]) obj;
            String str2 = a21.b;
            Boolean[] boolArr = new Boolean[zArr.length];
            while (i < zArr.length) {
                boolArr[i] = Boolean.valueOf(zArr[i]);
                i++;
            }
            map.put(str, boolArr);
            return;
        }
        if (cls == byte[].class) {
            byte[] bArr = (byte[]) obj;
            String str3 = a21.b;
            Byte[] bArr2 = new Byte[bArr.length];
            while (i < bArr.length) {
                bArr2[i] = Byte.valueOf(bArr[i]);
                i++;
            }
            map.put(str, bArr2);
            return;
        }
        if (cls == int[].class) {
            int[] iArr = (int[]) obj;
            String str4 = a21.b;
            Integer[] numArr = new Integer[iArr.length];
            while (i < iArr.length) {
                numArr[i] = Integer.valueOf(iArr[i]);
                i++;
            }
            map.put(str, numArr);
            return;
        }
        if (cls == long[].class) {
            long[] jArr = (long[]) obj;
            String str5 = a21.b;
            Long[] lArr = new Long[jArr.length];
            while (i < jArr.length) {
                lArr[i] = Long.valueOf(jArr[i]);
                i++;
            }
            map.put(str, lArr);
            return;
        }
        if (cls == float[].class) {
            float[] fArr = (float[]) obj;
            String str6 = a21.b;
            Float[] fArr2 = new Float[fArr.length];
            while (i < fArr.length) {
                fArr2[i] = Float.valueOf(fArr[i]);
                i++;
            }
            map.put(str, fArr2);
            return;
        }
        if (cls != double[].class) {
            of7.k(str, " has invalid type ", cls, "Key ");
            return;
        }
        double[] dArr = (double[]) obj;
        String str7 = a21.b;
        Double[] dArr2 = new Double[dArr.length];
        while (i < dArr.length) {
            dArr2[i] = Double.valueOf(dArr[i]);
            i++;
        }
        map.put(str, dArr2);
    }

    public void B(HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            A(entry.getValue(), (String) entry.getKey());
        }
    }

    public List C() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.y;
        ActivityManager activityManager = (ActivityManager) reactApplicationContext.getSystemService(ActivityManager.class);
        if (activityManager == null) {
            return dr1.x;
        }
        String strM = vv3.m();
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(reactApplicationContext.getPackageName(), 0, 0);
        historicalProcessExitReasons.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : historicalProcessExitReasons) {
            if (t73.d(m5.e(obj).getProcessName(), strM)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoE = m5.e(it.next());
            int reason = applicationExitInfoE.getReason();
            int status = applicationExitInfoE.getStatus();
            String description = applicationExitInfoE.getDescription();
            arrayList2.add(new bx1(reason, status, applicationExitInfoE.getPid(), applicationExitInfoE.getTimestamp(), description));
        }
        return arrayList2;
    }

    public void D() {
        synchronized (z) {
            try {
                int i = B;
                if (i < 5) {
                    B = i + 1;
                    j18 j18Var = A;
                    if (j18Var != null) {
                        this.y = j18Var;
                    }
                    A = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean Q(jb4 jb4Var) {
        v6 v6Var = (v6) this.y;
        if (jb4Var == v6Var.z) {
            return false;
        }
        v6Var.V = ((f27) jb4Var).A.a;
        yb4 yb4Var = v6Var.B;
        if (yb4Var != null) {
            return yb4Var.Q(jb4Var);
        }
        return false;
    }

    public void T(Object obj) {
        t00 t00Var = (t00) obj;
        p00 p00Var = (p00) this.y;
        if (t00Var != null) {
            p00Var.i0(t00Var);
            x00 x00Var = p00Var.u0;
            if (x00Var.p == null) {
                x00Var.p = new gi4();
            }
            x00.h(x00Var.p, null);
        }
    }

    public int available() {
        ByteBuffer byteBuffer = (ByteBuffer) this.y;
        return byteBuffer.limit() - byteBuffer.position();
    }

    public void b(jb4 jb4Var, boolean z2) {
        if (jb4Var instanceof f27) {
            ((f27) jb4Var).z.k().c(false);
        }
        yb4 yb4Var = ((v6) this.y).B;
        if (yb4Var != null) {
            yb4Var.b(jb4Var, z2);
        }
    }

    public int d(long j) {
        return j < 0 ? 0 : -1;
    }

    public long e(int i) {
        t78.g(i == 0);
        return 0L;
    }

    public void f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public void g(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                str = "RESULT_NOT_WRITABLE";
                break;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.y).setResultCode(i);
    }

    public Object get() {
        switch (this.x) {
            case 13:
                return (Map) this.y;
            default:
                return new wd6(Integer.valueOf(wd6.A).intValue(), (Context) ((Provider) this.y).get(), "com.google.android.datatransport.events");
        }
    }

    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    public List h(long j) {
        return j >= 0 ? (List) this.y : Collections.EMPTY_LIST;
    }

    public void i(Serializable serializable, Object obj) {
        f13 f13Var = (f13) obj;
        f13Var.getClass();
        n13.b((n13) this.y, f13Var, ((mc0) serializable).y);
    }

    public int j() {
        return 1;
    }

    public StringBuilder l(StringBuilder sb) {
        String str = "";
        for (Map.Entry entry : ((Map) this.y).entrySet()) {
            sb.append(str);
            String str2 = (String) entry.getKey();
            ps3 ps3Var = (ps3) entry.getValue();
            sb.append(str2);
            if (Boolean.TRUE.equals(ps3Var.get())) {
                ps3Var.a().a(sb);
            } else {
                sb.append("=");
                ps3Var.l(sb);
            }
            str = ", ";
        }
        return sb;
    }

    public ib m(fk6 fk6Var, Rect rect) {
        AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.y;
        s9 s9Var = animatedFactoryV2Impl.l;
        if (s9Var == null) {
            s9Var = new s9(14);
            animatedFactoryV2Impl.l = s9Var;
        }
        return new ib(s9Var, fk6Var, rect, animatedFactoryV2Impl.d);
    }

    public void n(j8 j8Var) {
        RecyclerView recyclerView = (RecyclerView) this.y;
        int i = j8Var.a;
        if (i == 1) {
            recyclerView.K.Y(j8Var.b, j8Var.d);
            return;
        }
        if (i == 2) {
            recyclerView.K.b0(j8Var.b, j8Var.d);
        } else if (i == 4) {
            recyclerView.K.c0(j8Var.b, j8Var.d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.K.a0(j8Var.b, j8Var.d);
        }
    }

    public rx5 o(int i) {
        RecyclerView recyclerView = (RecyclerView) this.y;
        int iG = recyclerView.C.G();
        rx5 rx5Var = null;
        for (int i2 = 0; i2 < iG; i2++) {
            rx5 rx5VarJ = RecyclerView.J(recyclerView.C.F(i2));
            if (rx5VarJ != null && !rx5VarJ.h() && rx5VarJ.c == i) {
                if (!((ArrayList) recyclerView.C.A).contains(rx5VarJ.a)) {
                    rx5Var = rx5VarJ;
                    break;
                }
                rx5Var = rx5VarJ;
            }
        }
        if (rx5Var != null) {
            if (!((ArrayList) recyclerView.C.A).contains(rx5Var.a)) {
                return rx5Var;
            }
        }
        return null;
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        dr5 dr5Var = (dr5) this.y;
        dr5.a(dr5Var.y);
        if (dr5Var.M == null) {
            dr5Var.M = Arguments.createMap();
        }
        if (iOException.getClass().equals(SocketTimeoutException.class)) {
            dr5Var.M.putBoolean("timeout", true);
            dr5Var.e(new Object[]{"The request timed out.", null, null});
        } else {
            dr5Var.e(new Object[]{iOException.getLocalizedMessage(), null, null});
        }
        dr5Var.f();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0069 */
    /* JADX WARN: Code duplicated, block: B:19:0x0089 */
    /* JADX WARN: Code duplicated, block: B:21:0x0093 */
    /* JADX WARN: Code duplicated, block: B:23:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:24:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3 */
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z2, InvocationHandler invocationHandler2) {
        i18 i18Var;
        i18 i18Var2;
        oi5 oi5Var;
        int i;
        String str;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) q40.g(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        jv6[] jv6VarArr = new jv6[ports.length];
        for (int i2 = 0; i2 < ports.length; i2++) {
            InvocationHandler invocationHandler3 = ports[i2];
            jv6 jv6Var = new jv6();
            jv6Var.x = (WebMessagePortBoundaryInterface) q40.g(WebMessagePortBoundaryInterface.class, invocationHandler3);
            jv6VarArr[i2] = jv6Var;
        }
        if (c28.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) q40.g(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    i18Var2 = null;
                } else {
                    i18Var = new i18(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
                }
                if (i18Var2 != null) {
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) q40.g(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    oi5Var = (oi5) ((z98) this.y).y;
                    i = i18Var2.b;
                    if (i == 0) {
                        oi5Var.c(i18Var2.a, uri.toString());
                        return;
                    }
                    StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
                    if (i != 0) {
                        str = "String";
                    } else if (i != 1) {
                        str = "Unknown";
                    } else {
                        str = "ArrayBuffer";
                    }
                    throw new IllegalStateException(pa3.n(sb, str, " expected, but got ", "String"));
                }
            }
            i18Var = new i18(webMessagePayloadBoundaryInterface.getAsString());
        } else {
            i18Var = new i18(webMessageBoundaryInterface.getData());
        }
        i18Var2 = i18Var;
        if (i18Var2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface2 = (JsReplyProxyBoundaryInterface) q40.g(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            oi5Var = (oi5) ((z98) this.y).y;
            i = i18Var2.b;
            if (i == 0) {
                oi5Var.c(i18Var2.a, uri.toString());
                return;
            }
            StringBuilder sb2 = new StringBuilder("Wrong data accessor type detected. ");
            if (i != 0) {
                str = "String";
            } else if (i != 1) {
                str = "Unknown";
            } else {
                str = "ArrayBuffer";
            }
            throw new IllegalStateException(pa3.n(sb2, str, " expected, but got ", "String"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0158 */
    public void onResponse(ya0 ya0Var, m46 m46Var) {
        boolean z2;
        dr5 dr5Var = (dr5) this.y;
        mq5 mq5Var = dr5Var.x;
        ReadableMap readableMap = mq5Var.e;
        boolean z3 = false;
        if (readableMap != null) {
            ((DownloadManager) yq5.b.getSystemService("download")).addCompletedDownload(readableMap.hasKey("title") ? mq5Var.e.getString("title") : "", readableMap.hasKey("description") ? readableMap.getString("description") : "", readableMap.hasKey("mediaScannable") ? readableMap.getBoolean("mediaScannable") : false, readableMap.hasKey("mime") ? readableMap.getString("mime") : "text/plain", dr5Var.C, 0L, readableMap.hasKey("notification") ? readableMap.getBoolean("notification") : false);
        }
        fr2 fr2Var = m46Var.C;
        o46 o46Var = m46Var.D;
        String strB = dr5.b(fr2Var, "Content-Type");
        boolean zEqualsIgnoreCase = strB.equalsIgnoreCase("text/");
        boolean zEqualsIgnoreCase2 = strB.equalsIgnoreCase("application/json");
        ReadableArray readableArray = mq5Var.o;
        if (readableArray == null) {
            z2 = false;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= readableArray.size()) {
                z2 = false;
                break;
            }
            Locale locale = Locale.ROOT;
            if (strB.toLowerCase(locale).contains(readableArray.getString(i).toLowerCase(locale))) {
                z2 = true;
                break;
            }
            i++;
        }
        boolean z4 = (zEqualsIgnoreCase2 && zEqualsIgnoreCase) || z2;
        WritableMap writableMapD = dr5Var.d(m46Var, z4);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) yq5.b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilState", writableMapD.copy());
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) yq5.b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilState", dr5Var.d(m46Var, z4));
        int iY = bv0.y(dr5Var.K);
        String strG = null;
        if (iY == 0) {
            try {
                if (z4 && mq5Var.j.booleanValue()) {
                    String strE = rq5.e(dr5Var.y);
                    InputStream inputStreamE = o46Var.e();
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(strE));
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i2 = inputStreamE.read(bArr);
                        if (i2 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                    }
                    inputStreamE.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    dr5Var.e(new Object[]{null, "path", strE, writableMapD.copy()});
                } else {
                    byte[] bArrI = o46Var.i();
                    if (mq5Var.b.booleanValue() && (mq5Var.a.booleanValue() || mq5Var.c != null)) {
                        z3 = true;
                    }
                    if (z3) {
                        throw new IllegalStateException("Write file with transform was specified but the shared file transformer is not set");
                    }
                    if (dr5Var.L == 3) {
                        dr5Var.e(new Object[]{null, "base64", Base64.encodeToString(bArrI, 2), writableMapD.copy()});
                        return;
                    }
                    try {
                        Charset charsetForName = Charset.forName("UTF-8");
                        charsetForName.newDecoder().decode(ByteBuffer.wrap(bArrI));
                        dr5Var.e(new Object[]{null, "utf8", new String(bArrI, charsetForName)});
                    } catch (CharacterCodingException unused) {
                        if (dr5Var.L == 2) {
                            dr5Var.e(new Object[]{null, "utf8", new String(bArrI), writableMapD.copy()});
                        } else {
                            dr5Var.e(new Object[]{null, "base64", Base64.encodeToString(bArrI, 2), writableMapD.copy()});
                        }
                    }
                }
            } catch (IOException unused2) {
                dr5Var.e(new Object[]{"ReactNativeBlobUtil failed to encode response data to BASE64 string.", writableMapD.copy()});
            }
        } else if (iY != 1) {
            try {
                dr5Var.e(new Object[]{null, "utf8", new String(o46Var.i(), "UTF-8"), writableMapD.copy()});
            } catch (IOException unused3) {
                dr5Var.e(new Object[]{"ReactNativeBlobUtil failed to encode response data to UTF8 string.", writableMapD.copy()});
            }
        } else {
            try {
                InputStream inputStreamE2 = o46Var.e();
                try {
                    do {
                    } while (inputStreamE2.read(new byte[65536]) != -1);
                    inputStreamE2.close();
                } catch (Throwable th) {
                    try {
                        inputStreamE2.close();
                        throw th;
                    } catch (Exception unused4) {
                        throw th;
                    }
                }
            } catch (Exception unused5) {
            }
            try {
                tq5 tq5Var = (tq5) o46Var;
                if (tq5Var != null) {
                    long j = tq5Var.A;
                    o46 o46Var2 = tq5Var.z;
                    if (j == o46Var2.q() || (o46Var2.q() == -1 && tq5Var.D)) {
                        String strReplace = dr5Var.C.replace("?append=true", "");
                        dr5Var.C = strReplace;
                        dr5Var.e(new Object[]{null, "path", strReplace, writableMapD.copy()});
                    } else {
                        dr5Var.e(new Object[]{"Download interrupted.", writableMapD.copy()});
                    }
                } else {
                    String strReplace2 = dr5Var.C.replace("?append=true", "");
                    dr5Var.C = strReplace2;
                    dr5Var.e(new Object[]{null, "path", strReplace2, writableMapD.copy()});
                }
            } catch (ClassCastException unused6) {
                if (o46Var == null) {
                    dr5Var.e(new Object[]{"Unexpected FileStorage response with no file.", writableMapD.copy()});
                    return;
                }
                try {
                    boolean z5 = o46Var.B().s().y > 0;
                    z3 = o46Var.q() > 0;
                    if (z5 && z3) {
                        strG = o46Var.G();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                dr5Var.e(new Object[]{dr0.i("Unexpected FileStorage response file: ", strG), writableMapD.copy()});
                return;
            }
        }
        o46Var.close();
        dr5Var.f();
    }

    @Override // defpackage.oa4
    public void p(Object obj) {
        ((uo4) this.y).getClass();
    }

    public byte peek() {
        return ((ByteBuffer) this.y).get();
    }

    public int position() {
        return ((ByteBuffer) this.y).position();
    }

    @Override // defpackage.oa4
    public void q(Object obj) {
        ((uo4) this.y).getClass();
    }

    @Override // defpackage.sc0
    public void r(Typeface typeface) {
        yk0 yk0Var = (yk0) this.y;
        if (yk0Var.z(typeface)) {
            yk0Var.l(false);
        }
    }

    public int read(byte[] bArr, int i, int i2) {
        ((ByteBuffer) this.y).get(bArr, i, i2);
        return i2;
    }

    public void reset() {
        ((ByteBuffer) this.y).position(0);
    }

    public ArrayList s() throws tz4 {
        Intent intent = (Intent) new wn4().a().y;
        intent.setData(Uri.parse("https://expo.dev"));
        PackageManager packageManager = ((mh) this.y).i().getPackageManager();
        if (packageManager == null) {
            throw new tz4();
        }
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        listQueryIntentActivities.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            str.getClass();
            linkedHashSet.add(str);
        }
        return new ArrayList(linkedHashSet);
    }

    public long skip(long j) {
        ByteBuffer byteBuffer = (ByteBuffer) this.y;
        byteBuffer.position((int) (((long) byteBuffer.position()) + j));
        return j;
    }

    public String t(ArrayList arrayList) throws tz4 {
        if (arrayList == null) {
            arrayList = s();
        }
        PackageManager packageManager = ((mh) this.y).i().getPackageManager();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveInfoResolveActivity != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            arrayList2.addAll(arrayList);
            arrayList = arrayList2;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent.setPackage(str2);
            if (packageManager.resolveService(intent, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    public InputStream toInputStream() {
        return new ByteArrayInputStream(((ByteBuffer) this.y).array());
    }

    public String toString() {
        switch (this.x) {
            case 21:
                StringBuilder sb = new StringBuilder();
                hp3 hp3Var = (hp3) this.y;
                sb.append(hp3Var);
                sb.append(": ");
                sb.append(((Map) qj8.n(hp3Var.G, hp3.K[0])).keySet());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.y;
        int iG = recyclerView.C.G();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iG; i6++) {
            View viewF = recyclerView.C.F(i6);
            rx5 rx5VarJ = RecyclerView.J(viewF);
            if (rx5VarJ != null && !rx5VarJ.o() && (i4 = rx5VarJ.c) >= i && i4 < i5) {
                rx5VarJ.a(2);
                if (obj == null) {
                    rx5VarJ.a(1024);
                } else if ((1024 & rx5VarJ.j) == 0) {
                    if (rx5VarJ.k == null) {
                        ArrayList arrayList = new ArrayList();
                        rx5VarJ.k = arrayList;
                        rx5VarJ.l = Collections.unmodifiableList(arrayList);
                    }
                    rx5VarJ.k.add(obj);
                }
                ((dx5) viewF.getLayoutParams()).c = true;
            }
        }
        ox0 ox0Var = recyclerView.z;
        ArrayList arrayList2 = (ArrayList) ox0Var.B;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            rx5 rx5Var = (rx5) arrayList2.get(size);
            if (rx5Var != null && (i3 = rx5Var.c) >= i && i3 < i5) {
                rx5Var.a(2);
                ox0Var.h(size);
            }
        }
        recyclerView.H0 = true;
    }

    @Override // defpackage.oa4
    public void w(Object obj) {
        ((uo4) this.y).getClass();
    }

    public void x(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.y;
        int iG = recyclerView.C.G();
        for (int i3 = 0; i3 < iG; i3++) {
            rx5 rx5VarJ = RecyclerView.J(recyclerView.C.F(i3));
            if (rx5VarJ != null && !rx5VarJ.o() && rx5VarJ.c >= i) {
                rx5VarJ.l(i2, false);
                recyclerView.D0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.z.B;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            rx5 rx5Var = (rx5) arrayList.get(i4);
            if (rx5Var != null && rx5Var.c >= i) {
                rx5Var.l(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.G0 = true;
    }

    public void y(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.y;
        int iG = recyclerView.C.G();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iG; i11++) {
            rx5 rx5VarJ = RecyclerView.J(recyclerView.C.F(i11));
            if (rx5VarJ != null && (i9 = rx5VarJ.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    rx5VarJ.l(i2 - i, false);
                } else {
                    rx5VarJ.l(i5, false);
                }
                recyclerView.D0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.z.B;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            rx5 rx5Var = (rx5) arrayList.get(i12);
            if (rx5Var != null && (i8 = rx5Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    rx5Var.l(i2 - i, false);
                } else {
                    rx5Var.l(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.G0 = true;
    }

    public p36 z(p36 p36Var, hy4 hy4Var) {
        try {
            return y10.b((x10) this.y, ((gi2) p36Var.get()).e());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void close() {
    }

    public /* synthetic */ j18(int i, boolean z2) {
        this.x = i;
    }

    public j18(mh mhVar) {
        this.x = 10;
        mhVar.getClass();
        this.y = mhVar;
    }

    public j18(ByteBuffer byteBuffer) {
        this.x = 6;
        this.y = byteBuffer;
        byteBuffer.position(0);
    }

    public j18(Map map) {
        this.x = 13;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            vj8.c((String) it.next());
        }
        this.y = Collections.unmodifiableMap(map);
    }

    public j18(vo4 vo4Var, m85 m85Var) {
        this.x = 15;
        m85Var.getClass();
        q58.s(Boolean.valueOf(m85Var.d > 0));
        wo4 wo4VarS = wo4.s();
        vo4Var.getClass();
        wo4VarS.getClass();
        this.y = new za2(vo4Var, m85Var, wo4VarS);
        new js(19, this);
    }

    public j18(Context context, d74 d74Var) {
        this.x = 23;
        c74 c74Var = ((y64) d74Var.y).c;
        Collections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.y = new c54(context, c74Var);
        } else {
            this.y = new b54(context, c74Var);
        }
    }

    public /* synthetic */ j18(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
