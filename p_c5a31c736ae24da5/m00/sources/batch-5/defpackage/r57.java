package defpackage;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.animated.gif.GifImage;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import expo.modules.appmetrics.logevents.Severity;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.Signature;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.inject.Provider;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r57 implements nn3, ln3, qw1, jb0, hx7, v27, n12 {
    public static final ph4 C = new ph4(0);
    public static final tl7 D = new tl7(6);
    public Object A;
    public Object B;
    public final /* synthetic */ int x;
    public final Object y;
    public Object z;

    public r57(Typeface typeface, qd4 qd4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.x = 14;
        this.B = typeface;
        this.y = qd4Var;
        this.A = new sd4(1024);
        int iA = qd4Var.a(6);
        if (iA != 0) {
            int i5 = iA + ((j14) qd4Var).x;
            i = ((ByteBuffer) ((j14) qd4Var).A).getInt(((ByteBuffer) ((j14) qd4Var).A).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.z = new char[i * 2];
        int iA2 = qd4Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + ((j14) qd4Var).x;
            i2 = ((ByteBuffer) ((j14) qd4Var).A).getInt(((ByteBuffer) ((j14) qd4Var).A).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            dj7 dj7Var = new dj7(this, i7);
            pd4 pd4VarB = dj7Var.b();
            int iA3 = pd4VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) ((j14) pd4VarB).A).getInt(iA3 + ((j14) pd4VarB).x) : 0, (char[]) this.z, i7 * 2);
            pd4 pd4VarB2 = dj7Var.b();
            int iA4 = pd4VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + ((j14) pd4VarB2).x;
                i3 = ((ByteBuffer) ((j14) pd4VarB2).A).getInt(((ByteBuffer) ((j14) pd4VarB2).A).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            qj8.c("invalid metadata codepoint length", i3 > 0);
            sd4 sd4Var = (sd4) this.A;
            pd4 pd4VarB3 = dj7Var.b();
            int iA5 = pd4VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + ((j14) pd4VarB3).x;
                i4 = ((ByteBuffer) ((j14) pd4VarB3).A).getInt(((ByteBuffer) ((j14) pd4VarB3).A).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            sd4Var.a(dj7Var, 0, i4 - 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0103 */
    /* JADX WARN: Code duplicated, block: B:65:0x0127 */
    /* JADX WARN: Code duplicated, block: B:66:0x0138 */
    /* JADX WARN: Code duplicated, block: B:68:0x013e */
    /* JADX WARN: Code duplicated, block: B:70:0x014f */
    /* JADX WARN: Code duplicated, block: B:71:0x015f */
    /* JADX WARN: Code duplicated, block: B:78:0x0182 */
    /* JADX WARN: Code duplicated, block: B:81:0x0187 */
    public static final void b(r57 r57Var, xc0 xc0Var, String str, String str2) {
        Object oj1Var;
        String string;
        Long lZ;
        Double dW;
        SimpleDateFormat simpleDateFormat;
        Object z46Var;
        boolean z;
        Object obj;
        Date date;
        double dDoubleValue;
        Object z46Var2;
        r57Var.getClass();
        Log.d("EasObserve", "Sending events to ".concat(str));
        nc1 nc1Var = new nc1(5);
        nc1Var.r(str);
        nc1Var.a("Expo-AppMetrics-Skip", "1");
        j26 j26Var = k26.Companion;
        Pattern pattern = t94.d;
        t94 t94VarM = ej2.m("application/json");
        j26Var.getClass();
        nc1Var.m("POST", j26.b(str2, t94VarM));
        sa6 sa6VarC = nc1Var.c();
        Log.d("EasObserve", str2);
        yv4 yv4Var = (yv4) r57Var.B;
        yv4Var.getClass();
        qv5 qv5Var = new qv5(yv4Var, sa6VarC, false);
        xc0Var.w(new i1(7, qv5Var));
        Long lValueOf = null;
        ys4Var = null;
        ys4 ys4Var = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        try {
            m46 m46VarE = qv5Var.e();
            int i = m46VarE.A;
            o46 o46Var = m46VarE.D;
            String strG = o46Var != null ? o46Var.G() : null;
            String strA = m46VarE.C.a("Retry-After");
            if (strA == null) {
                strA = null;
            }
            yd3 yd3Var = sj1.a;
            if (200 <= i && i < 300) {
                if (strG != null) {
                    String str3 = !m17.s0(strG) ? strG : null;
                    if (str3 != null) {
                        try {
                            z46Var2 = ((wt4) sj1.a.b(wt4.Companion.serializer(), str3)).a;
                        } catch (Throwable th) {
                            z46Var2 = new z46(th);
                        }
                        ys4Var = (ys4) (z46Var2 instanceof z46 ? null : z46Var2);
                    }
                }
                oj1Var = (ys4Var == null || ys4Var.a() <= 0) ? pj1.a : new mj1(ys4Var);
            } else if (i == 413) {
                oj1Var = nj1.a;
            } else if (i != 429) {
                switch (i) {
                    case 502:
                    case 503:
                    case 504:
                        if (strA != null && (string = m17.O0(strA).toString()) != null && string.length() != 0) {
                            lZ = t17.Z(string);
                            if (lZ != null) {
                                lValueOf = Long.valueOf(j93.j(lZ.longValue() * 1000, 60000L, 900000L));
                            } else {
                                dW = s17.W(string);
                                if (dW != null) {
                                    dDoubleValue = dW.doubleValue();
                                    if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
                                        lValueOf = Long.valueOf(j93.j((long) (dDoubleValue * 1000.0d), 60000L, 900000L));
                                    }
                                } else {
                                    simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
                                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                                    try {
                                        z46Var = simpleDateFormat.parse(string);
                                    } catch (Throwable th2) {
                                        z46Var = new z46(th2);
                                    }
                                    z = z46Var instanceof z46;
                                    obj = z46Var;
                                    if (z) {
                                        obj = null;
                                    }
                                    date = (Date) obj;
                                    if (date != null) {
                                        db7 db7Var = eb7.a;
                                        lValueOf = Long.valueOf(j93.j(date.getTime() - new Date().getTime(), 60000L, 900000L));
                                    }
                                }
                            }
                        }
                        oj1Var = new oj1(lValueOf);
                        break;
                    default:
                        String strSubstring = (strG == null || strG.length() == 0) ? "" : strG.length() <= 512 ? strG : strG.substring(0, 512);
                        oj1Var = new lj1(bv0.g("HTTP ", i, strSubstring.length() != 0 ? ": ".concat(strSubstring) : ""));
                        break;
                }
            } else {
                if (strA != null) {
                    lZ = t17.Z(string);
                    if (lZ != null) {
                        lValueOf = Long.valueOf(j93.j(lZ.longValue() * 1000, 60000L, 900000L));
                    } else {
                        dW = s17.W(string);
                        if (dW != null) {
                            dDoubleValue = dW.doubleValue();
                            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
                                lValueOf = Long.valueOf(j93.j((long) (dDoubleValue * 1000.0d), 60000L, 900000L));
                            }
                        } else {
                            simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
                            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                            try {
                                z46Var = simpleDateFormat.parse(string);
                            } catch (Throwable th3) {
                                z46Var = new z46(th3);
                            }
                            z = z46Var instanceof z46;
                            obj = z46Var;
                            if (z) {
                                obj = null;
                            }
                            date = (Date) obj;
                            if (date != null) {
                                db7 db7Var2 = eb7.a;
                                lValueOf = Long.valueOf(j93.j(date.getTime() - new Date().getTime(), 60000L, 900000L));
                            }
                        }
                    }
                }
                oj1Var = new oj1(lValueOf);
            }
            if (oj1Var instanceof pj1) {
                Log.d("EasObserve", "Server responded successfully with " + i + " and data: " + strG);
            } else if (oj1Var instanceof mj1) {
                ys4 ys4Var2 = ((mj1) oj1Var).a;
                int iA = ys4Var2.a();
                String str4 = ys4Var2.d;
                if (str4 == null) {
                    str4 = "no error message";
                }
                StringBuilder sbN = dr0.n(i, "Server responded with ", iA, " (partial success, rejected ", ": ");
                sbN.append(str4);
                sbN.append(") ");
                Log.w("EasObserve", sbN.toString());
            } else if (oj1Var instanceof oj1) {
                Log.w("EasObserve", "Server responded with " + i + " (retryable) and data: " + strG);
            } else if (oj1Var instanceof nj1) {
                Log.w("EasObserve", "Server responded with " + i + " (payload too large) and data: " + strG);
            } else {
                if (!(oj1Var instanceof lj1)) {
                    c82.b();
                    return;
                }
                Log.w("EasObserve", "Server responded with " + i + " (non-retryable, " + ((lj1) oj1Var).a + ") and data: " + strG);
            }
            xc0Var.resumeWith(oj1Var);
        } catch (Exception e) {
            Log.w("EasObserve", "Transport error talking to " + str + ": " + e.getMessage());
            xc0Var.resumeWith(new oj1(null));
        }
    }

    public mn3 A(vi4 vi4Var) {
        return ((bo0) this.y).A(vi4Var);
    }

    public u45 B(r64 r64Var) {
        synchronized (this.y) {
            try {
                return ((pp0) ((ok) this.A).get(r64Var)) != null ? null : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public i75 C(r64 r64Var) {
        synchronized (this.y) {
            try {
                return ((pp0) ((ok) this.A).get(r64Var)) != null ? null : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f40 D(r64 r64Var) {
        pp0 pp0Var;
        synchronized (this.y) {
            pp0Var = (pp0) ((ok) this.A).get(r64Var);
        }
        if (pp0Var != null) {
            return pp0Var.b;
        }
        return null;
    }

    public void E(vi4 vi4Var, uh0 uh0Var, vi4 vi4Var2) {
        ((bo0) this.y).E(vi4Var, uh0Var, vi4Var2);
    }

    public q57 F(m58 m58Var) {
        String str = m58Var.a;
        int i = m58Var.b;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.y;
        TreeMap treeMap = i66.F;
        i66 i66VarC = j93.c(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            i66VarC.k(1);
        } else {
            i66VarC.u(1, str);
        }
        i66VarC.h(2, i);
        workDatabase_Impl.b();
        Cursor cursorZ = g07.z(workDatabase_Impl, i66VarC);
        try {
            int iN = f66.n(cursorZ, "work_spec_id");
            int iN2 = f66.n(cursorZ, "generation");
            int iN3 = f66.n(cursorZ, "system_id");
            q57 q57Var = null;
            String string = null;
            if (cursorZ.moveToFirst()) {
                if (!cursorZ.isNull(iN)) {
                    string = cursorZ.getString(iN);
                }
                q57Var = new q57(string, cursorZ.getInt(iN2), cursorZ.getInt(iN3));
            }
            return q57Var;
        } finally {
            cursorZ.close();
            i66VarC.p();
        }
    }

    public ViewManager G(String str) {
        ViewManager viewManager;
        ViewManager viewManagerCreateViewManager;
        str.getClass();
        synchronized (this) {
            if (((HashMap) this.A).containsKey(str)) {
                viewManager = (ViewManager) ((HashMap) this.A).get(str);
            } else {
                for (cs5 cs5Var : (ArrayList) this.y) {
                    if ((cs5Var instanceof zw7) && (viewManagerCreateViewManager = ((zw7) cs5Var).createViewManager((k50) this.z, str)) != null) {
                        ((HashMap) this.A).put(str, viewManagerCreateViewManager);
                        viewManager = viewManagerCreateViewManager;
                    }
                }
                viewManager = null;
            }
        }
        return viewManager != null ? viewManager : (ViewManager) ((HashMap) x()).get(str);
    }

    public HashSet H() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(z());
        hashSet.addAll(((HashMap) x()).keySet());
        return hashSet;
    }

    public void I(q57 q57Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.y;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((ae1) this.z).f(q57Var);
            workDatabase_Impl.u();
        } finally {
            workDatabase_Impl.h();
        }
    }

    public boolean J(r64 r64Var) {
        boolean z;
        synchronized (this.y) {
            z = ((ok) this.A).get(r64Var) != null;
        }
        return z;
    }

    public boolean K(r64 r64Var, int i) {
        pp0 pp0Var;
        synchronized (this.y) {
            pp0Var = (pp0) ((ok) this.A).get(r64Var);
        }
        l74 l74Var = (l74) ((WeakReference) this.B).get();
        return pp0Var != null && pp0Var.e.a(i) && l74Var != null && l74Var.t.k().a(i);
    }

    public boolean L(bg1 bg1Var) {
        if (((bg1) this.z).equals(bg1Var)) {
            return true;
        }
        r57 r57Var = (r57) this.y;
        return r57Var != null ? r57Var.L(bg1Var) : false;
    }

    public ln3 M(uh0 uh0Var, vi4 vi4Var) {
        return ((bo0) this.y).M(uh0Var, vi4Var);
    }

    public boolean N(r64 r64Var, int i) {
        pp0 pp0Var;
        synchronized (this.y) {
            pp0Var = (pp0) ((ok) this.A).get(r64Var);
        }
        if (pp0Var != null) {
            kk6 kk6Var = pp0Var.d;
            kk6Var.getClass();
            t78.f("Use contains(Command) for custom command", i != 0);
            Iterator it = kk6Var.a.iterator();
            while (it.hasNext()) {
                if (((jk6) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean O(r64 r64Var, jk6 jk6Var) {
        pp0 pp0Var;
        synchronized (this.y) {
            pp0Var = (pp0) ((ok) this.A).get(r64Var);
        }
        if (pp0Var == null) {
            return false;
        }
        s33 s33Var = pp0Var.d.a;
        jk6Var.getClass();
        return s33Var.contains(jk6Var) || lm0.j(jk6Var.b);
    }

    public synchronized ArrayList P() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.y).iterator();
        while (it.hasNext()) {
            oh4 oh4Var = (oh4) it.next();
            if (oh4Var.a.isAssignableFrom(go2.class) && oh4Var.b.isAssignableFrom(InputStream.class)) {
                it.remove();
                arrayList.add(oh4Var.c);
            }
        }
        return arrayList;
    }

    public void Q(r64 r64Var) {
        ArrayList arrayList;
        synchronized (this.y) {
            try {
                pp0 pp0Var = (pp0) ((ok) this.A).remove(r64Var);
                if (pp0Var == null) {
                    return;
                }
                ((ok) this.z).remove(pp0Var.a);
                f40 f40Var = pp0Var.b;
                synchronized (f40Var.d) {
                    f40Var.c = true;
                    arrayList = new ArrayList(((ok) f40Var.e).values());
                    ((ok) f40Var.e).clear();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((hj6) it.next()).n();
                }
                l74 l74Var = (l74) ((WeakReference) this.B).get();
                if (l74Var == null || l74Var.j()) {
                    return;
                }
                sq7.S(l74Var.l, new kp0(l74Var, r64Var, 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float R() {
        dz6 dz6Var = (dz6) this.A;
        ArrayList<TabsScreenFragment> arrayList = (ArrayList) this.z;
        if (arrayList.isEmpty()) {
            return dz6Var.e();
        }
        float fMax = 0.0f;
        float fMin = Float.MAX_VALUE;
        float fMax2 = 0.0f;
        for (TabsScreenFragment tabsScreenFragment : arrayList) {
            fMax2 = Math.max(fMax2, dz6Var.c(tabsScreenFragment.t0));
            float fD = dz6Var.d(tabsScreenFragment.t0);
            fMax = Math.max(fMax, fD);
            fMin = Math.min(fMin, fD);
        }
        return (fMax <= fMax2 || fMax == fMin) ? fMax2 : fMax;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x010e */
    /* JADX WARN: Code duplicated, block: B:123:0x010a */
    /* JADX WARN: Code duplicated, block: B:124:0x010f */
    /* JADX WARN: Code duplicated, block: B:24:0x008e */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd */
    /* JADX WARN: Code duplicated, block: B:44:0x0108 */
    /* JADX WARN: Code duplicated, block: B:50:0x0113 */
    /* JADX WARN: Code duplicated, block: B:51:0x0116 */
    /* JADX WARN: Code duplicated, block: B:54:0x011a */
    public void S(Context context, MenuItem menuItem, v67 v67Var, g67 g67Var, float f) {
        ml4 ml4Var;
        Integer num;
        Integer num2;
        float fC;
        ViewGroup menuViewGroup;
        int i;
        View childAt;
        ml4 ml4Var2;
        int i2;
        Float f2;
        context.getClass();
        v67Var.getClass();
        dz6 dz6Var = (dz6) this.A;
        dz6Var.getClass();
        wy0 wy0Var = (wy0) dz6Var.x;
        if (!t73.d(menuItem.getTitle(), v67Var.getTabTitle())) {
            menuItem.setTitle(v67Var.getTabTitle());
        }
        if (v67Var.J) {
            v67Var.setMenuItemIconInvalidated$react_native_screens_release(false);
            float fC2 = dz6Var.c(v67Var);
            Drawable drawableM = dz6.m(v67Var.getIcon$react_native_screens_release().f, fC2, f);
            Drawable drawableM2 = dz6.m(v67Var.getSelectedIcon$react_native_screens_release().f, fC2, f);
            if (drawableM2 != null && drawableM != null) {
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{R.attr.state_checked}, drawableM2.mutate());
                stateListDrawable.addState(new int[0], drawableM.mutate());
                drawableM = stateListDrawable;
            }
            menuItem.setIcon(drawableM);
        }
        if (v67Var.K) {
            g67 appearance$react_native_screens_release = v67Var.getAppearance$react_native_screens_release();
            if (appearance$react_native_screens_release == null || (f2 = appearance$react_native_screens_release.k) == null) {
                fC = dz6Var.c(v67Var) + (ve2.u(wy0Var, wy0Var.getResources().getDimensionPixelSize(com.testranker.android.R.dimen.m3_bottom_nav_item_active_indicator_width)) - dz6Var.e());
            } else {
                if (f2.floatValue() <= 0.0f) {
                    f2 = null;
                }
                if (f2 != null) {
                    fC = f2.floatValue();
                } else {
                    fC = dz6Var.c(v67Var) + (ve2.u(wy0Var, wy0Var.getResources().getDimensionPixelSize(com.testranker.android.R.dimen.m3_bottom_nav_item_active_indicator_width)) - dz6Var.e());
                }
            }
            int iK = (int) ve2.k(wy0Var, fC);
            int iK2 = (int) ve2.k(wy0Var, dz6Var.d(v67Var));
            Integer appliedActiveIndicatorWidthPx$react_native_screens_release = v67Var.getAppliedActiveIndicatorWidthPx$react_native_screens_release();
            if (appliedActiveIndicatorWidthPx$react_native_screens_release == null) {
                appliedActiveIndicatorWidthPx$react_native_screens_release = Integer.valueOf(wy0Var.getResources().getDimensionPixelSize(com.testranker.android.R.dimen.m3_bottom_nav_item_active_indicator_width));
            }
            if (iK != appliedActiveIndicatorWidthPx$react_native_screens_release.intValue()) {
                menuViewGroup = wy0Var.getMenuViewGroup();
                menuViewGroup.getClass();
                i = 0;
                while (true) {
                    if (i < menuViewGroup.getChildCount()) {
                        childAt = null;
                        break;
                    }
                    i2 = i + 1;
                    childAt = menuViewGroup.getChildAt(i);
                    if (childAt != null) {
                        a66.a();
                        return;
                    } else if (childAt.getId() == menuItem.getItemId()) {
                        break;
                    } else {
                        i = i2;
                    }
                }
                if (childAt instanceof ml4) {
                    ml4Var2 = (ml4) childAt;
                } else {
                    ml4Var2 = null;
                }
                if (ml4Var2 != null) {
                    ml4Var2.setActiveIndicatorWidth(iK);
                    ml4Var2.setActiveIndicatorHeight(iK2);
                    v67Var.setAppliedActiveIndicatorWidthPx$react_native_screens_release(Integer.valueOf(iK));
                    v67Var.setAppliedActiveIndicatorHeightPx$react_native_screens_release(Integer.valueOf(iK2));
                    v67Var.setMenuItemActiveIndicatorInvalidated$react_native_screens_release(false);
                }
            } else {
                Integer appliedActiveIndicatorHeightPx$react_native_screens_release = v67Var.getAppliedActiveIndicatorHeightPx$react_native_screens_release();
                if (appliedActiveIndicatorHeightPx$react_native_screens_release == null) {
                    appliedActiveIndicatorHeightPx$react_native_screens_release = Integer.valueOf(wy0Var.getResources().getDimensionPixelSize(com.testranker.android.R.dimen.m3_bottom_nav_item_active_indicator_height));
                }
                if (iK2 == appliedActiveIndicatorHeightPx$react_native_screens_release.intValue()) {
                    v67Var.setMenuItemActiveIndicatorInvalidated$react_native_screens_release(false);
                } else {
                    menuViewGroup = wy0Var.getMenuViewGroup();
                    menuViewGroup.getClass();
                    i = 0;
                    while (true) {
                        if (i < menuViewGroup.getChildCount()) {
                            childAt = null;
                            break;
                        }
                        i2 = i + 1;
                        childAt = menuViewGroup.getChildAt(i);
                        if (childAt != null) {
                            a66.a();
                            return;
                        } else {
                            if (childAt.getId() == menuItem.getItemId()) {
                                break;
                                break;
                            }
                            i = i2;
                        }
                    }
                    if (childAt instanceof ml4) {
                        ml4Var2 = (ml4) childAt;
                    } else {
                        ml4Var2 = null;
                    }
                    if (ml4Var2 != null) {
                        ml4Var2.setActiveIndicatorWidth(iK);
                        ml4Var2.setActiveIndicatorHeight(iK2);
                        v67Var.setAppliedActiveIndicatorWidthPx$react_native_screens_release(Integer.valueOf(iK));
                        v67Var.setAppliedActiveIndicatorHeightPx$react_native_screens_release(Integer.valueOf(iK2));
                        v67Var.setMenuItemActiveIndicatorInvalidated$react_native_screens_release(false);
                    }
                }
            }
        }
        w30 w30Var = ((xl4) wy0Var).y;
        int itemId = menuItem.getItemId();
        String badgeValue = v67Var.getBadgeValue();
        if (badgeValue == null) {
            iw iwVar = (iw) w30Var.S.get(itemId);
            if (iwVar != null) {
                kw kwVar = iwVar.B;
                jw jwVar = kwVar.a;
                Boolean bool = Boolean.FALSE;
                jwVar.Q = bool;
                kwVar.b.Q = bool;
                iwVar.setVisible(bool.booleanValue(), false);
                return;
            }
            return;
        }
        Integer numY = t17.Y(badgeValue);
        w30Var.getClass();
        if (itemId == -1) {
            throw new IllegalArgumentException(itemId + " is not a valid view id");
        }
        SparseArray sparseArray = w30Var.S;
        iw iwVar2 = (iw) sparseArray.get(itemId);
        if (iwVar2 == null) {
            iw iwVar3 = new iw(w30Var.getContext(), null);
            sparseArray.put(itemId, iwVar3);
            iwVar2 = iwVar3;
        }
        kw kwVar2 = iwVar2.B;
        if (itemId == -1) {
            throw new IllegalArgumentException(itemId + " is not a valid view id");
        }
        pl4[] pl4VarArr = w30Var.D;
        if (pl4VarArr == null) {
            ml4Var = null;
            break;
        }
        int length = pl4VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                ml4Var = null;
                break;
            }
            pl4 pl4Var = pl4VarArr[i3];
            if (pl4Var instanceof ml4) {
                ml4Var = (ml4) pl4Var;
                if (ml4Var.getId() == itemId) {
                    break;
                }
            }
            i3++;
        }
        if (ml4Var != null) {
            ml4Var.setBadge(iwVar2);
        }
        jw jwVar2 = kwVar2.a;
        Boolean bool2 = Boolean.TRUE;
        jwVar2.Q = bool2;
        kwVar2.b.Q = bool2;
        iwVar2.setVisible(bool2.booleanValue(), false);
        boolean zA = kwVar2.a();
        jw jwVar3 = kwVar2.b;
        jw jwVar4 = kwVar2.a;
        if (zA) {
            jwVar4.G = null;
            jwVar3.G = null;
            iwVar2.h();
        }
        if (jwVar3.H != -1) {
            jwVar4.H = -1;
            jwVar3.H = -1;
            if (!kwVar2.a()) {
                iwVar2.h();
            }
        }
        if (numY != null) {
            int iMax = Math.max(0, numY.intValue());
            if (jwVar3.H != iMax) {
                jwVar4.H = iMax;
                jwVar3.H = iMax;
                if (!kwVar2.a()) {
                    iwVar2.h();
                }
            }
        } else if (!badgeValue.equals("") && !TextUtils.equals(jwVar3.G, badgeValue)) {
            jwVar4.G = badgeValue;
            jwVar3.G = badgeValue;
            iwVar2.h();
        }
        int iC = (g67Var == null || (num2 = g67Var.s) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnError) : num2.intValue();
        if (iwVar2.z.a.getColor() != iC) {
            jwVar4.z = Integer.valueOf(iC);
            jwVar3.z = Integer.valueOf(iC);
            iwVar2.j();
        }
        int iC2 = (g67Var == null || (num = g67Var.r) == null) ? q40.C(context, com.testranker.android.R.attr.colorError) : num.intValue();
        jwVar4.y = Integer.valueOf(iC2);
        jwVar3.y = Integer.valueOf(iC2);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(kwVar2.b.y.intValue());
        m34 m34Var = iwVar2.y;
        if (m34Var.y.c != colorStateListValueOf) {
            m34Var.q(colorStateListValueOf);
            iwVar2.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x017c */
    /* JADX WARN: Code duplicated, block: B:168:0x0287 */
    /* JADX WARN: Code duplicated, block: B:178:0x02aa */
    public void T(Context context, k67 k67Var) {
        int i;
        String str;
        Integer numY;
        String str2;
        float dimension;
        float dimension2;
        Float f;
        Float f2;
        Boolean bool;
        Integer num;
        Integer num2;
        z83 z83Var;
        Integer num3;
        z83 z83Var2;
        Integer num4;
        z83 z83Var3;
        Integer num5;
        z83 z83Var4;
        Integer num6;
        z83 z83Var5;
        Integer num7;
        z83 z83Var6;
        Integer num8;
        z83 z83Var7;
        Integer num9;
        z83 z83Var8;
        Integer num10;
        Integer num11;
        ArrayList<TabsScreenFragment> arrayList = (ArrayList) this.z;
        dz6 dz6Var = (dz6) this.A;
        context.getClass();
        g67 appearance$react_native_screens_release = k67Var.getSelectedTab$react_native_screens_release().t0.getAppearance$react_native_screens_release();
        float fR = R();
        Float f3 = (Float) this.B;
        boolean zBooleanValue = true;
        if (f3 == null || fR != f3.floatValue()) {
            this.B = Float.valueOf(fR);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((TabsScreenFragment) it.next()).t0.setMenuItemIconInvalidated$react_native_screens_release(true);
            }
        }
        wy0 wy0Var = (wy0) dz6Var.x;
        wy0 wy0Var2 = (wy0) dz6Var.x;
        int iK = (int) ve2.k(wy0Var, fR);
        if (wy0Var.getItemIconSize() != iK) {
            wy0Var.setItemIconSize(iK);
        }
        boolean tabBarHidden$react_native_screens_release = k67Var.getTabBarHidden$react_native_screens_release();
        int[][] iArr = (int[][]) dz6Var.y;
        wy0Var2.setVisibility(!tabBarHidden$react_native_screens_release ? 0 : 8);
        wy0Var2.setBackgroundColor((appearance$react_native_screens_release == null || (num11 = appearance$react_native_screens_release.a) == null) ? q40.C(context, com.testranker.android.R.attr.colorSurfaceContainer) : num11.intValue());
        wy0Var2.setItemTextColor(new ColorStateList(iArr, new int[]{(appearance$react_native_screens_release == null || (z83Var8 = appearance$react_native_screens_release.g) == null || (num10 = z83Var8.b) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnSurfaceVariant) : num10.intValue(), (appearance$react_native_screens_release == null || (z83Var6 = appearance$react_native_screens_release.e) == null || (num8 = z83Var6.b) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnSurface) : num8.intValue(), (appearance$react_native_screens_release == null || (z83Var7 = appearance$react_native_screens_release.f) == null || (num9 = z83Var7.b) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnSurfaceVariant) : num9.intValue(), (appearance$react_native_screens_release == null || (z83Var5 = appearance$react_native_screens_release.d) == null || (num7 = z83Var5.b) == null) ? q40.C(context, com.testranker.android.R.attr.colorSecondary) : num7.intValue()}));
        wy0Var2.setItemIconTintList(new ColorStateList(iArr, new int[]{(appearance$react_native_screens_release == null || (z83Var4 = appearance$react_native_screens_release.g) == null || (num6 = z83Var4.a) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnSurfaceVariant) : num6.intValue(), (appearance$react_native_screens_release == null || (z83Var2 = appearance$react_native_screens_release.e) == null || (num4 = z83Var2.a) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnSecondaryContainer) : num4.intValue(), (appearance$react_native_screens_release == null || (z83Var3 = appearance$react_native_screens_release.f) == null || (num5 = z83Var3.a) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnSurfaceVariant) : num5.intValue(), (appearance$react_native_screens_release == null || (z83Var = appearance$react_native_screens_release.d) == null || (num3 = z83Var.a) == null) ? q40.C(context, com.testranker.android.R.attr.colorOnSurfaceVariant) : num3.intValue()}));
        String str3 = appearance$react_native_screens_release != null ? appearance$react_native_screens_release.c : null;
        if (str3 == null) {
            i = -1;
        } else {
            int iHashCode = str3.hashCode();
            if (iHashCode != -63201645) {
                if (iHashCode != 1191572123) {
                    if (iHashCode == 1648599514 && str3.equals("unlabeled")) {
                        i = 2;
                    } else {
                        i = -1;
                    }
                } else if (str3.equals("selected")) {
                    i = 0;
                } else {
                    i = -1;
                }
            } else if (str3.equals("labeled")) {
                i = 1;
            } else {
                i = -1;
            }
        }
        wy0Var2.setLabelVisibilityMode(i);
        wy0Var2.setItemRippleColor(ColorStateList.valueOf((appearance$react_native_screens_release == null || (num2 = appearance$react_native_screens_release.b) == null) ? q40.C(context, com.testranker.android.R.attr.itemRippleColor) : num2.intValue()));
        int iC = (appearance$react_native_screens_release == null || (num = appearance$react_native_screens_release.i) == null) ? q40.C(context, com.testranker.android.R.attr.colorSecondaryContainer) : num.intValue();
        if (appearance$react_native_screens_release != null && (bool = appearance$react_native_screens_release.j) != null) {
            zBooleanValue = bool.booleanValue();
        }
        wy0Var2.setItemActiveIndicatorEnabled(zBooleanValue);
        wy0Var2.setItemActiveIndicatorColor(ColorStateList.valueOf(iC));
        for (TabsScreenFragment tabsScreenFragment : arrayList) {
            int i2 = tabsScreenFragment.u0;
            MenuItem menuItemFindItem = ((wy0) this.y).getMenu().findItem(i2);
            if (menuItemFindItem == null) {
                of7.g(pa3.g(i2, "[RNScreens] Missing MenuItem for id: "));
                return;
            }
            S(context, menuItemFindItem, tabsScreenFragment.t0, appearance$react_native_screens_release, fR);
        }
        View childAt = wy0Var2.getChildAt(0);
        childAt.getClass();
        ViewGroup viewGroup = (ViewGroup) childAt;
        int i3 = 0;
        while (i3 < viewGroup.getChildCount()) {
            int i4 = i3 + 1;
            View childAt2 = viewGroup.getChildAt(i3);
            if (childAt2 == null) {
                a66.a();
                return;
            }
            TextView textView = (TextView) childAt2.findViewById(com.testranker.android.R.id.navigation_bar_item_large_label_view);
            TextView textView2 = (TextView) childAt2.findViewById(com.testranker.android.R.id.navigation_bar_item_small_label_view);
            boolean zD = t73.d(appearance$react_native_screens_release != null ? appearance$react_native_screens_release.q : null, "italic");
            int iIntValue = t73.d(appearance$react_native_screens_release != null ? appearance$react_native_screens_release.p : null, "bold") ? 700 : (appearance$react_native_screens_release == null || (str = appearance$react_native_screens_release.p) == null || (numY = t17.Y(str)) == null) ? 400 : numY.intValue();
            ko5 ko5Var = ko5.e;
            if (appearance$react_native_screens_release == null || (str2 = appearance$react_native_screens_release.m) == null) {
                str2 = "";
            }
            AssetManager assets = context.getAssets();
            ko5Var.getClass();
            Typeface typefaceB = ko5Var.b(str2, new jo5(iIntValue, zD), assets);
            if (appearance$react_native_screens_release == null || (f2 = appearance$react_native_screens_release.n) == null) {
                dimension = context.getResources().getDimension(com.testranker.android.R.dimen.design_bottom_navigation_text_size);
            } else {
                if (f2.floatValue() <= 0.0f) {
                    f2 = null;
                }
                if (f2 != null) {
                    dimension = ak4.F(f2.floatValue(), Float.NaN);
                } else {
                    dimension = context.getResources().getDimension(com.testranker.android.R.dimen.design_bottom_navigation_text_size);
                }
            }
            if (appearance$react_native_screens_release == null || (f = appearance$react_native_screens_release.o) == null) {
                dimension2 = context.getResources().getDimension(com.testranker.android.R.dimen.design_bottom_navigation_text_size);
            } else {
                if (f.floatValue() <= 0.0f) {
                    f = null;
                }
                if (f != null) {
                    dimension2 = ak4.F(f.floatValue(), Float.NaN);
                } else {
                    dimension2 = context.getResources().getDimension(com.testranker.android.R.dimen.design_bottom_navigation_text_size);
                }
            }
            textView2.setTextSize(0, dimension);
            textView2.setTypeface(typefaceB);
            textView.setTextSize(0, dimension2);
            textView.setTypeface(typefaceB);
            i3 = i4;
        }
    }

    public bo0 U(int i, uh0 uh0Var, ay5 ay5Var) {
        la4 la4Var = new la4(((la4) this.y).a + '@' + i);
        be1 be1Var = (be1) this.B;
        HashMap map = (HashMap) be1Var.z;
        List arrayList = (List) map.get(la4Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(la4Var, arrayList);
        }
        return ((sa6) be1Var.y).j0(uh0Var, ay5Var, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fe */
    public Bundle V() {
        ph8 ph8Var = (ph8) this.B;
        if (((Bundle) this.A) == null) {
            String str = (String) this.y;
            SharedPreferences sharedPreferencesK1 = ph8Var.k1();
            ni8 ni8Var = (ni8) ((ko8) ph8Var).y;
            String string = sharedPreferencesK1.getString(str, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                mq8.a();
                                                if (ni8Var.A.q1(null, xf8.Q0)) {
                                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                    int length = jSONArray2.length();
                                                    long[] jArr = new long[length];
                                                    for (int i2 = 0; i2 < length; i2++) {
                                                        jArr[i2] = jSONArray2.optLong(i2);
                                                    }
                                                    bundle.putLongArray(string2, jArr);
                                                }
                                            } else {
                                                yg8 yg8Var = ni8Var.C;
                                                ni8.g(yg8Var);
                                                yg8Var.D.c(string3, "Unrecognized persisted bundle type. Type");
                                            }
                                        } else if (string3.equals("ia")) {
                                            mq8.a();
                                            if (ni8Var.A.q1(null, xf8.Q0)) {
                                                JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                                int length2 = jSONArray3.length();
                                                int[] iArr = new int[length2];
                                                for (int i3 = 0; i3 < length2; i3++) {
                                                    iArr[i3] = jSONArray3.optInt(i3);
                                                }
                                                bundle.putIntArray(string2, iArr);
                                            }
                                        } else {
                                            yg8 yg8Var2 = ni8Var.C;
                                            ni8.g(yg8Var2);
                                            yg8Var2.D.c(string3, "Unrecognized persisted bundle type. Type");
                                        }
                                    } else if (string3.equals("s")) {
                                        bundle.putString(string2, jSONObject.getString("v"));
                                    } else {
                                        yg8 yg8Var3 = ni8Var.C;
                                        ni8.g(yg8Var3);
                                        yg8Var3.D.c(string3, "Unrecognized persisted bundle type. Type");
                                    }
                                } else if (string3.equals("l")) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                } else {
                                    yg8 yg8Var4 = ni8Var.C;
                                    ni8.g(yg8Var4);
                                    yg8Var4.D.c(string3, "Unrecognized persisted bundle type. Type");
                                }
                            } else if (string3.equals("d")) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else {
                                yg8 yg8Var5 = ni8Var.C;
                                ni8.g(yg8Var5);
                                yg8Var5.D.c(string3, "Unrecognized persisted bundle type. Type");
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            yg8 yg8Var6 = ni8Var.C;
                            ni8.g(yg8Var6);
                            yg8Var6.D.b("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.A = bundle;
                } catch (JSONException unused2) {
                    yg8 yg8Var7 = ni8Var.C;
                    ni8.g(yg8Var7);
                    yg8Var7.D.b("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.A) == null) {
                this.A = (Bundle) this.z;
            }
        }
        Bundle bundle2 = (Bundle) this.A;
        lq7.l(bundle2);
        return new Bundle(bundle2);
    }

    public vb8 W(fk6 fk6Var, kj8... kj8VarArr) {
        vb8 vb8VarD = vb8.p;
        for (kj8 kj8Var : kj8VarArr) {
            vb8VarD = vj8.D(kj8Var);
            oc8.Q((fk6) this.A);
            if ((vb8VarD instanceof wb8) || (vb8VarD instanceof tb8)) {
                vb8VarD = ((ca7) this.y).e(fk6Var, vb8VarD);
            }
        }
        return vb8VarD;
    }

    public void X(Bundle bundle) {
        ph8 ph8Var = (ph8) this.B;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences sharedPreferencesK1 = ph8Var.k1();
        ni8 ni8Var = (ni8) ((ko8) ph8Var).y;
        SharedPreferences.Editor editorEdit = sharedPreferencesK1.edit();
        int size = bundle2.size();
        String str = (String) this.y;
        if (size == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        mq8.a();
                        if (!ni8Var.A.q1(null, xf8.Q0)) {
                            jSONObject.put("v", obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                                jSONArray.put(jSONObject);
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                                jSONArray.put(jSONObject);
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                                jSONArray.put(jSONObject);
                            } else {
                                yg8 yg8Var = ni8Var.C;
                                ni8.g(yg8Var);
                                yg8Var.D.c(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                        } else if (obj instanceof String) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "s");
                            jSONArray.put(jSONObject);
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "l");
                            jSONArray.put(jSONObject);
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                            jSONArray.put(jSONObject);
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                            jSONArray.put(jSONObject);
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "d");
                            jSONArray.put(jSONObject);
                        } else {
                            yg8 yg8Var2 = ni8Var.C;
                            ni8.g(yg8Var2);
                            yg8Var2.D.c(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                    } catch (JSONException e) {
                        yg8 yg8Var3 = ni8Var.C;
                        ni8.g(yg8Var3);
                        yg8Var3.D.c(e, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.A = bundle2;
    }

    @Override // defpackage.nn3
    public ln3 a(uh0 uh0Var, ay5 ay5Var) {
        return ((sa6) ((be1) this.A).y).j0(uh0Var, ay5Var, (ArrayList) this.z);
    }

    public void d(Object obj, r64 r64Var, kk6 kk6Var, m55 m55Var) {
        synchronized (this.y) {
            try {
                r64 r64VarU = u(obj);
                if (r64VarU == null) {
                    ((ok) this.z).put(obj, r64Var);
                    ((ok) this.A).put(r64Var, new pp0(obj, new f40(1), kk6Var, m55Var));
                } else {
                    pp0 pp0Var = (pp0) ((ok) this.A).get(r64VarU);
                    pp0Var.getClass();
                    pp0Var.d = kk6Var;
                    pp0Var.e = m55Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(r64 r64Var, int i, op0 op0Var) {
        synchronized (this.y) {
            try {
                pp0 pp0Var = (pp0) ((ok) this.A).get(r64Var);
                if (pp0Var != null) {
                    m55 m55Var = pp0Var.g;
                    m55Var.getClass();
                    b40 b40Var = new b40(4);
                    b40Var.c(m55Var.a);
                    b40Var.a(i);
                    pp0Var.g = new m55(b40Var.g());
                    pp0Var.c.add(op0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:88:0x025c */
    public void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        ly0 ly0Var;
        g06 g06VarO;
        boolean z;
        Rect rect;
        y05 y05Var = (y05) this.y;
        y05Var.L(bArr, i + i2);
        y05Var.N(i);
        y05 y05Var2 = (y05) this.z;
        b08 b08Var = (b08) this.A;
        if (((Inflater) this.B) == null) {
            this.B = new Inflater();
        }
        Inflater inflater = (Inflater) this.B;
        String str = sq7.a;
        if (y05Var.a() > 0 && y05Var.j() == 120 && sq7.I(y05Var, y05Var2, inflater)) {
            y05Var.L(y05Var2.a, y05Var2.c);
        }
        b08Var.c = false;
        b08Var.g = null;
        b08Var.h = -1;
        b08Var.i = -1;
        int iA = y05Var.a();
        if (iA < 2 || y05Var.H() != iA) {
            ly0Var = null;
        } else {
            if (b08Var.d == null) {
                q40.I("VobsubParser", "Skipping SPU (no palette)");
            } else if (b08Var.b) {
                int i3 = y05Var.b - 2;
                y05Var.N(y05Var.H() + i3);
                do {
                    int i4 = 4;
                    if (y05Var.a() < 4) {
                        z = false;
                    } else {
                        int i5 = y05Var.b;
                        y05Var.O(2);
                        int iH = y05Var.H() + i3;
                        z = iH != i5 && iH < y05Var.c;
                        int i6 = z ? iH : y05Var.c;
                        boolean z2 = true;
                        while (y05Var.b < i6 && z2) {
                            int[] iArr = b08Var.a;
                            int iA2 = y05Var.A();
                            if (iA2 != 255) {
                                switch (iA2) {
                                    case 0:
                                    case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                                    case 2:
                                        z2 = true;
                                        break;
                                    case 3:
                                        if (y05Var.a() >= 2) {
                                            int iA3 = y05Var.A();
                                            int iA4 = y05Var.A();
                                            iArr[3] = b08.a(iA3 >> 4, b08Var.d);
                                            iArr[2] = b08.a(iA3 & 15, b08Var.d);
                                            iArr[1] = b08.a(iA4 >> 4, b08Var.d);
                                            iArr[0] = b08.a(iA4 & 15, b08Var.d);
                                            b08Var.c = true;
                                            z2 = true;
                                        } else {
                                            q40.I("VobsubParser", "Incomplete color command");
                                            z2 = false;
                                        }
                                        break;
                                    case 4:
                                        if (y05Var.a() < 2) {
                                            q40.I("VobsubParser", "Incomplete alpha command");
                                        } else if (b08Var.c) {
                                            int iA5 = y05Var.A();
                                            int iA6 = y05Var.A();
                                            iArr[3] = b08.c(iArr[3], iA5 >> 4);
                                            iArr[2] = b08.c(iArr[2], iA5 & 15);
                                            iArr[1] = b08.c(iArr[1], iA6 >> 4);
                                            iArr[0] = b08.c(iArr[0], iA6 & 15);
                                            z2 = true;
                                        } else {
                                            q40.I("VobsubParser", "Ignoring alpha command before color command");
                                        }
                                        z2 = false;
                                        break;
                                    case 5:
                                        if (y05Var.a() >= 6) {
                                            int iA7 = y05Var.A();
                                            int iA8 = y05Var.A();
                                            int i7 = (iA7 << i4) | (iA8 >> 4);
                                            int iA9 = ((iA8 & 15) << 8) | y05Var.A();
                                            int iA10 = y05Var.A();
                                            int iA11 = y05Var.A();
                                            b08Var.g = new Rect(i7, (iA10 << i4) | (iA11 >> 4), iA9 + 1, (((iA11 & 15) << 8) | y05Var.A()) + 1);
                                            z2 = true;
                                        } else {
                                            q40.I("VobsubParser", "Incomplete area command");
                                            z2 = false;
                                        }
                                        break;
                                    case 6:
                                        if (y05Var.a() >= i4) {
                                            b08Var.h = y05Var.H();
                                            b08Var.i = y05Var.H();
                                            z2 = true;
                                        } else {
                                            q40.I("VobsubParser", "Incomplete offsets command");
                                            z2 = false;
                                        }
                                        break;
                                    default:
                                        bv0.t("Unrecognized command: ", iA2, "VobsubParser");
                                        z2 = false;
                                        break;
                                }
                            } else {
                                z2 = false;
                            }
                            i4 = 4;
                        }
                        if (z) {
                            y05Var.N(iH);
                        }
                    }
                } while (z);
            } else {
                q40.I("VobsubParser", "Skipping SPU (no plane)");
            }
            if (b08Var.d == null || !b08Var.b || !b08Var.c || (rect = b08Var.g) == null || b08Var.h == -1 || b08Var.i == -1 || rect.width() < 2 || b08Var.g.height() < 2) {
                ly0Var = null;
            } else {
                Rect rect2 = b08Var.g;
                int[] iArr2 = new int[rect2.height() * rect2.width()];
                be0 be0Var = new be0();
                y05Var.N(b08Var.h);
                be0Var.o(y05Var);
                b08Var.b(be0Var, true, rect2, iArr2);
                y05Var.N(b08Var.i);
                be0Var.o(y05Var);
                b08Var.b(be0Var, false, rect2, iArr2);
                ly0Var = new ly0(null, null, null, Bitmap.createBitmap(iArr2, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888), rect2.top / b08Var.f, 0, 0, rect2.left / b08Var.e, 0, Integer.MIN_VALUE, -3.4028235E38f, rect2.width() / b08Var.e, rect2.height() / b08Var.f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
            }
        }
        if (ly0Var != null) {
            g06VarO = e33.o(ly0Var);
        } else {
            c33 c33Var = e33.y;
            g06VarO = g06.B;
        }
        bs0Var.accept(new oy0(-9223372036854775807L, 5000000L, g06VarO));
    }

    public int g() {
        return 2;
    }

    public Object get() {
        return new fk6((Executor) ((Provider) this.y).get(), (b86) ((Provider) this.z).get(), (n21) ((zu4) this.A).get(), (b86) ((Provider) this.B).get());
    }

    public synchronized df4 h(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.y).iterator();
            boolean z = false;
            while (true) {
                boolean z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                oh4 oh4Var = (oh4) it.next();
                if (((HashSet) this.A).contains(oh4Var)) {
                    z = true;
                } else {
                    if (!oh4Var.a.isAssignableFrom(cls) || !oh4Var.b.isAssignableFrom(cls2)) {
                        z2 = false;
                    }
                    if (z2) {
                        ((HashSet) this.A).add(oh4Var);
                        arrayList.add(oh4Var.c.a(this));
                        ((HashSet) this.A).remove(oh4Var);
                    }
                }
            }
            if (arrayList.size() > 1) {
                ph4 ph4Var = (ph4) this.z;
                t58 t58Var = (t58) this.B;
                ph4Var.getClass();
                return new bm(arrayList, 2, t58Var);
            }
            if (arrayList.size() == 1) {
                return (df4) arrayList.get(0);
            }
            if (z) {
                return D;
            }
            throw new b06("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            ((HashSet) this.A).clear();
            throw th;
        }
    }

    public synchronized ArrayList i(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (oh4 oh4Var : (ArrayList) this.y) {
                if (!((HashSet) this.A).contains(oh4Var) && oh4Var.a.isAssignableFrom(cls)) {
                    ((HashSet) this.A).add(oh4Var);
                    arrayList.add(oh4Var.c.a(this));
                    ((HashSet) this.A).remove(oh4Var);
                }
            }
        } catch (Throwable th) {
            ((HashSet) this.A).clear();
            throw th;
        }
        return arrayList;
    }

    public void j() {
        switch (this.x) {
            case 2:
                ArrayList arrayList = (ArrayList) this.z;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((be1) this.A).z).put((la4) this.y, arrayList);
                }
                break;
            default:
                ((bo0) this.z).j();
                ((ArrayList) ((fk6) this.A).x).add(new ad((rc) gl0.R0((ArrayList) this.B)));
                break;
        }
    }

    public void k(vi4 vi4Var, Object obj) {
        ((bo0) this.y).k(vi4Var, obj);
    }

    public Object l(ArrayList arrayList, dy dyVar) {
        xc0 xc0Var = new xc0(1, ej2.u(dyVar));
        xc0Var.u();
        if (arrayList.isEmpty()) {
            xc0Var.resumeWith(pj1.a);
        } else {
            String string = new ba5((Context) this.y, 12).J0().toString();
            string.getClass();
            try {
                ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(sx4.c((ju1) it.next(), string));
                }
                b(this, xc0Var, r().concat("/v1/metrics"), g07.a(new w53(16)).d(bt4.Companion.serializer(), new bt4(arrayList2)));
            } catch (Exception e) {
                Log.w("EasObserve", "Encoding metrics request body failed: " + e.getMessage());
                xc0Var.resumeWith(new lj1(dr0.i("encoding error: ", e.getMessage())));
            }
        }
        return xc0Var.s();
    }

    public Object m(ArrayList arrayList, cy cyVar) throws ParseException {
        int iIntValue;
        Severity severity;
        Object next;
        xc0 xc0Var = new xc0(1, ej2.u(cyVar));
        xc0Var.u();
        String string = new ba5((Context) this.y, 12).J0().toString();
        string.getClass();
        ArrayList<ju1> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((ju1) obj).c.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        int i = 10;
        ArrayList arrayList3 = new ArrayList(il0.j0(arrayList2, 10));
        for (ju1 ju1Var : arrayList2) {
            Map map = sx4.a;
            ju1Var.getClass();
            ss4 ss4VarD = sx4.d(ju1Var, string);
            kt4 kt4Var = new kt4();
            List<xw3> list = ju1Var.c;
            ArrayList arrayList4 = new ArrayList(il0.j0(list, i));
            for (xw3 xw3Var : list) {
                xw3Var.getClass();
                wr4 wr4Var = xr4.Companion;
                String str = xw3Var.a;
                wr4Var.getClass();
                ArrayList arrayListV = hl0.V(new xr4[]{wr4.a("session.id", str), wr4.a("event.name", xw3Var.c)});
                ge3 ge3Var = xw3Var.f;
                if (ge3Var != null) {
                    Pair pairB = sx4.b(ge3Var);
                    List list2 = (List) pairB.x;
                    iIntValue = ((Number) pairB.y).intValue();
                    arrayListV.addAll(list2);
                } else {
                    iIntValue = 0;
                }
                int i2 = xw3Var.g + iIntValue;
                db7 db7Var = eb7.a;
                String str2 = xw3Var.b;
                str2.getClass();
                Object obj2 = eb7.a.get();
                obj2.getClass();
                Date date = ((SimpleDateFormat) obj2).parse(str2);
                long time = date != null ? date.getTime() * 1000000 : 0L;
                sl6 sl6Var = Severity.Companion;
                String str3 = xw3Var.e;
                sl6Var.getClass();
                if (str3 != null) {
                    Iterator it = Severity.getEntries().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!t73.d(((Severity) next).getRawValue(), str3));
                    severity = (Severity) next;
                } else {
                    severity = null;
                }
                if (severity == null) {
                    severity = Severity.INFO;
                }
                Severity severity2 = severity;
                int severityNumber = severity2.getSeverityNumber();
                String severityText = severity2.getSeverityText();
                String str4 = xw3Var.d;
                if (str4 == null) {
                    str4 = "";
                }
                iu4 iu4Var = new iu4(str4);
                Integer numValueOf = i2 > 0 ? Integer.valueOf(i2) : null;
                long j = time;
                arrayList4.add(new ms4(j, j, severityNumber, severityText, iu4Var, arrayListV, numValueOf));
            }
            arrayList3.add(new et4(ss4VarD, hl0.S(new nt4(kt4Var, arrayList4))));
            i = 10;
        }
        if (arrayList3.isEmpty()) {
            xc0Var.resumeWith(pj1.a);
        } else {
            try {
                b(this, xc0Var, r().concat("/v1/logs"), g07.a(new w53(15)).d(ps4.Companion.serializer(), new ps4(arrayList3)));
            } catch (Exception e) {
                Log.w("EasObserve", "Encoding logs request body failed: " + e.getMessage());
                xc0Var.resumeWith(new lj1(dr0.i("encoding error: ", e.getMessage())));
            }
        }
        return xc0Var.s();
    }

    public Object n(ArrayList arrayList, ey eyVar) {
        xc0 xc0Var = new xc0(1, ej2.u(eyVar));
        xc0Var.u();
        if (arrayList.isEmpty()) {
            xc0Var.resumeWith(pj1.a);
        } else {
            String string = new ba5((Context) this.y, 12).J0().toString();
            string.getClass();
            try {
                ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it6 it6Var = (it6) it.next();
                    ju1 ju1Var = it6Var.a;
                    ArrayList arrayList3 = it6Var.b;
                    Map map = sx4.a;
                    arrayList2.add(new ht4(sx4.d(ju1Var, string), hl0.S(new tt4(new kt4(), arrayList3))));
                }
                b(this, xc0Var, r().concat("/v1/traces"), g07.a(new w53(17)).d(lu4.Companion.serializer(), new lu4(arrayList2)));
            } catch (Exception e) {
                Log.w("EasObserve", "Encoding traces request body failed: " + e.getMessage());
                xc0Var.resumeWith(new lj1(dr0.i("encoding error: ", e.getMessage())));
            }
        }
        return xc0Var.s();
    }

    public void o(pp0 pp0Var) {
        l74 l74Var = (l74) ((WeakReference) this.B).get();
        if (l74Var == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            op0 op0Var = (op0) pp0Var.c.poll();
            if (op0Var == null) {
                pp0Var.f = false;
                return;
            }
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            r57 r57Var = this;
            sq7.S(l74Var.l, new j03(l74Var, this.u(pp0Var.a), new mp0(r57Var, op0Var, atomicBoolean2, pp0Var, atomicBoolean)));
            atomicBoolean2.set(false);
            this = r57Var;
        }
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        String str = o62.a;
        Log.e(str, String.valueOf(iOException.getMessage()));
        ((cd5) this.y).reject(str, iOException.getMessage(), iOException);
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) {
        n62 n62Var = (n62) this.z;
        File fileQ = n62.q((Uri) this.A);
        fileQ.delete();
        lv5 lv5Var = new lv5(q40.D(fileQ));
        o46 o46Var = m46Var.D;
        o46Var.getClass();
        lv5Var.D(o46Var.B());
        lv5Var.close();
        Bundle bundle = new Bundle();
        DownloadOptionsLegacy downloadOptionsLegacy = (DownloadOptionsLegacy) this.B;
        bundle.putString("uri", Uri.fromFile(fileQ).toString());
        bundle.putInt("status", m46Var.A);
        bundle.putBundle("headers", n62.g(n62Var, m46Var.C));
        if (downloadOptionsLegacy.getMd5()) {
            bundle.putString("md5", n62.f(n62Var, fileQ));
        }
        m46Var.close();
        ((cd5) this.y).resolve(bundle);
    }

    public void p(r64 r64Var) {
        synchronized (this.y) {
            try {
                pp0 pp0Var = (pp0) ((ok) this.A).get(r64Var);
                if (pp0Var == null) {
                    return;
                }
                m55 m55Var = pp0Var.g;
                pp0Var.g = m55.b;
                pp0Var.c.add(new lp0(this, r64Var, m55Var));
                if (pp0Var.f) {
                    return;
                }
                pp0Var.f = true;
                o(pp0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public m55 q(r64 r64Var) {
        synchronized (this.y) {
            try {
                pp0 pp0Var = (pp0) ((ok) this.A).get(r64Var);
                if (pp0Var == null) {
                    return null;
                }
                return pp0Var.e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String r() {
        String str = (String) this.z;
        String str2 = (String) this.A;
        return u17.a0(str2, "/", false) ? dr0.t(str2, str) : bv0.i(str2, "/", str);
    }

    public if4 s(uh0 uh0Var, List list) {
        uh0Var.getClass();
        return (if4) ((dw3) this.B).invoke(new op4(uh0Var, list));
    }

    public e33 t() {
        e33 e33VarK;
        synchronized (this.y) {
            e33VarK = e33.k(((ok) this.z).values());
        }
        return e33VarK;
    }

    public r64 u(Object obj) {
        r64 r64Var;
        synchronized (this.y) {
            r64Var = (r64) ((ok) this.z).get(obj);
        }
        return r64Var;
    }

    public synchronized ArrayList v(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (oh4 oh4Var : (ArrayList) this.y) {
            if (!arrayList.contains(oh4Var.b) && oh4Var.a.isAssignableFrom(cls)) {
                arrayList.add(oh4Var.b);
            }
        }
        return arrayList;
    }

    public void w(vi4 vi4Var, xh0 xh0Var) {
        ((bo0) this.y).w(vi4Var, xh0Var);
    }

    public synchronized Map x() {
        try {
            HashMap map = (HashMap) this.B;
            if (map != null) {
                return map;
            }
            HashMap map2 = new HashMap();
            for (cs5 cs5Var : (ArrayList) this.y) {
                if (!(cs5Var instanceof zw7)) {
                    for (ViewManager viewManager : cs5Var.createViewManagers((k50) this.z)) {
                        map2.put(viewManager.getName(), viewManager);
                    }
                }
            }
            this.B = map2;
            return map2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public s71 y() {
        s71 s71Var;
        ja0 ja0Var;
        tv0 tv0Var;
        boolean z;
        do {
            synchronized (this) {
                Iterator it = ((LinkedHashSet) this.B).iterator();
                s71Var = null;
                if (it.hasNext()) {
                    ja0Var = (ja0) it.next();
                    it.remove();
                } else {
                    ja0Var = null;
                }
            }
            if (ja0Var == null) {
                return null;
            }
            g04 g04Var = (g04) ((uv0) this.z);
            synchronized (g04Var) {
                try {
                    tv0Var = (tv0) g04Var.x.V(ja0Var);
                    z = false;
                    if (tv0Var != null) {
                        tv0 tv0Var2 = (tv0) g04Var.y.V(ja0Var);
                        tv0Var2.getClass();
                        q58.w(tv0Var2.c == 0);
                        s71Var = tv0Var2.b;
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                g04.f(tv0Var);
            }
        } while (s71Var == null);
        return s71Var;
    }

    public synchronized HashSet z() {
        HashSet hashSet;
        try {
            hashSet = new HashSet();
            for (cs5 cs5Var : (ArrayList) this.y) {
                if (cs5Var instanceof zw7) {
                    Collection viewManagerNames = ((zw7) cs5Var).getViewManagerNames((k50) this.z);
                    if (viewManagerNames == null) {
                        u53.I((k50) this.z, "The ReactPackage called: `" + cs5Var.getClass().getSimpleName() + "` is returning null for getViewManagerNames(). This is violating the signature of the method. That method should be updated to return an empty collection.");
                    } else {
                        hashSet.addAll(viewManagerNames);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return hashSet;
    }

    public r57() {
        this.x = 25;
        ca7 ca7Var = new ca7(3);
        this.y = ca7Var;
        fk6 fk6Var = new fk6(null, ca7Var);
        this.A = fk6Var;
        this.z = fk6Var.X();
        bo2 bo2Var = new bo2(1);
        this.B = bo2Var;
        fk6Var.Z("require", new nr8(bo2Var));
        bo2Var.a.put("internal.platform", ze8.a);
        fk6Var.Z("runtime.counter", new gb8(Double.valueOf(0.0d)));
    }

    public r57(ph8 ph8Var, String str) {
        this.x = 26;
        this.B = ph8Var;
        lq7.i(str);
        this.y = str;
        this.z = new Bundle();
    }

    public r57(wy0 wy0Var, ArrayList arrayList) {
        this.x = 20;
        this.y = wy0Var;
        this.z = arrayList;
        dz6 dz6Var = new dz6();
        dz6Var.x = wy0Var;
        dz6Var.y = new int[][]{new int[]{-16842910}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_focused}, new int[0]};
        this.A = dz6Var;
    }

    public r57(Context context, String str, String str2) {
        this.x = 11;
        yv4 yv4Var = new yv4();
        this.y = context;
        this.z = str;
        this.A = str2;
        this.B = yv4Var;
    }

    public r57(int i) {
        this.x = 9;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new zi4("FrescoIoBoundExecutor", 1));
        executorServiceNewFixedThreadPool.getClass();
        this.y = executorServiceNewFixedThreadPool;
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i, new zi4("FrescoDecodeExecutor", 1));
        executorServiceNewFixedThreadPool2.getClass();
        this.z = executorServiceNewFixedThreadPool2;
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i, new zi4("FrescoBackgroundExecutor", 1));
        executorServiceNewFixedThreadPool3.getClass();
        this.A = executorServiceNewFixedThreadPool3;
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new zi4("FrescoLightWeightBackgroundExecutor", 1));
        executorServiceNewFixedThreadPool4.getClass();
        this.B = executorServiceNewFixedThreadPool4;
        Executors.newScheduledThreadPool(i, new zi4("FrescoBackgroundExecutor", 1)).getClass();
    }

    public r57(iw3 iw3Var, nf4 nf4Var) {
        this.x = 15;
        nf4Var.getClass();
        this.y = iw3Var;
        this.z = nf4Var;
        this.A = iw3Var.b(new np4(this, 0));
        this.B = iw3Var.b(new np4(this, 1));
    }

    public r57(nv0 nv0Var, z31 z31Var, ii iiVar) {
        this.x = 19;
        this.y = nv0Var;
        this.z = iiVar;
        this.A = qs5.a(Integer.MAX_VALUE, null, 6);
        this.B = new k66(4);
        wb3 wb3Var = (wb3) nv0Var.a().get(so4.G);
        if (wb3Var != null) {
            wb3Var.Z(new cv0(z31Var, 2, this));
        }
    }

    public r57(GifImage gifImage) {
        this.x = 4;
        this.y = gifImage;
    }

    public r57(WorkDatabase_Impl workDatabase_Impl) {
        this.x = 0;
        this.y = workDatabase_Impl;
        this.z = new ae1(workDatabase_Impl, false, 2);
        this.A = new ml(workDatabase_Impl, 7);
        this.B = new ml(workDatabase_Impl, 8);
    }

    public r57(Context context, fk6 fk6Var) {
        this.x = 21;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        mz mzVar = new mz(applicationContext, fk6Var, 0);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        mz mzVar2 = new mz(applicationContext2, fk6Var, 1);
        Context applicationContext3 = context.getApplicationContext();
        applicationContext3.getClass();
        String str = qn4.a;
        pn4 pn4Var = new pn4(applicationContext3, fk6Var);
        Context applicationContext4 = context.getApplicationContext();
        applicationContext4.getClass();
        mz mzVar3 = new mz(applicationContext4, fk6Var, 2);
        this.y = mzVar;
        this.z = mzVar2;
        this.A = pn4Var;
        this.B = mzVar3;
    }

    public r57(t58 t58Var) {
        this.x = 1;
        this.y = new ArrayList();
        this.A = new HashSet();
        this.B = t58Var;
        this.z = C;
    }

    public r57(kg1 kg1Var, Context context, yz4 yz4Var) {
        this.x = 10;
        context.getClass();
        yz4Var.getClass();
        this.y = context;
        this.z = yz4Var;
        yv4 yv4Var = qg1.a;
        new vo4(yv4Var);
        new de4(yv4Var);
        String packageName = context.getPackageName();
        packageName.getClass();
        this.A = packageName;
    }

    public r57(List list) {
        int i;
        this.x = 23;
        this.y = new y05();
        this.z = new y05();
        b08 b08Var = new b08();
        this.A = b08Var;
        String strTrim = new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim();
        String str = sq7.a;
        for (String str2 : strTrim.split("\\r?\\n", -1)) {
            if (str2.startsWith("palette: ")) {
                String[] strArrSplit = str2.substring(9).split(",", -1);
                b08Var.d = new int[strArrSplit.length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    int[] iArr = b08Var.d;
                    try {
                        i = Integer.parseInt(strArrSplit[i2].trim(), 16);
                    } catch (RuntimeException e) {
                        q40.J("VobsubParser", "Parsing color failed", e);
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str2.startsWith("size: ")) {
                String[] strArrSplit2 = str2.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    q40.I("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        b08Var.e = Integer.parseInt(strArrSplit2[0]);
                        b08Var.f = Integer.parseInt(strArrSplit2[1]);
                        b08Var.b = true;
                    } catch (RuntimeException e2) {
                        q40.J("VobsubParser", "Parsing IDX failed", e2);
                    }
                }
            }
        }
    }

    public r57(l74 l74Var) {
        this.x = 8;
        this.z = new ok(0);
        this.A = new ok(0);
        this.y = new Object();
        this.B = new WeakReference(l74Var);
    }

    public /* synthetic */ r57(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    public r57(cc ccVar, uv0 uv0Var) {
        this.x = 3;
        this.y = ccVar;
        this.z = uv0Var;
        this.B = new LinkedHashSet();
        this.A = new z98(3, this);
    }

    public r57(Context context) {
        this.x = 5;
        this.y = context.getApplicationContext();
        this.A = wo4.A;
    }

    public r57(be1 be1Var, la4 la4Var) {
        this.x = 2;
        this.B = be1Var;
        this.x = 2;
        this.A = be1Var;
        this.y = la4Var;
        this.z = new ArrayList();
    }

    public r57(bo0 bo0Var, fk6 fk6Var, ArrayList arrayList) {
        this.x = 6;
        this.z = bo0Var;
        this.A = fk6Var;
        this.B = arrayList;
        this.y = bo0Var;
    }

    public r57(Signature signature) {
        this.x = 7;
        this.y = signature;
        this.z = null;
        this.A = null;
        this.B = null;
    }

    public r57(Cipher cipher) {
        this.x = 7;
        this.y = null;
        this.z = cipher;
        this.A = null;
        this.B = null;
    }

    public r57(Mac mac) {
        this.x = 7;
        this.y = null;
        this.z = null;
        this.A = mac;
        this.B = null;
    }

    public r57(IdentityCredential identityCredential) {
        this.x = 7;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = identityCredential;
    }

    public r57(ArrayList arrayList, k50 k50Var) {
        this.x = 18;
        this.y = arrayList;
        this.z = k50Var;
        this.A = new HashMap();
    }

    public r57(nd7 nd7Var, boolean[] zArr) {
        this.x = 16;
        this.y = nd7Var;
        this.z = zArr;
        int i = nd7Var.a;
        this.A = new boolean[i];
        this.B = new boolean[i];
    }
}
