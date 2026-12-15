package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k88 implements xw4 {
    public final long A;
    public final long B;
    public final zo2 x;
    public final int y;
    public final de z;

    public k88(zo2 zo2Var, int i, de deVar, long j, long j2) {
        this.x = zo2Var;
        this.y = i;
        this.z = deVar;
        this.A = j;
        this.B = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 */
    public static cq0 a(d88 d88Var, ox oxVar, int i) {
        gj8 gj8Var = oxVar.S;
        cq0 cq0Var = gj8Var == null ? null : gj8Var.A;
        if (cq0Var != null && cq0Var.y) {
            int[] iArr = cq0Var.A;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = cq0Var.C;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                    if (d88Var.r < cq0Var.B) {
                        return cq0Var;
                    }
                } else if (d88Var.r < cq0Var.B) {
                    return cq0Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (d88Var.r < cq0Var.B) {
                        return cq0Var;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0088 */
    public final void onComplete(p77 p77Var) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.x.b()) {
            l66 l66Var = (l66) k66.r().x;
            if (l66Var == null || l66Var.y) {
                d88 d88Var = (d88) this.x.G.get(this.z);
                if (d88Var != null) {
                    Object obj = d88Var.h;
                    if (obj instanceof ox) {
                        ox oxVar = (ox) obj;
                        int i5 = 0;
                        boolean z = this.A > 0;
                        int i6 = oxVar.N;
                        int i7 = 100;
                        if (l66Var != null) {
                            z &= l66Var.z;
                            int i8 = l66Var.A;
                            int i9 = l66Var.B;
                            i = l66Var.x;
                            if (oxVar.S != null && !oxVar.c()) {
                                cq0 cq0VarA = a(d88Var, oxVar, this.y);
                                if (cq0VarA == null) {
                                    return;
                                }
                                boolean z2 = cq0VarA.z && this.A > 0;
                                i9 = cq0VarA.B;
                                z = z2;
                            }
                            i3 = i8;
                            i2 = i9;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        zo2 zo2Var = this.x;
                        int iElapsedRealtime = -1;
                        if (p77Var.g()) {
                            i4 = 0;
                        } else if (((or8) p77Var).d) {
                            i4 = i7;
                            i5 = -1;
                        } else {
                            Exception excD = p77Var.d();
                            if (excD instanceof zd) {
                                Status status = ((zd) excD).x;
                                i7 = status.x;
                                xp0 xp0Var = status.A;
                                if (xp0Var == null) {
                                    i4 = i7;
                                    i5 = -1;
                                } else {
                                    i5 = xp0Var.y;
                                    i4 = i7;
                                }
                            } else {
                                i4 = 101;
                                i5 = -1;
                            }
                        }
                        if (z) {
                            long j3 = this.A;
                            long j4 = this.B;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        int i10 = iElapsedRealtime;
                        zo2Var.getClass();
                        l88 l88Var = new l88(new ud4(this.y, i4, i5, j, j2, null, null, i6, i10), i, i3, i2);
                        nm5 nm5Var = zo2Var.K;
                        nm5Var.sendMessage(nm5Var.obtainMessage(18, l88Var));
                    }
                }
            }
        }
    }
}
