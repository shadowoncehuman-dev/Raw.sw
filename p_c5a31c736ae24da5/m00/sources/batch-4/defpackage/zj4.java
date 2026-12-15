package defpackage;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.Rational;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.media3.ui.PlayerView;
import com.github.penfeizhou.animation.io.Reader;
import com.testranker.android.R;
import expo.modules.video.VideoView;
import expo.modules.video.enums.ContentFit;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.IDN;
import java.net.InetAddress;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import org.aomedia.avif.android.AvifDecoder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zj4 implements ur1, jr6 {
    public static boolean a = false;
    public static t06 b = t06.x;
    public static final dd3 c = new dd3(2);
    public static int d = 1;

    public static void A(File file, File file2) throws g82 {
        Throwable e82Var;
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        if (file2.exists()) {
            e82Var = new e82(file2.getAbsolutePath());
        } else if (file.getParentFile().exists()) {
            e82Var = !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null;
        } else {
            e82Var = new f82(file.getAbsolutePath());
        }
        g82 g82Var = new g82("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath());
        g82Var.initCause(e82Var);
        throw g82Var;
    }

    public static final void B(View view) {
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                B(childAt);
            }
        }
    }

    public static final Object C(Function2 function2) {
        Thread.interrupted();
        return qj8.y(ar1.x, new li(25, null, function2));
    }

    public static void D(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            q5.e(window, z);
        } else {
            if (i >= 30) {
                q5.d(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static void E(TextView textView, int i) {
        qj8.d(i);
        if (Build.VERSION.SDK_INT >= 28) {
            lt0.r(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void F(TextView textView, int i) {
        qj8.d(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static void G(TextView textView, int i) {
        qj8.d(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public static final String H(String str) {
        int i;
        str.getClass();
        int i2 = 0;
        int i3 = -1;
        if (m17.j0(str, ":", false)) {
            InetAddress inetAddressN = (u17.h0(str, "[", false) && u17.a0(str, "]", false)) ? n(1, str.length() - 1, str) : n(0, str.length(), str);
            if (inetAddressN != null) {
                byte[] address = inetAddressN.getAddress();
                if (address.length != 16) {
                    if (address.length == 4) {
                        return inetAddressN.getHostAddress();
                    }
                    p70.g(d37.i('\'', "Invalid IPv6 address: '", str));
                    return null;
                }
                int i4 = 0;
                int i5 = 0;
                while (i4 < address.length) {
                    int i6 = i4;
                    while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                        i6 += 2;
                    }
                    int i7 = i6 - i4;
                    if (i7 > i5 && i7 >= 4) {
                        i3 = i4;
                        i5 = i7;
                    }
                    i4 = i6 + 2;
                }
                v50 v50Var = new v50();
                while (i2 < address.length) {
                    if (i2 == i3) {
                        v50Var.F0(58);
                        i2 += i5;
                        if (i2 == 16) {
                            v50Var.F0(58);
                        }
                    } else {
                        if (i2 > 0) {
                            v50Var.F0(58);
                        }
                        byte b2 = address[i2];
                        byte[] bArr = rq7.a;
                        v50Var.H0(((b2 & 255) << 8) | (address[i2 + 1] & 255));
                        i2 += 2;
                    }
                }
                return v50Var.u0();
            }
        } else {
            try {
                String ascii = IDN.toASCII(str);
                ascii.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = ascii.toLowerCase(locale);
                lowerCase.getClass();
                if (lowerCase.length() != 0) {
                    int length = lowerCase.length();
                    for (0; i < length; i + 1) {
                        char cCharAt = lowerCase.charAt(i);
                        i = (t73.g(cCharAt, 31) > 0 && t73.g(cCharAt, 127) < 0 && m17.p0(" #%/:?@[\\]", cCharAt, 0, 6) == -1) ? i + 1 : 0;
                    }
                    return lowerCase;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    public static ActionMode.Callback I(ActionMode.Callback callback) {
        return (!(callback instanceof w97) || Build.VERSION.SDK_INT < 26) ? callback : ((w97) callback).a;
    }

    public static ActionMode.Callback J(ActionMode.Callback callback, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof w97) || callback == null) ? callback : new w97(callback, textView);
    }

    public static final nt0 c(fv0 fv0Var) {
        if (fv0Var.get(so4.G) == null) {
            fv0Var = fv0Var.plus(qx4.a());
        }
        return new nt0(fv0Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b */
    public static final void d(Activity activity, boolean z, Rational rational) {
        if (rational != null) {
            double dFloatValue = rational.floatValue();
            if (0.41841d > dFloatValue || dFloatValue > 2.39d) {
                rational = null;
            }
        } else {
            rational = null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            VideoView.Companion.getClass();
            if (vv7.a(activity)) {
                PictureInPictureParams.Builder builderE = lo4.e();
                if (rational != null) {
                    builderE.setAspectRatio(rational);
                }
                if (i >= 31) {
                    try {
                        h64.c(builderE, z).getClass();
                    } catch (NoSuchMethodError e) {
                        Log.w("ExpoVideo", "PictureInPictureParams.Builder.setAutoEnterEnabled is missing on this device, skipping auto-enter PiP setup", e);
                    }
                }
                try {
                    activity.setPictureInPictureParams(builderE.build());
                } catch (IllegalStateException unused) {
                    Log.e("ExpoVideo", "Current activity does not support picture-in-picture. Make sure you have configured the `expo-video` config plugin correctly.");
                }
            }
        }
    }

    public static final void e(Activity activity, Rect rect) {
        if (Build.VERSION.SDK_INT >= 26) {
            VideoView.Companion.getClass();
            if (vv7.a(activity)) {
                try {
                    activity.setPictureInPictureParams(lo4.e().setSourceRectHint(rect).build());
                } catch (IllegalStateException unused) {
                    Log.e("ExpoVideo", "Current activity does not support picture-in-picture. Make sure you have configured the `expo-video` config plugin correctly.");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object f(List list, tt0 tt0Var) {
        if (list.isEmpty()) {
            return dr1.x;
        }
        lc1[] lc1VarArr = (lc1[]) list.toArray(new lc1[0]);
        cv cvVar = new cv(lc1VarArr);
        xc0 xc0Var = new xc0(1, ej2.u(tt0Var));
        xc0Var.u();
        int length = lc1VarArr.length;
        av[] avVarArr = new av[length];
        for (int i = 0; i < length; i++) {
            ny6 ny6Var = lc1VarArr[i];
            ny6Var.start();
            av avVar = new av(cvVar, xc0Var);
            avVar.F = qx4.G(ny6Var, true, avVar);
            avVarArr[i] = avVar;
        }
        bv bvVar = new bv(avVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            avVarArr[i2].u(bvVar);
        }
        if (xc0Var.t() instanceof mp4) {
            xc0Var.x(bvVar);
        } else {
            bvVar.a();
        }
        return xc0Var.s();
    }

    public static void g(View view, uu5 uu5Var, List list, View[] viewArr) {
        int iIndexOf;
        list.getClass();
        Object tag = view.getTag(R.id.view_tag_native_id);
        view.setTag(R.id.accessibility_order_parent, uu5Var);
        if (gl0.w0(list, tag) && (iIndexOf = list.indexOf(tag)) != -1) {
            viewArr[iIndexOf] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                g(childAt, uu5Var, list, viewArr);
            }
        }
    }

    public static final Rational h(nv7 nv7Var, int i, int i2, ContentFit contentFit) {
        nv7Var.getClass();
        contentFit.getClass();
        Rational rational = contentFit == ContentFit.CONTAIN ? new Rational(nv7Var.a, nv7Var.b) : new Rational(i, i2);
        Rational rational2 = new Rational(239, 100);
        Rational rational3 = new Rational(100, 239);
        if (rational.floatValue() > rational2.floatValue()) {
            return rational2;
        }
        return rational.floatValue() < rational3.floatValue() ? rational3 : rational;
    }

    public static final Rect i(PlayerView playerView) {
        playerView.getClass();
        Rect rect = new Rect();
        View videoSurfaceView = playerView.getVideoSurfaceView();
        if (videoSurfaceView != null) {
            videoSurfaceView.getGlobalVisibleRect(rect);
        }
        int[] iArr = new int[2];
        View videoSurfaceView2 = playerView.getVideoSurfaceView();
        if (videoSurfaceView2 != null) {
            videoSurfaceView2.getLocationOnScreen(iArr);
        }
        int i = rect.bottom - rect.top;
        int i2 = iArr[1];
        rect.top = i2;
        rect.bottom = i2 + i;
        return rect;
    }

    public static final void j(nv0 nv0Var, CancellationException cancellationException) {
        wb3 wb3Var = (wb3) nv0Var.a().get(so4.G);
        if (wb3Var != null) {
            wb3Var.i(cancellationException);
        } else {
            c82.q(nv0Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static final void k(View view) {
        Boolean bool = (Boolean) view.getTag(R.id.original_focusability);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (((View) view.getTag(R.id.accessibility_order_parent)) != null) {
            view.setTag(R.id.accessibility_order_parent, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                k(childAt);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4 */
    /* JADX WARN: Multi-variable type inference failed */
    public static String l(tk2 tk2Var, int i) {
        String strB;
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        tk2Var.getClass();
        StringBuilder sb = new StringBuilder();
        if (z2) {
            if (tk2Var instanceof as0) {
                strB = "<init>";
            } else {
                strB = ((g51) tk2Var).getName().b();
                strB.getClass();
            }
            sb.append(strB);
        }
        sb.append("(");
        so3 so3VarU = tk2Var.U();
        gl2 gl2Var = gl2.y;
        if (so3VarU != null) {
            vn3 type = so3VarU.getType();
            type.getClass();
            sb.append((fh3) vl8.C(type, zh7.k, gl2Var));
        }
        Iterator it = tk2Var.K().iterator();
        while (it.hasNext()) {
            vn3 type2 = ((bs7) it.next()).getType();
            type2.getClass();
            sb.append((fh3) vl8.C(type2, zh7.k, gl2Var));
        }
        sb.append(")");
        if (z) {
            if (tk2Var instanceof as0) {
                sb.append("V");
            } else {
                vn3 returnType = tk2Var.getReturnType();
                returnType.getClass();
                vi4 vi4Var = gn3.e;
                if (gn3.E(returnType, uy6.d)) {
                    vn3 returnType2 = tk2Var.getReturnType();
                    returnType2.getClass();
                    if (!oi7.e(returnType2) && !(tk2Var instanceof ud5)) {
                        sb.append("V");
                    }
                }
                vn3 returnType3 = tk2Var.getReturnType();
                returnType3.getClass();
                sb.append((fh3) vl8.C(returnType3, zh7.k, gl2Var));
            }
        }
        return sb.toString();
    }

    public static final String m(db0 db0Var) {
        db0Var.getClass();
        if (!ye1.n(db0Var)) {
            f51 f51VarH = db0Var.h();
            if4 if4Var = f51VarH instanceof if4 ? (if4) f51VarH : null;
            if (if4Var != null && !if4Var.getName().y) {
                db0 db0VarA = db0Var.a();
                wp6 wp6Var = db0VarA instanceof wp6 ? (wp6) db0VarA : null;
                if (wp6Var != null) {
                    String strL = l(wp6Var, 3);
                    String str = gb3.a;
                    uh0 uh0VarG = gb3.g(af1.g(if4Var).a);
                    return (uh0VarG != null ? tf3.e(uh0VarG) : vl8.d(if4Var, lp1.J)) + '.' + strL;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 */
    public static final InetAddress n(int i, int i2, String str) {
        int i3;
        int i4;
        int iQ;
        byte[] bArr = new byte[16];
        int i5 = i;
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        while (i5 < i2) {
            if (i6 == 16) {
                return null;
            }
            int i9 = i5 + 2;
            if (i9 <= i2 && u17.g0(i5, str, "::", false)) {
                if (i7 != -1) {
                    return null;
                }
                i6 += 2;
                i7 = i6;
                if (i9 == i2) {
                    break;
                }
                i8 = i9;
                i3 = 0;
                i5 = i8;
                while (i5 < i2) {
                    iQ = rq7.q(str.charAt(i5));
                    if (iQ != -1) {
                        break;
                        break;
                    }
                    i3 = (i3 << 4) + iQ;
                    i5++;
                }
                i4 = i5 - i8;
                return i4 == 0 ? null : null;
            }
            if (i6 != 0) {
                if (!u17.g0(i5, str, ":", false)) {
                    if (!u17.g0(i5, str, ".", false)) {
                        return null;
                    }
                    int i10 = i6 - 2;
                    int i11 = i10;
                    while (i8 < i2) {
                        if (i11 == 16) {
                            return null;
                        }
                        if (i11 != i10) {
                            if (str.charAt(i8) != '.') {
                                return null;
                            }
                            i8++;
                        }
                        int i12 = 0;
                        int i13 = i8;
                        while (i13 < i2) {
                            char cCharAt = str.charAt(i13);
                            if (t73.g(cCharAt, 48) < 0 || t73.g(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i12 == 0 && i8 != i13) || (i12 = ((i12 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i13++;
                        }
                        if (i13 - i8 == 0) {
                            return null;
                        }
                        bArr[i11] = (byte) i12;
                        i11++;
                        i8 = i13;
                    }
                    if (i11 != i6 + 2) {
                        return null;
                    }
                    i6 += 2;
                    break;
                }
                i5++;
            }
            i8 = i5;
            i3 = 0;
            i5 = i8;
            while (i5 < i2) {
                iQ = rq7.q(str.charAt(i5));
                if (iQ != -1) {
                    break;
                }
                i3 = (i3 << 4) + iQ;
                i5++;
            }
            i4 = i5 - i8;
            if (i4 == 0 && i4 <= 4) {
                int i14 = i6 + 1;
                bArr[i6] = (byte) (255 & (i3 >>> 8));
                i6 += 2;
                bArr[i14] = (byte) (i3 & 255);
            }
        }
        if (i6 != 16) {
            if (i7 == -1) {
                return null;
            }
            int i15 = i6 - i7;
            System.arraycopy(bArr, i7, bArr, 16 - i15, i15);
            Arrays.fill(bArr, i7, (16 - i6) + i7, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static void o(View view, List list) {
        if (!gl0.w0(list, view.getTag(R.id.view_tag_native_id))) {
            if (view.getTag(R.id.original_focusability) == null) {
                view.setTag(R.id.original_focusability, Boolean.valueOf(view.isFocusable()));
            }
            view.setFocusable(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                o(childAt, list);
            }
        }
    }

    public static synchronized void p() {
        if (!a) {
            ak4.t("native-imagetranscoder");
            a = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v12, types: [f31] */
    /* JADX WARN: Type inference failed for: r2v13, types: [f31] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static h54 q(w21 w21Var, String str, byte[] bArr, Map map) throws Throwable {
        Throwable th;
        Exception e;
        av2 e2;
        ?? r5;
        Map map2;
        List list;
        h07 h07Var = new h07(w21Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri uri = Uri.parse(str);
        t78.o(uri, "The uri must be set.");
        f31 f31Var = new f31(uri, 0L, 2, bArr, map, 0L, -1L, null, 1);
        f31 f31Var2 = f31Var;
        int i = 0;
        ?? r2 = f31Var;
        ?? r6 = f31Var;
        while (true) {
            try {
                try {
                    try {
                        a31 a31Var = new a31(h07Var, f31Var2);
                        try {
                            byte[] bArrB = p80.b(a31Var);
                            try {
                                r5 = r2;
                                r2 = a31Var;
                                try {
                                    au3 au3Var = new au3(r5, h07Var.z, h07Var.A, SystemClock.elapsedRealtime(), 0L, bArrB.length);
                                    ba5 ba5Var = new ba5();
                                    ba5Var.x = bArrB;
                                    ba5Var.y = au3Var;
                                    h54 h54Var = new h54(ba5Var);
                                    sq7.h(r2);
                                    return h54Var;
                                } catch (av2 e3) {
                                    e2 = e3;
                                    int i2 = e2.z;
                                    String str2 = null;
                                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e2.A) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                                        str2 = (String) list.get(0);
                                    }
                                    if (str2 == null) {
                                        throw e2;
                                    }
                                    i++;
                                    e31 e31VarA = f31Var2.a();
                                    e31VarA.a = Uri.parse(str2);
                                    f31 f31VarA = e31VarA.a();
                                    sq7.h(r2);
                                    r2 = r5;
                                    r6 = r5;
                                    f31Var2 = f31VarA;
                                    sq7.h(r2);
                                    throw th;
                                }
                            } catch (av2 e4) {
                                e2 = e4;
                                r5 = r2;
                                r2 = a31Var;
                            } catch (Throwable th2) {
                                th = th2;
                                r2 = a31Var;
                                sq7.h(r2);
                                throw th;
                            }
                        } catch (av2 e5) {
                            e2 = e5;
                            r5 = r2;
                            r2 = a31Var;
                        } catch (Throwable th3) {
                            th = th3;
                            r2 = a31Var;
                        }
                        r2 = r5;
                        r6 = r5;
                        f31Var2 = f31VarA;
                    } catch (Exception e6) {
                        e = e6;
                        r6 = r2;
                        throw new i54(r6, h07Var.z, h07Var.x.q(), h07Var.y, e);
                    }
                } catch (Exception e7) {
                    e = e7;
                    throw new i54(r6, h07Var.z, h07Var.x.q(), h07Var.y, e);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public static c02 r(X509Certificate x509Certificate) throws CertificateException {
        l0 l0VarK;
        String str;
        x509Certificate.getClass();
        byte[] extensionValue = x509Certificate.getExtensionValue("1.2.840.113556.1.8000.2554.43437.254.128.102.157.7894389.20439.2.1");
        if (extensionValue != null && (l0VarK = l0.k(extensionValue)) != null) {
            if (l0VarK instanceof t01) {
                byte[] bArr = ((i0) ((t01) l0VarK)).x;
                bArr.getClass();
                str = new String(bArr, qf0.a);
            } else {
                str = null;
            }
            if (str != null) {
                List listE0 = m17.E0(str, new char[]{','});
                ArrayList arrayList = new ArrayList(il0.j0(listE0, 10));
                Iterator it = listE0.iterator();
                while (it.hasNext()) {
                    arrayList.add(m17.O0((String) it.next()).toString());
                }
                if (arrayList.size() == 2) {
                    return new c02((String) arrayList.get(0), (String) arrayList.get(1));
                }
                throw new CertificateException("Invalid Expo project information extension value");
            }
        }
        return null;
    }

    public static l95 s(bh bhVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new l95(lt0.o(bhVar));
        }
        TextPaint textPaint = new TextPaint(bhVar.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = bhVar.getBreakStrategy();
        int hyphenationFrequency = bhVar.getHyphenationFrequency();
        if (bhVar.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (bhVar.getInputType() & 15) != 3) {
            boolean z = bhVar.getLayoutDirection() == 1;
            switch (bhVar.getTextDirection()) {
                case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case ma5.LONG_FIELD_NUMBER /* 4 */:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case ma5.STRING_FIELD_NUMBER /* 5 */:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(lt0.d(DecimalFormatSymbols.getInstance(bhVar.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new l95(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static boolean t(Reader reader) {
        try {
            return AvifDecoder.isAvifImage((reader instanceof t0 ? (t0) reader : new t0(reader)).a());
        } catch (IOException unused) {
            return false;
        }
    }

    public static final boolean u(nv0 nv0Var) {
        wb3 wb3Var = (wb3) nv0Var.a().get(so4.G);
        if (wb3Var != null) {
            return wb3Var.e();
        }
        return true;
    }

    public static boolean v(X509Certificate x509Certificate) {
        if (x509Certificate.getBasicConstraints() <= -1 || x509Certificate.getKeyUsage() == null) {
            return false;
        }
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        keyUsage.getClass();
        return keyUsage.length != 0 && x509Certificate.getKeyUsage()[5];
    }

    public static final boolean w(Context context) {
        context.getClass();
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static boolean x(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean y(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    public static void z(File file) throws d82 {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                String absolutePath = file.getAbsolutePath();
                e82 e82Var = new e82(file.getAbsolutePath());
                d82 d82Var = new d82(absolutePath);
                d82Var.initCause(e82Var);
                throw d82Var;
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new d82(file.getAbsolutePath());
        }
    }

    public float b(ViewGroup viewGroup, View view) {
        return view.getTranslationX();
    }
}
