package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d11 extends yh7 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable g;

    public d11(yx5 yx5Var, Function1 function1) {
        this.e = 1;
        this.g = yx5Var;
        this.f = function1;
    }

    @Override // defpackage.yh7
    public final Object F() {
        int i = this.e;
        Object obj = this.g;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return Boolean.valueOf(((boolean[]) obj)[0]);
            case 1:
                return (fb0) ((yx5) obj).x;
            default:
                nf3 nf3Var = (nf3) ((yx5) obj).x;
                return nf3Var == null ? nf3.A : nf3Var;
        }
    }

    @Override // defpackage.yh7
    public void b(Object obj) {
        switch (this.e) {
            case 1:
                fb0 fb0Var = (fb0) obj;
                fb0Var.getClass();
                yx5 yx5Var = (yx5) this.g;
                if (yx5Var.x == null && ((Boolean) ((Function1) this.f).invoke(fb0Var)).booleanValue()) {
                    yx5Var.x = fb0Var;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.yh7
    public final boolean i(Object obj) {
        int i = this.e;
        Object obj2 = this.f;
        Object obj3 = this.g;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                boolean[] zArr = (boolean[]) obj3;
                if (((Boolean) ((Function1) obj2).invoke(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                return !zArr[0];
            case 1:
                ((fb0) obj).getClass();
                return ((yx5) obj3).x == null;
            default:
                if4 if4Var = (if4) obj;
                yx5 yx5Var = (yx5) obj3;
                if4Var.getClass();
                String str = (String) obj2;
                String str2 = gb3.a;
                uh0 uh0VarG = gb3.g(af1.g(if4Var).a);
                String str3 = (uh0VarG != null ? tf3.e(uh0VarG) : vl8.d(if4Var, lp1.J)) + '.' + str;
                if (rf3.b.contains(str3)) {
                    yx5Var.x = nf3.x;
                } else if (rf3.d.contains(str3)) {
                    yx5Var.x = nf3.y;
                } else if (rf3.c.contains(str3)) {
                    yx5Var.x = nf3.z;
                } else if (rf3.a.contains(str3)) {
                    yx5Var.x = nf3.B;
                }
                return yx5Var.x == null;
        }
    }

    public /* synthetic */ d11(Object obj, Serializable serializable, int i) {
        this.e = i;
        this.f = obj;
        this.g = serializable;
    }
}
