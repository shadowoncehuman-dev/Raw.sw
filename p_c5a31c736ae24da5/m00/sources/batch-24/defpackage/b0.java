package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b0 extends IOException {
    public final RuntimeException x;

    public b0(RuntimeException runtimeException, String str) {
        super(str);
        this.x = runtimeException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.x;
    }
}
