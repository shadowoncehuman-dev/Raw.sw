package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a45 extends nm2 {
    public final /* synthetic */ int e = 1;
    public final double f;
    public final float g;
    public final float h;
    public final double i;

    public a45(z35 z35Var) {
        super(z35Var);
        this.f = z35Var.S;
        this.g = z35Var.U;
        this.h = z35Var.V;
        this.i = z35Var.T;
    }

    @Override // defpackage.nm2
    public final void a(WritableMap writableMap) {
        int i = this.e;
        double d = this.i;
        float f = this.h;
        float f2 = this.g;
        double d2 = this.f;
        writableMap.getClass();
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                super.a(writableMap);
                writableMap.putDouble("scale", d2);
                writableMap.putDouble("focalX", ak4.A(f2));
                writableMap.putDouble("focalY", ak4.A(f));
                writableMap.putDouble("velocity", d);
                break;
            default:
                super.a(writableMap);
                writableMap.putDouble("rotation", d2);
                writableMap.putDouble("anchorX", ak4.A(f2));
                writableMap.putDouble("anchorY", ak4.A(f));
                writableMap.putDouble("velocity", d);
                break;
        }
    }

    public a45(t66 t66Var) {
        super(t66Var);
        this.f = t66Var.T;
        this.g = t66Var.V;
        this.h = t66Var.W;
        this.i = t66Var.U;
    }
}
