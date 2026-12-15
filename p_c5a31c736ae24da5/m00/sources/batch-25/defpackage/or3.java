package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class or3 extends InputStream {
    public final InputStream x;
    public final int y;

    public or3(InputStream inputStream, int i) {
        this.x = inputStream;
        this.y = i;
    }

    public final void e() {
        InputStream inputStream = this.x;
        if (inputStream instanceof j43) {
            j43 j43Var = (j43) inputStream;
            j43Var.C = true;
            j43Var.i();
        }
    }
}
