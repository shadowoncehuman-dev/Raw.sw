package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q71 extends za0 {
    public final Executor a;

    public q71(Executor executor) {
        this.a = executor;
    }

    public final ab0 a(Type type, Annotation[] annotationArr) {
        if (vl8.u(type) != xa0.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new d74(vl8.s(0, (ParameterizedType) type), vl8.z(annotationArr, fr6.class) ? null : this.a, 10, false);
        }
        p70.s("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        return null;
    }
}
