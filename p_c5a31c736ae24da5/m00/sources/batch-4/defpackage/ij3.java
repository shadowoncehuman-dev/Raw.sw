package defpackage;

import com.facebook.react.bridge.Promise;
import expo.modules.kotlin.exception.CodedException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ij3 implements cd5 {
    public final Promise a;

    public ij3(Promise promise) {
        promise.getClass();
        this.a = promise;
    }

    public final void a(boolean z) {
        resolve(Boolean.valueOf(z));
    }

    public final void b(int i) {
        resolve(Integer.valueOf(i));
    }

    public final void c(double d) {
        resolve(Double.valueOf(d));
    }

    public final void d(float f) {
        resolve(Float.valueOf(f));
    }

    public final void e() {
        resolve((Object) null);
    }

    public final void f(List list) {
        list.getClass();
        resolve(list);
    }

    public final void g(CodedException codedException) {
        reject(codedException.getCode(), codedException.getLocalizedMessage(), codedException.getCause());
    }

    public final void h(Map map) {
        map.getClass();
        resolve(map);
    }

    public final void reject(String str, String str2, Throwable th) {
        this.a.reject(str, str2, th);
    }

    public final void resolve(Object obj) {
        this.a.resolve(uo4.h(6, obj));
    }

    public final void resolve(String str) {
        str.getClass();
        resolve((Object) str);
    }
}
