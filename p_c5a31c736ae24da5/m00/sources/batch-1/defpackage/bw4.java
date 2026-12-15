package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bw4 extends dx {
    public final yv4 B;
    public final d68 C;
    public final String D;
    public final d68 E;
    public f31 F;
    public m46 G;
    public InputStream H;
    public boolean I;
    public long J;
    public long K;

    static {
        z54.a("media3.datasource.okhttp");
    }

    public bw4(yv4 yv4Var, String str, d68 d68Var) {
        super(true);
        yv4Var.getClass();
        this.B = yv4Var;
        this.D = str;
        this.E = d68Var;
        this.C = new d68(16);
    }

    @Override // defpackage.w21
    public final Uri b() {
        m46 m46Var = this.G;
        if (m46Var != null) {
            return Uri.parse(((jv2) m46Var.x.y).i);
        }
        f31 f31Var = this.F;
        if (f31Var != null) {
            return f31Var.a;
        }
        return null;
    }

    @Override // defpackage.w21
    public final void close() {
        if (this.I) {
            this.I = false;
            c();
            l();
        }
        this.G = null;
        this.F = null;
    }

    @Override // defpackage.w21
    public final long e(f31 f31Var) throws yu2 {
        jv2 jv2VarB;
        this.F = f31Var;
        this.K = 0L;
        this.J = 0L;
        g();
        long j = f31Var.f;
        int i = f31Var.c;
        long j2 = f31Var.g;
        String string = f31Var.a.toString();
        string.getClass();
        try {
            iv2 iv2Var = new iv2(0);
            iv2Var.g(null, string);
            jv2VarB = iv2Var.b();
        } catch (IllegalArgumentException unused) {
            jv2VarB = null;
        }
        if (jv2VarB == null) {
            throw new yu2("Malformed URL", 1004);
        }
        nc1 nc1Var = new nc1(5);
        nc1Var.y = jv2VarB;
        HashMap map = new HashMap();
        d68 d68Var = this.E;
        if (d68Var != null) {
            map.putAll(d68Var.u());
        }
        map.putAll(this.C.u());
        map.putAll(f31Var.e);
        for (Map.Entry entry : map.entrySet()) {
            nc1Var.l((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = ov2.a(j, j2);
        if (strA != null) {
            nc1Var.a("Range", strA);
        }
        String str = this.D;
        if (str != null) {
            nc1Var.a("User-Agent", str);
        }
        if ((f31Var.i & 1) != 1) {
            nc1Var.a("Accept-Encoding", "identity");
        }
        byte[] bArr = f31Var.d;
        nc1Var.m(f31.b(i), bArr != null ? k26.create(bArr) : i == 2 ? k26.create(sq7.b) : null);
        sa6 sa6VarC = nc1Var.c();
        yv4 yv4Var = this.B;
        yv4Var.getClass();
        qv5 qv5Var = new qv5(yv4Var, sa6VarC, false);
        try {
            nl6 nl6Var = new nl6();
            qv5Var.d(new pm4(23, nl6Var));
            try {
                m46 m46Var = (m46) nl6Var.get();
                this.G = m46Var;
                o46 o46Var = m46Var.D;
                o46Var.getClass();
                this.H = o46Var.e();
                int i2 = m46Var.A;
                if (m46Var.i()) {
                    o46Var.w();
                    long j3 = (i2 != 200 || j == 0) ? 0L : j;
                    if (j2 != -1) {
                        this.J = j2;
                    } else {
                        long jQ = o46Var.q();
                        this.J = jQ != -1 ? jQ - j3 : -1L;
                    }
                    this.I = true;
                    j(f31Var);
                    try {
                        m(j3);
                        return this.J;
                    } catch (yu2 e) {
                        l();
                        throw e;
                    }
                }
                if (i2 == 416 && j == ov2.b(m46Var.C.a("Content-Range"))) {
                    this.I = true;
                    j(f31Var);
                    if (j2 != -1) {
                        return j2;
                    }
                    return 0L;
                }
                try {
                    InputStream inputStream = this.H;
                    inputStream.getClass();
                    p80.b(inputStream);
                } catch (IOException unused2) {
                    String str2 = sq7.a;
                }
                TreeMap treeMapD = m46Var.C.d();
                l();
                throw new av2(i2, i2 == 416 ? new z21(2008) : null, treeMapD);
            } catch (InterruptedException unused3) {
                qv5Var.cancel();
                throw new InterruptedIOException();
            } catch (ExecutionException e2) {
                throw new IOException(e2);
            }
        } catch (IOException e3) {
            throw yu2.a(1, e3);
        }
    }

    public final void l() {
        m46 m46Var = this.G;
        if (m46Var != null) {
            o46 o46Var = m46Var.D;
            o46Var.getClass();
            o46Var.close();
        }
        this.H = null;
    }

    public final void m(long j) throws yu2 {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            try {
                int iMin = (int) Math.min(j, 4096L);
                InputStream inputStream = this.H;
                String str = sq7.a;
                int i = inputStream.read(bArr, 0, iMin);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i == -1) {
                    throw new yu2(2008);
                }
                j -= (long) i;
                a(i);
            } catch (IOException e) {
                if (!(e instanceof yu2)) {
                    throw new yu2(2000);
                }
                throw ((yu2) e);
            }
        }
    }

    @Override // defpackage.w21
    public final Map q() {
        m46 m46Var = this.G;
        return m46Var == null ? Collections.EMPTY_MAP : m46Var.C.d();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 */
    @Override // defpackage.o21
    public final int read(byte[] bArr, int i, int i2) throws yu2 {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.J;
            if (j != -1) {
                long j2 = j - this.K;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.H;
                    String str = sq7.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.K += (long) i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.H;
                String str2 = sq7.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                    this.K += (long) i3;
                    a(i3);
                    return i3;
                }
            }
            return -1;
        } catch (IOException e) {
            String str3 = sq7.a;
            throw yu2.a(2, e);
        }
    }
}
