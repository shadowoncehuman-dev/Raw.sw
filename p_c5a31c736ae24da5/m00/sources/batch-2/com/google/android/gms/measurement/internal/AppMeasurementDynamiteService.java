package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import defpackage.e98;
import defpackage.rd8;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AppMeasurementDynamiteService extends rd8 {
    public ni8 g;
    public final ok h;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.g = null;
        this.h = new ok(0);
    }

    @Override // defpackage.sd8
    public void beginAdUnitExposure(String str, long j) {
        e();
        fe8 fe8Var = this.g.K;
        ni8.d(fe8Var);
        fe8Var.h1(j, str);
    }

    @Override // defpackage.sd8
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.u1(str, str2, bundle);
    }

    @Override // defpackage.sd8
    public void clearMeasurementEnabled(long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.h1();
        ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new e98(fl8Var, 11, (Object) null));
    }

    public final void e() {
        if (this.g != null) {
            return;
        }
        a66.m("Attempting to perform action before initialize.");
    }

    @Override // defpackage.sd8
    public void endAdUnitExposure(String str, long j) {
        e();
        fe8 fe8Var = this.g.K;
        ni8.d(fe8Var);
        fe8Var.i1(j, str);
    }

    public final void f(String str, ud8 ud8Var) {
        e();
        qp8 qp8Var = this.g.F;
        ni8.e(qp8Var);
        qp8Var.O1(str, ud8Var);
    }

    @Override // defpackage.sd8
    public void generateEventId(ud8 ud8Var) {
        e();
        qp8 qp8Var = this.g.F;
        ni8.e(qp8Var);
        long jC2 = qp8Var.c2();
        e();
        qp8 qp8Var2 = this.g.F;
        ni8.e(qp8Var2);
        qp8Var2.P1(ud8Var, jC2);
    }

    @Override // defpackage.sd8
    public void getAppInstanceId(ud8 ud8Var) {
        e();
        ii8 ii8Var = this.g.D;
        ni8.g(ii8Var);
        ii8Var.p1(new li8(this, ud8Var, 0));
    }

    @Override // defpackage.sd8
    public void getCachedAppInstanceId(ud8 ud8Var) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        f((String) fl8Var.E.get(), ud8Var);
    }

    @Override // defpackage.sd8
    public void getConditionalUserProperties(String str, String str2, ud8 ud8Var) {
        e();
        ii8 ii8Var = this.g.D;
        ni8.g(ii8Var);
        ii8Var.p1(new rd0(this, ud8Var, str, str2, 8));
    }

    @Override // defpackage.sd8
    public void getCurrentScreenClass(ud8 ud8Var) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        wl8 wl8Var = ((ni8) ((ko8) fl8Var).y).I;
        ni8.f(wl8Var);
        pl8 pl8Var = wl8Var.A;
        f(pl8Var != null ? pl8Var.b : null, ud8Var);
    }

    @Override // defpackage.sd8
    public void getCurrentScreenName(ud8 ud8Var) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        wl8 wl8Var = ((ni8) ((ko8) fl8Var).y).I;
        ni8.f(wl8Var);
        pl8 pl8Var = wl8Var.A;
        f(pl8Var != null ? pl8Var.a : null, ud8Var);
    }

    @Override // defpackage.sd8
    public void getGmpAppId(ud8 ud8Var) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        f(fl8Var.v1(), ud8Var);
    }

    @Override // defpackage.sd8
    public void getMaxUserProperties(String str, ud8 ud8Var) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        lq7.i(str);
        ((ni8) ((ko8) fl8Var).y).getClass();
        e();
        qp8 qp8Var = this.g.F;
        ni8.e(qp8Var);
        qp8Var.Q1(ud8Var, 25);
    }

    @Override // defpackage.sd8
    public void getSessionId(ud8 ud8Var) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new e98(fl8Var, ud8Var));
    }

    @Override // defpackage.sd8
    public void getTestFlag(ud8 ud8Var, int i) {
        e();
        if (i == 0) {
            qp8 qp8Var = this.g.F;
            ni8.e(qp8Var);
            fl8 fl8Var = this.g.J;
            ni8.f(fl8Var);
            AtomicReference atomicReference = new AtomicReference();
            ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
            ni8.g(ii8Var);
            qp8Var.O1((String) ii8Var.q1(atomicReference, 15000L, "String test flag value", new ok8(fl8Var, atomicReference, 1)), ud8Var);
            return;
        }
        if (i == 1) {
            qp8 qp8Var2 = this.g.F;
            ni8.e(qp8Var2);
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            ii8 ii8Var2 = ((ni8) ((ko8) fl8Var2).y).D;
            ni8.g(ii8Var2);
            qp8Var2.P1(ud8Var, ((Long) ii8Var2.q1(atomicReference2, 15000L, "long test flag value", new ok8(fl8Var2, atomicReference2, 2))).longValue());
            return;
        }
        if (i == 2) {
            qp8 qp8Var3 = this.g.F;
            ni8.e(qp8Var3);
            fl8 fl8Var3 = this.g.J;
            ni8.f(fl8Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            ii8 ii8Var3 = ((ni8) ((ko8) fl8Var3).y).D;
            ni8.g(ii8Var3);
            double dDoubleValue = ((Double) ii8Var3.q1(atomicReference3, 15000L, "double test flag value", new ok8(fl8Var3, atomicReference3, 4))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                ud8Var.w(bundle);
                return;
            } catch (RemoteException e) {
                yg8 yg8Var = ((ni8) ((ko8) qp8Var3).y).C;
                ni8.g(yg8Var);
                yg8Var.G.c(e, "Error returning double value to wrapper");
                return;
            }
        }
        if (i == 3) {
            qp8 qp8Var4 = this.g.F;
            ni8.e(qp8Var4);
            fl8 fl8Var4 = this.g.J;
            ni8.f(fl8Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            ii8 ii8Var4 = ((ni8) ((ko8) fl8Var4).y).D;
            ni8.g(ii8Var4);
            qp8Var4.Q1(ud8Var, ((Integer) ii8Var4.q1(atomicReference4, 15000L, "int test flag value", new ok8(fl8Var4, atomicReference4, 3))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        qp8 qp8Var5 = this.g.F;
        ni8.e(qp8Var5);
        fl8 fl8Var5 = this.g.J;
        ni8.f(fl8Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        ii8 ii8Var5 = ((ni8) ((ko8) fl8Var5).y).D;
        ni8.g(ii8Var5);
        qp8Var5.S1(ud8Var, ((Boolean) ii8Var5.q1(atomicReference5, 15000L, "boolean test flag value", new ok8(fl8Var5, atomicReference5, 0))).booleanValue());
    }

    @Override // defpackage.sd8
    public void getUserProperties(String str, String str2, boolean z, ud8 ud8Var) {
        e();
        ii8 ii8Var = this.g.D;
        ni8.g(ii8Var);
        ii8Var.p1(new ik8(this, ud8Var, str, str2, z));
    }

    @Override // defpackage.sd8
    public void initForTests(Map map) {
        e();
    }

    @Override // defpackage.sd8
    public void initialize(sw2 sw2Var, le8 le8Var, long j) {
        ni8 ni8Var = this.g;
        if (ni8Var == null) {
            Context context = (Context) yu4.M(sw2Var);
            lq7.l(context);
            this.g = ni8.m(context, le8Var, Long.valueOf(j));
        } else {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.G.b("Attempting to initialize multiple times");
        }
    }

    @Override // defpackage.sd8
    public void isDataCollectionEnabled(ud8 ud8Var) {
        e();
        ii8 ii8Var = this.g.D;
        ni8.g(ii8Var);
        ii8Var.p1(new li8(this, ud8Var, 1));
    }

    @Override // defpackage.sd8
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.l1(str, str2, bundle, z, z2, j);
    }

    @Override // defpackage.sd8
    public void logEventAndBundle(String str, String str2, Bundle bundle, ud8 ud8Var, long j) {
        e();
        lq7.i(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        uc8 uc8Var = new uc8(str2, new sc8(bundle), "app", j);
        ii8 ii8Var = this.g.D;
        ni8.g(ii8Var);
        ii8Var.p1(new rd0(this, ud8Var, uc8Var, str, 5));
    }

    @Override // defpackage.sd8
    public void logHealthData(int i, String str, sw2 sw2Var, sw2 sw2Var2, sw2 sw2Var3) {
        e();
        Object objM = sw2Var == null ? null : yu4.M(sw2Var);
        Object objM2 = sw2Var2 == null ? null : yu4.M(sw2Var2);
        Object objM3 = sw2Var3 != null ? yu4.M(sw2Var3) : null;
        yg8 yg8Var = this.g.C;
        ni8.g(yg8Var);
        yg8Var.p1(i, true, false, str, objM, objM2, objM3);
    }

    @Override // defpackage.sd8
    public void onActivityCreated(sw2 sw2Var, Bundle bundle, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        onActivityCreatedByScionActivityInfo(me8.b(activity), bundle, j);
    }

    @Override // defpackage.sd8
    public void onActivityCreatedByScionActivityInfo(me8 me8Var, Bundle bundle, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        o22 o22Var = fl8Var.A;
        if (o22Var != null) {
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            fl8Var2.z1();
            o22Var.j(me8Var, bundle);
        }
    }

    @Override // defpackage.sd8
    public void onActivityDestroyed(sw2 sw2Var, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        onActivityDestroyedByScionActivityInfo(me8.b(activity), j);
    }

    @Override // defpackage.sd8
    public void onActivityDestroyedByScionActivityInfo(me8 me8Var, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        o22 o22Var = fl8Var.A;
        if (o22Var != null) {
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            fl8Var2.z1();
            o22Var.k(me8Var);
        }
    }

    @Override // defpackage.sd8
    public void onActivityPaused(sw2 sw2Var, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        onActivityPausedByScionActivityInfo(me8.b(activity), j);
    }

    @Override // defpackage.sd8
    public void onActivityPausedByScionActivityInfo(me8 me8Var, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        o22 o22Var = fl8Var.A;
        if (o22Var != null) {
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            fl8Var2.z1();
            o22Var.l(me8Var);
        }
    }

    @Override // defpackage.sd8
    public void onActivityResumed(sw2 sw2Var, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        onActivityResumedByScionActivityInfo(me8.b(activity), j);
    }

    @Override // defpackage.sd8
    public void onActivityResumedByScionActivityInfo(me8 me8Var, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        o22 o22Var = fl8Var.A;
        if (o22Var != null) {
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            fl8Var2.z1();
            o22Var.m(me8Var);
        }
    }

    @Override // defpackage.sd8
    public void onActivitySaveInstanceState(sw2 sw2Var, ud8 ud8Var, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        onActivitySaveInstanceStateByScionActivityInfo(me8.b(activity), ud8Var, j);
    }

    @Override // defpackage.sd8
    public void onActivitySaveInstanceStateByScionActivityInfo(me8 me8Var, ud8 ud8Var, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        o22 o22Var = fl8Var.A;
        Bundle bundle = new Bundle();
        if (o22Var != null) {
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            fl8Var2.z1();
            o22Var.n(me8Var, bundle);
        }
        try {
            ud8Var.w(bundle);
        } catch (RemoteException e) {
            yg8 yg8Var = this.g.C;
            ni8.g(yg8Var);
            yg8Var.G.c(e, "Error returning bundle value to wrapper");
        }
    }

    @Override // defpackage.sd8
    public void onActivityStarted(sw2 sw2Var, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        onActivityStartedByScionActivityInfo(me8.b(activity), j);
    }

    @Override // defpackage.sd8
    public void onActivityStartedByScionActivityInfo(me8 me8Var, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        if (fl8Var.A != null) {
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            fl8Var2.z1();
        }
    }

    @Override // defpackage.sd8
    public void onActivityStopped(sw2 sw2Var, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        onActivityStoppedByScionActivityInfo(me8.b(activity), j);
    }

    @Override // defpackage.sd8
    public void onActivityStoppedByScionActivityInfo(me8 me8Var, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        if (fl8Var.A != null) {
            fl8 fl8Var2 = this.g.J;
            ni8.f(fl8Var2);
            fl8Var2.z1();
        }
    }

    @Override // defpackage.sd8
    public void performAction(Bundle bundle, ud8 ud8Var, long j) {
        e();
        ud8Var.w(null);
    }

    @Override // defpackage.sd8
    public void registerOnMeasurementEventListener(ie8 ie8Var) {
        aq8 aq8Var;
        e();
        ok okVar = this.h;
        synchronized (okVar) {
            try {
                xd8 xd8Var = (xd8) ie8Var;
                Parcel parcelF = xd8Var.f(xd8Var.I(), 2);
                int i = parcelF.readInt();
                parcelF.recycle();
                aq8Var = (aq8) okVar.get(Integer.valueOf(i));
                if (aq8Var == null) {
                    aq8Var = new aq8(this, xd8Var);
                    Parcel parcelF2 = xd8Var.f(xd8Var.I(), 2);
                    int i2 = parcelF2.readInt();
                    parcelF2.recycle();
                    okVar.put(Integer.valueOf(i2), aq8Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.h1();
        if (fl8Var.C.add(aq8Var)) {
            return;
        }
        yg8 yg8Var = ((ni8) ((ko8) fl8Var).y).C;
        ni8.g(yg8Var);
        yg8Var.G.b("OnEventListener already registered");
    }

    @Override // defpackage.sd8
    public void resetAnalyticsData(long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.E.set(null);
        ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new jk8(fl8Var, j, 1));
    }

    @Override // defpackage.sd8
    public void retrieveAndUploadBatches(wd8 wd8Var) {
        ml8 ml8Var;
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.h1();
        ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
        ii8 ii8Var = ni8Var.D;
        ni8.g(ii8Var);
        if (ii8Var.m1()) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        ii8 ii8Var2 = ni8Var.D;
        ni8.g(ii8Var2);
        if (Thread.currentThread() == ii8Var2.B) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.D.b("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        boolean zI = xe4.i();
        yg8 yg8Var3 = ni8Var.C;
        if (zI) {
            ni8.g(yg8Var3);
            yg8Var3.D.b("Cannot retrieve and upload batches from main thread");
            return;
        }
        ni8.g(yg8Var3);
        yg8Var3.L.b("[sgtm] Started client-side batch upload work.");
        boolean z = false;
        boolean z2 = false;
        int size = 0;
        int i = 0;
        while (!z2) {
            yg8 yg8Var4 = ni8Var.C;
            ni8.g(yg8Var4);
            yg8Var4.L.b("[sgtm] Getting upload batches from service (FE)");
            AtomicReference atomicReference = new AtomicReference();
            ii8 ii8Var3 = ni8Var.D;
            ni8.g(ii8Var3);
            ii8Var3.q1(atomicReference, 10000L, "[sgtm] Getting upload batches", new ok8(fl8Var, atomicReference, 6, z));
            mo8 mo8Var = (mo8) atomicReference.get();
            if (mo8Var == null) {
                break;
            }
            List list = mo8Var.x;
            if (list.isEmpty()) {
                break;
            }
            yg8 yg8Var5 = ni8Var.C;
            ni8.g(yg8Var5);
            yg8Var5.L.c(Integer.valueOf(list.size()), "[sgtm] Retrieved upload batches. count");
            size += list.size();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                go8 go8Var = (go8) it.next();
                try {
                    URL url = new URI(go8Var.z).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    jg8 jg8VarL = ((ni8) ((ko8) fl8Var).y).l();
                    jg8VarL.h1();
                    lq7.l(jg8VarL.E);
                    String str = jg8VarL.E;
                    ni8 ni8Var2 = (ni8) ((ko8) fl8Var).y;
                    yg8 yg8Var6 = ni8Var2.C;
                    ni8.g(yg8Var6);
                    a20 a20Var = yg8Var6.L;
                    Long lValueOf = Long.valueOf(go8Var.x);
                    a20Var.e(lValueOf, go8Var.z, Integer.valueOf(go8Var.y.length), "[sgtm] Uploading data from app. row_id, url, uncompressed size");
                    if (!TextUtils.isEmpty(go8Var.D)) {
                        yg8 yg8Var7 = ni8Var2.C;
                        ni8.g(yg8Var7);
                        yg8Var7.L.d(lValueOf, go8Var.D, "[sgtm] Uploading data from app. row_id");
                    }
                    HashMap map = new HashMap();
                    Bundle bundle = go8Var.A;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str2, string);
                        }
                    }
                    kl8 kl8Var = ni8Var2.L;
                    ni8.g(kl8Var);
                    byte[] bArr = go8Var.y;
                    zu4 zu4Var = new zu4(fl8Var, atomicReference2, go8Var, 15);
                    kl8Var.i1();
                    lq7.l(url);
                    lq7.l(bArr);
                    ii8 ii8Var4 = ((ni8) ((ko8) kl8Var).y).D;
                    ni8.g(ii8Var4);
                    ii8Var4.s1(new gy7(kl8Var, str, url, bArr, map, zu4Var));
                    try {
                        qp8 qp8Var = ni8Var2.F;
                        ni8.e(qp8Var);
                        ni8 ni8Var3 = (ni8) ((ko8) qp8Var).y;
                        ni8Var3.H.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long jCurrentTimeMillis2 = 60000; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(jCurrentTimeMillis2);
                                    ni8Var3.H.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        yg8 yg8Var8 = ((ni8) ((ko8) fl8Var).y).C;
                        ni8.g(yg8Var8);
                        yg8Var8.G.b("[sgtm] Interrupted waiting for uploading batch");
                    }
                    ml8Var = atomicReference2.get() == null ? ml8.y : (ml8) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e) {
                    yg8 yg8Var9 = ((ni8) ((ko8) fl8Var).y).C;
                    ni8.g(yg8Var9);
                    yg8Var9.D.e(go8Var.z, Long.valueOf(go8Var.x), e, "[sgtm] Bad upload url for row_id");
                    ml8Var = ml8.A;
                }
                if (ml8Var != ml8.z) {
                    if (ml8Var == ml8.B) {
                        z2 = true;
                        break;
                    }
                } else {
                    i++;
                }
            }
            z = false;
        }
        yg8 yg8Var10 = ni8Var.C;
        ni8.g(yg8Var10);
        yg8Var10.L.d(Integer.valueOf(size), Integer.valueOf(i), "[sgtm] Completed client-side batch upload work. total, success");
        try {
            wd8Var.b();
        } catch (RemoteException e2) {
            ni8 ni8Var4 = this.g;
            lq7.l(ni8Var4);
            yg8 yg8Var11 = ni8Var4.C;
            ni8.g(yg8Var11);
            yg8Var11.G.c(e2, "Failed to call IDynamiteUploadBatchesCallback");
        }
    }

    @Override // defpackage.sd8
    public void setConditionalUserProperty(Bundle bundle, long j) {
        e();
        ni8 ni8Var = this.g;
        if (bundle == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.D.b("Conditional user property must not be null");
        } else {
            fl8 fl8Var = ni8Var.J;
            ni8.f(fl8Var);
            fl8Var.t1(bundle, j);
        }
    }

    @Override // defpackage.sd8
    public void setConsentThirdParty(Bundle bundle, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.A1(bundle, -20, j);
    }

    @Override // defpackage.sd8
    public void setCurrentScreen(sw2 sw2Var, String str, String str2, long j) {
        e();
        Activity activity = (Activity) yu4.M(sw2Var);
        lq7.l(activity);
        setCurrentScreenByScionActivityInfo(me8.b(activity), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r2 <= 500) goto L31;
     */
    @Override // defpackage.sd8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setCurrentScreenByScionActivityInfo(me8 r5, java.lang.String r6, java.lang.String r7, long r8) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(me8, java.lang.String, java.lang.String, long):void");
    }

    @Override // defpackage.sd8
    public void setDataCollectionEnabled(boolean z) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.h1();
        ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new il(fl8Var, z));
    }

    @Override // defpackage.sd8
    public void setDefaultEventParameters(Bundle bundle) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new pk8(fl8Var, bundle2, 2));
    }

    @Override // defpackage.sd8
    public void setEventInterceptor(ie8 ie8Var) {
        e();
        p07 p07Var = new p07(this, ie8Var, false);
        ii8 ii8Var = this.g.D;
        ni8.g(ii8Var);
        boolean zM1 = ii8Var.m1();
        ni8 ni8Var = this.g;
        if (!zM1) {
            ii8 ii8Var2 = ni8Var.D;
            ni8.g(ii8Var2);
            ii8Var2.p1(new e98(this, 13, p07Var));
            return;
        }
        fl8 fl8Var = ni8Var.J;
        ni8.f(fl8Var);
        fl8Var.f1();
        fl8Var.h1();
        p07 p07Var2 = fl8Var.B;
        if (p07Var != p07Var2) {
            lq7.o("EventInterceptor already set.", p07Var2 == null);
        }
        fl8Var.B = p07Var;
    }

    @Override // defpackage.sd8
    public void setInstanceIdProvider(ke8 ke8Var) {
        e();
    }

    @Override // defpackage.sd8
    public void setMeasurementEnabled(boolean z, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        fl8Var.h1();
        ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new e98(fl8Var, 11, boolValueOf));
    }

    @Override // defpackage.sd8
    public void setMinimumSessionDuration(long j) {
        e();
    }

    @Override // defpackage.sd8
    public void setSessionTimeoutDuration(long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        ii8 ii8Var = ((ni8) ((ko8) fl8Var).y).D;
        ni8.g(ii8Var);
        ii8Var.p1(new jk8(fl8Var, j, 0));
    }

    @Override // defpackage.sd8
    public void setSgtmDebugInfo(Intent intent) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
        Uri data = intent.getData();
        if (data == null) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.J.b("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            yg8 yg8Var2 = ni8Var.C;
            ni8.g(yg8Var2);
            yg8Var2.J.b("[sgtm] Preview Mode was not enabled.");
            ni8Var.A.A = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        yg8 yg8Var3 = ni8Var.C;
        ni8.g(yg8Var3);
        yg8Var3.J.c(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        ni8Var.A.A = queryParameter2;
    }

    @Override // defpackage.sd8
    public void setUserId(String str, long j) {
        e();
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        ni8 ni8Var = (ni8) ((ko8) fl8Var).y;
        if (str != null && TextUtils.isEmpty(str)) {
            yg8 yg8Var = ni8Var.C;
            ni8.g(yg8Var);
            yg8Var.G.b("User ID must be non-empty or null");
        } else {
            ii8 ii8Var = ni8Var.D;
            ni8.g(ii8Var);
            ii8Var.p1(new e98(fl8Var, str, 15, false));
            fl8Var.q1(null, "_id", str, true, j);
        }
    }

    @Override // defpackage.sd8
    public void setUserProperty(String str, String str2, sw2 sw2Var, boolean z, long j) {
        e();
        Object objM = yu4.M(sw2Var);
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.q1(str, str2, objM, z, j);
    }

    @Override // defpackage.sd8
    public void unregisterOnMeasurementEventListener(ie8 ie8Var) {
        xd8 xd8Var;
        aq8 aq8Var;
        e();
        ok okVar = this.h;
        synchronized (okVar) {
            xd8Var = (xd8) ie8Var;
            Parcel parcelF = xd8Var.f(xd8Var.I(), 2);
            int i = parcelF.readInt();
            parcelF.recycle();
            aq8Var = (aq8) okVar.remove(Integer.valueOf(i));
        }
        if (aq8Var == null) {
            aq8Var = new aq8(this, xd8Var);
        }
        fl8 fl8Var = this.g.J;
        ni8.f(fl8Var);
        fl8Var.h1();
        if (fl8Var.C.remove(aq8Var)) {
            return;
        }
        yg8 yg8Var = ((ni8) ((ko8) fl8Var).y).C;
        ni8.g(yg8Var);
        yg8Var.G.b("OnEventListener had not been registered");
    }

    @Override // defpackage.sd8
    public void setConsent(Bundle bundle, long j) {
    }
}
