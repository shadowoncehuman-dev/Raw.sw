package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class gp5 implements pt0 {
    public final /* synthetic */ ReactHostImpl a;
    public final /* synthetic */ int b;

    public /* synthetic */ gp5(ReactHostImpl reactHostImpl, int i) {
        this.a = reactHostImpl;
        this.b = i;
    }

    public final Object a(o77 o77Var) {
        AtomicInteger atomicInteger = ReactHostImpl.y;
        return this.a.m(this.b + 1);
    }
}
