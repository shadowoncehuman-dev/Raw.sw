package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ba4 implements pj2 {
    public final int A;
    public final /* synthetic */ int x;
    public final ea4 y;
    public final s3 z;

    public /* synthetic */ ba4(ea4 ea4Var, s3 s3Var, int i, int i2) {
        this.x = i2;
        this.y = ea4Var;
        this.z = s3Var;
        this.A = i;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        List listB1;
        int i = this.x;
        dr1 dr1Var = dr1.x;
        int i2 = this.A;
        s3 s3Var = this.z;
        ea4 ea4Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                yh yhVar = ea4Var.a;
                jg5 jg5VarA = ea4Var.a((f51) yhVar.c);
                listB1 = jg5VarA != null ? gl0.b1(((kc) ((df1) yhVar.a).e).c(jg5VarA, s3Var, i2)) : null;
                return listB1 == null ? dr1Var : listB1;
            default:
                yh yhVar2 = ea4Var.a;
                jg5 jg5VarA2 = ea4Var.a((f51) yhVar2.c);
                listB1 = jg5VarA2 != null ? ((kc) ((df1) yhVar2.a).e).o(jg5VarA2, s3Var, i2) : null;
                return listB1 == null ? dr1Var : listB1;
        }
    }
}
