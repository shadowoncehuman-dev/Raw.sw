package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lkn0;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<kn0> getComponents() {
        jn0 jn0VarA = kn0.a(new nh5(rv.class, hv0.class));
        jn0VarA.a(new xd1(new nh5(rv.class, Executor.class), 1, 0));
        jn0VarA.g = v60.C;
        kn0 kn0VarB = jn0VarA.b();
        jn0 jn0VarA2 = kn0.a(new nh5(mr3.class, hv0.class));
        jn0VarA2.a(new xd1(new nh5(mr3.class, Executor.class), 1, 0));
        jn0VarA2.g = o71.C;
        kn0 kn0VarB2 = jn0VarA2.b();
        jn0 jn0VarA3 = kn0.a(new nh5(l20.class, hv0.class));
        jn0VarA3.a(new xd1(new nh5(l20.class, Executor.class), 1, 0));
        jn0VarA3.g = lp1.C;
        kn0 kn0VarB3 = jn0VarA3.b();
        jn0 jn0VarA4 = kn0.a(new nh5(pk7.class, hv0.class));
        jn0VarA4.a(new xd1(new nh5(pk7.class, Executor.class), 1, 0));
        jn0VarA4.g = pr2.B;
        return hl0.T(new kn0[]{kn0VarB, kn0VarB2, kn0VarB3, jn0VarA4.b()});
    }
}
