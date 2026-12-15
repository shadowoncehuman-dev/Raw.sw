package com.testranker.android;

import android.app.Application;
import android.content.res.Configuration;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.react.views.view.WindowUtilKt;
import com.facebook.soloader.SoLoader;
import defpackage.nz4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MainApplication extends Application {
    public static final /* synthetic */ int y = 0;
    public final z47 x = new z47(new jd(29, this));

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ArrayList arrayList = a51.m;
        if (arrayList == null) {
            z47 z47Var = vz1.b;
            List listL = a51.l();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listL.iterator();
            while (it.hasNext()) {
                List listCreateApplicationLifecycleListeners = ((nz4) it.next()).createApplicationLifecycleListeners(this);
                listCreateApplicationLifecycleListeners.getClass();
                ml0.n0(arrayList2, listCreateApplicationLifecycleListeners);
            }
            a51.m = arrayList2;
            arrayList = arrayList2;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((pj) it2.next()).b();
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        t06 t06VarValueOf;
        super.onCreate();
        try {
            String upperCase = "stable".toUpperCase(Locale.ROOT);
            upperCase.getClass();
            t06VarValueOf = t06.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            t06VarValueOf = t06.x;
        }
        t06VarValueOf.getClass();
        zj4.b = t06VarValueOf;
        try {
            OpenSourceMergedSoMapping openSourceMergedSoMapping = OpenSourceMergedSoMapping.a;
            boolean z = SoLoader.a;
            synchronized (SoLoader.class) {
                SoLoader.o = openSourceMergedSoMapping;
            }
            SoLoader.init(this, 0);
            int iOrdinal = zj4.b.ordinal();
            if (iOrdinal == 0) {
                ir5 ir5Var = new ir5(0);
                ak4.c.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(ir5Var);
            } else if (iOrdinal == 1) {
                hr5 hr5Var = new hr5(0);
                ak4.c.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(hr5Var);
            } else if (iOrdinal != 2) {
                c82.b();
                return;
            } else {
                hr5 hr5Var2 = new hr5(1);
                ak4.c.getClass();
                ReactNativeFeatureFlagsCxxInterop.override(hr5Var2);
            }
            ua1.r();
            WindowUtilKt.setEdgeToEdgeFeatureFlagOn();
            ArrayList arrayList = a51.m;
            if (arrayList == null) {
                z47 z47Var = vz1.b;
                List listL = a51.l();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listL.iterator();
                while (it.hasNext()) {
                    List listCreateApplicationLifecycleListeners = ((nz4) it.next()).createApplicationLifecycleListeners(this);
                    listCreateApplicationLifecycleListeners.getClass();
                    ml0.n0(arrayList2, listCreateApplicationLifecycleListeners);
                }
                a51.m = arrayList2;
                arrayList = arrayList2;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((pj) it2.next()).a(this);
            }
        } catch (IOException e) {
            c82.o(e);
        }
    }
}
