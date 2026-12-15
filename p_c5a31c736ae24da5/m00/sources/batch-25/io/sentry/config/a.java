package io.sentry.config;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.text.Layout;
import android.view.KeyEvent;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.view.ScrollingView;
import com.testranker.android.R;
import defpackage.m17;
import defpackage.t73;
import io.sentry.ILogger;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.gestures.j;
import io.sentry.android.core.internal.util.m;
import io.sentry.android.core.o0;
import io.sentry.android.core.p0;
import io.sentry.android.replay.j0;
import io.sentry.android.replay.v;
import io.sentry.android.replay.viewhierarchy.f;
import io.sentry.android.replay.viewhierarchy.g;
import io.sentry.android.replay.viewhierarchy.h;
import io.sentry.m3;
import io.sentry.n3;
import io.sentry.protocol.d0;
import io.sentry.protocol.i0;
import io.sentry.protocol.r;
import io.sentry.protocol.u;
import io.sentry.protocol.w;
import io.sentry.r5;
import io.sentry.util.o;
import io.sentry.v4;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a {
    public static int A(int i, int i2, String str) {
        if (i < 0 || i2 > str.length() || i >= i2) {
            throw new NumberFormatException(str);
        }
        int i3 = 0;
        for (int i4 = i; i4 < i2; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < '0' || cCharAt > '9') {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i, i2)));
            }
            i3 = ((i3 * 10) + cCharAt) - 48;
        }
        return i3;
    }

    public static long B(String str) {
        int i;
        int iA;
        int i2;
        int i3;
        int iA2;
        int i4;
        boolean z;
        char cCharAt;
        int i5;
        int iA3;
        int i6;
        boolean z2;
        int length = str.length();
        int iA4 = A(0, 4, str);
        int i7 = c(str, 4, '-') ? 5 : 4;
        int i8 = i7 + 2;
        int iA5 = A(i7, i8, str);
        if (c(str, i8, '-')) {
            i8 = i7 + 3;
        }
        int i9 = i8 + 2;
        int iA6 = A(i8, i9, str);
        if (!c(str, i9, 'T')) {
            if (i9 == length) {
                return new GregorianCalendar(iA4, iA5 - 1, iA6).getTimeInMillis();
            }
            char cCharAt2 = str.charAt(i9);
            if (cCharAt2 != 'Z' && cCharAt2 != '+' && cCharAt2 != '-') {
                p70.s("Invalid date separator");
                return 0L;
            }
            char cCharAt3 = str.charAt(i9);
            if (cCharAt3 == 'Z') {
                i5 = i8 + 3;
                z2 = true;
                i6 = 0;
            } else {
                if (cCharAt3 != '+' && cCharAt3 != '-') {
                    p70.s("Invalid time zone indicator");
                    return 0L;
                }
                i2 = cCharAt3 == '+' ? 1 : -1;
                int i10 = i8 + 5;
                int iA7 = A(i8 + 3, i10, str);
                if (c(str, i10, ':')) {
                    i10 = i8 + 6;
                }
                int i11 = i10 + 2;
                if (length >= i11) {
                    iA3 = A(i10, i11, str);
                    i5 = i11;
                } else {
                    i5 = i10;
                    iA3 = 0;
                }
                if (iA7 < 0 || iA7 > 23 || iA3 < 0 || iA3 > 59) {
                    p70.s("Invalid time zone");
                    return 0L;
                }
                i6 = i2 * ((int) ((((long) iA3) * 60000) + (((long) iA7) * 3600000)));
                z2 = false;
            }
            if (!z2 && i5 != length) {
                p70.s("Invalid trailing characters");
                return 0L;
            }
            if (iA4 < 1582 || (iA4 == 1582 && (iA5 < 10 || (iA5 == 10 && iA6 < 15)))) {
                return j(iA4, iA5, iA6, 0, 0, 0, 0, i6);
            }
            F(iA4, iA5, iA6);
            return i(iA4, iA5, iA6, 0, 0, 0, 0, i6);
        }
        F(iA4, iA5, iA6);
        int i12 = i8 + 5;
        int iA8 = A(i8 + 3, i12, str);
        if (c(str, i12, ':')) {
            i12 = i8 + 6;
        }
        int i13 = i12 + 2;
        int iA9 = A(i12, i13, str);
        if (c(str, i13, ':')) {
            i13 = i12 + 3;
        }
        if (length <= i13 || (cCharAt = str.charAt(i13)) == 'Z' || cCharAt == '+' || cCharAt == '-') {
            i = 0;
            iA = 0;
        } else {
            int i14 = i13 + 2;
            iA = A(i13, i14, str);
            if (iA > 59 && iA < 63) {
                iA = 59;
            }
            if (c(str, i14, '.')) {
                int i15 = i13 + 3;
                int length2 = i15;
                while (true) {
                    if (length2 >= str.length()) {
                        length2 = str.length();
                        break;
                    }
                    char cCharAt4 = str.charAt(length2);
                    if (cCharAt4 < '0' || cCharAt4 > '9') {
                        break;
                    }
                    length2++;
                }
                if (length2 == i15) {
                    p70.s("Missing millisecond digits");
                    return 0L;
                }
                int iMin = Math.min(length2, i13 + 6);
                int iA10 = A(i15, iMin, str);
                int i16 = iMin - i15;
                if (i16 == 1) {
                    iA10 *= 100;
                } else if (i16 == 2) {
                    iA10 *= 10;
                }
                int i17 = length2;
                i = iA10;
                i13 = i17;
            } else {
                i13 = i14;
                i = 0;
            }
        }
        if (iA8 < 0 || iA8 > 23 || iA9 < 0 || iA9 > 59 || iA < 0 || iA > 59 || i < 0 || i > 999) {
            p70.s("Invalid time");
            return 0L;
        }
        if (length <= i13) {
            p70.s("No time zone indicator");
            return 0L;
        }
        char cCharAt5 = str.charAt(i13);
        if (cCharAt5 == 'Z') {
            i3 = i13 + 1;
            z = true;
            i4 = 0;
        } else {
            if (cCharAt5 != '+' && cCharAt5 != '-') {
                p70.s("Invalid time zone indicator");
                return 0L;
            }
            i2 = cCharAt5 == '+' ? 1 : -1;
            int i18 = i13 + 3;
            int iA11 = A(i13 + 1, i18, str);
            if (c(str, i18, ':')) {
                i18 = i13 + 4;
            }
            i3 = i18 + 2;
            if (length >= i3) {
                iA2 = A(i18, i3, str);
            } else {
                i3 = i18;
                iA2 = 0;
            }
            if (iA11 < 0 || iA11 > 23 || iA2 < 0 || iA2 > 59) {
                p70.s("Invalid time zone");
                return 0L;
            }
            i4 = i2 * ((int) ((((long) iA2) * 60000) + (((long) iA11) * 3600000)));
            z = false;
        }
        if (z || i3 == length) {
            return (iA4 < 1582 || (iA4 == 1582 && (iA5 < 10 || (iA5 == 10 && iA6 < 15)))) ? j(iA4, iA5, iA6, iA8, iA9, iA, i, i4) : i(iA4, iA5, iA6, iA8, iA9, iA, i, i4);
        }
        p70.s("Invalid trailing characters");
        return 0L;
    }

    public static byte[] C(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr, 0, 1024);
                if (i == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void D(v4 v4Var, n3 n3Var, ILogger iLogger) {
        if (v4Var.x != null) {
            n3Var.y("event_id").v(iLogger, v4Var.x);
        }
        n3Var.y("contexts").v(iLogger, v4Var.y);
        if (v4Var.z != null) {
            n3Var.y("sdk").v(iLogger, v4Var.z);
        }
        if (v4Var.A != null) {
            n3Var.y("request").v(iLogger, v4Var.A);
        }
        AbstractMap abstractMap = v4Var.B;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            n3Var.y("tags").v(iLogger, v4Var.B);
        }
        if (v4Var.C != null) {
            n3Var.y("release").d(v4Var.C);
        }
        if (v4Var.D != null) {
            n3Var.y("environment").d(v4Var.D);
        }
        if (v4Var.E != null) {
            n3Var.y("platform").d(v4Var.E);
        }
        if (v4Var.F != null) {
            n3Var.y("user").v(iLogger, v4Var.F);
        }
        if (v4Var.H != null) {
            n3Var.y("server_name").d(v4Var.H);
        }
        if (v4Var.I != null) {
            n3Var.y("dist").d(v4Var.I);
        }
        List list = v4Var.J;
        if (list != null && !list.isEmpty()) {
            n3Var.y("breadcrumbs").v(iLogger, v4Var.J);
        }
        if (v4Var.K != null) {
            n3Var.y("debug_meta").v(iLogger, v4Var.K);
        }
        AbstractMap abstractMap2 = v4Var.L;
        if (abstractMap2 == null || abstractMap2.isEmpty()) {
            return;
        }
        n3Var.y("extra").v(iLogger, v4Var.L);
    }

    public static final void E(View view, h hVar, vv6 vv6Var, ILogger iLogger, List list) {
        vv6Var.getClass();
        iLogger.getClass();
        if ((view instanceof ViewGroup) && !io.sentry.android.replay.viewhierarchy.b.b(view, hVar, vv6Var, iLogger)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null) {
                    viewGroup.indexOfChild(childAt);
                    h hVarM = m(childAt, hVar, vv6Var);
                    arrayList.add(hVarM);
                    if (list != null && (hVarM instanceof f) && hVarM.e) {
                        list.add(hVarM);
                    }
                    E(childAt, hVarM, vv6Var, iLogger, list);
                }
            }
            hVar.g = arrayList;
        }
    }

    public static void F(int i, int i2, int i3) {
        int i4;
        if (i >= 1 && i2 >= 1 && i2 <= 12 && i3 >= 1) {
            if (i2 != 2) {
                i4 = (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31;
            } else {
                i4 = (i % 4 != 0 || (i % 100 == 0 && i % 400 != 0)) ? 28 : 29;
            }
            if (i3 <= i4) {
                return;
            }
        }
        p70.s("Invalid date");
    }

    public static String a(String str) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new BigInteger("10".concat(str), 16).toByteArray());
            byteBufferWrap.get();
            return String.format("%08x-%04x-%04x-%04x-%04x%08x", Integer.valueOf(byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN).getInt()), Short.valueOf(byteBufferWrap.getShort()), Short.valueOf(byteBufferWrap.getShort()), Short.valueOf(byteBufferWrap.order(ByteOrder.BIG_ENDIAN).getShort()), Short.valueOf(byteBufferWrap.getShort()), Integer.valueOf(byteBufferWrap.getInt()));
        } catch (NumberFormatException | BufferUnderflowException unused) {
            return null;
        }
    }

    public static Bitmap b(Activity activity, io.sentry.util.thread.a aVar, ILogger iLogger, o0 o0Var) {
        boolean z = false;
        if (activity.isFinishing() || activity.isDestroyed()) {
            iLogger.t(r5.DEBUG, "Activity isn't valid, not taking screenshot.", new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            iLogger.t(r5.DEBUG, "Activity window is null, not taking screenshot.", new Object[0]);
            return null;
        }
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            iLogger.t(r5.DEBUG, "DecorView is null, not taking screenshot.", new Object[0]);
            return null;
        }
        View rootView = viewPeekDecorView.getRootView();
        if (rootView == null) {
            iLogger.t(r5.DEBUG, "Root view is null, not taking screenshot.", new Object[0]);
            return null;
        }
        if (rootView.getWidth() <= 0 || rootView.getHeight() <= 0) {
            iLogger.t(r5.DEBUG, "View's width and height is zeroed, not taking screenshot.", new Object[0]);
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rootView.getWidth(), rootView.getHeight(), Bitmap.Config.RGB_565);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            o0Var.getClass();
            int i = Build.VERSION.SDK_INT;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (i >= 26) {
                HandlerThread handlerThread = new HandlerThread("SentryScreenshot");
                handlerThread.start();
                AtomicInteger atomicInteger = new AtomicInteger(-1);
                try {
                    PixelCopy.request(window, bitmapCreateBitmap, new m(atomicInteger, 0, countDownLatch), new Handler(handlerThread.getLooper()));
                    if (countDownLatch.await(1000L, timeUnit) && atomicInteger.get() == 0) {
                        z = true;
                    }
                } catch (Throwable th) {
                    try {
                        iLogger.m(r5.ERROR, "Taking screenshot using PixelCopy failed.", th);
                    } catch (Throwable th2) {
                        handlerThread.quit();
                        throw th2;
                    }
                }
                handlerThread.quit();
                if (!z) {
                    iLogger.t(r5.WARNING, "PixelCopy failed for screenshot capture (result=%d).", new Object[]{Integer.valueOf(atomicInteger.get())});
                    return null;
                }
            } else {
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (aVar.c()) {
                    rootView.draw(canvas);
                    countDownLatch.countDown();
                } else {
                    activity.runOnUiThread(new np0(rootView, canvas, iLogger, countDownLatch, 13));
                }
                if (!countDownLatch.await(1000L, timeUnit)) {
                    return null;
                }
            }
            return bitmapCreateBitmap;
        } catch (Throwable th3) {
            iLogger.m(r5.ERROR, "Taking screenshot failed.", th3);
            return null;
        }
    }

    public static boolean c(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    public static byte[] d(Bitmap bitmap, ILogger iLogger) {
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    bitmap.recycle();
                    if (byteArrayOutputStream.size() <= 0) {
                        iLogger.t(r5.DEBUG, "Screenshot is 0 bytes, not attaching the image.", new Object[0]);
                        byteArrayOutputStream.close();
                        return null;
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                iLogger.m(r5.ERROR, "Compressing bitmap failed.", th3);
            }
        }
        return null;
    }

    public static boolean e(v4 v4Var, String str, m3 m3Var, ILogger iLogger) {
        int i = 8;
        int i2 = 2;
        int i3 = 0;
        switch (str) {
            case "debug_meta":
                v4Var.K = (io.sentry.protocol.f) m3Var.h0(iLogger, new io.sentry.clientreport.a(i));
                return true;
            case "server_name":
                v4Var.H = m3Var.nextStringOrNull();
                return true;
            case "contexts":
                v4Var.y.m(io.sentry.clientreport.a.c(m3Var, iLogger));
                return true;
            case "environment":
                v4Var.D = m3Var.nextStringOrNull();
                return true;
            case "breadcrumbs":
                v4Var.J = m3Var.p0(iLogger, new io.sentry.f(i3));
                return true;
            case "sdk":
                v4Var.z = (u) m3Var.h0(iLogger, new io.sentry.clientreport.a(21));
                return true;
            case "dist":
                v4Var.I = m3Var.nextStringOrNull();
                return true;
            case "tags":
                v4Var.B = io.sentry.util.c.p((Map) m3Var.k0());
                return true;
            case "user":
                v4Var.F = (i0) m3Var.h0(iLogger, new d0(i2));
                return true;
            case "extra":
                v4Var.L = io.sentry.util.c.p((Map) m3Var.k0());
                return true;
            case "event_id":
                v4Var.x = (w) m3Var.h0(iLogger, new io.sentry.clientreport.a(23));
                return true;
            case "release":
                v4Var.C = m3Var.nextStringOrNull();
                return true;
            case "request":
                v4Var.A = (r) m3Var.h0(iLogger, new io.sentry.clientreport.a(19));
                return true;
            case "platform":
                v4Var.E = m3Var.nextStringOrNull();
                return true;
            default:
                return false;
        }
    }

    public static BigDecimal f(double d) {
        return BigDecimal.valueOf(d).setScale(6, RoundingMode.DOWN);
    }

    public static byte[] g(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = io.sentry.vendor.a.b;
        int i = (length / 3) * 4;
        int i2 = length % 3;
        if (i2 == 1) {
            i += 2;
        } else if (i2 == 2) {
            i += 3;
        }
        byte[] bArr3 = new byte[i];
        int i3 = 0;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            int i6 = i3 + 3;
            if (i6 > length) {
                break;
            }
            int i7 = (bArr[i3 + 2] & 255) | ((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8);
            bArr3[i4] = bArr2[(i7 >> 18) & 63];
            bArr3[i4 + 1] = bArr2[(i7 >> 12) & 63];
            bArr3[i4 + 2] = bArr2[(i7 >> 6) & 63];
            bArr3[i4 + 3] = bArr2[i7 & 63];
            int i8 = i4 + 4;
            i5--;
            if (i5 == 0) {
                i4 += 5;
                bArr3[i8] = 10;
                i5 = 19;
            } else {
                i4 = i8;
            }
            i3 = i6;
        }
        if (i3 == length - 1) {
            int i9 = (bArr[i3] & 255) << 4;
            bArr3[i4] = bArr2[(i9 >> 6) & 63];
            bArr3[i4 + 1] = bArr2[i9 & 63];
            return bArr3;
        }
        if (i3 == length - 2) {
            int i10 = ((bArr[i3 + 1] & 255) << 2) | ((bArr[i3] & 255) << 10);
            bArr3[i4] = bArr2[(i10 >> 12) & 63];
            bArr3[i4 + 1] = bArr2[(i10 >> 6) & 63];
            bArr3[i4 + 2] = bArr2[i10 & 63];
        }
        return bArr3;
    }

    public static String h(byte[] bArr) {
        try {
            return new String(g(bArr), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            p70.g(e);
            return null;
        }
    }

    public static long i(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        long j = i - (i2 <= 2 ? 1 : 0);
        long jL = l(j, 400L);
        int i9 = (int) (j - (400 * jL));
        return (((((long) i6) * 1000) + ((((long) i5) * 60000) + ((((long) i4) * 3600000) + ((((jL * 146097) + ((long) ((((i9 / 4) + (i9 * 365)) - (i9 / 100)) + ((((((i2 + (i2 > 2 ? -3 : 9)) * 153) + 2) / 5) + i3) - 1)))) - 719468) * 86400000)))) + ((long) i7)) - ((long) i8);
    }

    public static long j(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(i8, "GMT"));
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, i7);
        return gregorianCalendar.getTimeInMillis();
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0131 */
    public static io.sentry.internal.gestures.b k(SentryAndroidOptions sentryAndroidOptions, View view, float f, float f2, io.sentry.internal.gestures.a aVar) {
        String strS;
        io.sentry.internal.gestures.b bVar;
        List gestureTargetLocators = sentryAndroidOptions.getGestureTargetLocators();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new j(view, f, f2));
        io.sentry.internal.gestures.b bVar2 = null;
        while (!arrayDeque.isEmpty()) {
            j jVar = (j) arrayDeque.poll();
            View view2 = jVar.a;
            float f3 = jVar.c;
            float f4 = jVar.b;
            int width = view2.getWidth();
            int height = view2.getHeight();
            if (f4 >= 0.0f && f4 <= width && f3 >= 0.0f && f3 <= height) {
                if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int scrollX = viewGroup.getScrollX();
                    int scrollY = viewGroup.getScrollY();
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt != null) {
                            float left = (scrollX + f4) - childAt.getLeft();
                            float top = (scrollY + f3) - childAt.getTop();
                            Matrix matrix = childAt.getMatrix();
                            if (matrix != null && !matrix.isIdentity()) {
                                Matrix matrix2 = new Matrix();
                                if (matrix.invert(matrix2)) {
                                    float[] fArr = {left, top};
                                    matrix2.mapPoints(fArr);
                                    float f5 = fArr[0];
                                    top = fArr[1];
                                    left = f5;
                                }
                            }
                            arrayDeque.add(new j(childAt, left, top));
                        }
                    }
                }
                for (int i2 = 0; i2 < gestureTargetLocators.size(); i2++) {
                    io.sentry.android.core.internal.gestures.a aVar2 = (io.sentry.android.core.internal.gestures.a) gestureTargetLocators.get(i2);
                    aVar2.getClass();
                    io.sentry.internal.gestures.a aVar3 = io.sentry.internal.gestures.a.CLICKABLE;
                    if (aVar == aVar3 && view2.isClickable() && view2.getVisibility() == 0) {
                        String strS2 = s(view2);
                        if (strS2 == null) {
                            bVar = null;
                        } else {
                            bVar = new io.sentry.internal.gestures.b(view2, o(view2), strS2);
                        }
                    } else if (aVar != io.sentry.internal.gestures.a.SCROLLABLE) {
                        bVar = null;
                    } else if (((!((Boolean) aVar2.a.a()).booleanValue() ? false : ScrollingView.class.isAssignableFrom(view2.getClass())) || AbsListView.class.isAssignableFrom(view2.getClass()) || ScrollView.class.isAssignableFrom(view2.getClass())) && view2.getVisibility() == 0 && (strS = s(view2)) != null) {
                        bVar = new io.sentry.internal.gestures.b(view2, o(view2), strS);
                    } else {
                        bVar = null;
                    }
                    if (bVar != null) {
                        if (aVar == aVar3) {
                            bVar2 = bVar;
                        } else if (aVar == io.sentry.internal.gestures.a.SCROLLABLE) {
                            return bVar;
                        }
                    }
                }
            }
        }
        return bVar2;
    }

    public static long l(long j, long j2) {
        int i;
        long j3 = j / j2;
        return (j - (j2 * j3) != 0 && (i = ((int) ((j ^ j2) >> 63)) | 1) < 0) ? j3 + ((long) i) : j3;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x020d */
    /* JADX WARN: Code duplicated, block: B:142:0x0157 */
    /* JADX WARN: Code duplicated, block: B:143:0x0139 */
    /* JADX WARN: Code duplicated, block: B:144:0x0157 */
    /* JADX WARN: Code duplicated, block: B:145:0x0150 */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1 */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa */
    /* JADX WARN: Code duplicated, block: B:62:0x011c */
    /* JADX WARN: Code duplicated, block: B:64:0x0129 */
    /* JADX WARN: Code duplicated, block: B:67:0x0134 */
    /* JADX WARN: Code duplicated, block: B:70:0x0146 */
    /* JADX WARN: Code duplicated, block: B:73:0x0152 */
    public static h m(View view, h hVar, vv6 vv6Var) {
        Pair pair;
        boolean z;
        boolean z2;
        Drawable drawable;
        Bitmap bitmap;
        int extendedPaddingTop;
        Object tag;
        String str;
        String str2;
        boolean zEquals;
        Class<?> superclass;
        CopyOnWriteArraySet copyOnWriteArraySet;
        Class<?> superclass2;
        CopyOnWriteArraySet copyOnWriteArraySet2;
        String lowerCase;
        vv6Var.getClass();
        if (view.isAttachedToWindow() && view.getWindowVisibility() == 0) {
            Object parent = view;
            while (true) {
                if (!(parent instanceof View)) {
                    Rect rect = new Rect();
                    pair = new Pair(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
                    break;
                }
                float fA = Build.VERSION.SDK_INT >= 29 ? p0.a((View) parent) : 1.0f;
                View view2 = (View) parent;
                if (view2.getAlpha() <= 0.0f || fA <= 0.0f || view2.getVisibility() != 0) {
                    pair = new Pair(Boolean.FALSE, null);
                    break;
                }
                parent = view2.getParent();
            }
        } else {
            pair = new Pair(Boolean.FALSE, null);
        }
        boolean zBooleanValue = ((Boolean) pair.x).booleanValue();
        Rect rect2 = (Rect) pair.y;
        if (zBooleanValue) {
            Object tag2 = view.getTag();
            String str3 = tag2 instanceof String ? (String) tag2 : null;
            if (str3 != null) {
                String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (m17.j0(lowerCase2, "sentry-unmask", false)) {
                    vv6Var.p();
                    z = false;
                } else {
                    if (t73.d(view.getTag(R.id.sentry_privacy), "unmask")) {
                        vv6Var.p();
                    } else {
                        tag = view.getTag();
                        if (tag instanceof String) {
                            str = (String) tag;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (m17.j0(lowerCase, "sentry-mask", false)) {
                                vv6Var.p();
                            } else if (t73.d(view.getTag(R.id.sentry_privacy), "mask")) {
                                vv6Var.p();
                            } else {
                                str2 = vv6Var.a;
                                if (str2 == null) {
                                    zEquals = false;
                                } else {
                                    zEquals = view.getClass().getName().equals(str2);
                                }
                                if (!zEquals || view.getParent() == null) {
                                    superclass = view.getClass();
                                    copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                    copyOnWriteArraySet.getClass();
                                    while (true) {
                                        if (superclass != null) {
                                            superclass2 = view.getClass();
                                            copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                            copyOnWriteArraySet2.getClass();
                                            while (true) {
                                                if (superclass2 != null) {
                                                    if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                        superclass2 = superclass2.getSuperclass();
                                                    }
                                                }
                                            }
                                        } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                            superclass = superclass.getSuperclass();
                                        }
                                    }
                                } else {
                                    ViewParent parent2 = view.getParent();
                                    parent2.getClass();
                                    String str4 = vv6Var.b;
                                    if (!(str4 == null ? false : parent2.getClass().getName().equals(str4))) {
                                        superclass = view.getClass();
                                        copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                        copyOnWriteArraySet.getClass();
                                        while (true) {
                                            if (superclass != null) {
                                                superclass2 = view.getClass();
                                                copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                                copyOnWriteArraySet2.getClass();
                                                while (true) {
                                                    if (superclass2 != null) {
                                                        if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                            superclass2 = superclass2.getSuperclass();
                                                        }
                                                    }
                                                }
                                            } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                                superclass = superclass.getSuperclass();
                                            }
                                        }
                                    }
                                }
                            }
                            z = true;
                        } else {
                            if (t73.d(view.getTag(R.id.sentry_privacy), "mask")) {
                                vv6Var.p();
                            } else {
                                str2 = vv6Var.a;
                                if (str2 == null) {
                                    zEquals = false;
                                } else {
                                    zEquals = view.getClass().getName().equals(str2);
                                }
                                if (zEquals) {
                                    superclass = view.getClass();
                                    copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                    copyOnWriteArraySet.getClass();
                                    while (true) {
                                        if (superclass != null) {
                                            superclass2 = view.getClass();
                                            copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                            copyOnWriteArraySet2.getClass();
                                            while (true) {
                                                if (superclass2 != null) {
                                                    if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                        superclass2 = superclass2.getSuperclass();
                                                    }
                                                }
                                            }
                                        } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                            superclass = superclass.getSuperclass();
                                        }
                                    }
                                } else {
                                    superclass = view.getClass();
                                    copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                    copyOnWriteArraySet.getClass();
                                    while (true) {
                                        if (superclass != null) {
                                            superclass2 = view.getClass();
                                            copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                            copyOnWriteArraySet2.getClass();
                                            while (true) {
                                                if (superclass2 != null) {
                                                    if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                        superclass2 = superclass2.getSuperclass();
                                                    }
                                                }
                                            }
                                        } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                            superclass = superclass.getSuperclass();
                                        }
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                    z = false;
                }
            } else {
                if (t73.d(view.getTag(R.id.sentry_privacy), "unmask")) {
                    vv6Var.p();
                } else {
                    tag = view.getTag();
                    if (tag instanceof String) {
                        str = (String) tag;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        lowerCase = str.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (m17.j0(lowerCase, "sentry-mask", false)) {
                            vv6Var.p();
                        } else if (t73.d(view.getTag(R.id.sentry_privacy), "mask")) {
                            vv6Var.p();
                        } else {
                            str2 = vv6Var.a;
                            if (str2 == null) {
                                zEquals = false;
                            } else {
                                zEquals = view.getClass().getName().equals(str2);
                            }
                            if (zEquals) {
                                superclass = view.getClass();
                                copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                copyOnWriteArraySet.getClass();
                                while (true) {
                                    if (superclass != null) {
                                        superclass2 = view.getClass();
                                        copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                        copyOnWriteArraySet2.getClass();
                                        while (true) {
                                            if (superclass2 != null) {
                                                if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                    superclass2 = superclass2.getSuperclass();
                                                }
                                            }
                                        }
                                    } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                        superclass = superclass.getSuperclass();
                                    }
                                }
                            } else {
                                superclass = view.getClass();
                                copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                copyOnWriteArraySet.getClass();
                                while (true) {
                                    if (superclass != null) {
                                        superclass2 = view.getClass();
                                        copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                        copyOnWriteArraySet2.getClass();
                                        while (true) {
                                            if (superclass2 != null) {
                                                if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                    superclass2 = superclass2.getSuperclass();
                                                }
                                            }
                                        }
                                    } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                        superclass = superclass.getSuperclass();
                                    }
                                }
                            }
                        }
                        z = true;
                    } else {
                        if (t73.d(view.getTag(R.id.sentry_privacy), "mask")) {
                            vv6Var.p();
                        } else {
                            str2 = vv6Var.a;
                            if (str2 == null) {
                                zEquals = false;
                            } else {
                                zEquals = view.getClass().getName().equals(str2);
                            }
                            if (zEquals) {
                                superclass = view.getClass();
                                copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                copyOnWriteArraySet.getClass();
                                while (true) {
                                    if (superclass != null) {
                                        superclass2 = view.getClass();
                                        copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                        copyOnWriteArraySet2.getClass();
                                        while (true) {
                                            if (superclass2 != null) {
                                                if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                    superclass2 = superclass2.getSuperclass();
                                                }
                                            }
                                        }
                                    } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                        superclass = superclass.getSuperclass();
                                    }
                                }
                            } else {
                                superclass = view.getClass();
                                copyOnWriteArraySet = (CopyOnWriteArraySet) vv6Var.d;
                                copyOnWriteArraySet.getClass();
                                while (true) {
                                    if (superclass != null) {
                                        superclass2 = view.getClass();
                                        copyOnWriteArraySet2 = (CopyOnWriteArraySet) vv6Var.c;
                                        copyOnWriteArraySet2.getClass();
                                        while (true) {
                                            if (superclass2 != null) {
                                                if (copyOnWriteArraySet2.contains(superclass2.getName())) {
                                                    superclass2 = superclass2.getSuperclass();
                                                }
                                            }
                                        }
                                    } else if (copyOnWriteArraySet.contains(superclass.getName())) {
                                        superclass = superclass.getSuperclass();
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                z = false;
            }
        } else {
            z = false;
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            Layout layout = textView.getLayout();
            io.sentry.d dVar = layout != null ? new io.sentry.d(layout) : null;
            int currentTextColor = textView.getCurrentTextColor() | (-16777216);
            int totalPaddingLeft = textView.getTotalPaddingLeft();
            try {
                extendedPaddingTop = textView.getTotalPaddingTop();
            } catch (NullPointerException unused) {
                extendedPaddingTop = textView.getExtendedPaddingTop();
            }
            textView.getX();
            textView.getY();
            float f = 0.0f;
            int width = textView.getWidth();
            int i = extendedPaddingTop;
            int height = textView.getHeight();
            if (hVar != null) {
                f = hVar.c;
            }
            return new g(dVar, Integer.valueOf(currentTextColor), totalPaddingLeft, i, width, height, textView.getElevation() + f, hVar, z, zBooleanValue, rect2);
        }
        boolean z3 = z;
        if (!(view instanceof ImageView)) {
            if (!(view instanceof SurfaceView)) {
                view.getX();
                view.getY();
                return new io.sentry.android.replay.viewhierarchy.d(view.getWidth(), view.getHeight(), (hVar != null ? hVar.c : 0.0f) + view.getElevation(), hVar, z3, zBooleanValue, rect2);
            }
            WeakReference weakReference = new WeakReference(view);
            SurfaceView surfaceView = (SurfaceView) view;
            surfaceView.getX();
            surfaceView.getY();
            return new f(weakReference, surfaceView.getWidth(), surfaceView.getHeight(), surfaceView.getElevation() + (hVar != null ? hVar.c : 0.0f), hVar, z3, zBooleanValue, rect2);
        }
        ImageView imageView = (ImageView) view;
        imageView.getX();
        imageView.getY();
        int width2 = imageView.getWidth();
        int height2 = imageView.getHeight();
        float elevation = imageView.getElevation() + (hVar != null ? hVar.c : 0.0f);
        if (!z3 || (drawable = imageView.getDrawable()) == null) {
            z2 = false;
        } else {
            if (!(drawable instanceof InsetDrawable ? true : drawable instanceof ColorDrawable ? true : drawable instanceof VectorDrawable ? true : drawable instanceof GradientDrawable) && (!(drawable instanceof BitmapDrawable) || ((bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && !bitmap.isRecycled() && bitmap.getHeight() > 10 && bitmap.getWidth() > 10))) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return new io.sentry.android.replay.viewhierarchy.e(width2, height2, elevation, hVar, z2, zBooleanValue, rect2);
    }

    public static String n() {
        byte[] bArr = new byte[16];
        o.a().b(bArr);
        byte b = (byte) (bArr[6] & 15);
        bArr[6] = b;
        bArr[6] = (byte) (b | 64);
        byte b2 = (byte) (bArr[8] & 63);
        bArr[8] = b2;
        bArr[8] = (byte) (b2 | 128);
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < 8; i++) {
            j2 = (j2 << 8) | ((long) (bArr[i] & 255));
        }
        for (int i2 = 8; i2 < 16; i2++) {
            j = (j << 8) | ((long) (bArr[i2] & 255));
        }
        return io.sentry.util.r.b(new UUID(j2, j));
    }

    public static String o(KeyEvent.Callback callback) {
        if (callback == null) {
            return null;
        }
        String canonicalName = callback.getClass().getCanonicalName();
        return canonicalName != null ? canonicalName : callback.getClass().getSimpleName();
    }

    public static Date p(String str) {
        try {
            return new Date(B(str));
        } catch (IllegalArgumentException unused) {
            p70.s(dr0.i("timestamp is not ISO format ", str));
            return null;
        }
    }

    public static Date q(String str) {
        try {
            return new Date(new BigDecimal(str).setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
        } catch (NumberFormatException unused) {
            p70.s(dr0.i("timestamp is not millis format ", str));
            return null;
        }
    }

    public static final Window r(View view) throws IllegalAccessException {
        Field field;
        view.getClass();
        Lazy lazy = j0.a;
        View rootView = view.getRootView();
        rootView.getClass();
        Class cls = (Class) j0.a.getValue();
        if (cls == null || !cls.isInstance(rootView) || (field = (Field) j0.b.getValue()) == null) {
            return null;
        }
        Object obj = field.get(rootView);
        obj.getClass();
        return (Window) obj;
    }

    public static String s(View view) {
        int id = view.getId();
        if (id != -1 && (((-16777216) & id) != 0 || (16777215 & id) == 0)) {
            Resources resources = view.getContext().getResources();
            if (resources == null) {
                return "";
            }
            try {
                return resources.getResourceEntryName(id);
            } catch (Resources.NotFoundException unused) {
            }
        }
        return null;
    }

    public static String u(Date date) {
        return v(date.getTime());
    }

    public static String v(long j) {
        if (j < -12219292800000L) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
            gregorianCalendar.setTimeInMillis(j);
            StringBuilder sb = new StringBuilder(24);
            z(sb, gregorianCalendar.get(1), 4);
            sb.append('-');
            z(sb, gregorianCalendar.get(2) + 1, 2);
            sb.append('-');
            z(sb, gregorianCalendar.get(5), 2);
            sb.append('T');
            z(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            z(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            z(sb, gregorianCalendar.get(13), 2);
            sb.append('.');
            z(sb, gregorianCalendar.get(14), 3);
            sb.append('Z');
            return sb.toString();
        }
        long jL = l(j, 86400000L);
        int iL = (int) (j - (l(j, 86400000L) * 86400000));
        long j2 = jL + 719468;
        long jL2 = l(j2, 146097L);
        int i = (int) (j2 - (146097 * jL2));
        int i2 = (((i / 36524) + (i - (i / 1460))) - (i / 146096)) / 365;
        int i3 = (int) ((jL2 * 400) + ((long) i2));
        int i4 = i - (((i2 / 4) + (i2 * 365)) - (i2 / 100));
        int i5 = ((i4 * 5) + 2) / 153;
        int i6 = (i4 - (((i5 * 153) + 2) / 5)) + 1;
        int i7 = i5 < 10 ? i5 + 3 : i5 - 9;
        int[] iArr = {i3 + (i7 <= 2 ? 1 : 0), i7, i6};
        int i8 = iL / 3600000;
        int i9 = iL - (3600000 * i8);
        int i10 = i9 / 60000;
        int i11 = i9 - (60000 * i10);
        int i12 = i11 / 1000;
        StringBuilder sb2 = new StringBuilder(24);
        z(sb2, iArr[0], 4);
        sb2.append('-');
        z(sb2, iArr[1], 2);
        sb2.append('-');
        z(sb2, iArr[2], 2);
        sb2.append('T');
        z(sb2, i8, 2);
        sb2.append(':');
        z(sb2, i10, 2);
        sb2.append(':');
        z(sb2, i12, 2);
        sb2.append('.');
        z(sb2, i11 - (i12 * 1000), 3);
        sb2.append('Z');
        return sb2.toString();
    }

    public static boolean w(Context context) {
        io.sentry.util.c.s(context, "The application context is required.");
        return context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    public static final boolean x(io.sentry.android.replay.w wVar, io.sentry.android.replay.w wVar2) {
        wVar.getClass();
        wVar2.getClass();
        switch (v.a[wVar.ordinal()]) {
            case 1:
                return wVar2 == io.sentry.android.replay.w.STARTED || wVar2 == io.sentry.android.replay.w.CLOSED;
            case 2:
                return wVar2 == io.sentry.android.replay.w.PAUSED || wVar2 == io.sentry.android.replay.w.STOPPED || wVar2 == io.sentry.android.replay.w.CLOSED;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return wVar2 == io.sentry.android.replay.w.PAUSED || wVar2 == io.sentry.android.replay.w.STOPPED || wVar2 == io.sentry.android.replay.w.CLOSED;
            case 4:
                return wVar2 == io.sentry.android.replay.w.RESUMED || wVar2 == io.sentry.android.replay.w.STOPPED || wVar2 == io.sentry.android.replay.w.CLOSED;
            case 5:
                return wVar2 == io.sentry.android.replay.w.STARTED || wVar2 == io.sentry.android.replay.w.CLOSED;
            default:
                c82.b();
            case 6:
                return false;
        }
    }

    public static void z(StringBuilder sb, int i, int i2) {
        if (i < 0) {
            sb.append('-');
            z(sb, -i, i2);
            return;
        }
        String string = Integer.toString(i);
        for (int length = i2 - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
    }

    public abstract int t();

    public abstract boolean y();
}
