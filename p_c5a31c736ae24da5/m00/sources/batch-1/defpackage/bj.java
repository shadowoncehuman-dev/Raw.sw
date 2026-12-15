package defpackage;

import android.os.SystemClock;
import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bj implements ReactMarker.MarkerListener {
    public final /* synthetic */ int a;

    public /* synthetic */ bj(int i) {
        this.a = i;
    }

    @Override // com.facebook.react.bridge.ReactMarker.MarkerListener
    public final void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i) {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                reactMarkerConstants.getClass();
                int i2 = cj.a[reactMarkerConstants.ordinal()];
                if (i2 == 1) {
                    db7 db7Var = eb7.a;
                    dj.e = Long.valueOf(SystemClock.uptimeMillis());
                } else if (i2 == 2 && dj.i == iz6.x) {
                    Long l = dj.e;
                    if (l != null) {
                        dj djVar = dj.a;
                        ej ejVar = ej.E;
                        db7 db7Var2 = eb7.a;
                        dj.b(ejVar, SystemClock.uptimeMillis() - l.longValue(), 12);
                    } else {
                        Log.w("ExpoAppMetrics", "Received RUN_JS_BUNDLE_END, when bundleLoadStartTime is null ");
                    }
                }
                break;
            default:
                reactMarkerConstants.getClass();
                if (reactMarkerConstants == ReactMarkerConstants.CONTENT_APPEARED && !wu6.b) {
                    wu6.a = false;
                    break;
                }
                break;
        }
    }
}
