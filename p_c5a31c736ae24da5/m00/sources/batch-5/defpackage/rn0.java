package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rn0 implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final /* synthetic */ xf2 A;
    public final long x = SystemClock.uptimeMillis() + 10000;
    public Runnable y;
    public boolean z;

    public rn0(xf2 xf2Var) {
        this.A = xf2Var;
    }

    public final void a(View view) {
        if (this.z) {
            return;
        }
        this.z = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.y = runnable;
        View decorView = this.A.getWindow().getDecorView();
        decorView.getClass();
        if (!this.z) {
            decorView.postOnAnimation(new ta(9, this));
        } else if (t73.d(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.y;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.x) {
                this.z = false;
                this.A.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.y = null;
        oj2 oj2Var = (oj2) ((un0) this.A).D.getValue();
        synchronized (oj2Var.b) {
            z = oj2Var.c;
        }
        if (z) {
            this.z = false;
            this.A.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
