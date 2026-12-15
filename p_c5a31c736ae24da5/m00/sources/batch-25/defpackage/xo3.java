package defpackage;

import java.util.ArrayList;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xo3 implements pj2 {
    public final /* synthetic */ int x;
    public final yo3 y;

    public /* synthetic */ xo3(yo3 yo3Var, int i) {
        this.x = i;
        this.y = yo3Var;
    }

    public final Object invoke() {
        int i = this.x;
        yo3 yo3Var = this.y;
        switch (i) {
            case 0:
                return by5.a(yh7.q(yh7.m(yo3Var.b.a))).a();
            case 1:
                nf2 nf2VarF = yo3Var.f();
                cy5 cy5Var = yo3Var.b;
                fk6 fk6Var = yo3Var.a;
                if (nf2VarF == null) {
                    return au1.c(zt1.b0, new String[]{cy5Var.toString()});
                }
                ua3 ua3Var = (ua3) fk6Var.x;
                nf4 nf4Var = ua3Var.o;
                gn3 gn3VarG = nf4Var.g();
                gn3VarG.getClass();
                String str = gb3.a;
                uh0 uh0VarF = gb3.f(nf2VarF);
                if4 if4VarJ = uh0VarF != null ? gn3VarG.j(uh0VarF.a()) : null;
                if (if4VarJ == null) {
                    my5 my5Var = new my5(yh7.q(yh7.m(cy5Var.a)));
                    hq6 hq6Var = ua3Var.k;
                    hq6Var.getClass();
                    no2 no2Var = (no2) hq6Var.x;
                    if (no2Var == null) {
                        t73.J("resolver");
                        throw null;
                    }
                    if4VarJ = no2Var.c0(my5Var);
                    if (if4VarJ == null) {
                        if4VarJ = qx4.v(nf4Var, new uh0(nf2VarF.b(), nf2VarF.a.f()), (r57) ua3Var.d.c().l);
                    }
                }
                return if4VarJ.Z();
            default:
                ArrayList<dy5> arrayListB = yo3Var.b.b();
                ArrayList arrayList = new ArrayList();
                for (dy5 dy5Var : arrayListB) {
                    vi4 vi4Var = dy5Var.a;
                    if (vi4Var == null) {
                        vi4Var = gf3.b;
                    }
                    pq0 pq0VarA = yo3Var.a(dy5Var);
                    Pair pair = pq0VarA != null ? new Pair(vi4Var, pq0VarA) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return x14.a0(arrayList);
        }
    }
}
