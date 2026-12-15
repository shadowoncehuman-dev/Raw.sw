package defpackage;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jn5 {
    public static jn5 f;
    public no2 a;
    public final ArrayDeque[] b;
    public int c;
    public boolean d;
    public final ec e;

    public jn5(mg0 mg0Var) {
        int iA = in5.D.a();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[iA];
        for (int i = 0; i < iA; i++) {
            arrayDequeArr[i] = new ArrayDeque();
        }
        this.b = arrayDequeArr;
        this.e = new ec(3, this);
        UiThreadUtil.runOnUiThread(new hn5(this, mg0Var));
    }

    public final void a() {
        sn2.a(this.c >= 0);
        if (this.c == 0 && this.d) {
            no2 no2Var = this.a;
            if (no2Var != null) {
                ec ecVar = this.e;
                ecVar.getClass();
                ((Choreographer) no2Var.x).removeFrameCallback(ecVar);
            }
            this.d = false;
        }
    }

    public final void b(in5 in5Var, Choreographer.FrameCallback frameCallback) {
        frameCallback.getClass();
        synchronized (this.b) {
            this.b[in5Var.x].addLast(frameCallback);
            boolean z = true;
            int i = this.c + 1;
            this.c = i;
            if (i <= 0) {
                z = false;
            }
            sn2.a(z);
            c();
        }
    }

    public final void c() {
        if (this.d) {
            return;
        }
        no2 no2Var = this.a;
        if (no2Var == null) {
            UiThreadUtil.runOnUiThread(new hn5(this));
            return;
        }
        ec ecVar = this.e;
        ecVar.getClass();
        ((Choreographer) no2Var.x).postFrameCallback(ecVar);
        this.d = true;
    }

    public final void d(in5 in5Var, Choreographer.FrameCallback frameCallback) {
        synchronized (this.b) {
            try {
                if (this.b[in5Var.x].removeFirstOccurrence(frameCallback)) {
                    this.c--;
                    a();
                } else {
                    g12.g("ReactNative", "Tried to remove non-existent frame callback");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
