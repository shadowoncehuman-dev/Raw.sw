package defpackage;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ed5 implements Promise {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ cd5 b;

    public ed5(Function1 function1, cd5 cd5Var) {
        this.a = function1;
        this.b = cd5Var;
    }

    public final void reject(Throwable th, WritableMap writableMap) {
        th.getClass();
        writableMap.getClass();
        this.b.reject("UnknownCode", null, th);
    }

    public final void resolve(Object obj) {
        this.a.invoke(obj);
    }

    public final void reject(String str, Throwable th) {
        this.b.reject(str, null, th);
    }

    public final void reject(String str, String str2, Throwable th) {
        this.b.reject(str, str2, th);
    }

    public final void reject(Throwable th) {
        th.getClass();
        this.b.reject("UnknownCode", null, th);
    }

    public final void reject(String str, String str2) {
        this.b.reject(str, str2, null);
    }

    public final void reject(String str, WritableMap writableMap) {
        writableMap.getClass();
        this.b.reject(str, null, null);
    }

    public final void reject(String str, Throwable th, WritableMap writableMap) {
        writableMap.getClass();
        this.b.reject(str, null, th);
    }

    public final void reject(String str, String str2, WritableMap writableMap) {
        writableMap.getClass();
        this.b.reject(str, str2, null);
    }

    public final void reject(String str, String str2, Throwable th, WritableMap writableMap) {
        if (str == null) {
            str = "UnknownCode";
        }
        this.b.reject(str, str2, th);
    }

    public final void reject(String str) {
        str.getClass();
        this.b.reject("UnknownCode", str, null);
    }
}
