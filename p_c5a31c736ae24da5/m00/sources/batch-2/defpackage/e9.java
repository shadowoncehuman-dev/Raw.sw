package defpackage;

import android.os.Handler;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import expo.modules.image.ExpoImageViewWrapper;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class e9 implements Runnable {
    public final /* synthetic */ int x;

    public /* synthetic */ e9(int i) {
        this.x = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap = yb.d;
                float andSet = yb.a.getAndSet(0);
                float andSet2 = yb.b.getAndSet(0);
                float andSet3 = yb.c.getAndSet(0);
                float f = andSet + andSet2 + andSet3;
                if (f > 0.0f) {
                    float f2 = andSet / f;
                    float f3 = andSet3 / f;
                    if (andSet2 / f > 0.25f || f3 > 0.1f) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            yb.a((vh2) entry.getKey(), -((Number) entry.getValue()).intValue());
                        }
                    } else if (f2 > 0.98f) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            yb.a((vh2) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                        }
                    }
                    concurrentHashMap.clear();
                }
                ((Handler) yb.e.getValue()).postDelayed(yb.f, 2000L);
                return;
            case 2:
                long jCurrentTimeMillis = System.currentTimeMillis() - 10000;
                ConcurrentHashMap concurrentHashMap2 = th2.f;
                Date date = new Date(jCurrentTimeMillis);
                ConcurrentHashMap concurrentHashMap3 = th2.f;
                synchronized (concurrentHashMap3) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry3 : concurrentHashMap3.entrySet()) {
                            if (((kn7) entry3.getValue()).b.compareTo(date) < 0) {
                                linkedHashMap.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                            ((kn7) entry4.getValue()).a.a();
                            th2.f.remove(entry4.getKey());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                ((Handler) yb.e.getValue()).postDelayed(yb.g, 10000L);
                return;
            case 3:
                throw null;
            case 4:
                ExpoImageViewWrapper.releaseRunnable$lambda$19();
                return;
            case 5:
                Set set = ExpoImageViewWrapper.liveWrappers;
                set.getClass();
                Iterator it = gl0.b1(set).iterator();
                while (it.hasNext()) {
                    ((ExpoImageViewWrapper) it.next()).restoreAfterMemoryRelease$expo_image_release();
                }
                return;
            case 6:
                return;
            case 7:
                throw null;
            case 8:
                return;
            default:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
                return;
        }
    }

    public /* synthetic */ e9(int i, Object obj) {
        this.x = i;
    }

    private final void a() {
    }
}
