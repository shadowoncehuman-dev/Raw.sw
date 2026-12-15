package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cn0 extends za0 {
    public final ab0 a(Type type, Annotation[] annotationArr) {
        if (vl8.u(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            a66.m("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
            return null;
        }
        Type typeS = vl8.s(0, (ParameterizedType) type);
        if (vl8.u(typeS) != l46.class) {
            return new an0(typeS);
        }
        if (typeS instanceof ParameterizedType) {
            return new no2(vl8.s(0, (ParameterizedType) typeS));
        }
        a66.m("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        return null;
    }
}
