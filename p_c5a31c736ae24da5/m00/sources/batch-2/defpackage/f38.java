package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class f38 {
    public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
    public static final int DISPATCH_MODE_STOP = 0;
    h48 mDispachedInsets;
    private final int mDispatchMode;

    public f38(int i) {
        this.mDispatchMode = i;
    }

    public final int getDispatchMode() {
        return this.mDispatchMode;
    }

    public abstract void onEnd(m38 m38Var);

    public abstract h48 onProgress(h48 h48Var, List list);

    public void onPrepare(m38 m38Var) {
    }

    public e38 onStart(m38 m38Var, e38 e38Var) {
        return e38Var;
    }
}
