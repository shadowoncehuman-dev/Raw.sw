package defpackage;

import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ot2 implements pd7 {
    public static final ue2 f;
    public static final ue2 g;
    public final pd7 a;
    public final ue2 b;
    public ue2 c;
    public byte[] d;
    public int e;

    static {
        te2 te2Var = new te2();
        te2Var.m = je4.p("application/id3");
        f = new ue2(te2Var);
        te2 te2Var2 = new te2();
        te2Var2.m = je4.p("application/x-emsg");
        g = new ue2(te2Var2);
    }

    public ot2(pd7 pd7Var, int i) {
        this.a = pd7Var;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                p70.s(pa3.g(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    public final void a(long j, int i, int i2, int i3, od7 od7Var) {
        this.c.getClass();
        int i4 = this.e - i3;
        y05 y05Var = new y05(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.n;
        ue2 ue2Var = this.b;
        String str2 = ue2Var.n;
        String str3 = ue2Var.n;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.n)) {
                q40.I("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.n);
                return;
            }
            ev1 ev1VarJ = ci.J(y05Var);
            ue2 ue2VarA = ev1VarJ.a();
            if (ue2VarA == null || !Objects.equals(str3, ue2VarA.n)) {
                q40.I("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + ev1VarJ.a());
                return;
            }
            byte[] bArrC = ev1VarJ.c();
            bArrC.getClass();
            y05Var = new y05(bArrC);
        }
        int iA = y05Var.a();
        pd7 pd7Var = this.a;
        pd7Var.e(iA, y05Var);
        pd7Var.a(j, i, iA, 0, od7Var);
    }

    public final void b(y05 y05Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            this.d = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        y05Var.k(this.d, this.e, i);
        this.e += i;
    }

    public final int c(o21 o21Var, int i, boolean z) throws EOFException {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            this.d = Arrays.copyOf(bArr, (i2 / 2) + i2);
        }
        int i3 = o21Var.read(this.d, this.e, i);
        if (i3 != -1) {
            this.e += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        p70.p();
        return 0;
    }

    public final void g(ue2 ue2Var) {
        this.c = ue2Var;
        this.a.g(this.b);
    }
}
