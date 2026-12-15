package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fo0 implements Function1 {
    public final /* synthetic */ int x;
    public final nf2 y;

    public /* synthetic */ fo0(nf2 nf2Var, int i) {
        this.x = i;
        this.y = nf2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.x;
        nf2 nf2Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                cd cdVar = (cd) obj;
                cdVar.getClass();
                return cdVar.w(nf2Var);
            default:
                nf2 nf2Var2 = (nf2) obj;
                nf2Var2.getClass();
                return Boolean.valueOf(!nf2Var2.a.c() && nf2Var2.b().equals(nf2Var));
        }
    }
}
