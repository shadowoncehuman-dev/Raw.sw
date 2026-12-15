package com.facebook.imagepipeline.memory;

import com.facebook.imageutils.JfifUtil;
import defpackage.a60;
import defpackage.cb4;
import defpackage.qa4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imagepipeline/memory/BufferMemoryChunkPool;", "Lqa4;", "Lcb4;", "memoryTrimmableRegistry", "Lm85;", "poolParams", "Ln85;", "bufferMemoryChunkPoolStatsTracker", "<init>", "(Lcb4;Lm85;Ln85;)V", "simple_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public class BufferMemoryChunkPool extends qa4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferMemoryChunkPool(cb4 cb4Var, m85 m85Var, n85 n85Var) {
        super(cb4Var, m85Var, n85Var);
        cb4Var.getClass();
        m85Var.getClass();
        n85Var.getClass();
    }

    @Override // defpackage.iy
    public final Object a(int i) {
        return new a60(i);
    }
}
