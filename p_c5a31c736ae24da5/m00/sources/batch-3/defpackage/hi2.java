package defpackage;

import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class hi2 implements Function1 {
    public final /* synthetic */ long A;
    public final /* synthetic */ long B;
    public final /* synthetic */ long C;
    public final /* synthetic */ FrameTimingsObserver x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ hi2(FrameTimingsObserver frameTimingsObserver, int i, int i2, long j, long j2, long j3) {
        this.x = frameTimingsObserver;
        this.y = i;
        this.z = i2;
        this.A = j;
        this.B = j2;
        this.C = j3;
    }

    public final Object invoke(Object obj) {
        return FrameTimingsObserver.a(this.x, this.y, this.z, this.A, this.B, this.C, (li2) obj);
    }
}
