package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qf extends cf implements hb4, LayoutInflater.Factory2 {
    public static final np6 E0 = new np6(0);
    public static final int[] F0 = {R.attr.windowBackground};
    public static final boolean G0 = !"robolectric".equals(Build.FINGERPRINT);
    public Rect A0;
    public jh B0;
    public OnBackInvokedDispatcher C0;
    public OnBackInvokedCallback D0;
    public final Object G;
    public final Context H;
    public Window I;
    public kf J;
    public q58 K;
    public r37 L;
    public CharSequence M;
    public ActionBarOverlayLayout N;
    public no2 O;
    public jm4 P;
    public lr7 Q;
    public ActionBarContextView R;
    public PopupWindow S;
    public df T;
    public boolean W;
    public ViewGroup X;
    public TextView Y;
    public View Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public pf[] i0;
    public pf j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public Configuration o0;
    public final int p0;
    public int q0;
    public int r0;
    public boolean s0;
    public lf t0;
    public lf u0;
    public boolean v0;
    public int w0;
    public boolean y0;
    public Rect z0;
    public cy7 U = null;
    public final boolean V = true;
    public final df x0 = new df(this, 0);

    public qf(Context context, Window window, ve veVar, Object obj) {
        re reVar = null;
        this.p0 = -100;
        this.H = context;
        this.G = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof re)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    reVar = (re) context;
                    break;
                }
            }
            if (reVar != null) {
                this.p0 = ((qf) reVar.q()).p0;
            }
        }
        if (this.p0 == -100) {
            String name = this.G.getClass().getName();
            np6 np6Var = E0;
            Integer num = (Integer) np6Var.get(name);
            if (num != null) {
                this.p0 = num.intValue();
                np6Var.remove(this.G.getClass().getName());
            }
        }
        if (window != null) {
            p(window);
        }
        tf.d();
    }

    public static sv3 q(Context context) {
        sv3 sv3Var;
        sv3 sv3Var2;
        if (Build.VERSION.SDK_INT >= 33 || (sv3Var = cf.z) == null) {
            return null;
        }
        tv3 tv3Var = sv3Var.a;
        sv3 sv3VarB = gf.b(context.getApplicationContext().getResources().getConfiguration());
        if (tv3Var.a.isEmpty()) {
            sv3Var2 = sv3.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < sv3VarB.a.a.size() + tv3Var.a.size()) {
                Locale locale = i < tv3Var.a.size() ? tv3Var.a.get(i) : sv3VarB.a.a.get(i - tv3Var.a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            sv3Var2 = new sv3(new tv3(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return sv3Var2.a.a.isEmpty() ? sv3VarB : sv3Var2;
    }

    public static Configuration u(Context context, int i, sv3 sv3Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (sv3Var != null) {
            gf.d(configuration2, sv3Var);
        }
        return configuration2;
    }

    public final pf A(int i) {
        pf[] pfVarArr = this.i0;
        if (pfVarArr == null || pfVarArr.length <= i) {
            pf[] pfVarArr2 = new pf[i + 1];
            if (pfVarArr != null) {
                System.arraycopy(pfVarArr, 0, pfVarArr2, 0, pfVarArr.length);
            }
            this.i0 = pfVarArr2;
            pfVarArr = pfVarArr2;
        }
        pf pfVar = pfVarArr[i];
        if (pfVar != null) {
            return pfVar;
        }
        pf pfVar2 = new pf();
        pfVar2.a = i;
        pfVar2.n = false;
        pfVarArr[i] = pfVar2;
        return pfVar2;
    }

    public final void B() {
        x();
        if (this.c0 && this.K == null) {
            Object obj = this.G;
            if (obj instanceof Activity) {
                this.K = new d38((Activity) obj, this.d0);
            } else if (obj instanceof Dialog) {
                this.K = new d38((Dialog) obj);
            }
            q58 q58Var = this.K;
            if (q58Var != null) {
                q58Var.K0(this.y0);
            }
        }
    }

    public final void C(int i) {
        this.w0 = (1 << i) | this.w0;
        if (this.v0) {
            return;
        }
        View decorView = this.I.getDecorView();
        WeakHashMap weakHashMap = nw7.a;
        decorView.postOnAnimation(this.x0);
        this.v0 = true;
    }

    public final int D(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            a66.m("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.u0 == null) {
                            this.u0 = new lf(this, context);
                        }
                        return this.u0.g();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return z(context).g();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean E() {
        boolean z = this.k0;
        this.k0 = false;
        pf pfVarA = A(0);
        if (!pfVarA.m) {
            lr7 lr7Var = this.Q;
            if (lr7Var != null) {
                lr7Var.b();
                return true;
            }
            B();
            q58 q58Var = this.K;
            if (q58Var == null || !q58Var.z()) {
                return false;
            }
        } else if (!z) {
            t(pfVarA, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:105:? */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0176, code lost:
    
        if (r2.C.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(defpackage.pf r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf.F(pf, android.view.KeyEvent):void");
    }

    public final boolean G(pf pfVar, int i, KeyEvent keyEvent) {
        jb4 jb4Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((pfVar.k || H(pfVar, keyEvent)) && (jb4Var = pfVar.h) != null) {
            return jb4Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:71:0x00fb */
    /* JADX WARN: Code duplicated, block: B:74:0x0100 */
    /* JADX WARN: Code duplicated, block: B:75:0x0102 */
    /* JADX WARN: Code duplicated, block: B:82:0x0115 */
    public final boolean H(pf pfVar, KeyEvent keyEvent) {
        jb4 jb4Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.n0) {
            boolean z = pfVar.k;
            int i = pfVar.a;
            if (z) {
                return true;
            }
            pf pfVar2 = this.j0;
            if (pfVar2 != null && pfVar2 != pfVar) {
                t(pfVar2, false);
            }
            Window.Callback callback = this.I.getCallback();
            if (callback != null) {
                pfVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.N) != null) {
                actionBarOverlayLayout4.k();
                ((kc7) actionBarOverlayLayout4.B).l = true;
            }
            if (pfVar.g == null && (!z2 || !(this.K instanceof ic7))) {
                jb4 jb4Var2 = pfVar.h;
                if (jb4Var2 == null || pfVar.o) {
                    if (jb4Var2 == null) {
                        Context context = this.H;
                        if ((i == 0 || i == 108) && this.N != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.testranker.android.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.testranker.android.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.testranker.android.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                ot0 ot0Var = new ot0(context, 0);
                                ot0Var.getTheme().setTo(themeNewTheme);
                                context = ot0Var;
                            }
                        }
                        jb4 jb4Var3 = new jb4(context);
                        jb4Var3.e = this;
                        jb4 jb4Var4 = pfVar.h;
                        if (jb4Var3 != jb4Var4) {
                            if (jb4Var4 != null) {
                                jb4Var4.r(pfVar.i);
                            }
                            pfVar.h = jb4Var3;
                            us3 us3Var = pfVar.i;
                            if (us3Var != null) {
                                jb4Var3.b(us3Var, jb4Var3.a);
                            }
                        }
                        if (pfVar.h != null) {
                            if (z2 && (actionBarOverlayLayout2 = this.N) != null) {
                                if (this.O == null) {
                                    this.O = new no2(this);
                                }
                                actionBarOverlayLayout2.l(pfVar.h, this.O);
                            }
                            pfVar.h.w();
                            if (callback.onCreatePanelMenu(i, pfVar.h)) {
                                pfVar.o = false;
                            } else {
                                jb4Var = pfVar.h;
                                if (jb4Var != null) {
                                    if (jb4Var != null) {
                                        jb4Var.r(pfVar.i);
                                    }
                                    pfVar.h = null;
                                }
                                if (z2 && (actionBarOverlayLayout = this.N) != null) {
                                    actionBarOverlayLayout.l(null, this.O);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.O == null) {
                                this.O = new no2(this);
                            }
                            actionBarOverlayLayout2.l(pfVar.h, this.O);
                        }
                        pfVar.h.w();
                        if (callback.onCreatePanelMenu(i, pfVar.h)) {
                            jb4Var = pfVar.h;
                            if (jb4Var != null) {
                                if (jb4Var != null) {
                                    jb4Var.r(pfVar.i);
                                }
                                pfVar.h = null;
                            }
                            if (z2) {
                                actionBarOverlayLayout.l(null, this.O);
                            }
                        } else {
                            pfVar.o = false;
                        }
                    }
                }
                pfVar.h.w();
                Bundle bundle = pfVar.p;
                if (bundle != null) {
                    pfVar.h.s(bundle);
                    pfVar.p = null;
                }
                if (!callback.onPreparePanel(0, pfVar.g, pfVar.h)) {
                    if (z2 && (actionBarOverlayLayout3 = this.N) != null) {
                        actionBarOverlayLayout3.l(null, this.O);
                    }
                    pfVar.h.v();
                    return false;
                }
                pfVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                pfVar.h.v();
            }
            pfVar.k = true;
            pfVar.l = false;
            this.j0 = pfVar;
            return true;
        }
        return false;
    }

    public final void I() {
        if (this.W) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void J() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.C0 != null && (A(0).m || this.Q != null)) {
                z = true;
            }
            if (z && this.D0 == null) {
                this.D0 = jf.b(this.C0, this);
            } else {
                if (z || (onBackInvokedCallback = this.D0) == null) {
                    return;
                }
                jf.c(this.C0, onBackInvokedCallback);
                this.D0 = null;
            }
        }
    }

    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.H);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof qf) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public final void b() {
        if (this.K != null) {
            B();
            if (this.K.W()) {
                return;
            }
            C(0);
        }
    }

    public final void d() {
        String strN;
        this.l0 = true;
        n(false, true);
        y();
        Object obj = this.G;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strN = eo7.n(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strN = null;
            }
            if (strN != null) {
                q58 q58Var = this.K;
                if (q58Var == null) {
                    this.y0 = true;
                } else {
                    q58Var.K0(true);
                }
            }
            synchronized (cf.E) {
                cf.f(this);
                cf.D.add(new WeakReference(this));
            }
        }
        this.o0 = new Configuration(this.H.getResources().getConfiguration());
        this.m0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d */
    public final void e() {
        if (this.G instanceof Activity) {
            synchronized (cf.E) {
                cf.f(this);
            }
        }
        if (this.v0) {
            this.I.getDecorView().removeCallbacks(this.x0);
        }
        this.n0 = true;
        if (this.p0 != -100) {
            Object obj = this.G;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                E0.put(this.G.getClass().getName(), Integer.valueOf(this.p0));
            } else {
                E0.remove(this.G.getClass().getName());
            }
        } else {
            E0.remove(this.G.getClass().getName());
        }
        q58 q58Var = this.K;
        if (q58Var != null) {
            q58Var.w0();
        }
        lf lfVar = this.t0;
        if (lfVar != null) {
            lfVar.e();
        }
        lf lfVar2 = this.u0;
        if (lfVar2 != null) {
            lfVar2.e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a */
    public final boolean g(jb4 jb4Var, MenuItem menuItem) {
        pf pfVar;
        Window.Callback callback = this.I.getCallback();
        if (callback != null && !this.n0) {
            jb4 jb4VarK = jb4Var.k();
            pf[] pfVarArr = this.i0;
            int length = pfVarArr != null ? pfVarArr.length : 0;
            for (int i = 0; i < length; i++) {
                pfVar = pfVarArr[i];
                if (pfVar != null && pfVar.h == jb4VarK) {
                    if (pfVar != null) {
                        return callback.onMenuItemSelected(pfVar.a, menuItem);
                    }
                }
            }
            pfVar = null;
            if (pfVar != null) {
                return callback.onMenuItemSelected(pfVar.a, menuItem);
            }
        }
        return false;
    }

    public final boolean h(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.g0 && i == 108) {
            return false;
        }
        if (this.c0 && i == 1) {
            this.c0 = false;
        }
        if (i == 1) {
            I();
            this.g0 = true;
            return true;
        }
        if (i == 2) {
            I();
            this.a0 = true;
            return true;
        }
        if (i == 5) {
            I();
            this.b0 = true;
            return true;
        }
        if (i == 10) {
            I();
            this.e0 = true;
            return true;
        }
        if (i == 108) {
            I();
            this.c0 = true;
            return true;
        }
        if (i != 109) {
            return this.I.requestFeature(i);
        }
        I();
        this.d0 = true;
        return true;
    }

    public final void i(int i) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.X.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.H).inflate(i, viewGroup);
        this.J.a(this.I.getCallback());
    }

    public final void j(View view) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.X.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.J.a(this.I.getCallback());
    }

    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        x();
        ViewGroup viewGroup = (ViewGroup) this.X.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.J.a(this.I.getCallback());
    }

    public final void m(CharSequence charSequence) {
        this.M = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.N;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        q58 q58Var = this.K;
        if (q58Var != null) {
            q58Var.Q0(charSequence);
            return;
        }
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f7 */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n(boolean z, boolean z2) {
        int i;
        boolean z3;
        Object obj;
        Object obj2;
        if (this.n0) {
            return false;
        }
        int i2 = this.p0;
        if (i2 == -100) {
            i2 = cf.y;
        }
        Context context = this.H;
        int iD = D(context, i2);
        int i3 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        sv3 sv3VarQ = i3 < 33 ? q(context) : null;
        if (!z2 && sv3VarQ != null) {
            sv3VarQ = gf.b(context.getResources().getConfiguration());
        }
        Configuration configurationU = u(context, iD, sv3VarQ, null, false);
        boolean z4 = this.s0;
        boolean z5 = true;
        Object obj3 = this.G;
        if (z4 || !(obj3 instanceof Activity)) {
            this.s0 = true;
            i = this.r0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i3 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.r0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.r0 = 0;
                }
                this.s0 = true;
                i = this.r0;
            }
        }
        Configuration configuration = this.o0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i4 = configuration.uiMode & 48;
        int i5 = configurationU.uiMode & 48;
        sv3 sv3VarB = gf.b(configuration);
        sv3 sv3VarB2 = sv3VarQ == null ? null : gf.b(configurationU);
        int i6 = i4 != i5 ? 512 : 0;
        if (sv3VarB2 != null && !sv3VarB.equals(sv3VarB2)) {
            i6 |= 8196;
        }
        if (((~i) & i6) != 0 && z && this.l0 && ((G0 || this.m0) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (activity.isChild()) {
                z3 = false;
            } else {
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 31 && (i6 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationU.getLayoutDirection());
                }
                if (i7 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new e7(activity, 0));
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i6 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i6 & i) == i6;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i5;
            if (sv3VarB2 != null) {
                gf.d(configuration2, sv3VarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 26 && i8 < 28) {
                if (!bj2.n) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        bj2.m = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e2) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e2);
                    }
                    bj2.n = true;
                }
                Field field = bj2.m;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException e3) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e3);
                        obj = null;
                    }
                    if (obj != null) {
                        if (!bj2.h) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                bj2.g = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e4) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e4);
                            }
                            bj2.h = true;
                        }
                        Field field2 = bj2.g;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException e5) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e5);
                                obj2 = null;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!bj2.j) {
                                try {
                                    bj2.i = Class.forName("android.content.res.ThemedResourceCache");
                                } catch (ClassNotFoundException e6) {
                                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
                                }
                                bj2.j = true;
                            }
                            Class cls = bj2.i;
                            if (cls != null) {
                                if (!bj2.l) {
                                    try {
                                        Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                        bj2.k = declaredField3;
                                        declaredField3.setAccessible(true);
                                    } catch (NoSuchFieldException e7) {
                                        Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
                                    }
                                    bj2.l = true;
                                }
                                Field field3 = bj2.k;
                                if (field3 != null) {
                                    try {
                                        longSparseArray = (LongSparseArray) field3.get(obj2);
                                    } catch (IllegalAccessException e8) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
                                    }
                                    if (longSparseArray != null) {
                                        longSparseArray.clear();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i9 = this.q0;
            if (i9 != 0) {
                context.setTheme(i9);
                context.getTheme().applyStyle(this.q0, true);
            }
            if (z6 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof gr3) {
                    if (((gr3) activity2).j().d.compareTo(vq3.z) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.m0 && !this.n0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (sv3VarB2 != null) {
            gf.c(gf.b(context.getResources().getConfiguration()));
        }
        if (i2 == 0) {
            z(context).k();
        } else {
            lf lfVar = this.t0;
            if (lfVar != null) {
                lfVar.e();
            }
        }
        lf lfVar2 = this.u0;
        if (i2 == 3) {
            if (lfVar2 == null) {
                this.u0 = new lf(this, context);
            }
            this.u0.k();
        } else if (lfVar2 != null) {
            lfVar2.e();
        }
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.k() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(jb4 r6) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qf.o(jb4):void");
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View cgVar;
        View view2 = null;
        if (this.B0 == null) {
            int[] iArr = fi5.j;
            Context context2 = this.H;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.B0 = new jh();
            } else {
                try {
                    this.B0 = (jh) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.B0 = new jh();
                }
            }
        }
        jh jhVar = this.B0;
        int i = ts7.a;
        jhVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, fi5.z, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context ot0Var = (resourceId == 0 || ((context instanceof ot0) && ((ot0) context).a == resourceId)) ? context : new ot0(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                cgVar = new cg(ot0Var, attributeSet);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                cgVar = new xe(ot0Var, attributeSet);
                break;
            case 2:
                cgVar = new zf(ot0Var, attributeSet);
                break;
            case 3:
                cgVar = jhVar.e(ot0Var, attributeSet);
                break;
            case 4:
                cgVar = new xf(ot0Var, attributeSet, com.testranker.android.R.attr.imageButtonStyle);
                break;
            case 5:
                cgVar = new eg(ot0Var, attributeSet);
                break;
            case 6:
                cgVar = new qg(ot0Var, attributeSet);
                break;
            case 7:
                cgVar = jhVar.d(ot0Var, attributeSet);
                break;
            case 8:
                cgVar = new hh(ot0Var, attributeSet);
                break;
            case 9:
                cgVar = new yf(ot0Var, attributeSet, 0);
                break;
            case 10:
                cgVar = jhVar.a(ot0Var, attributeSet);
                break;
            case 11:
                cgVar = jhVar.c(ot0Var, attributeSet);
                break;
            case 12:
                cgVar = new vf(ot0Var, attributeSet, com.testranker.android.R.attr.editTextStyle);
                break;
            case 13:
                cgVar = jhVar.b(ot0Var, attributeSet);
                break;
            default:
                cgVar = null;
                break;
        }
        if (cgVar == null && context != ot0Var) {
            Object[] objArr = jhVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = ot0Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = jh.g;
                        if (i2 < 3) {
                            View viewF = jhVar.f(ot0Var, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = jhVar.f(ot0Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            cgVar = view2;
        }
        if (cgVar != null) {
            Context context3 = cgVar.getContext();
            if ((context3 instanceof ContextWrapper) && cgVar.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, jh.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    cgVar.setOnClickListener(new ih(cgVar, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = ot0Var.obtainStyledAttributes(attributeSet, jh.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = nw7.a;
                    new bw7(com.testranker.android.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).g(cgVar, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = ot0Var.obtainStyledAttributes(attributeSet, jh.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    nw7.q(cgVar, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = ot0Var.obtainStyledAttributes(attributeSet, jh.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = nw7.a;
                    new bw7(com.testranker.android.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).g(cgVar, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return cgVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074 */
    public final void p(Window window) {
        Drawable drawableE;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.I != null) {
            a66.m("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof kf) {
            a66.m("AppCompat has already installed itself into the Window");
            return;
        }
        kf kfVar = new kf(this, callback);
        this.J = kfVar;
        window.setCallback(kfVar);
        Context context = this.H;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, F0);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableE = null;
        } else {
            tf tfVarA = tf.a();
            synchronized (tfVarA) {
                drawableE = tfVarA.a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.I = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.C0) != null) {
            return;
        }
        Object obj = this.G;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.D0) != null) {
            jf.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.D0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.C0 = jf.a(activity);
            } else {
                this.C0 = null;
            }
        } else {
            this.C0 = null;
        }
        J();
    }

    public final void r(int i, pf pfVar, jb4 jb4Var) {
        if (jb4Var == null) {
            if (pfVar == null && i >= 0) {
                pf[] pfVarArr = this.i0;
                if (i < pfVarArr.length) {
                    pfVar = pfVarArr[i];
                }
            }
            if (pfVar != null) {
                jb4Var = pfVar.h;
            }
        }
        if ((pfVar == null || pfVar.m) && !this.n0) {
            kf kfVar = this.J;
            Window.Callback callback = this.I.getCallback();
            kfVar.getClass();
            try {
                kfVar.B = true;
                callback.onPanelClosed(i, jb4Var);
            } finally {
                kfVar.B = false;
            }
        }
    }

    public final void s(jb4 jb4Var) {
        v6 v6Var;
        if (this.h0) {
            return;
        }
        this.h0 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.N;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((kc7) actionBarOverlayLayout.B).a.x;
        if (actionMenuView != null && (v6Var = actionMenuView.Q) != null) {
            v6Var.d();
            r6 r6Var = v6Var.R;
            if (r6Var != null && r6Var.b()) {
                r6Var.j.dismiss();
            }
        }
        Window.Callback callback = this.I.getCallback();
        if (callback != null && !this.n0) {
            callback.onPanelClosed(108, jb4Var);
        }
        this.h0 = false;
    }

    public final void t(pf pfVar, boolean z) {
        of ofVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (z && pfVar.a == 0 && (actionBarOverlayLayout = this.N) != null) {
            actionBarOverlayLayout.k();
            if (((kc7) actionBarOverlayLayout.B).a.o()) {
                s(pfVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.H.getSystemService("window");
        if (windowManager != null && pfVar.m && (ofVar = pfVar.e) != null) {
            windowManager.removeView(ofVar);
            if (z) {
                r(pfVar.a, pfVar, null);
            }
        }
        pfVar.k = false;
        pfVar.l = false;
        pfVar.m = false;
        pfVar.f = null;
        pfVar.n = true;
        if (this.j0 == pfVar) {
            this.j0 = null;
        }
        if (pfVar.a == 0) {
            J();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f */
    /* JADX WARN: Code duplicated, block: B:23:0x004a */
    /* JADX WARN: Code duplicated, block: B:24:0x004c */
    /* JADX WARN: Code duplicated, block: B:26:0x0050 */
    /* JADX WARN: Code duplicated, block: B:28:0x0056 */
    /* JADX WARN: Code duplicated, block: B:30:0x005e */
    /* JADX WARN: Code duplicated, block: B:32:0x0062 */
    /* JADX WARN: Code duplicated, block: B:35:0x006b */
    /* JADX WARN: Code duplicated, block: B:38:0x006f */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 */
    /* JADX WARN: Code duplicated, block: B:44:0x007b */
    /* JADX WARN: Code duplicated, block: B:46:0x0085 */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef */
    /* JADX WARN: Code duplicated, block: B:82:0x010b */
    /* JADX WARN: Code duplicated, block: B:83:0x010d */
    /* JADX WARN: Code duplicated, block: B:85:0x0113 */
    /* JADX WARN: Code duplicated, block: B:87:0x0121 */
    /* JADX WARN: Code duplicated, block: B:89:0x0125 */
    /* JADX WARN: Code duplicated, block: B:91:0x012d */
    /* JADX WARN: Code duplicated, block: B:94:0x0134 */
    public final boolean v(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        pf pfVarA;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean zU;
        boolean zH;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        v6 v6Var;
        pf pfVarA2;
        Object obj = this.G;
        if ((!(obj instanceof wk3) && !(obj instanceof sf)) || (decorView = this.I.getDecorView()) == null || !hl0.D(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                kf kfVar = this.J;
                Window.Callback callback = this.I.getCallback();
                kfVar.getClass();
                try {
                    kfVar.A = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    kfVar.A = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.k0 = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    pfVarA2 = A(0);
                                    if (!pfVarA2.m) {
                                        H(pfVarA2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.Q == null) {
                                    pfVarA = A(0);
                                    actionBarOverlayLayout = this.N;
                                    context = this.H;
                                    if (actionBarOverlayLayout != null) {
                                        actionBarOverlayLayout.k();
                                        toolbar = ((kc7) actionBarOverlayLayout.B).a;
                                        if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.x) == null || !actionMenuView.P || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                            z = pfVarA.m;
                                            if (!z || pfVarA.l) {
                                                t(pfVarA, true);
                                                zU = z;
                                            } else if (pfVarA.k) {
                                                if (pfVarA.o) {
                                                    pfVarA.k = false;
                                                    zH = H(pfVarA, keyEvent);
                                                } else {
                                                    zH = true;
                                                }
                                                if (zH) {
                                                    F(pfVarA, keyEvent);
                                                    zU = true;
                                                } else {
                                                    zU = false;
                                                }
                                            } else {
                                                zU = false;
                                            }
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout2 = this.N;
                                            actionBarOverlayLayout2.k();
                                            if (((kc7) actionBarOverlayLayout2.B).a.o()) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = this.N;
                                                actionBarOverlayLayout3.k();
                                                ActionMenuView actionMenuView2 = ((kc7) actionBarOverlayLayout3.B).a.x;
                                                if (actionMenuView2 == null || (v6Var = actionMenuView2.Q) == null || !v6Var.d()) {
                                                    zU = false;
                                                } else {
                                                    zU = true;
                                                }
                                            } else if (this.n0 || !H(pfVarA, keyEvent)) {
                                                zU = false;
                                            } else {
                                                ActionBarOverlayLayout actionBarOverlayLayout4 = this.N;
                                                actionBarOverlayLayout4.k();
                                                zU = ((kc7) actionBarOverlayLayout4.B).a.u();
                                            }
                                        }
                                    } else {
                                        z = pfVarA.m;
                                        if (z) {
                                            t(pfVarA, true);
                                            zU = z;
                                        } else {
                                            t(pfVarA, true);
                                            zU = z;
                                        }
                                    }
                                    if (zU) {
                                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                        if (audioManager != null) {
                                            audioManager.playSoundEffect(0);
                                            return true;
                                        }
                                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (E()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    kfVar.A = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.k0 = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            pfVarA2 = A(0);
                            if (!pfVarA2.m) {
                                H(pfVarA2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.Q == null) {
                            pfVarA = A(0);
                            actionBarOverlayLayout = this.N;
                            context = this.H;
                            if (actionBarOverlayLayout != null) {
                                actionBarOverlayLayout.k();
                                toolbar = ((kc7) actionBarOverlayLayout.B).a;
                                if (toolbar.getVisibility() == 0) {
                                    z = pfVarA.m;
                                    if (z) {
                                        t(pfVarA, true);
                                        zU = z;
                                    } else {
                                        t(pfVarA, true);
                                        zU = z;
                                    }
                                } else {
                                    z = pfVarA.m;
                                    if (z) {
                                        t(pfVarA, true);
                                        zU = z;
                                    } else {
                                        t(pfVarA, true);
                                        zU = z;
                                    }
                                }
                            } else {
                                z = pfVarA.m;
                                if (z) {
                                    t(pfVarA, true);
                                    zU = z;
                                } else {
                                    t(pfVarA, true);
                                    zU = z;
                                }
                            }
                            if (zU) {
                                audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                if (audioManager != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (E()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void w(int i) {
        pf pfVarA = A(i);
        if (pfVarA.h != null) {
            Bundle bundle = new Bundle();
            pfVarA.h.t(bundle);
            if (bundle.size() > 0) {
                pfVarA.p = bundle;
            }
            pfVarA.h.w();
            pfVarA.h.clear();
        }
        pfVarA.o = true;
        pfVarA.n = true;
        if ((i == 108 || i == 0) && this.N != null) {
            pf pfVarA2 = A(0);
            pfVarA2.k = false;
            H(pfVarA2, null);
        }
    }

    public final void x() {
        ViewGroup viewGroup;
        if (this.W) {
            return;
        }
        Context context = this.H;
        int[] iArr = fi5.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            a66.m("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            h(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            h(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            h(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            h(10);
        }
        this.f0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        y();
        this.I.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.g0) {
            viewGroup = this.e0 ? (ViewGroup) layoutInflaterFrom.inflate(com.testranker.android.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.testranker.android.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.testranker.android.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.d0 = false;
            this.c0 = false;
        } else if (this.c0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.testranker.android.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ot0(context, typedValue.resourceId) : context).inflate(com.testranker.android.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.testranker.android.R.id.decor_content_parent);
            this.N = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.I.getCallback());
            if (this.d0) {
                this.N.j(109);
            }
            if (this.a0) {
                this.N.j(2);
            }
            if (this.b0) {
                this.N.j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.c0);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.d0);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.f0);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.e0);
            sb.append(", windowNoTitle: ");
            p70.s(bv0.k(sb, this.g0, " }"));
            return;
        }
        ie ieVar = new ie(1, this);
        WeakHashMap weakHashMap = nw7.a;
        fw7.c(viewGroup, ieVar);
        if (this.N == null) {
            this.Y = (TextView) viewGroup.findViewById(com.testranker.android.R.id.title);
        }
        boolean z = uy7.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.testranker.android.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.I.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.I.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new r21(this));
        this.X = viewGroup;
        Object obj = this.G;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.M;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.N;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                q58 q58Var = this.K;
                if (q58Var != null) {
                    q58Var.Q0(title);
                } else {
                    TextView textView = this.Y;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.X.findViewById(R.id.content);
        View decorView = this.I.getDecorView();
        contentFrameLayout2.D.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.W = true;
        pf pfVarA = A(0);
        if (this.n0 || pfVarA.h != null) {
            return;
        }
        C(108);
    }

    public final void y() {
        if (this.I == null) {
            Object obj = this.G;
            if (obj instanceof Activity) {
                p(((Activity) obj).getWindow());
            }
        }
        if (this.I != null) {
            return;
        }
        a66.m("We have not been given a Window");
    }

    public final nf z(Context context) {
        if (this.t0 == null) {
            if (aw4.A == null) {
                Context applicationContext = context.getApplicationContext();
                LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
                aw4 aw4Var = new aw4();
                aw4Var.z = new u27();
                aw4Var.x = applicationContext;
                aw4Var.y = locationManager;
                aw4.A = aw4Var;
            }
            this.t0 = new lf(this, aw4.A);
        }
        return this.t0;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
