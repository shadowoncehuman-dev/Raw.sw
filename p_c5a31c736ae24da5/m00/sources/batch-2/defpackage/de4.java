package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.testranker.android.R;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import expo.modules.appmetrics.storage.MetricsDatabase;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class de4 implements p20, ac5, t27, xc8 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ de4 y = new de4(13);
    public static final /* synthetic */ de4 z = new de4(14);
    public static final /* synthetic */ de4 A = new de4(15);
    public static final /* synthetic */ de4 B = new de4(16);
    public static final /* synthetic */ de4 C = new de4(17);
    public static final /* synthetic */ de4 D = new de4(18);
    public static final /* synthetic */ de4 E = new de4(19);
    public static final /* synthetic */ de4 F = new de4(20);
    public static final /* synthetic */ de4 G = new de4(21);
    public static final /* synthetic */ de4 H = new de4(22);
    public static final /* synthetic */ de4 I = new de4(23);
    public static final /* synthetic */ de4 J = new de4(24);

    public de4(yv4 yv4Var) {
        this.x = 2;
        yv4Var.getClass();
    }

    public static lm5 m(String str) {
        ts1 ts1Var = lm5.Z;
        ts1Var.getClass();
        a3 a3Var = new a3(0, ts1Var);
        while (a3Var.hasNext()) {
            lm5 lm5Var = (lm5) a3Var.next();
            if (u17.b0(lm5Var.name(), str, true)) {
                return lm5Var;
            }
        }
        p70.s("Invalid accessibility role value: ".concat(str));
        return null;
    }

    public static lm5 n(View view) {
        view.getClass();
        mm5 mm5Var = (mm5) view.getTag(R.id.role);
        if (mm5Var == null) {
            return (lm5) view.getTag(R.id.accessibility_role);
        }
        int iOrdinal = mm5Var.ordinal();
        if (iOrdinal == 0) {
            return lm5.G;
        }
        if (iOrdinal == 5) {
            return lm5.z;
        }
        if (iOrdinal == 7) {
            return lm5.H;
        }
        if (iOrdinal == 9) {
            return lm5.I;
        }
        if (iOrdinal == 19) {
            return lm5.W;
        }
        if (iOrdinal == 35) {
            return lm5.y;
        }
        if (iOrdinal == 56) {
            return lm5.T;
        }
        if (iOrdinal == 46) {
            return lm5.P;
        }
        if (iOrdinal == 47) {
            return lm5.B;
        }
        if (iOrdinal == 49) {
            return lm5.D;
        }
        if (iOrdinal == 50) {
            return lm5.Q;
        }
        if (iOrdinal == 59) {
            return lm5.U;
        }
        if (iOrdinal == 60) {
            return lm5.X;
        }
        switch (iOrdinal) {
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                return lm5.F;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                return lm5.C;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                return lm5.A;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                return lm5.V;
            default:
                switch (iOrdinal) {
                    case 30:
                        return lm5.J;
                    case 31:
                        return lm5.K;
                    case 32:
                        return lm5.L;
                    default:
                        switch (iOrdinal) {
                            case 39:
                                return lm5.M;
                            case 40:
                                return lm5.N;
                            case 41:
                                return lm5.O;
                            default:
                                switch (iOrdinal) {
                                    case 52:
                                        return lm5.E;
                                    case 53:
                                        return lm5.R;
                                    case 54:
                                        return lm5.S;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static String q(lm5 lm5Var) {
        switch (lm5Var.ordinal()) {
            case 0:
            case 4:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 39:
                return "android.view.View";
            case 1:
                return "android.widget.Button";
            case 2:
                return "android.widget.Spinner";
            case 3:
                return "android.widget.ToggleButton";
            case 5:
                return "android.widget.EditText";
            case 6:
                return "android.widget.ImageView";
            case 7:
                return "android.widget.ImageButton";
            case 8:
                return "android.inputmethodservice.Keyboard$Key";
            case 9:
                return "android.widget.TextView";
            case 10:
                return "android.widget.SeekBar";
            case 14:
                return "android.widget.CheckBox";
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                return "android.widget.RadioButton";
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                return "android.widget.SpinButton";
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                return "android.widget.Switch";
            case 29:
                return "android.widget.AbsListView";
            case 30:
                return "android.widget.GridView";
            case 31:
                return "androidx.viewpager.widget.ViewPager";
            case 32:
                return "android.widget.ScrollView";
            case 33:
                return "android.widget.HorizontalScrollView";
            case 34:
                return "android.view.ViewGroup";
            case 35:
                return "android.webkit.WebView";
            case 36:
                return "androidx.drawerlayout.widget.DrawerLayout";
            case 37:
                return "android.widget.SlidingDrawer";
            case 38:
                return "com.android.internal.view.menu.IconMenuView";
            default:
                c82.b();
                return null;
        }
    }

    public Object a() {
        switch (this.x) {
            case 13:
                return new Boolean(((Boolean) dq8.a.b()).booleanValue());
            case 14:
                List list = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.k0.b()).longValue());
            case 15:
                List list2 = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.J.b();
                l.getClass();
                return l;
            case 16:
                List list3 = xf8.a;
                ap8.y.a();
                Long l2 = (Long) dp8.f0.b();
                l2.getClass();
                return l2;
            case 17:
                List list4 = xf8.a;
                ap8.y.a();
                return (String) dp8.h.b();
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                List list5 = xf8.a;
                kq8.y.a();
                return (String) lq8.f.b();
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                List list6 = xf8.a;
                ap8.y.a();
                Long l3 = (Long) dp8.d0.b();
                l3.getClass();
                return l3;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                List list7 = xf8.a;
                ap8.y.a();
                return (String) dp8.w0.b();
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                List list8 = xf8.a;
                ap8.y.a();
                Boolean bool = (Boolean) dp8.C.b();
                bool.getClass();
                return bool;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                List list9 = xf8.a;
                Boolean bool2 = (Boolean) tp8.a.b();
                bool2.getClass();
                return bool2;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                List list10 = xf8.a;
                mq8.y.b();
                Boolean bool3 = (Boolean) nq8.b.b();
                bool3.getClass();
                return bool3;
            default:
                return new Boolean(((Boolean) hq8.a.b()).booleanValue());
        }
    }

    @Override // defpackage.t27
    public boolean e(ue2 ue2Var) {
        return false;
    }

    @Override // defpackage.p20
    public boolean i(Canvas canvas) {
        return true;
    }

    @Override // defpackage.t27
    public v27 k(ue2 ue2Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.t27
    public int o(ue2 ue2Var) {
        return 1;
    }

    public MetricsDatabase p(Context context) {
        MetricsDatabase metricsDatabase;
        MetricsDatabase metricsDatabase2 = MetricsDatabase.m;
        if (metricsDatabase2 != null) {
            return metricsDatabase2;
        }
        synchronized (this) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            b66 b66VarK = u53.k(applicationContext, MetricsDatabase.class, "app_metrics");
            b66VarK.p = false;
            b66VarK.q = true;
            metricsDatabase = (MetricsDatabase) b66VarK.b();
            MetricsDatabase.m = metricsDatabase;
        }
        return metricsDatabase;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [ax5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public Object r(Context context, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase, zu4 zu4Var, File file, rn7 rn7Var, qn7 qn7Var, tt0 tt0Var) {
        e16 e16Var;
        ?? r3;
        Exception e;
        UpdatesDatabase updatesDatabase2;
        int i;
        qn7 qn7Var2 = qn7Var;
        if (tt0Var instanceof e16) {
            e16Var = (e16) tt0Var;
            i = e16Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                e16Var.C = i2;
                r3 = i2;
            } else {
                e16Var = new e16(this, tt0Var);
                r3 = i;
            }
        } else {
            e16Var = new e16(this, tt0Var);
            r3 = i;
        }
        e16 e16Var2 = e16Var;
        Object objD = e16Var2.A;
        int i3 = e16Var2.C;
        boolean z2 = true;
        try {
            if (i3 == 0) {
                tn2.C(objD);
                if (!bo7Var.g) {
                    return Boolean.FALSE;
                }
                aq1 aq1VarU = pb6.u(context, bo7Var);
                aq1VarU.getClass();
                rn7 rn7VarD = aq1VarU.d();
                updatesDatabase.getClass();
                if (!zu4Var.n(qn7Var2, rn7VarD, rn7Var, hj7.r(m93.B, updatesDatabase, bo7Var))) {
                    return Boolean.FALSE;
                }
                rn7VarD.b = qn7Var2.z;
                try {
                    h37 h37VarA = a51.a();
                    ra1 ra1Var = xj1.a;
                    xp1 xp1Var = new xp1(context, bo7Var, ax5Var, updatesDatabase, file, zj4.c(u53.D(h37VarA, m91.x)));
                    w53 w53Var = new w53(27);
                    e16Var2.x = ax5Var;
                    e16Var2.y = updatesDatabase;
                    e16Var2.z = qn7Var2;
                    e16Var2.C = 1;
                    objD = xp1Var.d(w53Var, e16Var2);
                    ov0 ov0Var = ov0.x;
                    if (objD == ov0Var) {
                        return ov0Var;
                    }
                    r3 = ax5Var;
                    updatesDatabase2 = updatesDatabase;
                } catch (Exception e2) {
                    e = e2;
                    r3 = ax5Var;
                    r3.getClass();
                    r3.b("Embedded update erroneously null when applying roll back to embedded directive", e, ho7.B, null);
                    z2 = false;
                }
            } else {
                if (i3 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qn7 qn7Var3 = e16Var2.z;
                updatesDatabase2 = e16Var2.y;
                ax5 ax5Var2 = e16Var2.x;
                tn2.C(objD);
                qn7Var2 = qn7Var3;
                r3 = ax5Var2;
            }
            rn7 rn7Var2 = ((ju3) objD).a;
            on7 on7VarY = updatesDatabase2.y();
            rn7Var2.getClass();
            on7VarY.g(rn7Var2, qn7Var2.z);
        } catch (Exception e3) {
            e = e3;
        }
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014 */
    public Object s(Context context, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase, zu4 zu4Var, File file, rn7 rn7Var, ju3 ju3Var, tt0 tt0Var) {
        f16 f16Var;
        if (tt0Var instanceof f16) {
            f16Var = (f16) tt0Var;
            int i = f16Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f16Var.z = i - Integer.MIN_VALUE;
            } else {
                f16Var = new f16(this, tt0Var);
            }
        } else {
            f16Var = new f16(this, tt0Var);
        }
        f16 f16Var2 = f16Var;
        Object objR = f16Var2.x;
        int i2 = f16Var2.z;
        if (i2 == 0) {
            tn2.C(objR);
            rn7 rn7Var2 = ju3Var.a;
            ko8 ko8Var = ju3Var.b;
            if (ko8Var == null || !(ko8Var instanceof qn7)) {
                return new pb5(rn7Var2, false);
            }
            f16Var2.z = 1;
            objR = r(context, bo7Var, ax5Var, updatesDatabase, zu4Var, file, rn7Var, (qn7) ko8Var, f16Var2);
            Object obj = ov0.x;
            if (objR == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(objR);
        }
        return new pb5(null, ((Boolean) objR).booleanValue());
    }

    public /* synthetic */ de4(int i) {
        this.x = i;
    }

    @Override // defpackage.p20
    public void destroy() {
    }

    public void f() {
    }

    @Override // defpackage.p20
    public void h() {
    }

    @Override // defpackage.p20
    public p20 b(boolean z2) {
        return this;
    }

    @Override // defpackage.p20
    public p20 c(int i) {
        return this;
    }

    @Override // defpackage.p20
    public p20 d(Drawable drawable) {
        return this;
    }

    @Override // defpackage.p20
    public p20 j(boolean z2) {
        return this;
    }

    @Override // defpackage.p20
    public p20 l(float f) {
        return this;
    }

    public void g(int i, Object obj) {
    }
}
