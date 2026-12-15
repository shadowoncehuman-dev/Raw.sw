package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ju2 extends r77 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ju2(int i, Object obj, Object obj2, String str) {
        super(str, true);
        this.e = i;
        this.f = obj;
        this.g = obj2;
    }

    public final long a() {
        int i;
        long jA;
        vu2[] vu2VarArr;
        switch (this.e) {
            case 0:
                ou2 ou2Var = (ou2) this.f;
                ou2Var.x.a(ou2Var, (ql6) ((yx5) this.g).x);
                return -1L;
            case 1:
                try {
                    ((ou2) this.f).x.b((vu2) this.g);
                    break;
                } catch (IOException e) {
                    j45 j45Var = j45.a;
                    j45 j45Var2 = j45.a;
                    String str = "Http2Connection.Listener failure for " + ((ou2) this.f).z;
                    j45Var2.getClass();
                    j45.i(str, 4, e);
                    try {
                        ((vu2) this.g).c(2, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                t4 t4Var = (t4) this.f;
                ql6 ql6Var = (ql6) this.g;
                yx5 yx5Var = new yx5();
                ou2 ou2Var2 = (ou2) t4Var.z;
                synchronized (ou2Var2.T) {
                    synchronized (ou2Var2) {
                        try {
                            ql6 ql6Var2 = ou2Var2.N;
                            ql6 ql6Var3 = new ql6();
                            ql6Var2.getClass();
                            i = 0;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & ql6Var2.a) != 0) {
                                    ql6Var3.b(i2, ql6Var2.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & ql6Var.a) != 0) {
                                    ql6Var3.b(i3, ql6Var.b[i3]);
                                }
                            }
                            yx5Var.x = ql6Var3;
                            jA = ((long) ql6Var3.a()) - ((long) ql6Var2.a());
                            vu2VarArr = (jA == 0 || ou2Var2.y.isEmpty()) ? null : (vu2[]) ou2Var2.y.values().toArray(new vu2[0]);
                            ql6 ql6Var4 = (ql6) yx5Var.x;
                            ql6Var4.getClass();
                            ou2Var2.N = ql6Var4;
                            ou2Var2.G.c(new ju2(i, ou2Var2, yx5Var, ou2Var2.z + " onSettings"), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        ou2Var2.T.e((ql6) yx5Var.x);
                    } catch (IOException e2) {
                        ou2Var2.e(2, 2, e2);
                    }
                    break;
                }
                if (vu2VarArr != null) {
                    int length = vu2VarArr.length;
                    while (i < length) {
                        vu2 vu2Var = vu2VarArr[i];
                        synchronized (vu2Var) {
                            vu2Var.f += jA;
                            if (jA > 0) {
                                vu2Var.notifyAll();
                            }
                            break;
                        }
                        i++;
                    }
                }
                return -1L;
        }
    }
}
