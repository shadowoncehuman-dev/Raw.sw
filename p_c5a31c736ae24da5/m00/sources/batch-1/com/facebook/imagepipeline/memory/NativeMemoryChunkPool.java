package com.facebook.imagepipeline.memory;

import defpackage.cb4;
import defpackage.qa4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NativeMemoryChunkPool extends qa4 {
    public NativeMemoryChunkPool(cb4 cb4Var, m85 m85Var, n85 n85Var) {
        super(cb4Var, m85Var, n85Var);
    }

    @Override // defpackage.iy
    public final Object a(int i) {
        return new NativeMemoryChunk(i);
    }
}
