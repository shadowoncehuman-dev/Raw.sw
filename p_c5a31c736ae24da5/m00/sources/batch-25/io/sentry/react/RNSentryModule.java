package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import com.facebook.hermes.instrumentation.HermesSamplingProfiler;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import io.sentry.a2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.android.core.b2;
import io.sentry.android.core.e2;
import io.sentry.android.core.internal.util.s;
import io.sentry.android.core.k2;
import io.sentry.android.core.s0;
import io.sentry.e1;
import io.sentry.h7;
import io.sentry.j5;
import io.sentry.protocol.j0;
import io.sentry.protocol.u;
import io.sentry.protocol.w;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import io.sentry.x3;
import io.sentry.z6;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class RNSentryModule extends NativeRNSentrySpec {
    private final h impl;

    public RNSentryModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.impl = new h(reactApplicationContext);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void addBreadcrumb(ReadableMap readableMap) {
        this.impl.getClass();
        r4.b(null, new e(0, readableMap));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void addFeatureFlag(String str, boolean z) {
        this.impl.getClass();
        r4.c().e(str, Boolean.valueOf(z));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void addListener(String str) {
        this.impl.getClass();
        h.r.t(r5.ERROR, "addListener of NativeEventEmitter can't be used on Android!", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ca */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ff, code lost:
    
        if (r12 != 4) goto L68;
     */
    @Override // io.sentry.react.NativeRNSentrySpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void captureEnvelope(java.lang.String r19, com.facebook.react.bridge.ReadableMap r20, com.facebook.react.bridge.Promise r21) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.react.RNSentryModule.captureEnvelope(java.lang.String, com.facebook.react.bridge.ReadableMap, com.facebook.react.bridge.Promise):void");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002b */
    @Override // io.sentry.react.NativeRNSentrySpec
    public void captureReplay(boolean z, Promise promise) {
        String strA;
        this.impl.getClass();
        r4.c().l().getReplayController().p(Boolean.valueOf(z));
        e1 e1VarE = s0.e();
        if (e1VarE == null) {
            strA = null;
        } else {
            w wVarI = e1VarE.i();
            if (w.y.equals(wVarI)) {
                strA = null;
            } else {
                strA = wVarI.a();
            }
        }
        promise.resolve(strA);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void captureScreenshot(Promise promise) {
        byte[] bArr;
        h hVar = this.impl;
        b bVar = h.r;
        Activity currentActivity = hVar.a.getCurrentActivity();
        if (currentActivity == null) {
            bVar.t(r5.WARNING, "CurrentActivity is null, can't capture screenshot.", new Object[0]);
            promise.resolve(null);
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        byte[][] bArr2 = {new byte[0]};
        cs csVar = new cs(bArr2, currentActivity, countDownLatch, 25);
        if (UiThreadUtil.isOnUiThread()) {
            csVar.run();
        } else {
            UiThreadUtil.runOnUiThread(csVar);
        }
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
            bArr = bArr2[0];
        } catch (InterruptedException unused) {
            bVar.t(r5.ERROR, "Screenshot process was interrupted.", new Object[0]);
            bArr = new byte[0];
        }
        if (bArr == null || bArr.length == 0) {
            bVar.t(r5.WARNING, "Screenshot is null, screen was not captured.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (byte b : bArr) {
            writableNativeArray.pushInt(b);
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("contentType", "image/png");
        writableNativeMap.putArray("data", writableNativeArray);
        writableNativeMap.putString("filename", "screenshot.png");
        WritableNativeArray writableNativeArray2 = new WritableNativeArray();
        writableNativeArray2.pushMap(writableNativeMap);
        promise.resolve(writableNativeArray2);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void clearBreadcrumbs() {
        this.impl.getClass();
        r4.b(null, new a2(23));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void closeNativeSdk(Promise promise) {
        String str;
        FrameMetricsAggregator frameMetricsAggregator;
        h hVar = this.impl;
        hVar.getClass();
        r4.a();
        if (hVar.f && (frameMetricsAggregator = hVar.c) != null) {
            frameMetricsAggregator.b();
            hVar.c = null;
        }
        s sVar = hVar.d;
        if (sVar != null && (str = hVar.e) != null) {
            sVar.d(str);
        }
        hVar.d = null;
        hVar.e = null;
        promise.resolve(Boolean.TRUE);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void crash() {
        this.impl.getClass();
        throw new RuntimeException("TEST - Sentry Client Crash (only works in release mode)");
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void crashedLastRun(Promise promise) {
        this.impl.getClass();
        promise.resolve(r4.c().k());
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void disableNativeFramesTracking() {
        String str;
        FrameMetricsAggregator frameMetricsAggregator;
        h hVar = this.impl;
        if (hVar.f && (frameMetricsAggregator = hVar.c) != null) {
            frameMetricsAggregator.b();
            hVar.c = null;
        }
        s sVar = hVar.d;
        if (sVar != null && (str = hVar.e) != null) {
            sVar.d(str);
        }
        hVar.d = null;
        hVar.e = null;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void disableShakeDetection() {
        h hVar = this.impl;
        hVar.getClass();
        try {
            k2 k2Var = hVar.n;
            if (k2Var != null) {
                k2Var.d();
                hVar.n = null;
            }
        } catch (Throwable th) {
            h.r.m(r5.WARNING, "Failed to stop shake detection.", th);
            hVar.n = null;
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void enableNativeFramesTracking() {
        s frameMetricsCollector;
        String str;
        h hVar = this.impl;
        b bVar = h.r;
        hVar.f = true;
        hVar.c = new FrameMetricsAggregator();
        Activity currentActivity = hVar.a.getCurrentActivity();
        FrameMetricsAggregator frameMetricsAggregator = hVar.c;
        if (frameMetricsAggregator == null || currentActivity == null) {
            bVar.t(r5.INFO, "currentActivity isn't available.", new Object[0]);
        } else {
            try {
                frameMetricsAggregator.a(currentActivity);
                bVar.t(r5.INFO, "FrameMetricsAggregator installed.", new Object[0]);
            } catch (Throwable unused) {
                bVar.t(r5.ERROR, "Error adding Activity to frameMetricsAggregator.", new Object[0]);
            }
        }
        try {
            r6 r6VarL = r4.c().l();
            if (!(r6VarL instanceof SentryAndroidOptions) || (frameMetricsCollector = ((SentryAndroidOptions) r6VarL).getFrameMetricsCollector()) == null) {
                return;
            }
            s sVar = hVar.d;
            if (sVar != null && (str = hVar.e) != null) {
                sVar.d(str);
            }
            hVar.d = null;
            hVar.e = null;
            String strC = frameMetricsCollector.c(new d());
            if (strC != null) {
                hVar.d = frameMetricsCollector;
                hVar.e = strC;
                bVar.t(r5.INFO, "SentryFrameMetricsCollector listener installed.", new Object[0]);
            }
        } catch (Throwable unused2) {
            bVar.t(r5.WARNING, "Error starting frame metrics collection.", new Object[0]);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void enableShakeDetection() {
        h hVar = this.impl;
        b bVar = h.r;
        if (hVar.n != null) {
            return;
        }
        try {
            ReactApplicationContext reactApplicationContext = hVar.a;
            k2 k2Var = new k2(bVar);
            hVar.n = k2Var;
            k2Var.c(reactApplicationContext, new f(hVar));
        } catch (Throwable th) {
            bVar.m(r5.WARNING, "Failed to start shake detection.", th);
            hVar.n = null;
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void encodeToBase64(ReadableArray readableArray, Promise promise) {
        this.impl.getClass();
        byte[] bArr = new byte[readableArray.size()];
        for (int i = 0; i < readableArray.size(); i++) {
            bArr[i] = (byte) readableArray.getInt(i);
        }
        promise.resolve(Base64.encodeToString(bArr, 0));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchModules(Promise promise) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.impl.a.getResources().getAssets().open("modules.json"));
            try {
                byte[] bArr = new byte[bufferedInputStream.available()];
                bufferedInputStream.read(bArr);
                bufferedInputStream.close();
                promise.resolve(new String(bArr, h.t));
                bufferedInputStream.close();
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            promise.resolve(null);
        } catch (Throwable unused2) {
            h.r.t(r5.WARNING, "Fetching JS Modules failed.", new Object[0]);
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeAppStart(Promise promise) {
        this.impl.getClass();
        io.sentry.android.core.performance.f fVarC = io.sentry.android.core.performance.f.c();
        io.sentry.android.core.performance.f fVarC2 = io.sentry.android.core.performance.f.c();
        ArrayList arrayList = new ArrayList();
        io.sentry.android.core.performance.g gVar = new io.sentry.android.core.performance.g();
        io.sentry.android.core.performance.g gVar2 = fVarC2.A;
        long j = gVar2.y;
        long j2 = gVar2.z;
        long j3 = io.sentry.android.core.performance.f.V;
        gVar.x = "Process Initialization";
        gVar.y = j;
        gVar.z = j2;
        gVar.A = j3;
        s0.a(gVar, arrayList);
        s0.a(fVarC2.C, arrayList);
        ArrayList arrayList2 = new ArrayList(fVarC2.D.values());
        Collections.sort(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            s0.a((io.sentry.android.core.performance.g) it.next(), arrayList);
        }
        ArrayList<io.sentry.android.core.performance.b> arrayList3 = new ArrayList(fVarC2.E);
        Collections.sort(arrayList3);
        for (io.sentry.android.core.performance.b bVar : arrayList3) {
            s0.a(bVar.x, arrayList);
            s0.a(bVar.y, arrayList);
        }
        HashMap map = new HashMap();
        map.put("spans", arrayList);
        map.put("type", fVarC2.x.toString().toLowerCase(Locale.ROOT));
        if (fVarC2.A.d()) {
            map.put("app_start_timestamp_ms", Long.valueOf(fVarC2.A.y));
        }
        b bVar2 = h.r;
        if (!Boolean.TRUE.equals(fVarC.y)) {
            bVar2.t(r5.WARNING, "Invalid app start data: app not launched in foreground.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableMap writableMap = (WritableMap) c.a(map);
        long j4 = fVarC.A.y;
        long j5 = h.u;
        boolean z = j5 > 0 && j5 == j4;
        writableMap.putBoolean("has_fetched", z);
        if (h.u < 0) {
            bVar2.t(r5.DEBUG, "App Start data reported to the RN layer for the first time.", new Object[0]);
        } else if (z) {
            bVar2.t(r5.DEBUG, "App Start data already fetched from native before.", new Object[0]);
        } else {
            bVar2.t(r5.DEBUG, "App Start data updated, reporting to the RN layer again.", new Object[0]);
        }
        h.u = j4;
        fVarC.d();
        promise.resolve(writableMap);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeDeviceContexts(Promise promise) {
        h hVar = this.impl;
        hVar.getClass();
        r6 r6VarL = r4.c().l();
        Context applicationContext = hVar.a.getApplicationContext();
        e1 e1VarE = s0.e();
        if (!(r6VarL instanceof SentryAndroidOptions)) {
            promise.resolve(null);
            return;
        }
        if (applicationContext == null) {
            promise.resolve(null);
            return;
        }
        HashMap mapL = s0.l(applicationContext, (SentryAndroidOptions) r6VarL, e1VarE);
        Object obj = mapL.get("breadcrumbs");
        if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) obj) {
                if (obj2 instanceof Map) {
                    Map map = (Map) obj2;
                    if (!"react-native".equals(map.get("origin"))) {
                        arrayList.add(map);
                    }
                }
            }
            mapL.put("breadcrumbs", arrayList);
        }
        promise.resolve(c.a(mapL));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeFrames(Promise promise) {
        FrameMetricsAggregator frameMetricsAggregator;
        int i;
        int i2;
        int i3;
        h hVar = this.impl;
        if (!hVar.f || (frameMetricsAggregator = hVar.c) == null) {
            promise.resolve(null);
            return;
        }
        try {
            SparseIntArray sparseIntArray = ((SparseIntArray[]) frameMetricsAggregator.a.b)[0];
            if (sparseIntArray != null) {
                i = 0;
                i2 = 0;
                i3 = 0;
                for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                    int iKeyAt = sparseIntArray.keyAt(i4);
                    int iValueAt = sparseIntArray.valueAt(i4);
                    i += iValueAt;
                    if (iKeyAt > 700) {
                        i3 += iValueAt;
                    } else if (iKeyAt > 16) {
                        i2 += iValueAt;
                    }
                }
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("totalFrames", i);
            writableMapCreateMap.putInt("slowFrames", i2);
            writableMapCreateMap.putInt("frozenFrames", i3);
            promise.resolve(writableMapCreateMap);
        } catch (Throwable unused) {
            h.r.t(r5.WARNING, "Error fetching native frames.", new Object[0]);
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeFramesDelay(double d, double d2, Promise promise) {
        h hVar = this.impl;
        hVar.getClass();
        try {
            long jNanoTime = System.nanoTime();
            double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
            double d3 = dCurrentTimeMillis - d;
            double d4 = dCurrentTimeMillis - d2;
            if (d3 >= 0.0d && d4 >= 0.0d) {
                long j = (long) (d3 * 1.0E9d);
                if (j <= jNanoTime) {
                    long j2 = (long) (d4 * 1.0E9d);
                    if (j2 <= jNanoTime) {
                        long j3 = jNanoTime - j;
                        long j4 = jNanoTime - j2;
                        s sVar = hVar.d;
                        if (sVar == null) {
                            promise.resolve(null);
                            return;
                        }
                        double d5 = sVar.a(j3, j4).a;
                        if (d5 >= 0.0d) {
                            promise.resolve(Double.valueOf(d5));
                            return;
                        } else {
                            promise.resolve(null);
                            return;
                        }
                    }
                }
            }
            promise.resolve(null);
        } catch (Throwable unused) {
            h.r.t(r5.WARNING, "Error fetching native frames delay.", new Object[0]);
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeLogAttributes(Promise promise) {
        h hVar = this.impl;
        hVar.getClass();
        r6 r6VarL = r4.c().l();
        Context applicationContext = hVar.a.getApplicationContext();
        e1 e1VarE = s0.e();
        if (!(r6VarL instanceof SentryAndroidOptions) || applicationContext == null) {
            promise.resolve(null);
            return;
        }
        Object obj = s0.l(applicationContext, (SentryAndroidOptions) r6VarL, e1VarE).get("contexts");
        if (!(obj instanceof Map)) {
            promise.resolve(null);
            return;
        }
        Map map = (Map) obj;
        HashMap map2 = new HashMap();
        if (map.containsKey("os")) {
            map2.put("os", map.get("os"));
        }
        if (map.containsKey("device")) {
            map2.put("device", map.get("device"));
        }
        map2.put("release", r6VarL.getRelease());
        HashMap map3 = new HashMap();
        map3.put("contexts", map2);
        promise.resolve(c.a(map3));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public String fetchNativePackageName() {
        return this.impl.b.packageName;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeRelease(Promise promise) {
        h hVar = this.impl;
        hVar.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        PackageInfo packageInfo = hVar.b;
        writableMapCreateMap.putString("id", packageInfo.packageName);
        writableMapCreateMap.putString("version", packageInfo.versionName);
        writableMapCreateMap.putString("build", String.valueOf(packageInfo.versionCode));
        promise.resolve(writableMapCreateMap);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeSdkInfo(Promise promise) {
        this.impl.getClass();
        u sdkVersion = r4.c().l().getSdkVersion();
        if (sdkVersion == null) {
            promise.resolve(null);
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("name", sdkVersion.x);
        writableNativeMap.putString("version", sdkVersion.y);
        promise.resolve(writableNativeMap);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public WritableMap fetchNativeStackFramesBy(ReadableArray readableArray) {
        return null;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchViewHierarchy(Promise promise) {
        Activity currentActivity = this.impl.a.getCurrentActivity();
        b bVar = h.r;
        j0 j0VarE = ViewHierarchyEventProcessor.e(currentActivity, new ArrayList(0), io.sentry.android.core.internal.util.f.a, bVar);
        if (j0VarE == null) {
            bVar.t(r5.ERROR, "Could not get ViewHierarchy.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] bArrB = io.sentry.util.e.b(r4.c().l().getSerializer(), bVar, j0VarE);
        if (bArrB == null) {
            bVar.t(r5.ERROR, "Could not serialize ViewHierarchy.", new Object[0]);
            promise.resolve(null);
        } else {
            if (bArrB.length < 1) {
                bVar.t(r5.ERROR, "Got empty bytes array after serializing ViewHierarchy.", new Object[0]);
                promise.resolve(null);
                return;
            }
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            for (byte b : bArrB) {
                writableNativeArray.pushInt(b);
            }
            promise.resolve(writableNativeArray);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void flushReplay(Promise promise) {
        this.impl.getClass();
        try {
            r4.i().flush();
            promise.resolve(null);
        } catch (Throwable th) {
            h.r.m(r5.ERROR, "Failed to flush replay", th);
            promise.reject("SentryReactNative", th.getMessage(), th);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public String getCurrentReplayId() {
        this.impl.getClass();
        w wVarI = r4.c().l().getReplayController().i();
        w wVar = w.y;
        if (!wVar.equals(wVarI)) {
            return wVarI.a();
        }
        e1 e1VarE = s0.e();
        if (e1VarE == null) {
            return null;
        }
        w wVarI2 = e1VarE.i();
        if (wVar.equals(wVarI2)) {
            return null;
        }
        return wVarI2.a();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cb */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:55:0x0105 */
    /* JADX WARN: Code duplicated, block: B:58:0x0115 */
    /* JADX WARN: Code duplicated, block: B:80:0x0109 */
    /* JADX WARN: Code duplicated, block: B:85:? */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r3.equals(r5.toLowerCase(r4) + ".fileprovider") != false) goto L75;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00cb, please report this as an issue */
    @Override // io.sentry.react.NativeRNSentrySpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getDataFromUri(java.lang.String r9, com.facebook.react.bridge.Promise r10) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.react.RNSentryModule.getDataFromUri(java.lang.String, com.facebook.react.bridge.Promise):void");
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public String getName() {
        return NativeRNSentrySpec.NAME;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void getNewScreenTimeToDisplay(Promise promise) {
        e2 e2Var = this.impl.p;
        b bVar = h.r;
        hj2 hj2Var = q.a;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            q.a(promise, atomicBoolean, "GetTimeToDisplay is not able to measure the time to display: Main looper not available.", null, bVar);
        } else {
            new Handler(mainLooper).post(new np0(e2Var, promise, atomicBoolean, bVar));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void initNativeReactNavigationNewFrameTracking(Promise promise) {
        lg2 lg2VarO;
        h hVar = this.impl;
        l lVar = new l(h.s, hVar.m, h.r);
        xf2 xf2Var = (xf2) hVar.a.getCurrentActivity();
        if (xf2Var == null || (lg2VarO = xf2Var.o()) == null) {
            return;
        }
        d74 d74Var = ((kg2) lg2VarO).o;
        d74Var.getClass();
        ((CopyOnWriteArrayList) d74Var.z).add(new ag2(lVar));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void initNativeSdk(ReadableMap readableMap, Promise promise) {
        WeakReference weakReference;
        h hVar = this.impl;
        b bVar = h.r;
        b bVar2 = h.q;
        ReactApplicationContext reactApplicationContext = hVar.a;
        if (reactApplicationContext != null) {
            bVar2.getClass();
            weakReference = new WeakReference(reactApplicationContext);
        } else {
            weakReference = null;
        }
        bVar2.y = weakReference;
        try {
            Context applicationContext = reactApplicationContext.getApplicationContext();
            if (applicationContext == null) {
                bVar.t(r5.ERROR, "ApplicationContext is null, using ReactApplicationContext fallback.", new Object[0]);
                applicationContext = reactApplicationContext;
            }
            c.b(applicationContext, readableMap, reactApplicationContext.getCurrentActivity(), new b2(1), bVar);
            try {
                RNSentryTurboModulePerfTracker.b(readableMap.hasKey("enableTurboModuleTracking") && readableMap.getType("enableTurboModuleTracking") == ReadableType.Boolean && readableMap.getBoolean("enableTurboModuleTracking"));
            } catch (Throwable th) {
                bVar.t(r5.WARNING, "Failed to toggle TurboModule perf tracking: " + th.getMessage(), new Object[0]);
            }
            promise.resolve(Boolean.TRUE);
        } catch (Throwable th2) {
            bVar.m(r5.ERROR, "Failed to initialize Sentry Android SDK", th2);
            promise.reject("SentryReactNative", th2.getMessage(), th2);
        }
    }

    public void invalidate() {
        File file;
        h hVar = this.impl;
        b bVar = h.r;
        if (hVar.h.getAndSet(false)) {
            io.sentry.android.core.u uVar = (io.sentry.android.core.u) hVar.g.getAndSet(null);
            try {
                HermesSamplingProfiler.disable();
                bVar.t(r5.INFO, "Stopped Hermes sampling profiler on React instance destroy.", new Object[0]);
            } catch (Throwable th) {
                bVar.t(r5.WARNING, "Failed to stop Hermes sampling profiler on teardown: " + th, new Object[0]);
            }
            if (uVar != null) {
                try {
                    py6 py6VarA = uVar.a(false, null);
                    if (py6VarA != null && (file = (File) py6VarA.A) != null) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th2) {
                    bVar.t(r5.WARNING, "AndroidProfiler cleanup failed during invalidate: " + th2, new Object[0]);
                }
            }
        }
        super.invalidate();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void pauseAppHangTracking() {
        this.impl.getClass();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void pauseReplay(Promise promise) {
        this.impl.getClass();
        try {
            r4.i().pause();
            promise.resolve(null);
        } catch (Throwable th) {
            h.r.m(r5.ERROR, "Failed to pause replay", th);
            promise.reject("SentryReactNative", th.getMessage(), th);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void popTimeToDisplayFor(String str, Promise promise) {
        this.impl.getClass();
        if (str != null) {
            promise.resolve((Double) q.a.remove(str));
        } else {
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void removeAttribute(String str) {
        this.impl.getClass();
        r4.b(null, new io.sentry.android.core.f(str, 2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void removeContext(String str) {
        this.impl.getClass();
        if (str == null) {
            h.r.t(r5.ERROR, "RNSentry.removeContext called with null key, can't remove context.", new Object[0]);
        } else {
            r4.b(null, new io.sentry.android.core.f(str, 1));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void removeListeners(double d) {
        this.impl.getClass();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void resumeAppHangTracking() {
        this.impl.getClass();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void resumeReplay(Promise promise) {
        this.impl.getClass();
        try {
            r4.i().B();
            promise.resolve(null);
        } catch (Throwable th) {
            h.r.m(r5.ERROR, "Failed to resume replay", th);
            promise.reject("SentryReactNative", th.getMessage(), th);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public boolean setActiveSpanId(String str) {
        this.impl.getClass();
        q.b = str;
        return true;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setAttribute(String str, String str2) {
        this.impl.getClass();
        r4.b(null, new g(str, 1, str2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setAttributes(ReadableMap readableMap) {
        this.impl.getClass();
        r4.b(null, new e(1, readableMap));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setContext(String str, ReadableMap readableMap) {
        this.impl.getClass();
        if (str == null) {
            h.r.t(r5.ERROR, "RNSentry.setContext called with null key, can't change context.", new Object[0]);
        } else {
            r4.b(null, new io.sentry.android.core.internal.gestures.d(readableMap, 3, str));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public boolean setCurrentScopePropagationContext(ReadableMap readableMap) {
        this.impl.getClass();
        if (readableMap == null || !readableMap.hasKey("traceId") || !readableMap.hasKey("spanId")) {
            return false;
        }
        String string = readableMap.getString("traceId");
        String string2 = readableMap.getString("spanId");
        if (string == null || string2 == null) {
            return false;
        }
        Double dValueOf = readableMap.hasKey("sampleRand") ? Double.valueOf(readableMap.getDouble("sampleRand")) : null;
        Boolean boolValueOf = readableMap.hasKey("sampled") ? Boolean.valueOf(readableMap.getBoolean("sampled")) : null;
        x3 x3Var = new x3(new w(string), new h7(), new h7(string2), io.sentry.util.c.h(null, null, null, dValueOf), (Boolean) null);
        x3Var.a = boolValueOf;
        r4.b(null, new z6(15, x3Var));
        return true;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setExtra(String str, String str2) {
        this.impl.getClass();
        if (str == null || str2 == null) {
            h.r.t(r5.ERROR, "RNSentry.setExtra called with null key or value, can't change extra.", new Object[0]);
        } else {
            r4.b(null, new g(str, 0, str2));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setTag(String str, String str2) {
        this.impl.getClass();
        r4.b(null, new g(str, 2, str2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setUser(ReadableMap readableMap, ReadableMap readableMap2) {
        this.impl.getClass();
        r4.b(null, new io.sentry.android.core.internal.gestures.d(readableMap, 2, readableMap2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public WritableMap startProfiling(boolean z) {
        h hVar = this.impl;
        AtomicBoolean atomicBoolean = hVar.h;
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        AtomicReference atomicReference = hVar.g;
        if (atomicReference.get() == null && z) {
            b bVar = h.r;
            ReactApplicationContext reactApplicationContext = hVar.a;
            if (hVar.l == null) {
                hVar.l = new j5();
            }
            if (hVar.k == null) {
                hVar.k = new File(reactApplicationContext.getCacheDir(), "sentry/react").getAbsolutePath();
            }
            File file = new File(hVar.k, "profiling_trace");
            file.mkdirs();
            String absolutePath = file.getAbsolutePath();
            s sVar = null;
            try {
                r6 r6VarL = r4.c().l();
                if (r6VarL instanceof SentryAndroidOptions) {
                    sVar = ((SentryAndroidOptions) r6VarL).getFrameMetricsCollector();
                }
            } catch (Throwable unused) {
            }
            if (sVar == null) {
                sVar = new s(reactApplicationContext, bVar, h.s);
            }
            atomicReference.set(new io.sentry.android.core.u(absolutePath, 9900, sVar, new f(hVar), bVar));
        }
        try {
            HermesSamplingProfiler.disable();
            HermesSamplingProfiler.enable();
            atomicBoolean.set(true);
            io.sentry.android.core.u uVar = (io.sentry.android.core.u) atomicReference.get();
            if (uVar != null) {
                uVar.c();
            }
            writableNativeMap.putBoolean("started", true);
        } catch (Throwable th) {
            if (atomicBoolean.getAndSet(false)) {
                try {
                    HermesSamplingProfiler.disable();
                } catch (Throwable unused2) {
                }
            }
            writableNativeMap.putBoolean("started", false);
            writableNativeMap.putString("error", th.toString());
        }
        return writableNativeMap;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void startReplay(Promise promise) {
        this.impl.getClass();
        try {
            r4.i().o0();
            promise.resolve(null);
        } catch (Throwable th) {
            h.r.m(r5.ERROR, "Failed to start replay", th);
            promise.reject("SentryReactNative", th.getMessage(), th);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void startReplayBuffering(Promise promise) {
        this.impl.getClass();
        try {
            r4.i().q0();
            promise.resolve(null);
        } catch (Throwable th) {
            h.r.m(r5.ERROR, "Failed to start replay buffering", th);
            promise.reject("SentryReactNative", th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01bb */
    /* JADX WARN: Code duplicated, block: B:74:0x01b5 */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x01bb, please report this as an issue */
    @Override // io.sentry.react.NativeRNSentrySpec
    public WritableMap stopProfiling() {
        boolean zDelete;
        h hVar = this.impl;
        hVar.getClass();
        b bVar = h.r;
        boolean zIsDebug = r4.c().l().isDebug();
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (!hVar.h.compareAndSet(true, false)) {
            writableNativeMap.putString("error", "Profiling not active");
            return writableNativeMap;
        }
        File fileCreateTempFile = null;
        io.sentry.android.core.u uVar = (io.sentry.android.core.u) hVar.g.getAndSet(null);
        try {
            py6 py6VarA = uVar != null ? uVar.a(false, null) : null;
            HermesSamplingProfiler.disable();
            fileCreateTempFile = File.createTempFile("sampling-profiler-trace", ".cpuprofile", hVar.a.getCacheDir());
            if (zIsDebug) {
                bVar.t(r5.INFO, "Profile saved to: " + fileCreateTempFile.getAbsolutePath(), new Object[0]);
            }
            HermesSamplingProfiler.dumpSampledTraceToFile(fileCreateTempFile.getPath());
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileCreateTempFile));
            try {
                StringBuilder sb = new StringBuilder();
                try {
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append('\n');
                        try {
                            writableNativeMap.putString("error", th.toString());
                            if (fileCreateTempFile != null) {
                                try {
                                    if (!zDelete) {
                                        bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                                    }
                                } catch (Throwable unused) {
                                    bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                                }
                            }
                            return writableNativeMap;
                        } finally {
                            if (fileCreateTempFile != null) {
                                try {
                                    if (!fileCreateTempFile.delete()) {
                                        bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                                    }
                                } catch (Throwable unused2) {
                                    bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                                }
                            }
                        }
                    }
                    if (!fileCreateTempFile.delete()) {
                        bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                        return writableNativeMap;
                    }
                } catch (Throwable unused3) {
                    bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                }
                String string = sb.toString();
                bufferedReader.close();
                writableNativeMap.putString("profile", string);
                if (py6VarA != null) {
                    Map map = (Map) py6VarA.B;
                    WritableNativeMap writableNativeMap2 = new WritableNativeMap();
                    writableNativeMap2.putString("sampled_profile", io.sentry.config.a.h(io.sentry.util.c.q(hVar.o, ((File) py6VarA.A).getPath())));
                    h.s.getClass();
                    writableNativeMap2.putInt("android_api_level", Build.VERSION.SDK_INT);
                    writableNativeMap2.putString("build_id", hVar.a());
                    if (map != null && !map.isEmpty()) {
                        WritableNativeMap writableNativeMap3 = new WritableNativeMap();
                        for (Map.Entry entry : map.entrySet()) {
                            WritableNativeMap writableNativeMap4 = new WritableNativeMap();
                            writableNativeMap4.putString("unit", ((io.sentry.profilemeasurements.a) entry.getValue()).y);
                            WritableNativeArray writableNativeArray = new WritableNativeArray();
                            if (((io.sentry.profilemeasurements.a) entry.getValue()).z != null) {
                                for (Iterator it = ((io.sentry.profilemeasurements.a) entry.getValue()).z.iterator(); it.hasNext(); it = it) {
                                    io.sentry.profilemeasurements.b bVar2 = (io.sentry.profilemeasurements.b) it.next();
                                    WritableNativeMap writableNativeMap5 = new WritableNativeMap();
                                    writableNativeMap5.putString("elapsed_since_start_ns", bVar2.z);
                                    writableNativeMap5.putDouble("value", bVar2.A);
                                    writableNativeArray.pushMap(writableNativeMap5);
                                }
                            }
                            writableNativeMap4.putArray("values", writableNativeArray);
                            writableNativeMap3.putMap((String) entry.getKey(), writableNativeMap4);
                        }
                        writableNativeMap2.putMap("measurements", writableNativeMap3);
                    }
                    writableNativeMap.putMap("androidProfile", writableNativeMap2);
                }
                return writableNativeMap;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            try {
                writableNativeMap.putString("error", th3.toString());
                if (fileCreateTempFile != null) {
                    try {
                        if (!zDelete) {
                            bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                        }
                    } catch (Throwable unused4) {
                        bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                    }
                }
            } finally {
                if (fileCreateTempFile != null) {
                    try {
                        if (!fileCreateTempFile.delete()) {
                            bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                        }
                    } catch (Throwable unused5) {
                        bVar.t(r5.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                    }
                }
            }
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void stopReplay(Promise promise) {
        this.impl.getClass();
        try {
            r4.i().stop();
            promise.resolve(null);
        } catch (Throwable th) {
            h.r.m(r5.ERROR, "Failed to stop replay", th);
            promise.reject("SentryReactNative", th.getMessage(), th);
        }
    }
}
