package defpackage;

import java.io.Closeable;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class oc4 implements Closeable {
    public final Object A;
    public final Closeable B;
    public final /* synthetic */ int x;
    public final boolean y;
    public final v50 z;

    public oc4(int i, boolean z) {
        this.x = i;
        switch (i) {
            case 1:
                this.y = z;
                v50 v50Var = new v50();
                this.z = v50Var;
                Inflater inflater = new Inflater(true);
                this.A = inflater;
                this.B = new r43(new mv5(v50Var), inflater);
                break;
            default:
                this.y = z;
                v50 v50Var2 = new v50();
                this.z = v50Var2;
                Deflater deflater = new Deflater(-1, true);
                this.A = deflater;
                this.B = new uc1(v50Var2, deflater);
                break;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.x) {
            case 0:
                ((uc1) this.B).close();
                break;
            default:
                ((r43) this.B).close();
                break;
        }
    }
}
