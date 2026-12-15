package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class r71 extends zw {
    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        g12.u("CloseableImage", "finalize: %s %x still open.", new Object[]{getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this))});
        try {
            close();
        } finally {
            super.finalize();
        }
    }
}
