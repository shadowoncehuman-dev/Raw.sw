package defpackage;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class xe4 implements c12, ac5, n12, xc8, ro1 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ xe4 y = new xe4(13);
    public static final /* synthetic */ xe4 z = new xe4(14);
    public static final /* synthetic */ xe4 A = new xe4(15);
    public static final /* synthetic */ xe4 B = new xe4(16);
    public static final /* synthetic */ xe4 C = new xe4(17);
    public static final /* synthetic */ xe4 D = new xe4(18);
    public static final /* synthetic */ xe4 E = new xe4(19);
    public static final /* synthetic */ xe4 F = new xe4(20);
    public static final /* synthetic */ xe4 G = new xe4(21);
    public static final /* synthetic */ xe4 H = new xe4(23);
    public static final /* synthetic */ xe4 I = new xe4(24);

    public /* synthetic */ xe4(int i) {
        this.x = i;
    }

    public static final void b(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        velocityTracker.getClass();
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    public static String e(String str, u97 u97Var) {
        str.getClass();
        int i = u97Var == null ? -1 : v97.a[u97Var.ordinal()];
        if (i == 1) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            return upperCase;
        }
        if (i == 2) {
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String lowerCase = str.toLowerCase(locale2);
            lowerCase.getClass();
            return lowerCase;
        }
        if (i != 3) {
            return str;
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance();
        wordInstance.setText(str);
        StringBuilder sb = new StringBuilder(str.length());
        int iFirst = wordInstance.first();
        int next = wordInstance.next();
        while (true) {
            int i2 = next;
            int i3 = iFirst;
            iFirst = i2;
            if (iFirst == -1) {
                return sb.toString();
            }
            String strSubstring = str.substring(i3, iFirst);
            if (strSubstring.length() > 0) {
                strSubstring = Character.toUpperCase(strSubstring.charAt(0)) + strSubstring.substring(1);
            }
            sb.append(strSubstring);
            next = wordInstance.next();
        }
    }

    public static final boolean i() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public Object a() {
        switch (this.x) {
            case 13:
                List list = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.b.b();
                l.getClass();
                return l;
            case 14:
                List list2 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.q0.b()).longValue());
            case 15:
                List list3 = xf8.a;
                ap8.y.a();
                Long l2 = (Long) dp8.L.b();
                l2.getClass();
                return l2;
            case 16:
                List list4 = xf8.a;
                ap8.y.a();
                Long l3 = (Long) dp8.v0.b();
                l3.getClass();
                return l3;
            case 17:
                List list5 = xf8.a;
                ap8.y.a();
                Long l4 = (Long) dp8.t0.b();
                l4.getClass();
                return l4;
            case 18:
                List list6 = xf8.a;
                ap8.y.a();
                return (String) dp8.g.b();
            case 19:
                List list7 = xf8.a;
                ap8.y.a();
                Long l5 = (Long) dp8.e0.b();
                l5.getClass();
                return l5;
            case 20:
                List list8 = xf8.a;
                ap8.y.a();
                return (String) dp8.k.b();
            case 21:
                List list9 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.B.b()).longValue());
            case 22:
            default:
                return new Boolean(((Boolean) pq8.a.b()).booleanValue());
            case 23:
                List list10 = xf8.a;
                mq8.y.b();
                Boolean bool = (Boolean) nq8.e.b();
                bool.getClass();
                return bool;
        }
    }

    public int c(Context context, String str, boolean z2) {
        return to1.d(context, str, z2);
    }

    public int d(Context context, String str) {
        return to1.a(context, str);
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
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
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
    }

    public Object get() {
        ck4 ck4Var = new ck4(11);
        HashMap map = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            of7.p("Null flags");
            return null;
        }
        map.put(hb5.x, new mu(30000L, 86400000L, set));
        if (set == null) {
            of7.p("Null flags");
            return null;
        }
        map.put(hb5.z, new mu(1000L, 86400000L, set));
        if (set == null) {
            of7.p("Null flags");
            return null;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(rd6.y)));
        if (setUnmodifiableSet == null) {
            of7.p("Null flags");
            return null;
        }
        map.put(hb5.y, new mu(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() >= hb5.values().length) {
            new HashMap();
            return new lu(ck4Var, map);
        }
        a66.m("Not all priorities have been configured");
        return null;
    }

    public boolean h(CharSequence charSequence) {
        return false;
    }

    public pd7 u(int i, int i2) {
        return new ii1();
    }

    public void o() {
    }

    public void v(zh6 zh6Var) {
    }
}
