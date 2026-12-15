package defpackage;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import com.facebook.imageutils.JfifUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class re extends xf2 implements ve {
    public qf V;

    public re() {
        ((d74) this.A.y).Z("androidx:appcompat", new pe(this));
        k(new qe(this));
    }

    @Override // defpackage.un0, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m();
        qf qfVar = (qf) q();
        qfVar.x();
        ((ViewGroup) qfVar.X.findViewById(R.id.content)).addView(view, layoutParams);
        qfVar.J.a(qfVar.I.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019b */
    /* JADX WARN: Code duplicated, block: B:104:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:107:0x01c2 */
    /* JADX WARN: Code duplicated, block: B:110:0x01cd */
    /* JADX WARN: Code duplicated, block: B:113:0x01d5 */
    /* JADX WARN: Code duplicated, block: B:116:0x01dd */
    /* JADX WARN: Code duplicated, block: B:119:0x01e5 */
    /* JADX WARN: Code duplicated, block: B:120:0x01e8 */
    /* JADX WARN: Code duplicated, block: B:124:0x01fe */
    /* JADX WARN: Code duplicated, block: B:126:0x0208 */
    /* JADX WARN: Code duplicated, block: B:127:0x020c */
    /* JADX WARN: Code duplicated, block: B:156:0x020f */
    /* JADX WARN: Code duplicated, block: B:164:0x0213 */
    /* JADX WARN: Code duplicated, block: B:167:0x0231 */
    /* JADX WARN: Code duplicated, block: B:44:0x0098 */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa */
    /* JADX WARN: Code duplicated, block: B:66:0x0105 */
    /* JADX WARN: Code duplicated, block: B:69:0x010d */
    /* JADX WARN: Code duplicated, block: B:72:0x0115 */
    /* JADX WARN: Code duplicated, block: B:75:0x011d */
    /* JADX WARN: Code duplicated, block: B:78:0x0125 */
    /* JADX WARN: Code duplicated, block: B:81:0x012d */
    /* JADX WARN: Code duplicated, block: B:84:0x0139 */
    /* JADX WARN: Code duplicated, block: B:87:0x0148 */
    /* JADX WARN: Code duplicated, block: B:90:0x0157 */
    /* JADX WARN: Code duplicated, block: B:93:0x0166 */
    /* JADX WARN: Code duplicated, block: B:96:0x0171 */
    /* JADX WARN: Code duplicated, block: B:98:0x017f */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        Configuration configuration2;
        Configuration configuration3;
        ot0 ot0Var;
        Resources.Theme theme;
        Method method;
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        qf qfVar = (qf) q();
        qfVar.l0 = true;
        int i37 = qfVar.p0;
        if (i37 == -100) {
            i37 = cf.y;
        }
        int iD = qfVar.D(context, i37);
        if (cf.c(context) && cf.c(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (cf.F) {
                    try {
                        sv3 sv3Var = cf.z;
                        if (sv3Var == null) {
                            if (cf.A == null) {
                                cf.A = sv3.a(bj2.r(context));
                            }
                            if (!cf.A.a.a.isEmpty()) {
                                cf.z = cf.A;
                            }
                        } else if (!sv3Var.equals(cf.A)) {
                            sv3 sv3Var2 = cf.z;
                            cf.A = sv3Var2;
                            bj2.q(context, sv3Var2.a.a.toLanguageTags());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!cf.C) {
                cf.x.execute(new ze(context, 0));
            }
        }
        sv3 sv3VarQ = qf.q(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(qf.u(context, iD, sv3VarQ, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof ot0) {
                    try {
                        ((ot0) context).a(qf.u(context, iD, sv3VarQ, null, false));
                    } catch (IllegalStateException unused2) {
                        if (qf.G0) {
                            Configuration configuration4 = new Configuration();
                            configuration4.uiMode = -1;
                            configuration4.fontScale = 0.0f;
                            configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                            configuration2 = context.getResources().getConfiguration();
                            configuration.uiMode = configuration2.uiMode;
                            if (configuration.equals(configuration2)) {
                                configuration3 = null;
                            } else {
                                configuration3 = new Configuration();
                                configuration3.fontScale = 0.0f;
                                if (configuration.diff(configuration2) != 0) {
                                    f = configuration.fontScale;
                                    f2 = configuration2.fontScale;
                                    if (f != f2) {
                                        configuration3.fontScale = f2;
                                    }
                                    i = configuration.mcc;
                                    i2 = configuration2.mcc;
                                    if (i != i2) {
                                        configuration3.mcc = i2;
                                    }
                                    i3 = configuration.mnc;
                                    i4 = configuration2.mnc;
                                    if (i3 != i4) {
                                        configuration3.mnc = i4;
                                    }
                                    gf.a(configuration, configuration2, configuration3);
                                    i5 = configuration.touchscreen;
                                    i6 = configuration2.touchscreen;
                                    if (i5 != i6) {
                                        configuration3.touchscreen = i6;
                                    }
                                    i7 = configuration.keyboard;
                                    i8 = configuration2.keyboard;
                                    if (i7 != i8) {
                                        configuration3.keyboard = i8;
                                    }
                                    i9 = configuration.keyboardHidden;
                                    i10 = configuration2.keyboardHidden;
                                    if (i9 != i10) {
                                        configuration3.keyboardHidden = i10;
                                    }
                                    i11 = configuration.navigation;
                                    i12 = configuration2.navigation;
                                    if (i11 != i12) {
                                        configuration3.navigation = i12;
                                    }
                                    i13 = configuration.navigationHidden;
                                    i14 = configuration2.navigationHidden;
                                    if (i13 != i14) {
                                        configuration3.navigationHidden = i14;
                                    }
                                    i15 = configuration.orientation;
                                    i16 = configuration2.orientation;
                                    if (i15 != i16) {
                                        configuration3.orientation = i16;
                                    }
                                    i17 = configuration.screenLayout & 15;
                                    i18 = configuration2.screenLayout & 15;
                                    if (i17 != i18) {
                                        configuration3.screenLayout |= i18;
                                    }
                                    i19 = configuration.screenLayout & JfifUtil.MARKER_SOFn;
                                    i20 = configuration2.screenLayout & JfifUtil.MARKER_SOFn;
                                    if (i19 != i20) {
                                        configuration3.screenLayout |= i20;
                                    }
                                    i21 = configuration.screenLayout & 48;
                                    i22 = configuration2.screenLayout & 48;
                                    if (i21 != i22) {
                                        configuration3.screenLayout |= i22;
                                    }
                                    i23 = configuration.screenLayout & 768;
                                    i24 = configuration2.screenLayout & 768;
                                    if (i23 != i24) {
                                        configuration3.screenLayout |= i24;
                                    }
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                            configuration3.colorMode |= configuration2.colorMode & 3;
                                        }
                                        if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                            configuration3.colorMode |= configuration2.colorMode & 12;
                                        }
                                    }
                                    i25 = configuration.uiMode & 15;
                                    i26 = configuration2.uiMode & 15;
                                    if (i25 != i26) {
                                        configuration3.uiMode |= i26;
                                    }
                                    i27 = configuration.uiMode & 48;
                                    i28 = configuration2.uiMode & 48;
                                    if (i27 != i28) {
                                        configuration3.uiMode |= i28;
                                    }
                                    i29 = configuration.screenWidthDp;
                                    i30 = configuration2.screenWidthDp;
                                    if (i29 != i30) {
                                        configuration3.screenWidthDp = i30;
                                    }
                                    i31 = configuration.screenHeightDp;
                                    i32 = configuration2.screenHeightDp;
                                    if (i31 != i32) {
                                        configuration3.screenHeightDp = i32;
                                    }
                                    i33 = configuration.smallestScreenWidthDp;
                                    i34 = configuration2.smallestScreenWidthDp;
                                    if (i33 != i34) {
                                        configuration3.smallestScreenWidthDp = i34;
                                    }
                                    i35 = configuration.densityDpi;
                                    i36 = configuration2.densityDpi;
                                    if (i35 != i36) {
                                        configuration3.densityDpi = i36;
                                    }
                                }
                            }
                            Configuration configurationU = qf.u(context, iD, sv3VarQ, configuration3, true);
                            ot0Var = new ot0(context, com.testranker.android.R.style.Theme_AppCompat_Empty);
                            ot0Var.a(configurationU);
                            try {
                                if (context.getTheme() != null) {
                                    theme = ot0Var.getTheme();
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        yi.l(theme);
                                    } else {
                                        synchronized (v05.c) {
                                            if (!v05.e) {
                                                try {
                                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                                    v05.d = declaredMethod;
                                                    declaredMethod.setAccessible(true);
                                                } catch (NoSuchMethodException e) {
                                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                                                }
                                                v05.e = true;
                                            }
                                            method = v05.d;
                                            if (method != null) {
                                                try {
                                                    method.invoke(theme, null);
                                                } catch (IllegalAccessException | InvocationTargetException e2) {
                                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                                                    v05.d = null;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (NullPointerException unused3) {
                            }
                            context = ot0Var;
                        }
                    }
                } else if (qf.G0) {
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f2 = configuration2.fontScale;
                            if (f != f2) {
                                configuration3.fontScale = f2;
                            }
                            i = configuration.mcc;
                            i2 = configuration2.mcc;
                            if (i != i2) {
                                configuration3.mcc = i2;
                            }
                            i3 = configuration.mnc;
                            i4 = configuration2.mnc;
                            if (i3 != i4) {
                                configuration3.mnc = i4;
                            }
                            gf.a(configuration, configuration2, configuration3);
                            i5 = configuration.touchscreen;
                            i6 = configuration2.touchscreen;
                            if (i5 != i6) {
                                configuration3.touchscreen = i6;
                            }
                            i7 = configuration.keyboard;
                            i8 = configuration2.keyboard;
                            if (i7 != i8) {
                                configuration3.keyboard = i8;
                            }
                            i9 = configuration.keyboardHidden;
                            i10 = configuration2.keyboardHidden;
                            if (i9 != i10) {
                                configuration3.keyboardHidden = i10;
                            }
                            i11 = configuration.navigation;
                            i12 = configuration2.navigation;
                            if (i11 != i12) {
                                configuration3.navigation = i12;
                            }
                            i13 = configuration.navigationHidden;
                            i14 = configuration2.navigationHidden;
                            if (i13 != i14) {
                                configuration3.navigationHidden = i14;
                            }
                            i15 = configuration.orientation;
                            i16 = configuration2.orientation;
                            if (i15 != i16) {
                                configuration3.orientation = i16;
                            }
                            i17 = configuration.screenLayout & 15;
                            i18 = configuration2.screenLayout & 15;
                            if (i17 != i18) {
                                configuration3.screenLayout |= i18;
                            }
                            i19 = configuration.screenLayout & JfifUtil.MARKER_SOFn;
                            i20 = configuration2.screenLayout & JfifUtil.MARKER_SOFn;
                            if (i19 != i20) {
                                configuration3.screenLayout |= i20;
                            }
                            i21 = configuration.screenLayout & 48;
                            i22 = configuration2.screenLayout & 48;
                            if (i21 != i22) {
                                configuration3.screenLayout |= i22;
                            }
                            i23 = configuration.screenLayout & 768;
                            i24 = configuration2.screenLayout & 768;
                            if (i23 != i24) {
                                configuration3.screenLayout |= i24;
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                    configuration3.colorMode |= configuration2.colorMode & 3;
                                }
                                if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                    configuration3.colorMode |= configuration2.colorMode & 12;
                                }
                            }
                            i25 = configuration.uiMode & 15;
                            i26 = configuration2.uiMode & 15;
                            if (i25 != i26) {
                                configuration3.uiMode |= i26;
                            }
                            i27 = configuration.uiMode & 48;
                            i28 = configuration2.uiMode & 48;
                            if (i27 != i28) {
                                configuration3.uiMode |= i28;
                            }
                            i29 = configuration.screenWidthDp;
                            i30 = configuration2.screenWidthDp;
                            if (i29 != i30) {
                                configuration3.screenWidthDp = i30;
                            }
                            i31 = configuration.screenHeightDp;
                            i32 = configuration2.screenHeightDp;
                            if (i31 != i32) {
                                configuration3.screenHeightDp = i32;
                            }
                            i33 = configuration.smallestScreenWidthDp;
                            i34 = configuration2.smallestScreenWidthDp;
                            if (i33 != i34) {
                                configuration3.smallestScreenWidthDp = i34;
                            }
                            i35 = configuration.densityDpi;
                            i36 = configuration2.densityDpi;
                            if (i35 != i36) {
                                configuration3.densityDpi = i36;
                            }
                        }
                    } else {
                        configuration3 = null;
                    }
                    Configuration configurationU2 = qf.u(context, iD, sv3VarQ, configuration3, true);
                    ot0Var = new ot0(context, com.testranker.android.R.style.Theme_AppCompat_Empty);
                    ot0Var.a(configurationU2);
                    try {
                        if (context.getTheme() != null) {
                            theme = ot0Var.getTheme();
                            if (Build.VERSION.SDK_INT >= 29) {
                                yi.l(theme);
                            } else {
                                synchronized (v05.c) {
                                    if (!v05.e) {
                                        try {
                                            Method declaredMethod2 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                            v05.d = declaredMethod2;
                                            declaredMethod2.setAccessible(true);
                                        } catch (NoSuchMethodException e3) {
                                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e3);
                                        }
                                        v05.e = true;
                                    }
                                    method = v05.d;
                                    if (method != null) {
                                        try {
                                            method.invoke(theme, null);
                                        } catch (IllegalAccessException | InvocationTargetException e4) {
                                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e4);
                                            v05.d = null;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (NullPointerException unused4) {
                    }
                    context = ot0Var;
                }
            }
        } else if (context instanceof ot0) {
            try {
                ((ot0) context).a(qf.u(context, iD, sv3VarQ, null, false));
            } catch (IllegalStateException unused5) {
                if (qf.G0) {
                    Configuration configuration6 = new Configuration();
                    configuration6.uiMode = -1;
                    configuration6.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = null;
                    } else {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f2 = configuration2.fontScale;
                            if (f != f2) {
                                configuration3.fontScale = f2;
                            }
                            i = configuration.mcc;
                            i2 = configuration2.mcc;
                            if (i != i2) {
                                configuration3.mcc = i2;
                            }
                            i3 = configuration.mnc;
                            i4 = configuration2.mnc;
                            if (i3 != i4) {
                                configuration3.mnc = i4;
                            }
                            gf.a(configuration, configuration2, configuration3);
                            i5 = configuration.touchscreen;
                            i6 = configuration2.touchscreen;
                            if (i5 != i6) {
                                configuration3.touchscreen = i6;
                            }
                            i7 = configuration.keyboard;
                            i8 = configuration2.keyboard;
                            if (i7 != i8) {
                                configuration3.keyboard = i8;
                            }
                            i9 = configuration.keyboardHidden;
                            i10 = configuration2.keyboardHidden;
                            if (i9 != i10) {
                                configuration3.keyboardHidden = i10;
                            }
                            i11 = configuration.navigation;
                            i12 = configuration2.navigation;
                            if (i11 != i12) {
                                configuration3.navigation = i12;
                            }
                            i13 = configuration.navigationHidden;
                            i14 = configuration2.navigationHidden;
                            if (i13 != i14) {
                                configuration3.navigationHidden = i14;
                            }
                            i15 = configuration.orientation;
                            i16 = configuration2.orientation;
                            if (i15 != i16) {
                                configuration3.orientation = i16;
                            }
                            i17 = configuration.screenLayout & 15;
                            i18 = configuration2.screenLayout & 15;
                            if (i17 != i18) {
                                configuration3.screenLayout |= i18;
                            }
                            i19 = configuration.screenLayout & JfifUtil.MARKER_SOFn;
                            i20 = configuration2.screenLayout & JfifUtil.MARKER_SOFn;
                            if (i19 != i20) {
                                configuration3.screenLayout |= i20;
                            }
                            i21 = configuration.screenLayout & 48;
                            i22 = configuration2.screenLayout & 48;
                            if (i21 != i22) {
                                configuration3.screenLayout |= i22;
                            }
                            i23 = configuration.screenLayout & 768;
                            i24 = configuration2.screenLayout & 768;
                            if (i23 != i24) {
                                configuration3.screenLayout |= i24;
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                                if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                                    configuration3.colorMode |= configuration2.colorMode & 3;
                                }
                                if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                                    configuration3.colorMode |= configuration2.colorMode & 12;
                                }
                            }
                            i25 = configuration.uiMode & 15;
                            i26 = configuration2.uiMode & 15;
                            if (i25 != i26) {
                                configuration3.uiMode |= i26;
                            }
                            i27 = configuration.uiMode & 48;
                            i28 = configuration2.uiMode & 48;
                            if (i27 != i28) {
                                configuration3.uiMode |= i28;
                            }
                            i29 = configuration.screenWidthDp;
                            i30 = configuration2.screenWidthDp;
                            if (i29 != i30) {
                                configuration3.screenWidthDp = i30;
                            }
                            i31 = configuration.screenHeightDp;
                            i32 = configuration2.screenHeightDp;
                            if (i31 != i32) {
                                configuration3.screenHeightDp = i32;
                            }
                            i33 = configuration.smallestScreenWidthDp;
                            i34 = configuration2.smallestScreenWidthDp;
                            if (i33 != i34) {
                                configuration3.smallestScreenWidthDp = i34;
                            }
                            i35 = configuration.densityDpi;
                            i36 = configuration2.densityDpi;
                            if (i35 != i36) {
                                configuration3.densityDpi = i36;
                            }
                        }
                    }
                    Configuration configurationU3 = qf.u(context, iD, sv3VarQ, configuration3, true);
                    ot0Var = new ot0(context, com.testranker.android.R.style.Theme_AppCompat_Empty);
                    ot0Var.a(configurationU3);
                    try {
                        if (context.getTheme() != null) {
                            theme = ot0Var.getTheme();
                            if (Build.VERSION.SDK_INT >= 29) {
                                yi.l(theme);
                            } else {
                                synchronized (v05.c) {
                                    if (!v05.e) {
                                        try {
                                            Method declaredMethod3 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                            v05.d = declaredMethod3;
                                            declaredMethod3.setAccessible(true);
                                        } catch (NoSuchMethodException e5) {
                                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e5);
                                        }
                                        v05.e = true;
                                    }
                                    method = v05.d;
                                    if (method != null) {
                                        try {
                                            method.invoke(theme, null);
                                        } catch (IllegalAccessException | InvocationTargetException e6) {
                                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e6);
                                            v05.d = null;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (NullPointerException unused6) {
                    }
                    context = ot0Var;
                }
            }
        } else if (qf.G0) {
            Configuration configuration7 = new Configuration();
            configuration7.uiMode = -1;
            configuration7.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration7).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f = configuration.fontScale;
                    f2 = configuration2.fontScale;
                    if (f != f2) {
                        configuration3.fontScale = f2;
                    }
                    i = configuration.mcc;
                    i2 = configuration2.mcc;
                    if (i != i2) {
                        configuration3.mcc = i2;
                    }
                    i3 = configuration.mnc;
                    i4 = configuration2.mnc;
                    if (i3 != i4) {
                        configuration3.mnc = i4;
                    }
                    gf.a(configuration, configuration2, configuration3);
                    i5 = configuration.touchscreen;
                    i6 = configuration2.touchscreen;
                    if (i5 != i6) {
                        configuration3.touchscreen = i6;
                    }
                    i7 = configuration.keyboard;
                    i8 = configuration2.keyboard;
                    if (i7 != i8) {
                        configuration3.keyboard = i8;
                    }
                    i9 = configuration.keyboardHidden;
                    i10 = configuration2.keyboardHidden;
                    if (i9 != i10) {
                        configuration3.keyboardHidden = i10;
                    }
                    i11 = configuration.navigation;
                    i12 = configuration2.navigation;
                    if (i11 != i12) {
                        configuration3.navigation = i12;
                    }
                    i13 = configuration.navigationHidden;
                    i14 = configuration2.navigationHidden;
                    if (i13 != i14) {
                        configuration3.navigationHidden = i14;
                    }
                    i15 = configuration.orientation;
                    i16 = configuration2.orientation;
                    if (i15 != i16) {
                        configuration3.orientation = i16;
                    }
                    i17 = configuration.screenLayout & 15;
                    i18 = configuration2.screenLayout & 15;
                    if (i17 != i18) {
                        configuration3.screenLayout |= i18;
                    }
                    i19 = configuration.screenLayout & JfifUtil.MARKER_SOFn;
                    i20 = configuration2.screenLayout & JfifUtil.MARKER_SOFn;
                    if (i19 != i20) {
                        configuration3.screenLayout |= i20;
                    }
                    i21 = configuration.screenLayout & 48;
                    i22 = configuration2.screenLayout & 48;
                    if (i21 != i22) {
                        configuration3.screenLayout |= i22;
                    }
                    i23 = configuration.screenLayout & 768;
                    i24 = configuration2.screenLayout & 768;
                    if (i23 != i24) {
                        configuration3.screenLayout |= i24;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                            configuration3.colorMode |= configuration2.colorMode & 3;
                        }
                        if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                            configuration3.colorMode |= configuration2.colorMode & 12;
                        }
                    }
                    i25 = configuration.uiMode & 15;
                    i26 = configuration2.uiMode & 15;
                    if (i25 != i26) {
                        configuration3.uiMode |= i26;
                    }
                    i27 = configuration.uiMode & 48;
                    i28 = configuration2.uiMode & 48;
                    if (i27 != i28) {
                        configuration3.uiMode |= i28;
                    }
                    i29 = configuration.screenWidthDp;
                    i30 = configuration2.screenWidthDp;
                    if (i29 != i30) {
                        configuration3.screenWidthDp = i30;
                    }
                    i31 = configuration.screenHeightDp;
                    i32 = configuration2.screenHeightDp;
                    if (i31 != i32) {
                        configuration3.screenHeightDp = i32;
                    }
                    i33 = configuration.smallestScreenWidthDp;
                    i34 = configuration2.smallestScreenWidthDp;
                    if (i33 != i34) {
                        configuration3.smallestScreenWidthDp = i34;
                    }
                    i35 = configuration.densityDpi;
                    i36 = configuration2.densityDpi;
                    if (i35 != i36) {
                        configuration3.densityDpi = i36;
                    }
                }
            } else {
                configuration3 = null;
            }
            Configuration configurationU4 = qf.u(context, iD, sv3VarQ, configuration3, true);
            ot0Var = new ot0(context, com.testranker.android.R.style.Theme_AppCompat_Empty);
            ot0Var.a(configurationU4);
            try {
                if (context.getTheme() != null) {
                    theme = ot0Var.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        yi.l(theme);
                    } else {
                        synchronized (v05.c) {
                            if (!v05.e) {
                                try {
                                    Method declaredMethod4 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    v05.d = declaredMethod4;
                                    declaredMethod4.setAccessible(true);
                                } catch (NoSuchMethodException e7) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e7);
                                }
                                v05.e = true;
                            }
                            method = v05.d;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException e8) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e8);
                                    v05.d = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused7) {
            }
            context = ot0Var;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        q58 q58VarR = r();
        if (getWindow().hasFeature(0)) {
            if (q58VarR == null || !q58VarR.x()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // defpackage.tn0, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        q58 q58VarR = r();
        if (keyCode == 82 && q58VarR != null && q58VarR.y0(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        qf qfVar = (qf) q();
        qfVar.x();
        return qfVar.I.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        qf qfVar = (qf) q();
        if (qfVar.L == null) {
            qfVar.B();
            q58 q58Var = qfVar.K;
            qfVar.L = new r37(q58Var != null ? q58Var.N() : qfVar.H);
        }
        return qfVar.L;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = ts7.a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        q().b();
    }

    @Override // defpackage.un0, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        qf qfVar = (qf) q();
        if (qfVar.c0 && qfVar.W) {
            qfVar.B();
            q58 q58Var = qfVar.K;
            if (q58Var != null) {
                q58Var.t0();
            }
        }
        tf tfVarA = tf.a();
        Context context = qfVar.H;
        synchronized (tfVarA) {
            d46 d46Var = tfVarA.a;
            synchronized (d46Var) {
                ky3 ky3Var = (ky3) d46Var.b.get(context);
                if (ky3Var != null) {
                    ky3Var.a();
                }
            }
        }
        qfVar.o0 = new Configuration(qfVar.H.getResources().getConfiguration());
        qfVar.n(false, false);
    }

    @Override // defpackage.xf2, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        q().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // defpackage.xf2, defpackage.un0, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent intentL;
        if (!super.onMenuItemSelected(i, menuItem)) {
            q58 q58VarR = r();
            if (menuItem.getItemId() != 16908332 || q58VarR == null || (q58VarR.J() & 4) == 0 || (intentL = eo7.l(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(intentL)) {
                navigateUpTo(intentL);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentL2 = eo7.l(this);
            if (intentL2 == null) {
                intentL2 = eo7.l(this);
            }
            if (intentL2 != null) {
                ComponentName component = intentL2.getComponent();
                if (component == null) {
                    component = intentL2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent intentM = eo7.m(this, component);
                    while (intentM != null) {
                        arrayList.add(size, intentM);
                        intentM = eo7.m(this, intentM.getComponent());
                    }
                    arrayList.add(intentL2);
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            if (arrayList.isEmpty()) {
                a66.m("No intents added to TaskStackBuilder; cannot startActivities");
                return false;
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((qf) q()).x();
    }

    @Override // defpackage.xf2, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        qf qfVar = (qf) q();
        qfVar.B();
        q58 q58Var = qfVar.K;
        if (q58Var != null) {
            q58Var.O0(true);
        }
    }

    @Override // defpackage.xf2, android.app.Activity
    public void onStart() {
        super.onStart();
        ((qf) q()).n(true, false);
    }

    @Override // defpackage.xf2, android.app.Activity
    public void onStop() {
        super.onStop();
        qf qfVar = (qf) q();
        qfVar.B();
        q58 q58Var = qfVar.K;
        if (q58Var != null) {
            q58Var.O0(false);
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        q().m(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        q58 q58VarR = r();
        if (getWindow().hasFeature(0)) {
            if (q58VarR == null || !q58VarR.C0()) {
                super.openOptionsMenu();
            }
        }
    }

    public final cf q() {
        if (this.V == null) {
            tj6 tj6Var = cf.x;
            this.V = new qf(this, null, this, this);
        }
        return this.V;
    }

    public final q58 r() {
        qf qfVar = (qf) q();
        qfVar.B();
        return qfVar.K;
    }

    public final void s(Toolbar toolbar) {
        qf qfVar = (qf) q();
        if (qfVar.G instanceof Activity) {
            qfVar.B();
            q58 q58Var = qfVar.K;
            if (q58Var instanceof d38) {
                a66.m("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                return;
            }
            qfVar.L = null;
            if (q58Var != null) {
                q58Var.w0();
            }
            qfVar.K = null;
            if (toolbar != null) {
                Object obj = qfVar.G;
                ic7 ic7Var = new ic7(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : qfVar.M, qfVar.J);
                qfVar.K = ic7Var;
                qfVar.J.y = ic7Var.g;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                qfVar.J.y = null;
            }
            qfVar.b();
        }
    }

    @Override // defpackage.un0, android.app.Activity
    public final void setContentView(int i) {
        m();
        q().i(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((qf) q()).q0 = i;
    }

    @Override // defpackage.un0, android.app.Activity
    public void setContentView(View view) {
        m();
        q().j(view);
    }

    @Override // defpackage.un0, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m();
        q().k(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }
}
