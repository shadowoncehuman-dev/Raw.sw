package com.margelo.nitro.core;

import kotlin.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b implements Promise.OnRejectedCallback, lk2 {
    public final /* synthetic */ Function1 a;

    public b(Function1 function1) {
        this.a = function1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Promise.OnRejectedCallback) || !(obj instanceof lk2)) {
            return false;
        }
        return this.a.equals(((lk2) obj).getFunctionDelegate());
    }

    public final Function getFunctionDelegate() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.margelo.nitro.core.Promise.OnRejectedCallback
    public final /* synthetic */ void onRejected(Throwable th) {
        this.a.invoke(th);
    }
}
