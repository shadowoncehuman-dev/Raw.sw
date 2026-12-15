package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.Window;
import io.sentry.r5;
import io.sentry.r6;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends k {
    public final c A;
    public final r6 B;
    public final io.sentry.hints.j C;
    public volatile boolean D;
    public final Window.Callback y;
    public final h z;

    public i(Window.Callback callback, Activity activity, h hVar, r6 r6Var) {
        c cVar = new c(activity, hVar);
        io.sentry.hints.j jVar = new io.sentry.hints.j();
        super(callback);
        this.y = callback;
        this.z = hVar;
        this.B = r6Var;
        this.A = cVar;
        this.C = jVar;
    }

    public final void a(MotionEvent motionEvent) {
        String str;
        if (this.D) {
            return;
        }
        c cVar = this.A;
        int i = cVar.c;
        h hVar = cVar.a;
        io.sentry.util.a aVar = cVar.m;
        aVar.e();
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (cVar.l == null) {
                cVar.l = VelocityTracker.obtain();
            }
            cVar.l.addMovement(motionEvent);
            if (actionMasked == 0) {
                cVar.g = motionEvent.getX();
                float y = motionEvent.getY();
                cVar.h = y;
                cVar.i = cVar.g;
                cVar.j = y;
                cVar.e = true;
                cVar.f = false;
                MotionEvent motionEvent2 = cVar.k;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                cVar.k = MotionEvent.obtain(motionEvent);
                hVar.onDown(motionEvent);
            } else if (actionMasked != 1) {
                if (actionMasked == 2) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    float f = x - cVar.g;
                    float f2 = y2 - cVar.h;
                    if ((f2 * f2) + (f * f) > cVar.b) {
                        hVar.onScroll(cVar.k, motionEvent, cVar.i - x, cVar.j - y2);
                        cVar.e = false;
                        cVar.i = x;
                        cVar.j = y2;
                    }
                } else if (actionMasked == 3) {
                    cVar.a();
                } else if (actionMasked == 5) {
                    cVar.e = false;
                    cVar.f = true;
                }
            } else if (cVar.f) {
                cVar.a();
            } else {
                if (cVar.e) {
                    hVar.onSingleTapUp(motionEvent);
                } else {
                    int pointerId = motionEvent.getPointerId(0);
                    cVar.l.computeCurrentVelocity(1000, cVar.d);
                    float xVelocity = cVar.l.getXVelocity(pointerId);
                    float yVelocity = cVar.l.getYVelocity(pointerId);
                    float f3 = i;
                    if (Math.abs(xVelocity) > f3 || Math.abs(yVelocity) > f3) {
                        hVar.onFling(cVar.k, motionEvent, xVelocity, yVelocity);
                    }
                }
                cVar.a();
            }
            aVar.close();
            if (motionEvent.getActionMasked() == 1) {
                h hVar2 = this.z;
                View viewB = hVar2.b("onUp");
                g gVar = hVar2.D;
                io.sentry.internal.gestures.b bVar = gVar.b;
                if (viewB == null || bVar == null) {
                    return;
                }
                f fVar = gVar.a;
                f fVar2 = f.Unknown;
                if (fVar == fVar2) {
                    hVar2.z.getLogger().t(r5.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
                    return;
                }
                float x2 = motionEvent.getX() - gVar.c;
                float y3 = motionEvent.getY() - gVar.d;
                if (Math.abs(x2) > Math.abs(y3)) {
                    str = x2 > 0.0f ? "right" : "left";
                } else {
                    str = y3 > 0.0f ? "down" : "up";
                }
                hVar2.a(bVar, gVar.a, Collections.singletonMap("direction", str), motionEvent);
                hVar2.c(bVar, gVar.a);
                gVar.b = null;
                gVar.a = fVar2;
                gVar.c = 0.0f;
                gVar.d = 0.0f;
            }
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.internal.gestures.k, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            this.C.getClass();
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            try {
                a(motionEventObtain);
            } catch (Throwable th) {
                r6 r6Var = this.B;
                if (r6Var != null) {
                    try {
                        r6Var.getLogger().m(r5.ERROR, "Error dispatching touch event", th);
                    } finally {
                        motionEventObtain.recycle();
                    }
                }
            }
        }
        return this.x.dispatchTouchEvent(motionEvent);
    }
}
