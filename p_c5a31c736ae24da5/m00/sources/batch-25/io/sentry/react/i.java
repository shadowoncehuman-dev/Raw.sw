package io.sentry.react;

import android.app.Activity;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import io.sentry.android.core.e2;
import io.sentry.android.core.o0;
import io.sentry.android.core.t0;
import io.sentry.p4;
import io.sentry.r5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends View {
    public static final t0 E = new t0("RNSentryOnDrawReporterView");
    public boolean A;
    public boolean B;
    public boolean C;
    public String D;
    public final ReactApplicationContext x;
    public final e2 y;
    public final o0 z;

    public i(ReactApplicationContext reactApplicationContext, o0 o0Var) {
        super(reactApplicationContext);
        this.y = new e2();
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = null;
        this.x = reactApplicationContext;
        this.z = o0Var;
    }

    public final void a() {
        if (this.D == null) {
            return;
        }
        boolean z = this.C;
        t0 t0Var = E;
        if (z) {
            t0Var.t(r5.DEBUG, "[TimeToDisplay] Already recorded time to display for spanId: " + this.D, new Object[0]);
            return;
        }
        if (this.A) {
            t0Var.t(r5.DEBUG, "[TimeToDisplay] Register initial display event emitter.", new Object[0]);
        } else {
            if (!this.B) {
                t0Var.t(r5.DEBUG, "[TimeToDisplay] Not ready, missing displayType prop.", new Object[0]);
                return;
            }
            t0Var.t(r5.DEBUG, "[TimeToDisplay] Register full display event emitter.", new Object[0]);
        }
        o0 o0Var = this.z;
        if (o0Var == null) {
            t0Var.t(r5.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, buildInfo is null.", new Object[0]);
            return;
        }
        ReactApplicationContext reactApplicationContext = this.x;
        if (reactApplicationContext == null) {
            t0Var.t(r5.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, reactContext is null.", new Object[0]);
            return;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            t0Var.t(r5.DEBUG, "[RNSentryActivityUtils] Given ReactApplicationContext has no activity attached, using CurrentActivityHolder as a fallback.", new Object[0]);
            currentActivity = t0.y.a();
        }
        if (currentActivity == null) {
            t0Var.t(r5.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, activity is null.", new Object[0]);
        } else {
            this.C = true;
            io.sentry.android.core.internal.util.k.a(currentActivity, new p4(21, this), o0Var);
        }
    }

    public void setFullDisplay(boolean z) {
        if (z != this.B) {
            this.B = z;
            a();
        }
    }

    public void setInitialDisplay(boolean z) {
        if (z != this.A) {
            this.A = z;
            a();
        }
    }

    public void setParentSpanId(String str) {
        if (Objects.equals(str, this.D)) {
            return;
        }
        this.D = str;
        this.C = false;
        a();
    }
}
