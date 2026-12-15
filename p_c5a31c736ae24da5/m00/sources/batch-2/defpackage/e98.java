package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e98 implements Runnable {
    public final /* synthetic */ int x;
    public final Object y;
    public final /* synthetic */ Object z;

    public e98(fl8 fl8Var, ud8 ud8Var) {
        this.x = 10;
        this.y = ud8Var;
        Objects.requireNonNull(fl8Var);
        this.z = fl8Var;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0035 */
    private final void a() {
        Long lValueOf;
        ud8 ud8Var = (ud8) this.y;
        fl8 fl8Var = (fl8) this.z;
        wn8 wn8Var = ((ni8) ((ko8) fl8Var).y).E;
        ni8.f(wn8Var);
        ni8 ni8Var = (ni8) ((ko8) wn8Var).y;
        ph8 ph8Var = ni8Var.B;
        ph8 ph8Var2 = ni8Var.B;
        ni8.e(ph8Var);
        if (ph8Var.n1().i(sj8.z)) {
            ni8.e(ph8Var2);
            ni8Var.H.getClass();
            if (ph8Var2.q1(System.currentTimeMillis())) {
                lValueOf = null;
            } else {
                ni8.e(ph8Var2);
                if (ph8Var2.O.d() == 0) {
                    lValueOf = null;
                } else {
                    ni8.e(ph8Var2);
                    lValueOf = Long.valueOf(ph8Var2.O.d());
                }
            }
        } else {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.I.b("Analytics storage consent denied; will not get session id");
            lValueOf = null;
        }
        if (lValueOf != null) {
            qp8 qp8Var = ((ni8) ((ko8) fl8Var).y).F;
            ni8.e(qp8Var);
            qp8Var.P1(ud8Var, lValueOf.longValue());
        } else {
            try {
                ud8Var.w(null);
            } catch (RemoteException e) {
                yg8 yg8Var2 = ((ni8) ((ko8) fl8Var).y).C;
                ni8.g(yg8Var2);
                yg8Var2.D.c(e, "getSessionId failed with exception");
            }
        }
    }

    private final void b() {
        ((fl8) this.z).x1(true, (Boolean) this.y);
    }

    private final void c() {
        fl8 fl8Var = (fl8) this.z;
        ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
        ph8 ph8Var = ni8Var.B;
        yg8 yg8Var = ni8Var.C;
        ni8.e(ph8Var);
        ph8Var.f1();
        ph8Var.f1();
        gc8 gc8VarB = gc8.b(ph8Var.k1().getString("dma_consent_settings", null));
        gc8 gc8Var = (gc8) this.y;
        int i = gc8Var.a;
        if (!uj8.l(i, gc8VarB.a)) {
            ni8.g(yg8Var);
            yg8Var.J.c(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = ph8Var.k1().edit();
        editorEdit.putString("dma_consent_settings", gc8Var.b);
        editorEdit.apply();
        ni8.g(yg8Var);
        yg8Var.L.c(gc8Var, "Setting DMA consent(FE)");
        ni8 ni8Var2 = (ni8) ((ko8) fl8Var).y;
        if (ni8Var2.j().q1()) {
            bn8 bn8VarJ = ni8Var2.j();
            bn8VarJ.f1();
            bn8VarJ.h1();
            bn8VarJ.u1(new um8(bn8VarJ, 1));
            return;
        }
        bn8 bn8VarJ2 = ni8Var2.j();
        bn8VarJ2.f1();
        bn8VarJ2.h1();
        if (bn8VarJ2.p1()) {
            bn8VarJ2.u1(new dm8(bn8VarJ2, bn8VarJ2.w1(false)));
        }
    }

    private final void d() {
        fl8 fl8Var = ((AppMeasurementDynamiteService) this.z).g.J;
        ni8.f(fl8Var);
        p07 p07Var = (p07) this.y;
        fl8Var.f1();
        fl8Var.h1();
        p07 p07Var2 = fl8Var.B;
        if (p07Var != p07Var2) {
            lq7.o("EventInterceptor already set.", p07Var2 == null);
        }
        fl8Var.B = p07Var;
    }

    private final void e() {
        fl8 fl8Var = (fl8) this.y;
        fl8Var.f1();
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        List<ao8> list = (List) this.z;
        ph8 ph8Var = ((ni8) ((ko8) fl8Var).y).B;
        ni8.e(ph8Var);
        SparseArray sparseArrayM1 = ph8Var.m1();
        for (ao8 ao8Var : list) {
            int i = ao8Var.z;
            if (!p38.k(sparseArrayM1, i) || ((Long) sparseArrayM1.get(i)).longValue() < ao8Var.y) {
                fl8Var.E1().add(ao8Var);
            }
        }
        fl8Var.F1();
    }

    private final void f() {
        ni8 ni8Var = (ni8) ((ko8) ((fl8) this.y)).y;
        jg8 jg8VarL = ni8Var.l();
        String str = (String) this.z;
        String str2 = jg8VarL.O;
        boolean z = false;
        if (str2 != null && !str2.equals(str)) {
            z = true;
        }
        jg8VarL.O = str;
        if (z) {
            ni8Var.l().l1();
        }
    }

    private final void g() {
        gh8 gh8Var = (gh8) this.z;
        synchronized (gh8Var.z) {
            try {
                ix4 ix4Var = (ix4) gh8Var.A;
                if (ix4Var != null) {
                    ix4Var.onSuccess(((p77) this.y).e());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void h() {
        bn8 bn8Var = (bn8) this.z;
        bg8 bg8Var = bn8Var.B;
        ni8 ni8Var = (ni8) ((ko8) bn8Var).y;
        if (bg8Var == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Failed to send current screen to service");
            return;
        }
        try {
            pl8 pl8Var = (pl8) this.y;
            if (pl8Var == null) {
                bg8Var.k(0L, null, null, ni8Var.x.getPackageName());
            } else {
                bg8Var.k(pl8Var.c, pl8Var.a, pl8Var.b, ni8Var.x.getPackageName());
            }
            bn8Var.t1();
        } catch (RemoteException e) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.c(e, "Failed to send current screen to the service");
        }
    }

    private final void i() {
        ((wm8) this.z).z.r1((ComponentName) this.y);
    }

    private final void j() {
        yo8 yo8Var = (yo8) this.y;
        int i = ((vq8) this.z).a;
        synchronized (yo8Var) {
            vq8 vq8Var = (vq8) yo8Var.B.get(i);
            if (vq8Var != null) {
                Log.w("MessengerIpcClient", "Timing out request: " + i);
                yo8Var.B.remove(i);
                vq8Var.b(new lr8("Timed out waiting for response", null));
                yo8Var.c();
            }
        }
    }

    private final void k() {
        bn8 bn8Var = ((wm8) this.z).z;
        bn8Var.B = null;
        if (((xp0) this.y).y != 7777) {
            bn8Var.v1();
            return;
        }
        if (bn8Var.E == null) {
            bn8Var.E = Executors.newScheduledThreadPool(1);
        }
        bn8Var.E.schedule(new d97(14, this), ((Long) xf8.Z.a(null)).longValue(), TimeUnit.MILLISECONDS);
    }

    private final void l() {
        fp8 fp8Var = (fp8) this.y;
        fp8Var.x();
        Runnable runnable = (Runnable) this.z;
        fp8Var.z().f1();
        if (fp8Var.M == null) {
            fp8Var.M = new ArrayList();
        }
        fp8Var.M.add(runnable);
        fp8Var.l();
    }

    private final /* synthetic */ void m() {
        ax5 ax5Var = (ax5) this.y;
        JobParameters jobParameters = (JobParameters) this.z;
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((fn8) ((Service) ax5Var.x)).c(jobParameters);
    }

    private final void n() {
        gh8 gh8Var = (gh8) this.z;
        try {
            or8 or8VarG = ((c37) gh8Var.z).G(((p77) this.y).e());
            if (or8VarG == null) {
                ((or8) gh8Var.A).m(new NullPointerException("Continuation returned null"));
                return;
            }
            af8 af8Var = y77.b;
            or8VarG.c(af8Var, gh8Var);
            or8VarG.b(af8Var, gh8Var);
            or8VarG.b.e(new gh8(af8Var, gh8Var));
            or8VarG.p();
        } catch (CancellationException unused) {
            gh8Var.d();
        } catch (q76 e) {
            if (e.getCause() instanceof Exception) {
                gh8Var.a((Exception) e.getCause());
            } else {
                ((or8) gh8Var.A).m(e);
            }
        } catch (Exception e2) {
            ((or8) gh8Var.A).m(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:155:0x03b4 */
    /* JADX WARN: Code duplicated, block: B:193:0x04f4 */
    /* JADX WARN: Code duplicated, block: B:194:0x04f6 */
    /* JADX WARN: Code duplicated, block: B:197:0x0527 */
    /* JADX WARN: Code duplicated, block: B:198:0x053f */
    /* JADX WARN: Code duplicated, block: B:304:0x0830 */
    /* JADX WARN: Code duplicated, block: B:318:0x08a2 */
    /* JADX WARN: Code duplicated, block: B:320:0x08aa */
    /* JADX WARN: Code duplicated, block: B:321:0x08ac */
    /* JADX WARN: Code duplicated, block: B:327:0x08c1 */
    /* JADX WARN: Code duplicated, block: B:331:0x08f6 */
    /* JADX WARN: Code duplicated, block: B:333:0x0901 */
    /* JADX WARN: Code duplicated, block: B:335:0x0932 */
    /* JADX WARN: Code duplicated, block: B:338:0x0948 */
    /* JADX WARN: Type inference failed for: r0v113, types: [dl8] */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        long j2;
        le8 le8Var;
        String installerPackageName;
        PackageManager packageManager;
        String string;
        String str;
        int i;
        String str2;
        Integer numValueOf;
        List listAsList;
        a20 a20Var;
        cj2 cj2Var;
        ni8 ni8Var;
        qp8 qp8Var;
        uj8 uj8Var;
        Bundle bundle;
        ni8 ni8Var2;
        qp8 qp8Var2;
        cj2 cj2Var2;
        yg8 yg8Var;
        boolean zA;
        SharedPreferences sharedPreferences;
        boolean zContains;
        long jMax;
        a20 a20Var2;
        boolean z;
        String str3;
        qp8 qp8Var3;
        switch (this.x) {
            case 0:
                if (((h98) this.z).y) {
                    xp0 xp0Var = ((c98) this.y).b;
                    boolean z2 = (xp0Var.y == 0 || xp0Var.z == null) ? false : true;
                    h98 h98Var = (h98) this.z;
                    if (z2) {
                        cr3 cr3Var = h98Var.x;
                        Activity activityA = h98Var.a();
                        PendingIntent pendingIntent = xp0Var.z;
                        lq7.l(pendingIntent);
                        int i2 = ((c98) this.y).a;
                        int i3 = GoogleApiActivity.y;
                        Intent intent = new Intent(activityA, (Class<?>) GoogleApiActivity.class);
                        intent.putExtra("pending_intent", pendingIntent);
                        intent.putExtra("failing_client_id", i2);
                        intent.putExtra("notify_manager", false);
                        cr3Var.startActivityForResult(intent, 1);
                        return;
                    }
                    if (h98Var.B.a(xp0Var.y, h98Var.a(), null) != null) {
                        h98 h98Var2 = (h98) this.z;
                        h98Var2.B.i(h98Var2.a(), h98Var2.x, xp0Var.y, (h98) this.z);
                        return;
                    }
                    int i4 = xp0Var.y;
                    h98 h98Var3 = (h98) this.z;
                    if (i4 != 18) {
                        int i5 = ((c98) this.y).a;
                        h98Var3.z.set(null);
                        h98Var3.h(xp0Var, i5);
                        return;
                    }
                    vo2 vo2Var = h98Var3.B;
                    Activity activityA2 = h98Var3.a();
                    vo2Var.getClass();
                    ProgressBar progressBar = new ProgressBar(activityA2, null, R.attr.progressBarStyleLarge);
                    progressBar.setIndeterminate(true);
                    progressBar.setVisibility(0);
                    AlertDialog.Builder builder = new AlertDialog.Builder(activityA2);
                    builder.setView(progressBar);
                    builder.setMessage(h88.b(activityA2, 18));
                    builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                    AlertDialog alertDialogCreate = builder.create();
                    vo2.g(activityA2, alertDialogCreate, "GooglePlayServicesUpdatingDialog", h98Var3);
                    h98 h98Var4 = (h98) this.z;
                    Context applicationContext = h98Var4.a().getApplicationContext();
                    b57 b57Var = new b57(this, alertDialogCreate);
                    h98Var4.B.getClass();
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addDataScheme("package");
                    v47 v47Var = new v47(b57Var);
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 33) {
                        kt7.a(applicationContext, v47Var, intentFilter, i6 >= 33 ? 2 : 0);
                    } else {
                        applicationContext.registerReceiver(v47Var, intentFilter);
                    }
                    v47Var.b = applicationContext;
                    if (bp2.b(applicationContext)) {
                        return;
                    }
                    h98 h98Var5 = (h98) this.z;
                    h98Var5.z.set(null);
                    h98Var5.i();
                    if (alertDialogCreate.isShowing()) {
                        alertDialogCreate.dismiss();
                    }
                    synchronized (v47Var) {
                        try {
                            Context context = v47Var.b;
                            if (context != null) {
                                context.unregisterReceiver(v47Var);
                            }
                            v47Var.b = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            case 1:
                nj8 nj8Var = (nj8) this.y;
                nj8Var.L();
                if (xe4.i()) {
                    nj8Var.z().p1(this);
                    return;
                }
                fc8 fc8Var = (fc8) this.z;
                boolean z3 = fc8Var.c != 0;
                fc8Var.c = 0L;
                if (z3) {
                    fc8Var.a();
                    return;
                }
                return;
            case 2:
                p77 p77Var = (p77) this.y;
                boolean z4 = ((or8) p77Var).d;
                ge8 ge8Var = (ge8) this.z;
                if (z4) {
                    ge8Var.A.n();
                    return;
                }
                try {
                    ((ge8) this.z).A.l(ge8Var.z.f(p77Var));
                    return;
                } catch (q76 e) {
                    boolean z5 = e.getCause() instanceof Exception;
                    ge8 ge8Var2 = (ge8) this.z;
                    if (z5) {
                        ge8Var2.A.m((Exception) e.getCause());
                        return;
                    } else {
                        ge8Var2.A.m(e);
                        return;
                    }
                } catch (Exception e2) {
                    ((ge8) this.z).A.m(e2);
                    return;
                }
            case 3:
                ge8 ge8Var3 = (ge8) this.z;
                try {
                    p77 p77Var2 = (p77) ge8Var3.z.f((p77) this.y);
                    if (p77Var2 == null) {
                        ge8Var3.a(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    af8 af8Var = y77.b;
                    p77Var2.c(af8Var, ge8Var3);
                    p77Var2.b(af8Var, ge8Var3);
                    or8 or8Var = (or8) p77Var2;
                    or8Var.b.e(new gh8(af8Var, ge8Var3));
                    or8Var.p();
                    return;
                } catch (q76 e3) {
                    if (e3.getCause() instanceof Exception) {
                        ge8Var3.A.m((Exception) e3.getCause());
                        return;
                    } else {
                        ge8Var3.A.m(e3);
                        return;
                    }
                } catch (Exception e4) {
                    ge8Var3.A.m(e4);
                    return;
                }
            case 4:
                s53 s53Var = (s53) this.z;
                ni8 ni8Var3 = (ni8) ((jv6) s53Var.z).x;
                ii8 ii8Var = ni8Var3.D;
                ni8.g(ii8Var);
                ii8Var.f1();
                Bundle bundle2 = new Bundle();
                bundle2.putString("package_name", (String) s53Var.y);
                try {
                    zc8 zc8Var = (zc8) ((bd8) this.y);
                    Parcel parcelI = zc8Var.I();
                    yc8.b(parcelI, bundle2);
                    Parcel parcelF = zc8Var.f(parcelI, 1);
                    Bundle bundle3 = (Bundle) yc8.a(parcelF, Bundle.CREATOR);
                    parcelF.recycle();
                    if (bundle3 == null) {
                        yg8 yg8Var2 = ni8Var3.C;
                        ni8.g(yg8Var2);
                        yg8Var2.D.b("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e5) {
                    yg8 yg8Var3 = ni8Var3.C;
                    ni8.g(yg8Var3);
                    yg8Var3.D.c(e5.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                ii8 ii8Var2 = ni8Var3.D;
                ni8.g(ii8Var2);
                ii8Var2.f1();
                throw new IllegalStateException("Unexpected call on client side");
            case 5:
                gh8 gh8Var = (gh8) this.z;
                synchronized (gh8Var.z) {
                    ((xw4) gh8Var.A).onComplete((p77) this.y);
                    break;
                }
                return;
            case 6:
                yo8 yo8Var = (yo8) this.y;
                IBinder iBinder = (IBinder) this.z;
                synchronized (yo8Var) {
                    if (iBinder == null) {
                        yo8Var.a("Null service connection");
                    } else {
                        try {
                            yo8Var.z = new ca7(iBinder);
                            yo8Var.x = 2;
                            ((ScheduledExecutorService) yo8Var.C.c).execute(new hj8(yo8Var, 0));
                        } catch (RemoteException e6) {
                            yo8Var.a(e6.getMessage());
                        }
                    }
                }
                return;
            case 7:
                pj8 pj8Var = pj8.y;
                ni8 ni8Var4 = (ni8) this.z;
                wb wbVar = (wb) this.y;
                ii8 ii8Var3 = ni8Var4.D;
                yg8 yg8Var4 = ni8Var4.C;
                ph8 ph8Var = ni8Var4.B;
                qp8 qp8Var4 = ni8Var4.F;
                ni8.g(ii8Var3);
                ii8Var3.f1();
                qb8 qb8Var = ni8Var4.A;
                ((ni8) ((ko8) qb8Var).y).getClass();
                qc8 qc8Var = new qc8(ni8Var4);
                qc8Var.j1();
                ni8Var4.P = qc8Var;
                le8 le8Var2 = (le8) wbVar.e;
                if (le8Var2 == null) {
                    j2 = 0;
                    j = 0;
                } else {
                    j = 0;
                    j2 = le8Var2.x;
                }
                jg8 jg8Var = new jg8(ni8Var4, wbVar.a, j2);
                jg8Var.i1();
                ni8Var4.Q = jg8Var;
                og8 og8Var = new og8(ni8Var4);
                og8Var.i1();
                ni8Var4.N = og8Var;
                bn8 bn8Var = new bn8(ni8Var4);
                bn8Var.i1();
                ni8Var4.O = bn8Var;
                boolean z6 = ((lj8) qp8Var4).z;
                ni8 ni8Var5 = (ni8) ((ko8) qp8Var4).y;
                if (z6) {
                    a66.m("Can't initialize twice");
                    return;
                }
                qp8Var4.f1();
                SecureRandom secureRandom = new SecureRandom();
                long jNextLong = secureRandom.nextLong();
                if (jNextLong == j) {
                    jNextLong = secureRandom.nextLong();
                    if (jNextLong == j) {
                        yg8 yg8Var5 = ((ni8) ((ko8) qp8Var4).y).C;
                        ni8.g(yg8Var5);
                        yg8Var5.G.b("Utils falling back to Random for random id");
                    }
                }
                qp8Var4.B.set(jNextLong);
                ni8Var5.Z.incrementAndGet();
                ((lj8) qp8Var4).z = true;
                if (((lj8) ph8Var).z) {
                    a66.m("Can't initialize twice");
                    return;
                }
                SharedPreferences sharedPreferences2 = ((ni8) ((ko8) ph8Var).y).x.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                ph8Var.A = sharedPreferences2;
                boolean z7 = sharedPreferences2.getBoolean("has_been_opened", false);
                ph8Var.P = z7;
                if (!z7) {
                    SharedPreferences.Editor editorEdit = ph8Var.A.edit();
                    editorEdit.putBoolean("has_been_opened", true);
                    editorEdit.apply();
                }
                long j3 = j;
                long jMax2 = Math.max(j3, ((Long) xf8.d.a(null)).longValue());
                gj1 gj1Var = new gj1();
                gj1Var.B = ph8Var;
                lq7.i("health_monitor");
                lq7.g(jMax2 > j3);
                gj1Var.y = "health_monitor:start";
                gj1Var.z = "health_monitor:count";
                gj1Var.A = "health_monitor:value";
                gj1Var.x = jMax2;
                ph8Var.C = gj1Var;
                ((ni8) ((ko8) ph8Var).y).Z.incrementAndGet();
                ((lj8) ph8Var).z = true;
                jg8 jg8Var2 = ni8Var4.Q;
                if (((ag8) jg8Var2).z) {
                    a66.m("Can't initialize twice");
                    return;
                }
                String str4 = "";
                ni8 ni8Var6 = (ni8) ((ko8) jg8Var2).y;
                yg8 yg8Var6 = ni8Var6.C;
                yg8 yg8Var7 = ni8Var6.C;
                ni8.g(yg8Var6);
                yg8Var6.L.d(Long.valueOf(jg8Var2.H), Long.valueOf(jg8Var2.G), "sdkVersion bundled with app, dynamiteVersion");
                Context context2 = ni8Var6.x;
                String packageName = context2.getPackageName();
                PackageManager packageManager2 = context2.getPackageManager();
                if (packageManager2 != null) {
                    le8Var = le8Var2;
                    String str5 = "Unknown";
                    try {
                        installerPackageName = packageManager2.getInstallerPackageName(packageName);
                    } catch (IllegalArgumentException unused) {
                        ni8.g(yg8Var7);
                        yg8Var7.D.c(yg8.o1(packageName), "Error retrieving app installer package name. appId");
                        installerPackageName = "unknown";
                    }
                    if (installerPackageName == null) {
                        installerPackageName = "manual_install";
                    } else if ("com.android.vending".equals(installerPackageName)) {
                        installerPackageName = "";
                    }
                    try {
                        PackageInfo packageInfo = packageManager2.getPackageInfo(context2.getPackageName(), 0);
                        if (packageInfo != null) {
                            CharSequence applicationLabel = packageManager2.getApplicationLabel(packageInfo.applicationInfo);
                            string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : str5;
                            packageManager = packageManager2;
                            try {
                                String str6 = packageInfo.versionName;
                                try {
                                    i = packageInfo.versionCode;
                                    str = string;
                                    str2 = str6;
                                } catch (PackageManager.NameNotFoundException unused2) {
                                    str5 = str6;
                                    ni8.g(yg8Var7);
                                    yg8Var7.D.d(yg8.o1(packageName), string, "Error retrieving package info. appId, appName");
                                    str = string;
                                    i = Integer.MIN_VALUE;
                                    str2 = str5;
                                    installerPackageName = installerPackageName;
                                }
                            } catch (PackageManager.NameNotFoundException unused3) {
                            }
                        } else {
                            packageManager = packageManager2;
                            i = Integer.MIN_VALUE;
                            str = str5;
                            str2 = str;
                        }
                    } catch (PackageManager.NameNotFoundException unused4) {
                        packageManager = packageManager2;
                        string = str5;
                    }
                    break;
                } else {
                    ni8.g(yg8Var7);
                    le8Var = le8Var2;
                    yg8Var7.D.c(yg8.o1(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
                    str = "Unknown";
                    str2 = str;
                    installerPackageName = "unknown";
                    packageManager = packageManager2;
                    i = Integer.MIN_VALUE;
                }
                jg8Var2.A = packageName;
                jg8Var2.D = installerPackageName;
                jg8Var2.B = str2;
                jg8Var2.C = i;
                jg8Var2.E = str;
                jg8Var2.F = 0L;
                int iB = ni8Var6.b();
                if (iB == 0) {
                    ni8.g(yg8Var7);
                    yg8Var7.L.b("App measurement collection enabled");
                } else if (iB == 1) {
                    ni8.g(yg8Var7);
                    yg8Var7.J.b("App measurement deactivated via the manifest");
                } else if (iB == 3) {
                    ni8.g(yg8Var7);
                    yg8Var7.J.b("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                } else if (iB == 4) {
                    ni8.g(yg8Var7);
                    yg8Var7.J.b("App measurement disabled via the manifest");
                } else if (iB == 6) {
                    ni8.g(yg8Var7);
                    yg8Var7.I.b("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                } else if (iB == 7) {
                    ni8.g(yg8Var7);
                    yg8Var7.J.b("App measurement disabled via the global data collection setting");
                } else if (iB != 8) {
                    ni8.g(yg8Var7);
                    yg8Var7.J.b("App measurement disabled");
                    ni8.g(yg8Var7);
                    yg8Var7.E.b("Invalid scion state in identity");
                } else {
                    ni8.g(yg8Var7);
                    yg8Var7.J.b("App measurement disabled due to denied storage consent");
                }
                jg8Var2.L = "";
                try {
                    String strH = to.H(context2, ni8Var6.M);
                    if (!TextUtils.isEmpty(strH)) {
                        str4 = strH;
                    }
                    jg8Var2.L = str4;
                    if (iB == 0) {
                        ni8.g(yg8Var7);
                        yg8Var7.L.d(jg8Var2.A, jg8Var2.L, "App measurement enabled for app package, google app id");
                    }
                    break;
                } catch (IllegalStateException e7) {
                    ni8.g(yg8Var7);
                    yg8Var7.D.d(yg8.o1(packageName), e7, "Fetching Google App Id failed with exception. appId");
                }
                jg8Var2.I = null;
                qb8 qb8Var2 = ni8Var6.A;
                ni8 ni8Var7 = (ni8) ((ko8) qb8Var2).y;
                lq7.i("analytics.safelisted_events");
                Bundle bundleR1 = qb8Var2.r1();
                if (bundleR1 == null) {
                    yg8 yg8Var8 = ni8Var7.C;
                    ni8.g(yg8Var8);
                    yg8Var8.D.b("Failed to load metadata: Metadata bundle is null");
                    numValueOf = null;
                } else if (bundleR1.containsKey("analytics.safelisted_events")) {
                    numValueOf = Integer.valueOf(bundleR1.getInt("analytics.safelisted_events"));
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    try {
                        String[] stringArray = ni8Var7.x.getResources().getStringArray(numValueOf.intValue());
                        if (stringArray != null) {
                            listAsList = Arrays.asList(stringArray);
                        } else {
                            listAsList = null;
                        }
                    } catch (Resources.NotFoundException e8) {
                        yg8 yg8Var9 = ni8Var7.C;
                        ni8.g(yg8Var9);
                        yg8Var9.D.c(e8, "Failed to load string array from metadata: resource not found");
                    }
                    break;
                } else {
                    listAsList = null;
                }
                if (listAsList == null) {
                    jg8Var2.I = listAsList;
                } else if (listAsList.isEmpty()) {
                    ni8.g(yg8Var7);
                    yg8Var7.I.b("Safelisted event list is empty. Ignoring");
                } else {
                    Iterator it = listAsList.iterator();
                    do {
                        if (it.hasNext()) {
                            str3 = (String) it.next();
                            qp8Var3 = ni8Var6.F;
                            ni8.e(qp8Var3);
                        } else {
                            jg8Var2.I = listAsList;
                        }
                    } while (qp8Var3.h2("safelisted event", str3));
                }
                if (packageManager != null) {
                    jg8Var2.K = u53.t(context2) ? 1 : 0;
                } else {
                    jg8Var2.K = 0;
                }
                ((ni8) ((ko8) jg8Var2).y).Z.incrementAndGet();
                ((ag8) jg8Var2).z = true;
                ll8 ll8Var = new ll8(ni8Var4);
                ll8Var.i1();
                ni8Var4.R = ll8Var;
                if (((ag8) ll8Var).z) {
                    a66.m("Can't initialize twice");
                    return;
                }
                ll8Var.A = (JobScheduler) ((ni8) ((ko8) ll8Var).y).x.getSystemService("jobscheduler");
                ((ni8) ((ko8) ll8Var).y).Z.incrementAndGet();
                ((ag8) ll8Var).z = true;
                ni8.g(yg8Var4);
                a20 a20Var3 = yg8Var4.K;
                a20 a20Var4 = yg8Var4.J;
                a20 a20Var5 = yg8Var4.L;
                a20 a20Var6 = yg8Var4.D;
                qb8Var.l1();
                a20Var4.c(133005L, "App measurement initialized, version");
                ni8.g(yg8Var4);
                a20Var4.b("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                String strM1 = jg8Var.m1();
                if (qp8Var4.G1(strM1, qb8Var.A)) {
                    ni8.g(yg8Var4);
                    a20Var4.b("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                } else {
                    ni8.g(yg8Var4);
                    a20Var4.b("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM1)));
                }
                ni8.g(yg8Var4);
                a20Var3.b("Debug-level message logging enabled");
                int i7 = ni8Var4.X;
                AtomicInteger atomicInteger = ni8Var4.Z;
                if (i7 != atomicInteger.get()) {
                    ni8.g(yg8Var4);
                    a20Var6.d(Integer.valueOf(ni8Var4.X), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                }
                ni8Var4.S = true;
                long j4 = ni8Var4.a0;
                sj8 sj8Var = sj8.z;
                final fl8 fl8Var = ni8Var4.J;
                ii8 ii8Var4 = ni8Var4.D;
                ni8.g(ii8Var4);
                ii8Var4.f1();
                ni8.d(ni8Var4.R);
                int iL1 = ni8Var4.R.l1();
                mq8.a();
                boolean zQ1 = qb8Var.q1(null, xf8.Q0);
                boolean z8 = iL1 == 2;
                if (zQ1) {
                    qp8Var4.f1();
                    if (qp8Var4.B1() == 1) {
                        qp8Var4.f1();
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter2.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z = z8;
                        a20Var = a20Var6;
                        lq7.F(ni8Var5.x, new mf(ni8Var5, false, 6), intentFilter2);
                        yg8 yg8Var10 = ni8Var5.C;
                        ni8.g(yg8Var10);
                        yg8Var10.K.b("Registered app receiver");
                        if (z) {
                            ni8.d(ni8Var4.R);
                            ni8Var4.R.k1(((Long) xf8.C.a(null)).longValue());
                        }
                    } else if (z8) {
                        z8 = true;
                        qp8Var4.f1();
                        IntentFilter intentFilter3 = new IntentFilter();
                        intentFilter3.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter3.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z = z8;
                        a20Var = a20Var6;
                        lq7.F(ni8Var5.x, new mf(ni8Var5, false, 6), intentFilter3);
                        yg8 yg8Var11 = ni8Var5.C;
                        ni8.g(yg8Var11);
                        yg8Var11.K.b("Registered app receiver");
                        if (z) {
                            ni8.d(ni8Var4.R);
                            ni8Var4.R.k1(((Long) xf8.C.a(null)).longValue());
                        }
                    } else {
                        a20Var = a20Var6;
                    }
                } else if (z8) {
                    z8 = true;
                    qp8Var4.f1();
                    IntentFilter intentFilter4 = new IntentFilter();
                    intentFilter4.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intentFilter4.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    z = z8;
                    a20Var = a20Var6;
                    lq7.F(ni8Var5.x, new mf(ni8Var5, false, 6), intentFilter4);
                    yg8 yg8Var12 = ni8Var5.C;
                    ni8.g(yg8Var12);
                    yg8Var12.K.b("Registered app receiver");
                    if (z) {
                        ni8.d(ni8Var4.R);
                        ni8Var4.R.k1(((Long) xf8.C.a(null)).longValue());
                    }
                } else {
                    a20Var = a20Var6;
                }
                cj2 cj2Var3 = ph8Var.E;
                uj8 uj8VarN1 = ph8Var.n1();
                int i8 = uj8VarN1.b;
                pj8 pj8VarV1 = qb8Var.v1("google_analytics_default_allow_ad_storage", false);
                pj8 pj8VarV2 = qb8Var.v1("google_analytics_default_allow_analytics_storage", false);
                if (pj8VarV1 == pj8Var && pj8VarV2 == pj8Var) {
                    cj2Var = cj2Var3;
                    qp8Var = qp8Var4;
                    ni8Var = ni8Var4;
                    if (!TextUtils.isEmpty(ni8Var.l().n1())) {
                        ni8.f(fl8Var);
                        fl8Var.C1(new uj8(-10), false);
                    }
                    uj8Var = null;
                } else {
                    cj2Var = cj2Var3;
                    ni8Var = ni8Var4;
                    qp8Var = qp8Var4;
                    if (uj8.l(-10, ph8Var.k1().getInt("consent_source", 100))) {
                        EnumMap enumMap = new EnumMap(sj8.class);
                        enumMap.put(sj8.y, pj8VarV1);
                        enumMap.put(sj8Var, pj8VarV2);
                        uj8Var = new uj8(enumMap, -10);
                    } else {
                        if (!TextUtils.isEmpty(ni8Var.l().n1()) && (i8 == 0 || i8 == 30 || i8 == 10 || i8 == 40)) {
                            ni8.f(fl8Var);
                            fl8Var.C1(new uj8(-10), false);
                        }
                        uj8Var = null;
                    }
                }
                if (uj8Var != null) {
                    ni8.f(fl8Var);
                    fl8Var.C1(uj8Var, true);
                } else {
                    uj8Var = uj8VarN1;
                }
                ni8.f(fl8Var);
                ni8 ni8Var8 = (ni8) ((ko8) fl8Var).y;
                fl8Var.k1(uj8Var);
                ph8Var.f1();
                int i9 = gc8.b(ph8Var.k1().getString("dma_consent_settings", null)).a;
                pj8 pj8VarV3 = qb8Var.v1("google_analytics_default_allow_ad_personalization_signals", true);
                if (pj8VarV3 != pj8Var) {
                    ni8.g(yg8Var4);
                    a20Var5.c(pj8VarV3, "Default ad personalization consent from Manifest");
                }
                pj8 pj8VarV4 = qb8Var.v1("google_analytics_default_allow_ad_user_data", true);
                if (pj8VarV4 != pj8Var && uj8.l(-10, i9)) {
                    ni8.f(fl8Var);
                    EnumMap enumMap2 = new EnumMap(sj8.class);
                    enumMap2.put(sj8.A, pj8VarV4);
                    fl8Var.B1(new gc8(enumMap2, -10, null, null), true);
                } else if (!TextUtils.isEmpty(ni8Var.l().n1()) && (i9 == 0 || i9 == 30)) {
                    ni8.f(fl8Var);
                    fl8Var.B1(new gc8(null, -10, null, null), true);
                } else if (TextUtils.isEmpty(ni8Var.l().n1()) && le8Var != null && (bundle = le8Var.A) != null && uj8.l(30, i9)) {
                    gc8 gc8VarC = gc8.c(30, bundle);
                    Iterator it2 = gc8VarC.e.values().iterator();
                    while (it2.hasNext()) {
                        if (((pj8) it2.next()) != pj8Var) {
                            ni8.f(fl8Var);
                            fl8Var.B1(gc8VarC, true);
                        }
                    }
                }
                Boolean boolS1 = qb8Var.s1("google_analytics_tcf_data_enabled");
                if (boolS1 == null || boolS1.booleanValue()) {
                    ni8.g(yg8Var4);
                    a20Var3.b("TCF client enabled.");
                    ni8.f(fl8Var);
                    fl8Var.f1();
                    yg8 yg8Var13 = ni8Var8.C;
                    ni8.g(yg8Var13);
                    yg8Var13.K.b("Register tcfPrefChangeListener.");
                    if (fl8Var.S == null) {
                        fl8Var.T = new bk8(fl8Var, ni8Var8, 2);
                        fl8Var.S = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: dl8
                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                fl8 fl8Var2 = fl8Var;
                                ni8 ni8Var9 = (ni8) ((ko8) fl8Var2).y;
                                qb8 qb8Var3 = ni8Var9.A;
                                yg8 yg8Var14 = ni8Var9.C;
                                if (!qb8Var3.q1(null, xf8.Z0)) {
                                    if (Objects.equals(str7, "IABTCF_TCString")) {
                                        ni8.g(yg8Var14);
                                        yg8Var14.L.b("IABTCF_TCString change picked up in listener.");
                                        bk8 bk8Var = fl8Var2.T;
                                        lq7.l(bk8Var);
                                        bk8Var.b(500L);
                                        return;
                                    }
                                    return;
                                }
                                if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                    ni8.g(yg8Var14);
                                    yg8Var14.L.b("IABTCF_TCString change picked up in listener.");
                                    bk8 bk8Var2 = fl8Var2.T;
                                    lq7.l(bk8Var2);
                                    bk8Var2.b(500L);
                                }
                            }
                        };
                    }
                    ph8 ph8Var2 = ni8Var8.B;
                    ni8.e(ph8Var2);
                    ph8Var2.l1().registerOnSharedPreferenceChangeListener(fl8Var.S);
                    ni8.f(fl8Var);
                    fl8Var.m1();
                }
                py6 py6Var = ph8Var.D;
                if (py6Var.d() == 0) {
                    ni8.g(yg8Var4);
                    a20Var5.c(Long.valueOf(j4), "Persisting first open");
                    py6Var.h(j4);
                }
                ni8.f(fl8Var);
                fv6 fv6Var = fl8Var.P;
                if (fv6Var.g() && fv6Var.f()) {
                    ph8 ph8Var3 = ((ni8) fv6Var.x).B;
                    ni8.e(ph8Var3);
                    ph8Var3.U.B(null);
                }
                if (ni8Var.c()) {
                    ni8Var2 = ni8Var;
                    qp8Var2 = qp8Var;
                    if (TextUtils.isEmpty(ni8Var2.l().n1())) {
                        cj2Var2 = cj2Var;
                    } else {
                        String strN1 = ni8Var2.l().n1();
                        ph8Var.f1();
                        String string2 = ph8Var.k1().getString("gmp_app_id", null);
                        boolean zIsEmpty = TextUtils.isEmpty(strN1);
                        boolean zIsEmpty2 = TextUtils.isEmpty(string2);
                        if (zIsEmpty || zIsEmpty2) {
                            cj2Var2 = cj2Var;
                        } else {
                            lq7.l(strN1);
                            if (strN1.equals(string2)) {
                                cj2Var2 = cj2Var;
                            } else {
                                ni8.g(yg8Var4);
                                a20Var4.b("Rechecking which service to use due to a GMP App Id change");
                                ph8Var.f1();
                                ph8Var.f1();
                                Boolean boolValueOf = ph8Var.k1().contains("measurement_enabled") ? Boolean.valueOf(ph8Var.k1().getBoolean("measurement_enabled", true)) : null;
                                SharedPreferences.Editor editorEdit2 = ph8Var.k1().edit();
                                editorEdit2.clear();
                                editorEdit2.apply();
                                if (boolValueOf != null) {
                                    ph8Var.f1();
                                    SharedPreferences.Editor editorEdit3 = ph8Var.k1().edit();
                                    editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit3.apply();
                                }
                                ni8Var2.i().k1();
                                ni8Var2.O.o1();
                                ni8Var2.O.m1();
                                py6Var.h(j4);
                                cj2Var2 = cj2Var;
                                cj2Var2.B(null);
                            }
                        }
                        String strN2 = ni8Var2.l().n1();
                        ph8Var.f1();
                        SharedPreferences.Editor editorEdit4 = ph8Var.k1().edit();
                        editorEdit4.putString("gmp_app_id", strN2);
                        editorEdit4.apply();
                    }
                    if (!ph8Var.n1().i(sj8Var)) {
                        cj2Var2.B(null);
                    }
                    ni8.f(fl8Var);
                    fl8Var.E.set(cj2Var2.A());
                    try {
                        ni8Var5.x.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    } catch (ClassNotFoundException unused5) {
                        cj2 cj2Var4 = ph8Var.T;
                        if (!TextUtils.isEmpty(cj2Var4.A())) {
                            ni8.g(yg8Var4);
                            yg8Var = yg8Var4;
                            yg8Var.G.b("Remote config removed with active feature rollouts");
                            cj2Var4.B(null);
                        }
                        if (!TextUtils.isEmpty(ni8Var2.l().n1())) {
                            zA = ni8Var2.a();
                            sharedPreferences = ph8Var.A;
                            if (sharedPreferences == null) {
                                zContains = false;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                ph8Var.p1(!zA);
                            }
                            if (zA) {
                                ni8.f(fl8Var);
                                fl8Var.s1();
                            }
                            wn8 wn8Var = ni8Var2.E;
                            ni8.f(wn8Var);
                            wn8Var.C.c();
                            ni8Var2.j().k1(new AtomicReference());
                            ni8Var2.j().l1(ph8Var.W.V());
                        }
                        mq8.a();
                        if (qb8Var.q1(null, xf8.Q0)) {
                            qp8Var2.f1();
                            if (qp8Var2.B1() == 1) {
                                long jIntValue = ((Integer) xf8.x0.a(null)).intValue();
                                long jNextInt = new Random().nextInt(5000);
                                ni8Var2.H.getClass();
                                jMax = Math.max(500L, ((jIntValue * 1000) + jNextInt) - SystemClock.elapsedRealtime());
                                if (jMax > 500) {
                                    ni8.g(yg8Var);
                                    a20Var5.c(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                }
                                ni8.f(fl8Var);
                                fl8Var.f1();
                                if (fl8Var.J == null) {
                                    fl8Var.J = new bk8(fl8Var, ni8Var8, 0);
                                }
                                fl8Var.J.b(jMax);
                            }
                        }
                        ph8Var.M.b(true);
                        return;
                    }
                    yg8Var = yg8Var4;
                    if (!TextUtils.isEmpty(ni8Var2.l().n1())) {
                        zA = ni8Var2.a();
                        sharedPreferences = ph8Var.A;
                        if (sharedPreferences == null) {
                            zContains = false;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains && !qb8Var.t1()) {
                            ph8Var.p1(!zA);
                        }
                        if (zA) {
                            ni8.f(fl8Var);
                            fl8Var.s1();
                        }
                        wn8 wn8Var2 = ni8Var2.E;
                        ni8.f(wn8Var2);
                        wn8Var2.C.c();
                        ni8Var2.j().k1(new AtomicReference());
                        ni8Var2.j().l1(ph8Var.W.V());
                    }
                    break;
                } else {
                    if (ni8Var.a()) {
                        qp8Var2 = qp8Var;
                        if (qp8Var2.D1("android.permission.INTERNET")) {
                            a20Var2 = a20Var;
                        } else {
                            ni8.g(yg8Var4);
                            a20Var2 = a20Var;
                            a20Var2.b("App is missing INTERNET permission");
                        }
                        if (!qp8Var2.D1("android.permission.ACCESS_NETWORK_STATE")) {
                            ni8.g(yg8Var4);
                            a20Var2.b("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        ni8Var2 = ni8Var;
                        Context context3 = ni8Var2.x;
                        if (!m68.a(context3).d() && !qb8Var.j1()) {
                            if (!qp8.W1(context3)) {
                                ni8.g(yg8Var4);
                                a20Var2.b("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!qp8.z1(context3)) {
                                ni8.g(yg8Var4);
                                a20Var2.b("AppMeasurementService not registered/enabled");
                            }
                        }
                        ni8.g(yg8Var4);
                        a20Var2.b("Uploading is not possible. App measurement disabled");
                    } else {
                        ni8Var2 = ni8Var;
                        qp8Var2 = qp8Var;
                    }
                    yg8Var = yg8Var4;
                }
                mq8.a();
                if (qb8Var.q1(null, xf8.Q0)) {
                    qp8Var2.f1();
                    if (qp8Var2.B1() == 1) {
                        long jIntValue2 = ((Integer) xf8.x0.a(null)).intValue();
                        long jNextInt2 = new Random().nextInt(5000);
                        ni8Var2.H.getClass();
                        jMax = Math.max(500L, ((jIntValue2 * 1000) + jNextInt2) - SystemClock.elapsedRealtime());
                        if (jMax > 500) {
                            ni8.g(yg8Var);
                            a20Var5.c(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                        }
                        ni8.f(fl8Var);
                        fl8Var.f1();
                        if (fl8Var.J == null) {
                            fl8Var.J = new bk8(fl8Var, ni8Var8, 0);
                        }
                        fl8Var.J.b(jMax);
                    }
                }
                ph8Var.M.b(true);
                return;
            case 8:
                jj8 jj8Var = (jj8) this.z;
                jj8Var.g.x();
                hb8 hb8Var = (hb8) this.y;
                Object objB = hb8Var.z.b();
                fp8 fp8Var = jj8Var.g;
                if (objB == null) {
                    fp8Var.getClass();
                    String str7 = hb8Var.x;
                    lq7.l(str7);
                    uq8 uq8VarO = fp8Var.O(str7);
                    if (uq8VarO != null) {
                        fp8Var.X(hb8Var, uq8VarO);
                        return;
                    }
                    return;
                }
                fp8Var.getClass();
                String str8 = hb8Var.x;
                lq7.l(str8);
                uq8 uq8VarO2 = fp8Var.O(str8);
                if (uq8VarO2 != null) {
                    fp8Var.W(hb8Var, uq8VarO2);
                    return;
                }
                return;
            case 9:
                gh8 gh8Var2 = (gh8) this.z;
                synchronized (gh8Var2.z) {
                    try {
                        bx4 bx4Var = (bx4) gh8Var2.A;
                        if (bx4Var != null) {
                            Exception excD = ((p77) this.y).d();
                            lq7.l(excD);
                            bx4Var.a(excD);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 10:
                a();
                return;
            case 11:
                b();
                return;
            case 12:
                c();
                return;
            case 13:
                d();
                return;
            case 14:
                e();
                return;
            case 15:
                f();
                return;
            case 16:
                g();
                return;
            case 17:
                h();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                i();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                j();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                k();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                l();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                m();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                n();
                return;
            default:
                or8 or8Var2 = (or8) this.y;
                try {
                    or8Var2.l(((Callable) this.z).call());
                    return;
                } catch (Exception e9) {
                    or8Var2.m(e9);
                    return;
                } catch (Throwable th3) {
                    or8Var2.m(new RuntimeException(th3));
                    return;
                }
        }
    }

    public /* synthetic */ e98(Object obj, Object obj2, int i, boolean z) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    public e98(s53 s53Var, bd8 bd8Var, s53 s53Var2) {
        this.x = 4;
        this.y = bd8Var;
        this.z = s53Var;
    }

    public e98(ax5 ax5Var, fp8 fp8Var, Runnable runnable) {
        this.x = 21;
        this.y = fp8Var;
        this.z = runnable;
    }

    public /* synthetic */ e98(Object obj, int i, Object obj2) {
        this.x = i;
        this.z = obj;
        this.y = obj2;
    }

    public e98(bn8 bn8Var, pl8 pl8Var) {
        this.x = 17;
        this.y = pl8Var;
        Objects.requireNonNull(bn8Var);
        this.z = bn8Var;
    }
}
