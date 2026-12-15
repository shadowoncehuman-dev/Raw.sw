package defpackage;

import java.io.Closeable;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m11 implements Closeable {
    public j18 A;
    public Provider B;
    public Provider C;
    public Provider D;
    public Provider x;
    public rr5 y;
    public Provider z;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((b86) this.C.get()).close();
    }
}
