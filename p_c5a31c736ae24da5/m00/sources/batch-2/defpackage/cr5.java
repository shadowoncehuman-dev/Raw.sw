package defpackage;

import java.net.SocketException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cr5 implements w63 {
    public final /* synthetic */ sa6 a;
    public final /* synthetic */ dr5 b;

    public cr5(dr5 dr5Var, sa6 sa6Var) {
        this.b = dr5Var;
        this.a = sa6Var;
    }

    public final m46 a(vv5 vv5Var) {
        dr5 dr5Var = this.b;
        String str = dr5Var.y;
        mq5 mq5Var = dr5Var.x;
        m46 m46VarB = null;
        try {
            m46VarB = vv5Var.b(this.a);
            o46 o46Var = m46VarB.D;
            int iY = bv0.y(dr5Var.K);
            o46 oq5Var = (iY == 0 || iY != 1) ? new oq5(yq5.b, str, o46Var, mq5Var.m.booleanValue()) : new tq5(yq5.b, dr5Var.y, m46VarB.D, dr5Var.C, mq5Var.k.booleanValue());
            k46 k46VarP = m46VarB.p();
            k46VarP.g = oq5Var;
            return k46VarP.a();
        } catch (SocketException unused) {
            dr5Var.N = true;
            if (m46VarB != null) {
                m46VarB.close();
            }
            return vv5Var.b(vv5Var.e);
        } catch (SocketTimeoutException unused2) {
            dr5Var.N = true;
            if (m46VarB != null) {
                m46VarB.close();
            }
            return vv5Var.b(vv5Var.e);
        } catch (Exception unused3) {
            if (m46VarB != null) {
                m46VarB.close();
            }
            return vv5Var.b(vv5Var.e);
        }
    }
}
