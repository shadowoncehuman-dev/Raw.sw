package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a17 extends ByteArrayOutputStream {
    public final /* synthetic */ b17 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a17(b17 b17Var, int i) {
        super(i);
        this.x = b17Var;
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0) {
            int i2 = i - 1;
            if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                i = i2;
            }
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, this.x.y.name());
        } catch (UnsupportedEncodingException e) {
            p70.g(e);
            return null;
        }
    }
}
