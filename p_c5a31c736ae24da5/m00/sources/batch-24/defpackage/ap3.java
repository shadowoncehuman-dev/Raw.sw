package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ap3 implements pj2 {
    public final /* synthetic */ int x;
    public final bp3 y;

    public /* synthetic */ ap3(bp3 bp3Var, int i) {
        this.x = i;
        this.y = bp3Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        bp3 bp3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                if (af1.f(bp3Var) == null) {
                    return null;
                }
                ((ua3) bp3Var.D.x).w.getClass();
                return null;
            case 1:
                my5 my5Var = bp3Var.E;
                ArrayList<az5> typeParameters = my5Var.getTypeParameters();
                ArrayList arrayList = new ArrayList(il0.j0(typeParameters, 10));
                for (az5 az5Var : typeParameters) {
                    ai7 ai7VarE = ((ci7) bp3Var.G.y).e(az5Var);
                    if (ai7VarE == null) {
                        throw new AssertionError("Parameter " + az5Var + " surely belongs to class " + my5Var + ", so it must be resolved");
                    }
                    arrayList.add(ai7VarE);
                }
                return arrayList;
            default:
                return ua1.g(bp3Var);
        }
    }
}
