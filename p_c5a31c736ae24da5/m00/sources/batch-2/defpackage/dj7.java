package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dj7 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final r57 b;
    public volatile int c = 0;

    public dj7(r57 r57Var, int i) {
        this.b = r57Var;
        this.a = i;
    }

    public final int a(int i) {
        pd4 pd4VarB = b();
        int iA = pd4VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ((j14) pd4VarB).A;
        int i2 = iA + ((j14) pd4VarB).x;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final pd4 b() {
        ThreadLocal threadLocal = d;
        pd4 pd4Var = (pd4) threadLocal.get();
        if (pd4Var == null) {
            pd4Var = new pd4();
            threadLocal.set(pd4Var);
        }
        qd4 qd4Var = (qd4) this.b.y;
        int iA = qd4Var.a(6);
        if (iA != 0) {
            int i = iA + ((j14) qd4Var).x;
            int i2 = (this.a * 4) + ((ByteBuffer) ((j14) qd4Var).A).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) ((j14) qd4Var).A).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) ((j14) qd4Var).A;
            ((j14) pd4Var).A = byteBuffer;
            if (byteBuffer != null) {
                ((j14) pd4Var).x = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ((j14) pd4Var).y = i4;
                ((j14) pd4Var).z = ((ByteBuffer) ((j14) pd4Var).A).getShort(i4);
                return pd4Var;
            }
            ((j14) pd4Var).x = 0;
            ((j14) pd4Var).y = 0;
            ((j14) pd4Var).z = 0;
        }
        return pd4Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        pd4 pd4VarB = b();
        int iA = pd4VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) ((j14) pd4VarB).A).getInt(iA + ((j14) pd4VarB).x) : 0));
        sb.append(", codepoints:");
        pd4 pd4VarB2 = b();
        int iA2 = pd4VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + ((j14) pd4VarB2).x;
            i = ((ByteBuffer) ((j14) pd4VarB2).A).getInt(((ByteBuffer) ((j14) pd4VarB2).A).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
