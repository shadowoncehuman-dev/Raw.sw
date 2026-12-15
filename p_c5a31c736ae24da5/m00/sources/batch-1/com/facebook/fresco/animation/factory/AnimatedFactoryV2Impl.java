package com.facebook.fresco.animation.factory;

import com.facebook.imageutils.JfifUtil;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000B\u0083\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;", "Lk45;", "platformBitmapFactory", "Lqw1;", "executorSupplier", "Luv0;", "Lja0;", "Lbk0;", "backingCache", "", "downscaleFrameToDrawableDimensions", "useBufferLoaderStrategy", "", "animationFpsLimit", "bufferLengthMilliseconds", "Luj6;", "serialExecutorService", "enableBufferFrameLoaderFix", "Luh2;", "frameLoaderListener", "enableSingleFrameRendering", "Lqb;", "animatedImagePerfLoggingListener", "<init>", "(Lk45;Lqw1;Luv0;ZZIILuj6;ZLuh2;ZLqb;)V", "animated-base_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class AnimatedFactoryV2Impl {
    public final k45 a;
    public final qw1 b;
    public final uv0 c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final uj6 h;
    public final boolean i;
    public final boolean j;
    public j18 k;
    public s9 l;
    public i71 m;

    public AnimatedFactoryV2Impl(k45 k45Var, qw1 qw1Var, uv0 uv0Var, boolean z, boolean z2, int i, int i2, uj6 uj6Var, boolean z3, uh2 uh2Var, boolean z4, qb qbVar) {
        k45Var.getClass();
        qw1Var.getClass();
        uv0Var.getClass();
        this.a = k45Var;
        this.b = qw1Var;
        this.c = uv0Var;
        this.d = z;
        this.e = z2;
        this.f = i;
        this.g = i2;
        this.h = uj6Var;
        this.i = z3;
        this.j = z4;
    }
}
