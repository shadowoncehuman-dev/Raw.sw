package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pt2 extends rc6 {
    public final Map H;
    public rm1 I;

    public pt2(r9 r9Var, an1 an1Var, wm1 wm1Var, Map map) {
        super(r9Var, an1Var, wm1Var);
        this.H = map;
    }

    @Override // defpackage.rc6
    public final ue2 p(ue2 ue2Var) {
        rm1 rm1Var;
        rm1 rm1Var2 = this.I;
        if (rm1Var2 == null) {
            rm1Var2 = ue2Var.r;
        }
        if (rm1Var2 != null && (rm1Var = (rm1) this.H.get(rm1Var2.z)) != null) {
            rm1Var2 = rm1Var;
        }
        jd4 jd4Var = ue2Var.l;
        jd4 jd4Var2 = null;
        if (jd4Var == null) {
            jd4Var = jd4Var2;
        } else {
            fd4[] fd4VarArr = jd4Var.a;
            int length = fd4VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                fd4 fd4Var = fd4VarArr[i2];
                if ((fd4Var instanceof lb5) && "com.apple.streaming.transportStreamTimestamp".equals(((lb5) fd4Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    fd4[] fd4VarArr2 = new fd4[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            fd4VarArr2[i < i2 ? i : i - 1] = fd4VarArr[i];
                        }
                        i++;
                    }
                    jd4Var2 = new jd4(fd4VarArr2);
                }
                jd4Var = jd4Var2;
            }
        }
        if (rm1Var2 != ue2Var.r || jd4Var != ue2Var.l) {
            te2 te2VarA = ue2Var.a();
            te2VarA.q = rm1Var2;
            te2VarA.k = jd4Var;
            ue2Var = new ue2(te2VarA);
        }
        return super.p(ue2Var);
    }
}
