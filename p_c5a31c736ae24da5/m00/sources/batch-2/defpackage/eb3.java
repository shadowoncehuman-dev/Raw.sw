package defpackage;

import android.view.Choreographer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.core.JavaTimerManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eb3 implements Choreographer.FrameCallback {
    public WritableArray x;
    public final /* synthetic */ JavaTimerManager y;

    public eb3(JavaTimerManager javaTimerManager) {
        this.y = javaTimerManager;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        db3 db3Var;
        if (!this.y.E.get() || this.y.F.get()) {
            long j2 = j / 1000000;
            JavaTimerManager javaTimerManager = this.y;
            synchronized (javaTimerManager.B) {
                while (!javaTimerManager.M.isEmpty()) {
                    try {
                        Object objPeek = javaTimerManager.M.peek();
                        objPeek.getClass();
                        if (((db3) objPeek).b >= j2 || (db3Var = (db3) javaTimerManager.M.poll()) == null) {
                            break;
                            break;
                        }
                        if (this.x == null) {
                            this.x = Arguments.createArray();
                        }
                        WritableArray writableArray = this.x;
                        if (writableArray != null) {
                            writableArray.pushInt(db3Var.a);
                        }
                        if (db3Var.d) {
                            db3Var.b = ((long) db3Var.c) + j2;
                            javaTimerManager.M.add(db3Var);
                        } else {
                            javaTimerManager.D.remove(db3Var.a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            WritableArray writableArray2 = this.x;
            if (writableArray2 != null) {
                this.y.y.callTimers(writableArray2);
                this.x = null;
            }
            this.y.z.b(in5.A, this);
        }
    }
}
