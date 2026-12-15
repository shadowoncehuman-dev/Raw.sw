package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fj3 implements pj2 {
    public final /* synthetic */ int x;
    public final hj3 y;

    public /* synthetic */ fj3(hj3 hj3Var, int i) {
        this.x = i;
        this.y = hj3Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        gj3 gj3Var;
        List listU0;
        int i = this.x;
        hj3 hj3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return uq7.d(hj3Var.a());
            default:
                f05 f05VarA = hj3Var.a();
                int i2 = hj3Var.y;
                mh3 mh3Var = hj3Var.x;
                if ((f05VarA instanceof so3) && t73.d(uq7.g(mh3Var.r()), f05VarA) && mh3Var.r().k() == 2) {
                    f51 f51VarH = mh3Var.r().h();
                    f51VarH.getClass();
                    Class clsJ = uq7.j((if4) f51VarH);
                    if (clsJ != null) {
                        return clsJ;
                    }
                    c82.t(f05VarA, "Cannot determine receiver Java type of inherited declaration: ");
                    return null;
                }
                sb0 sb0VarO = mh3Var.o();
                if (sb0VarO instanceof pr7) {
                    if (mh3Var.u()) {
                        pr7 pr7Var = (pr7) sb0VarO;
                        l63 l63VarD = pr7Var.d(i2 + 1);
                        int i3 = ((j63) pr7Var.d(0)).y + 1;
                        listU0 = gl0.U0(pr7Var.b.a(), new l63(((j63) l63VarD).x - i3, ((j63) l63VarD).y - i3, 1));
                    } else {
                        pr7 pr7Var2 = (pr7) sb0VarO;
                        listU0 = gl0.U0(pr7Var2.b.a(), pr7Var2.d(i2));
                    }
                    Type[] typeArr = (Type[]) listU0.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new sn3("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) zk.p0(typeArr2);
                    }
                    gj3Var = new gj3(typeArr2);
                } else {
                    if (!(sb0VarO instanceof or7)) {
                        return (Type) sb0VarO.a().get(i2);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((or7) sb0VarO).d.get(i2)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new sn3("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) zk.p0(typeArr3);
                    }
                    gj3Var = new gj3(typeArr3);
                }
                return gj3Var;
        }
    }
}
