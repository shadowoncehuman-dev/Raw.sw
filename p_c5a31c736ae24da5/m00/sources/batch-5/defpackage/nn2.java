package defpackage;

import java.nio.IntBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nn2 implements w68 {
    public IntBuffer x;

    public nn2() {
        a(10240);
    }

    public final void a(int i) {
        IntBuffer intBuffer = this.x;
        if (intBuffer == null || i > intBuffer.capacity()) {
            this.x = IntBuffer.allocate(i);
        }
        this.x.clear();
        this.x.limit(i);
        this.x.position(0);
    }
}
