package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class w64 {
    public boolean c;
    public j9 e;
    public final Object a = new Object();
    public final v64 b = new v64(this);
    public WeakReference d = new WeakReference(null);

    public final void a(y64 y64Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            f55 f55Var = y64Var.g;
            long j = f55Var == null ? 0L : f55Var.B;
            boolean z = f55Var != null && f55Var.x == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z && z3) {
                h();
            } else {
                if (z || !z2) {
                    return;
                }
                i();
            }
        }
    }

    public boolean g(Intent intent) {
        y64 y64Var;
        j9 j9Var;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.a) {
                y64Var = (y64) this.d.get();
                j9Var = this.e;
            }
            if (y64Var != null && j9Var != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                y74 y74VarB = y64Var.b();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    a(y64Var, j9Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    a(y64Var, j9Var);
                    return true;
                }
                if (!this.c) {
                    this.c = true;
                    j9Var.sendMessageDelayed(j9Var.obtainMessage(1, y74VarB), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                j9Var.removeMessages(1);
                this.c = false;
                f55 f55Var = y64Var.g;
                if (((f55Var == null ? 0L : f55Var.B) & 32) != 0) {
                    y();
                }
                return true;
            }
        }
        return false;
    }

    public void B() {
    }

    public void f() {
    }

    public void h() {
    }

    public void i() {
    }

    public void m() {
    }

    public void r() {
    }

    public void y() {
    }

    public void z() {
    }

    public void A(long j) {
    }

    public void b(g54 g54Var) {
    }

    public void q(g54 g54Var) {
    }

    public void s(long j) {
    }

    public void t(float f) {
    }

    public void u(tl5 tl5Var) {
    }

    public void v(tl5 tl5Var) {
    }

    public void w(int i) {
    }

    public void x(int i) {
    }

    public void c(g54 g54Var, int i) {
    }

    public void e(String str, Bundle bundle) {
    }

    public void j(String str, Bundle bundle) {
    }

    public void k(String str, Bundle bundle) {
    }

    public void l(Uri uri, Bundle bundle) {
    }

    public void n(String str, Bundle bundle) {
    }

    public void o(String str, Bundle bundle) {
    }

    public void p(Uri uri, Bundle bundle) {
    }

    public void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}
