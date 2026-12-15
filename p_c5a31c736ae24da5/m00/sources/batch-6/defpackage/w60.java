package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w60 extends yt0 {
    public final /* synthetic */ int a;

    public /* synthetic */ w60(int i) {
        this.a = i;
    }

    @Override // defpackage.yt0
    public zt0 a(Type type) {
        switch (this.a) {
            case 0:
                if (k26.class.isAssignableFrom(vl8.u(type))) {
                    return v60.A;
                }
                return null;
            default:
                return super.a(type);
        }
    }

    @Override // defpackage.yt0
    public final zt0 b(Type type, Annotation[] annotationArr, sa6 sa6Var) {
        switch (this.a) {
            case 0:
                if (type == o46.class) {
                    return vl8.z(annotationArr, w07.class) ? o71.A : s9.A;
                }
                if (type == Void.class) {
                    return pr2.z;
                }
                if (vl8.c && type == Unit.class) {
                    return lp1.A;
                }
                return null;
            default:
                if (vl8.u(type) != Optional.class) {
                    return null;
                }
                return new z98(25, sa6Var.D0(vl8.s(0, (ParameterizedType) type), annotationArr));
        }
    }
}
