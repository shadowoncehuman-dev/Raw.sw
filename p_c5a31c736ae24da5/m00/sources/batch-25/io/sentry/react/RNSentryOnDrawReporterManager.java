package io.sentry.react;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.SimpleViewManager;
import io.sentry.android.core.o0;
import io.sentry.android.core.t0;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class RNSentryOnDrawReporterManager extends SimpleViewManager<i> {
    public static final String REACT_CLASS = "RNSentryOnDrawReporter";
    public static final String TTFD_PREFIX = "ttfd-";
    public static final String TTID_PREFIX = "ttid-";
    private final ReactApplicationContext mCallerContext;

    public RNSentryOnDrawReporterManager(ReactApplicationContext reactApplicationContext) {
        this.mCallerContext = reactApplicationContext;
    }

    public i createViewInstance(z97 z97Var) {
        return new i(this.mCallerContext, new o0(new t0(1)));
    }

    public String getName() {
        return REACT_CLASS;
    }

    @ls5(defaultBoolean = false, name = "fullDisplay")
    public void setFullDisplay(i iVar, boolean z) {
        iVar.setFullDisplay(z);
    }

    @ls5(defaultBoolean = false, name = "initialDisplay")
    public void setInitialDisplay(i iVar, boolean z) {
        iVar.setInitialDisplay(z);
    }

    @ls5(name = "parentSpanId")
    public void setParentSpanId(i iVar, String str) {
        iVar.setParentSpanId(str);
    }
}
