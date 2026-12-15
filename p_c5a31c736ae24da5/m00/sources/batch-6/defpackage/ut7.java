package defpackage;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ut7 extends GLSurfaceView implements wt7 {
    public static final /* synthetic */ int y = 0;
    public final tt7 x;

    public ut7(Context context) {
        super(context, null);
        tt7 tt7Var = new tt7(this);
        this.x = tt7Var;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(tt7Var);
        setRenderMode(0);
    }

    public void setOutputBuffer(vt7 vt7Var) {
        tt7 tt7Var = this.x;
        if (tt7Var.C.getAndSet(vt7Var) == null) {
            tt7Var.x.requestRender();
        } else {
            q80.b();
        }
    }

    @Deprecated
    public wt7 getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
