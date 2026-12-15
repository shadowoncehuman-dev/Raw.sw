package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import expo.modules.kotlin.records.Record;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class lp1 implements zt0, e11, yn0, x93, cs7, qt0, x10, t80, e46, ou4, f46, b36 {
    public static String z;
    public final /* synthetic */ int x;
    public static final lp1 y = new lp1(1);
    public static final lp1 A = new lp1(2);
    public static final lp1 B = new lp1(3);
    public static final lp1 C = new lp1(4);
    public static final lp1 D = new lp1(5);
    public static final lp1 E = new lp1(6);
    public static final lp1 F = new lp1(7);
    public static final lp1 G = new lp1(8);
    public static final lp1 H = new lp1(9);
    public static final lp1 I = new lp1(10);
    public static final lp1 J = new lp1(12);
    public static final /* synthetic */ lp1 K = new lp1(13);

    public lp1() {
        this.x = 21;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static final yg1 l(ReactApplicationContext reactApplicationContext) {
        yg1 yg1Var;
        double dWidth;
        double dHeight;
        boolean zHasSystemFeature = reactApplicationContext.getApplicationContext().getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
        yg1 yg1Var2 = yg1.B;
        if (zHasSystemFeature) {
            return yg1Var2;
        }
        UiModeManager uiModeManager = (UiModeManager) reactApplicationContext.getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            return yg1Var2;
        }
        int i = reactApplicationContext.getResources().getConfiguration().smallestScreenWidthDp;
        yg1 yg1Var3 = yg1.z;
        yg1 yg1Var4 = yg1.A;
        yg1 yg1Var5 = yg1.y;
        if (i == 0) {
            yg1Var = yg1Var5;
        } else {
            yg1Var = i >= 600 ? yg1Var4 : yg1Var3;
        }
        if (yg1Var != yg1Var5) {
            return yg1Var;
        }
        WindowManager windowManager = (WindowManager) reactApplicationContext.getSystemService("window");
        if (windowManager != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                Rect bounds = ar5.n(windowManager).getBounds();
                bounds.getClass();
                double d = reactApplicationContext.getResources().getConfiguration().densityDpi;
                dWidth = ((double) bounds.width()) / d;
                dHeight = ((double) bounds.height()) / d;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                dWidth = ((double) displayMetrics.widthPixels) / ((double) displayMetrics.xdpi);
                dHeight = ((double) displayMetrics.heightPixels) / ((double) displayMetrics.ydpi);
            }
            double dSqrt = Math.sqrt(Math.pow(dHeight, 2.0d) + Math.pow(dWidth, 2.0d));
            if (3.0d <= dSqrt && dSqrt <= 6.9d) {
                return yg1Var3;
            }
            if (dSqrt > 6.9d && dSqrt <= 18.0d) {
                return yg1Var4;
            }
        }
        return yg1Var5;
    }

    public static final boolean m() {
        String str = Build.FINGERPRINT;
        str.getClass();
        if (u17.h0(str, "generic", false) || u17.h0(str, "unknown", false)) {
            return true;
        }
        String str2 = Build.MODEL;
        str2.getClass();
        if (m17.j0(str2, "google_sdk", false)) {
            return true;
        }
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str2.toLowerCase(locale);
        lowerCase.getClass();
        if (m17.j0(lowerCase, "droid4x", false) || m17.j0(str2, "Emulator", false) || m17.j0(str2, "Android SDK built for x86", false)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        str3.getClass();
        if (m17.j0(str3, "Genymotion", false)) {
            return true;
        }
        String str4 = Build.HARDWARE;
        str4.getClass();
        if (m17.j0(str4, "goldfish", false) || m17.j0(str4, "ranchu", false) || m17.j0(str4, "vbox86", false)) {
            return true;
        }
        String str5 = Build.PRODUCT;
        str5.getClass();
        if (m17.j0(str5, "sdk", false) || m17.j0(str5, "google_sdk", false) || m17.j0(str5, "sdk_google", false) || m17.j0(str5, "sdk_x86", false) || m17.j0(str5, "vbox86p", false) || m17.j0(str5, "emulator", false) || m17.j0(str5, "simulator", false)) {
            return true;
        }
        String str6 = Build.BOARD;
        str6.getClass();
        String lowerCase2 = str6.toLowerCase(locale);
        lowerCase2.getClass();
        if (m17.j0(lowerCase2, "nox", false)) {
            return true;
        }
        String str7 = Build.BOOTLOADER;
        str7.getClass();
        String lowerCase3 = str7.toLowerCase(locale);
        lowerCase3.getClass();
        if (m17.j0(lowerCase3, "nox", false)) {
            return true;
        }
        String lowerCase4 = str4.toLowerCase(locale);
        lowerCase4.getClass();
        if (m17.j0(lowerCase4, "nox", false)) {
            return true;
        }
        String lowerCase5 = str5.toLowerCase(locale);
        lowerCase5.getClass();
        if (m17.j0(lowerCase5, "nox", false)) {
            return true;
        }
        String str8 = Build.BRAND;
        str8.getClass();
        if (u17.h0(str8, "generic", false)) {
            String str9 = Build.DEVICE;
            str9.getClass();
            if (u17.h0(str9, "generic", false)) {
                return true;
            }
        }
        return false;
    }

    public static String[] n(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static zx3 o(int i) {
        switch (i) {
            case 0:
                return zx3.z;
            case 1:
                return zx3.B;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return zx3.A;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return zx3.C;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return zx3.D;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return zx3.E;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return zx3.F;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return zx3.G;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return zx3.y;
            case 9:
                return zx3.J;
            case 10:
                return zx3.I;
            case 11:
                return zx3.H;
            default:
                p70.s(pa3.g(i, "Unknown spacing type: "));
                return null;
        }
    }

    public static final String p() {
        String str = Build.FINGERPRINT;
        str.getClass();
        if (m17.j0(str, "vbox", false)) {
            String str2 = Build.MODEL;
            str2.getClass();
            return str2;
        }
        return Build.MODEL + " - " + Build.VERSION.RELEASE + " - API " + Build.VERSION.SDK_INT;
    }

    public static final Map q(Context context) {
        String string;
        String packageName;
        if (context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            packageName = context.getPackageName();
            if (i == 0) {
                string = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string = context.getString(i);
                string.getClass();
            }
        } else {
            string = null;
            packageName = null;
        }
        Pair pair = new Pair("appDisplayName", string);
        Pair pair2 = new Pair("appIdentifier", packageName);
        Pair pair3 = new Pair("platform", "android");
        Pair pair4 = new Pair("deviceName", bv0.i(Build.MANUFACTURER, " ", Build.MODEL));
        Map map = ur5.a;
        Object obj = map.get("major");
        Object obj2 = map.get("minor");
        Object obj3 = map.get("patch");
        Object obj4 = map.get("prerelease");
        String strH = obj4 != null ? pa3.h(obj4, "-") : null;
        if (strH == null) {
            strH = "";
        }
        return x14.U(new Pair[]{pair, pair2, pair3, pair4, new Pair("reactNativeVersion", obj + "." + obj2 + "." + obj3 + strH)});
    }

    public static boolean s(kq1 kq1Var, Editable editable, int i, int i2, boolean z2) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z2) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z3) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z3) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z3 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z4 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z4) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z4) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z4 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                ej7[] ej7VarArr = (ej7[]) editable.getSpans(selectionStart, iMin, ej7.class);
                if (ej7VarArr != null && ej7VarArr.length > 0) {
                    for (ej7 ej7Var : ej7VarArr) {
                        int spanStart = editable.getSpanStart(ej7Var);
                        int spanEnd = editable.getSpanEnd(ej7Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    kq1Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    kq1Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static LinkedHashSet t(String str, String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : strArr) {
            linkedHashSet.add(str + '.' + str2);
        }
        return linkedHashSet;
    }

    public static LinkedHashSet u(String str, String... strArr) {
        return t("java/lang/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static LinkedHashSet v(String str, String... strArr) {
        return t("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public Object A0(se3 se3Var, float f) {
        return bf3.b(se3Var, f);
    }

    @Override // defpackage.x93
    public Object S(Object obj) {
        WritableArray writableArrayCreateArray = null;
        switch (this.x) {
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return obj;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                float[] fArr = (float[]) obj;
                if (fArr != null) {
                    writableArrayCreateArray = Arguments.createArray();
                    for (float f : fArr) {
                        writableArrayCreateArray.pushDouble(f);
                    }
                }
                return writableArrayCreateArray;
            default:
                Record record = (Record) obj;
                if (record != null) {
                    return un2.Z(record, null);
                }
                return null;
        }
    }

    @Override // defpackage.t80
    public byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    public Bitmap b(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    public void c(Object obj) {
        Closeable closeable = (Closeable) obj;
        try {
            Logger logger = ek0.a;
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    ek0.a.log(Level.WARNING, "IOException thrown while closing Closeable.", (Throwable) e);
                }
            }
        } catch (IOException unused) {
        }
    }

    public Object d(sa6 sa6Var) {
        Object objN = sa6Var.n(new nh5(l20.class, Executor.class));
        objN.getClass();
        return to.h((Executor) objN);
    }

    public Iterable e(Object obj) {
        int i = af1.a;
        Collection collectionI = ((bs7) obj).i();
        ArrayList arrayList = new ArrayList(il0.j0(collectionI, 10));
        Iterator it = ((ArrayList) collectionI).iterator();
        while (it.hasNext()) {
            arrayList.add(((bs7) it.next()).m1());
        }
        return arrayList;
    }

    public Object f(p77 p77Var) {
        Intent intent = (Intent) ((Bundle) p77Var.e()).getParcelable("notification_data");
        if (intent != null) {
            return new hk0(intent);
        }
        return null;
    }

    public void g(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.x93
    public i56 getReturnType() {
        switch (this.x) {
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return i56.N;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return i56.L;
            default:
                return i56.H;
        }
    }

    public Bitmap h(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    public Object i(Object obj) {
        ((o46) obj).close();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006f */
    public synchronized String r() {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        Exception e;
        String str;
        String str2 = z;
        if (str2 != null) {
            return str2;
        }
        try {
            try {
                processExec = Runtime.getRuntime().exec(new String[]{"/system/bin/getprop", "metro.host"});
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), Charset.forName("UTF-8")));
                    String str3 = "";
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            str3 = line;
                        } catch (Exception e2) {
                            e = e2;
                            g12.t("lp1", "Failed to query for metro.host prop:", e);
                            z = "";
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (processExec != null) {
                            }
                            str = z;
                            if (str == null) {
                                str = "";
                            }
                            return str;
                        }
                    }
                    z = str3;
                    bufferedReader.close();
                } catch (Exception e3) {
                    bufferedReader = null;
                    e = e3;
                } catch (Throwable th2) {
                    bufferedReader = null;
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            bufferedReader = null;
            e = e4;
            processExec = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            processExec = null;
        }
        processExec.destroy();
        str = z;
        if (str == null) {
            str = "";
        }
        return str;
    }

    public Object t0() {
        return new ArrayList();
    }

    public p36 z(p36 p36Var, hy4 hy4Var) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((hn2) ((bn2) p36Var.get()).x.b).a.d.asReadOnlyBuffer();
        AtomicReference atomicReference = k80.a;
        gs7 gs7Var = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new gs7(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (gs7Var != null && gs7Var.a == 0 && gs7Var.b == gs7Var.c.length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new ob(bArrArray);
    }

    public /* synthetic */ lp1(int i) {
        this.x = i;
    }

    public lp1(d68 d68Var, lg2 lg2Var) {
        this.x = 28;
    }

    public void k() {
    }

    public void j(int i) {
    }
}
