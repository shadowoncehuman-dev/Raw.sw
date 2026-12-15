package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dk4 implements cy4, f46, gg6, yn0, xc8, so1 {
    public static final /* synthetic */ dk4 A = new dk4(12);
    public static final /* synthetic */ dk4 B = new dk4(13);
    public static final /* synthetic */ dk4 C = new dk4(14);
    public static final /* synthetic */ dk4 D = new dk4(15);
    public static final /* synthetic */ dk4 E = new dk4(16);
    public static final /* synthetic */ dk4 F = new dk4(17);
    public static final /* synthetic */ dk4 G = new dk4(18);
    public static final /* synthetic */ dk4 H = new dk4(19);
    public static final /* synthetic */ dk4 I = new dk4(20);
    public static final /* synthetic */ dk4 J = new dk4(21);
    public static final /* synthetic */ dk4 K = new dk4(22);
    public static final /* synthetic */ dk4 L = new dk4(23);
    public static dk4 y;
    public static dk4 z;
    public final /* synthetic */ int x;

    public /* synthetic */ dk4(int i) {
        this.x = i;
    }

    public static final wt6 e(String str, String str2, String str3, String str4) {
        ArrayList arrayList = au6.a;
        return new wt6(str, vi4.e(str2), str3, str4);
    }

    public static Path f(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static a85 g(View view) {
        boolean z2 = view instanceof js5;
        z75 z75Var = z75.B;
        z75 pointerEvents = z2 ? ((js5) view).getPointerEvents() : z75Var;
        boolean zIsEnabled = view.isEnabled();
        a85 a85Var = a85.x;
        a85 a85Var2 = a85.y;
        if (!zIsEnabled) {
            if (pointerEvents == z75Var) {
                return a85Var2;
            }
            if (pointerEvents == z75.A) {
                return a85Var;
            }
        }
        int iOrdinal = pointerEvents.ordinal();
        if (iOrdinal == 0) {
            return a85Var;
        }
        if (iOrdinal == 1) {
            return a85Var2;
        }
        if (iOrdinal == 2) {
            return a85.z;
        }
        if (iOrdinal == 3) {
            return a85.A;
        }
        c82.b();
        return null;
    }

    public Object a() {
        switch (this.x) {
            case 13:
                List list = xf8.a;
                ap8.y.a();
                return (String) dp8.e.b();
            case 14:
                List list2 = xf8.a;
                ap8.y.a();
                return (String) dp8.M.b();
            case 15:
                List list3 = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.S.b();
                l.getClass();
                return l;
            case 16:
                List list4 = xf8.a;
                ap8.y.a();
                Long l2 = (Long) dp8.z.b();
                l2.getClass();
                return l2;
            case 17:
                List list5 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.o.b()).longValue());
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                List list6 = xf8.a;
                kq8.y.a();
                Double d = (Double) lq8.c.b();
                d.getClass();
                return d;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                List list7 = xf8.a;
                ap8.y.a();
                return (String) dp8.c0.b();
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                List list8 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.W.b()).longValue());
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                List list9 = xf8.a;
                Boolean bool = (Boolean) vp8.c.b();
                bool.getClass();
                return bool;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                List list10 = xf8.a;
                mq8.y.b();
                Boolean bool2 = (Boolean) nq8.f.b();
                bool2.getClass();
                return bool2;
            default:
                List list11 = xf8.a;
                mq8.y.b();
                Boolean bool3 = (Boolean) nq8.d.b();
                bool3.getClass();
                return bool3;
        }
    }

    public a5 c(Context context, String str, ro1 ro1Var) {
        int iC;
        a5 a5Var = new a5();
        int iD = ro1Var.d(context, str);
        a5Var.a = iD;
        int i = 1;
        int i2 = 0;
        if (iD != 0) {
            iC = ro1Var.c(context, str, false);
            a5Var.b = iC;
        } else {
            iC = ro1Var.c(context, str, true);
            a5Var.b = iC;
        }
        int i3 = a5Var.a;
        if (i3 == 0) {
            if (iC == 0) {
                i = 0;
            }
            a5Var.c = i;
            return a5Var;
        }
        i2 = i3;
        if (i2 >= iC) {
            i = -1;
        }
        a5Var.c = i;
        return a5Var;
    }

    public /* synthetic */ Object d(sa6 sa6Var) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(sa6Var);
    }

    @Override // defpackage.f46
    public p36 z(p36 p36Var, hy4 hy4Var) {
        Picture pictureD;
        w86 w86Var;
        p36Var.getClass();
        hy4Var.getClass();
        Object obj = p36Var.get();
        obj.getClass();
        ja6 ja6Var = (ja6) obj;
        RectF rectFB = ja6Var.b();
        int iWidth = rectFB != null ? (int) rectFB.width() : 512;
        RectF rectFB2 = ja6Var.b();
        int iHeight = rectFB2 != null ? (int) rectFB2.height() : 512;
        Integer num = (Integer) hy4Var.c(ez0.a);
        if (num != null) {
            int iIntValue = num.intValue();
            l96 l96Var = ja6Var.a;
            ArrayList arrayList = ja6Var.b.b;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    g07.B(((n90) it.next()).b, iIntValue);
                }
            }
            g07.B(((q96) l96Var).e, iIntValue);
            g07.B(((q96) l96Var).f, iIntValue);
            boolean zQ = g07.q(l96Var);
            for (s96 s96Var : ((n96) l96Var).i) {
                s96Var.getClass();
                g07.c(s96Var, iIntValue, zQ);
            }
        }
        l96 l96Var2 = ja6Var.a;
        k86 k86Var = l96Var2.o;
        w86 w86Var2 = l96Var2.r;
        if (w86Var2 != null && w86Var2.y != 9 && (w86Var = l96Var2.s) != null && w86Var.y != 9) {
            pictureD = ja6Var.d((int) Math.ceil(w86Var2.c()), (int) Math.ceil(ja6Var.a.s.c()));
        } else if (w86Var2 == null || k86Var == null) {
            w86 w86Var3 = l96Var2.s;
            if (w86Var3 == null || k86Var == null) {
                pictureD = ja6Var.d(512, 512);
            } else {
                float fC = w86Var3.c();
                pictureD = ja6Var.d((int) Math.ceil((k86Var.c * fC) / k86Var.d), (int) Math.ceil(fC));
            }
        } else {
            float fC2 = w86Var2.c();
            pictureD = ja6Var.d((int) Math.ceil(fC2), (int) Math.ceil((k86Var.d * fC2) / k86Var.c));
        }
        return new ob(new fb6(pictureD, iWidth, iHeight));
    }

    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // defpackage.gg6
    public void onScrollLimit(int i, int i2, int i3, boolean z2) {
    }

    @Override // defpackage.gg6
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
