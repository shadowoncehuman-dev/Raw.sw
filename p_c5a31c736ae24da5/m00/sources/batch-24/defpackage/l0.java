package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class l0 implements y {
    public static l0 k(byte[] bArr) throws IOException {
        d0 d0Var = new d0(new ByteArrayInputStream(bArr), bArr.length, false);
        try {
            l0 l0VarB = d0Var.B();
            if (d0Var.available() == 0) {
                return l0VarB;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            c82.l("cannot recognise object in stream");
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && g(((y) obj).b());
    }

    public abstract boolean g(l0 l0Var);

    public abstract void h(no2 no2Var, boolean z);

    public abstract int hashCode();

    public abstract boolean i();

    public abstract int j(boolean z);

    public final byte[] l() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b().h(new no2(byteArrayOutputStream), true);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.y
    public final l0 b() {
        return this;
    }

    public l0 m() {
        return this;
    }

    public l0 n() {
        return this;
    }
}
