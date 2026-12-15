package defpackage;

import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m22 extends if2 {
    public final Function1 x;
    public boolean y;

    public m22(um umVar, Function1 function1) {
        super(umVar);
        this.x = function1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.y) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.y = true;
            this.x.invoke(e);
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.y) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.y = true;
            this.x.invoke(e);
        }
    }

    public final void write(v50 v50Var, long j) {
        v50Var.getClass();
        if (this.y) {
            v50Var.skip(j);
            return;
        }
        try {
            super.write(v50Var, j);
        } catch (IOException e) {
            this.y = true;
            this.x.invoke(e);
        }
    }
}
