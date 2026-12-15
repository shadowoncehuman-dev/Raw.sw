package defpackage;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class na1 {
    public static final x21 h = new x21(1);
    public static final Random i = new Random();
    public i64 d;
    public String f;
    public final jb7 a = new jb7();
    public final hb7 b = new hb7();
    public final HashMap c = new HashMap();
    public kb7 e = kb7.a;
    public long g = -1L;

    public final void a(ma1 ma1Var) {
        long j = ma1Var.c;
        if (j != -1 && ma1Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b */
    /* JADX WARN: Code duplicated, block: B:41:0x008e */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0 */
    public final ma1 b(int i2, z84 z84Var) {
        long j;
        long j2;
        long j3;
        HashMap map = this.c;
        ma1 ma1Var = null;
        long j4 = Long.MAX_VALUE;
        for (ma1 ma1Var2 : map.values()) {
            long j5 = ma1Var2.c;
            z84 z84Var2 = ma1Var2.d;
            if (j5 == -1 && i2 == ma1Var2.b && z84Var != null) {
                long j6 = z84Var.d;
                na1 na1Var = ma1Var2.g;
                j = -1;
                ma1 ma1Var3 = (ma1) na1Var.c.get(na1Var.f);
                if (ma1Var3 != null) {
                    j3 = ma1Var3.c;
                    if (j3 == -1) {
                        j3 = na1Var.g + 1;
                    }
                } else {
                    j3 = na1Var.g + 1;
                }
                if (j6 >= j3) {
                    ma1Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (z84Var != null) {
                long j7 = z84Var.d;
                if (j7 != j) {
                    if (z84Var2 == null) {
                        if (!z84Var.b() && j7 == ma1Var2.c) {
                            j2 = ma1Var2.c;
                            if (j2 != j || j2 < j4) {
                                ma1Var = ma1Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = sq7.a;
                                if (ma1Var.d != null && z84Var2 != null) {
                                    ma1Var = ma1Var2;
                                }
                            }
                        }
                    } else if (j7 == z84Var2.d && z84Var.b == z84Var2.b && z84Var.c == z84Var2.c) {
                        j2 = ma1Var2.c;
                        if (j2 != j) {
                        }
                        ma1Var = ma1Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == ma1Var2.b) {
                j2 = ma1Var2.c;
                if (j2 != j) {
                }
                ma1Var = ma1Var2;
                j4 = j2;
            }
        }
        if (ma1Var != null) {
            return ma1Var;
        }
        String str2 = (String) h.get();
        ma1 ma1Var4 = new ma1(this, str2, i2, z84Var);
        map.put(str2, ma1Var4);
        return ma1Var4;
    }

    public final synchronized String c(kb7 kb7Var, z84 z84Var) {
        return b(kb7Var.g(z84Var.a, this.b).c, z84Var).a;
    }

    public final void d(y9 y9Var) {
        z84 z84Var;
        kb7 kb7Var = y9Var.b;
        int i2 = y9Var.c;
        z84 z84Var2 = y9Var.d;
        boolean zP = kb7Var.p();
        String str = this.f;
        HashMap map = this.c;
        if (zP) {
            if (str != null) {
                ma1 ma1Var = (ma1) map.get(str);
                ma1Var.getClass();
                a(ma1Var);
                return;
            }
            return;
        }
        ma1 ma1Var2 = (ma1) map.get(str);
        this.f = b(i2, z84Var2).a;
        e(y9Var);
        if (z84Var2 != null) {
            long j = z84Var2.d;
            if (z84Var2.b()) {
                if (ma1Var2 != null && ma1Var2.c == j && (z84Var = ma1Var2.d) != null && z84Var.b == z84Var2.b && z84Var.c == z84Var2.c) {
                    return;
                }
                b(i2, new z84(j, z84Var2.a));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f */
    public final synchronized void e(y9 y9Var) {
        long j;
        this.d.getClass();
        if (y9Var.b.p()) {
            return;
        }
        z84 z84Var = y9Var.d;
        if (z84Var != null) {
            long j2 = z84Var.d;
            if (j2 != -1) {
                ma1 ma1Var = (ma1) this.c.get(this.f);
                if (ma1Var != null) {
                    j = ma1Var.c;
                    if (j == -1) {
                        j = this.g + 1;
                    }
                } else {
                    j = this.g + 1;
                }
                if (j2 < j) {
                    return;
                }
            }
            ma1 ma1Var2 = (ma1) this.c.get(this.f);
            if (ma1Var2 != null && ma1Var2.c == -1 && ma1Var2.b != y9Var.c) {
                return;
            }
        }
        ma1 ma1VarB = b(y9Var.c, y9Var.d);
        if (this.f == null) {
            this.f = ma1VarB.a;
        }
        z84 z84Var2 = y9Var.d;
        if (z84Var2 != null && z84Var2.b()) {
            z84 z84Var3 = y9Var.d;
            ma1 ma1VarB2 = b(y9Var.c, new z84(z84Var3.a, z84Var3.d, z84Var3.b));
            if (!ma1VarB2.e) {
                ma1VarB2.e = true;
                y9Var.b.g(y9Var.d.a, this.b);
                this.b.d(y9Var.d.b);
                Math.max(0L, sq7.c0(0L) + sq7.c0(this.b.e));
                this.d.getClass();
            }
        }
        if (!ma1VarB.e) {
            ma1VarB.e = true;
            this.d.getClass();
        }
        if (ma1VarB.a.equals(this.f) && !ma1VarB.f) {
            ma1VarB.f = true;
            i64 i64Var = this.d;
            String str = ma1VarB.a;
            i64Var.getClass();
            z84 z84Var4 = y9Var.d;
            if (z84Var4 == null || !z84Var4.b()) {
                i64Var.k();
                i64Var.j = str;
                i64Var.k = g64.y(g64.i(h64.j()));
                i64Var.l(y9Var.b, y9Var.d);
            }
        }
    }
}
