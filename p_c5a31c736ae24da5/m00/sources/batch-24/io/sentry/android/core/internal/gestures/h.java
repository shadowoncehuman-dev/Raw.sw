package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import io.github.expo.modules.v2.jsi.AttachedRuntime;
import io.sentry.ILogger;
import io.sentry.a2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.g1;
import io.sentry.i7;
import io.sentry.j7;
import io.sentry.l0;
import io.sentry.l4;
import io.sentry.n7;
import io.sentry.o7;
import io.sentry.protocol.h0;
import io.sentry.q1;
import io.sentry.r5;
import io.sentry.z6;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements GestureDetector.OnGestureListener {
    public io.sentry.internal.gestures.b A = null;
    public q1 B = null;
    public f C;
    public final g D;
    public final WeakReference x;
    public final g1 y;
    public final SentryAndroidOptions z;

    public h(Activity activity, l4 l4Var, SentryAndroidOptions sentryAndroidOptions) {
        f fVar = f.Unknown;
        this.C = fVar;
        g gVar = new g();
        gVar.a = fVar;
        gVar.c = 0.0f;
        gVar.d = 0.0f;
        this.D = gVar;
        this.x = new WeakReference(activity);
        this.y = l4Var;
        this.z = sentryAndroidOptions;
    }

    public final void a(io.sentry.internal.gestures.b bVar, f fVar, Map map, MotionEvent motionEvent) {
        String str;
        if (this.z.isEnableUserInteractionBreadcrumbs()) {
            int i = e.a[fVar.ordinal()];
            if (i == 1) {
                str = "click";
            } else if (i != 2) {
                str = i != 3 ? AttachedRuntime.DEFAULT_ENGINE_NAME : "swipe";
            } else {
                str = "scroll";
            }
            l0 l0Var = new l0();
            l0Var.d(motionEvent, "android:motionEvent");
            l0Var.d(bVar.a.get(), "android:view");
            String str2 = bVar.c;
            String str3 = bVar.b;
            io.sentry.g gVar = new io.sentry.g();
            gVar.B = "user";
            gVar.D = "ui.".concat(str);
            if (str2 != null) {
                gVar.d(str2, "view.id");
            }
            if (str3 != null) {
                gVar.d(str3, "view.class");
            }
            for (Map.Entry entry : map.entrySet()) {
                gVar.d(entry.getValue(), (String) entry.getKey());
            }
            gVar.F = r5.INFO;
            this.y.f(gVar, l0Var);
        }
    }

    public final View b(String str) {
        Activity activity = (Activity) this.x.get();
        SentryAndroidOptions sentryAndroidOptions = this.z;
        if (activity == null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, dr0.j("Activity is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, dr0.j("Window is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView != null) {
            return viewPeekDecorView;
        }
        sentryAndroidOptions.getLogger().t(r5.DEBUG, dr0.j("DecorView is null in ", str, ". No breadcrumb captured."), new Object[0]);
        return null;
    }

    public final void c(io.sentry.internal.gestures.b bVar, f fVar) {
        String str;
        int i = 0;
        boolean z = fVar == f.Click || !(fVar == this.C && bVar.equals(this.A));
        SentryAndroidOptions sentryAndroidOptions = this.z;
        boolean zIsTracingEnabled = sentryAndroidOptions.isTracingEnabled();
        g1 g1Var = this.y;
        if (!zIsTracingEnabled || !sentryAndroidOptions.isEnableUserInteractionTracing()) {
            if (z) {
                if (sentryAndroidOptions.isEnableAutoTraceIdGeneration()) {
                    g1Var.o(null, new a2(27));
                }
                this.A = bVar;
                this.C = fVar;
                return;
            }
            return;
        }
        Activity activity = (Activity) this.x.get();
        if (activity == null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
            return;
        }
        String str2 = bVar.c;
        if (str2 == null) {
            io.sentry.util.c.s(null, "UiElement.tag can't be null");
            str2 = null;
        }
        q1 q1Var = this.B;
        if (q1Var != null) {
            if (!z && !q1Var.f()) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, dr0.j("The view with id: ", str2, " already has an ongoing transaction assigned. Rescheduling finish"), new Object[0]);
                if (sentryAndroidOptions.getIdleTimeout() != null) {
                    this.B.q();
                    return;
                }
                return;
            }
            d(j7.OK);
        }
        q1[] q1VarArr = {null};
        g1Var.o(null, new z6(9, q1VarArr));
        if (q1VarArr[0] != null) {
            sentryAndroidOptions.getLogger().t(r5.DEBUG, "Transaction won't be created for view with id: %s since there's already a transaction bound to the Scope.", str2);
            return;
        }
        String str3 = activity.getClass().getSimpleName() + "." + str2;
        int i2 = e.a[fVar.ordinal()];
        if (i2 == 1) {
            str = "click";
        } else if (i2 != 2) {
            str = i2 != 3 ? AttachedRuntime.DEFAULT_ENGINE_NAME : "swipe";
        } else {
            str = "scroll";
        }
        String strConcat = "ui.action.".concat(str);
        o7 o7Var = new o7();
        o7Var.f = true;
        long deadlineTimeout = sentryAndroidOptions.getDeadlineTimeout();
        o7Var.h = deadlineTimeout <= 0 ? null : Long.valueOf(deadlineTimeout);
        o7Var.g = sentryAndroidOptions.getIdleTimeout();
        ((i7) o7Var).c = true;
        ((i7) o7Var).d = "auto.ui.gesture_listener." + bVar.d;
        q1 q1VarI = g1Var.i(new n7(str3, h0.COMPONENT, strConcat, null), o7Var);
        g1Var.o(null, new d(this, i, q1VarI));
        this.B = q1VarI;
        this.A = bVar;
        this.C = fVar;
    }

    public final void d(j7 j7Var) {
        q1 q1Var = this.B;
        if (q1Var != null) {
            j7 j7VarA = q1Var.a();
            q1 q1Var2 = this.B;
            if (j7VarA == null) {
                q1Var2.i(j7Var);
            } else {
                q1Var2.finish();
            }
        }
        this.y.o(null, new z6(8, this));
        this.B = null;
        if (this.A != null) {
            this.A = null;
        }
        this.C = f.Unknown;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        g gVar = this.D;
        gVar.b = null;
        gVar.a = f.Unknown;
        gVar.c = 0.0f;
        gVar.d = 0.0f;
        gVar.c = motionEvent.getX();
        gVar.d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.D.a = f.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        View viewB = b("onScroll");
        if (viewB != null && motionEvent != null) {
            g gVar = this.D;
            if (gVar.a == f.Unknown) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.SCROLLABLE;
                SentryAndroidOptions sentryAndroidOptions = this.z;
                io.sentry.internal.gestures.b bVarK = io.sentry.config.a.k(sentryAndroidOptions, viewB, x, y, aVar);
                if (bVarK == null) {
                    sentryAndroidOptions.getLogger().t(r5.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                    gVar.a = f.Scroll;
                    return false;
                }
                ILogger logger = sentryAndroidOptions.getLogger();
                r5 r5Var = r5.DEBUG;
                StringBuilder sb = new StringBuilder("Scroll target found: ");
                String str = bVarK.c;
                if (str == null) {
                    io.sentry.util.c.s(null, "UiElement.tag can't be null");
                    str = null;
                }
                sb.append(str);
                logger.t(r5Var, sb.toString(), new Object[0]);
                gVar.b = bVarK;
                gVar.a = f.Scroll;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View viewB = b("onSingleTapUp");
        if (viewB != null && motionEvent != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.CLICKABLE;
            SentryAndroidOptions sentryAndroidOptions = this.z;
            io.sentry.internal.gestures.b bVarK = io.sentry.config.a.k(sentryAndroidOptions, viewB, x, y, aVar);
            if (bVarK == null) {
                sentryAndroidOptions.getLogger().t(r5.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            f fVar = f.Click;
            a(bVarK, fVar, Collections.EMPTY_MAP, motionEvent);
            c(bVarK, fVar);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
