package defpackage;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fv5 {
    public final int a;
    public final /* synthetic */ ReadableMapBuffer b;

    public fv5(ReadableMapBuffer readableMapBuffer, int i) {
        this.b = readableMapBuffer;
        this.a = i;
    }

    public final void a(f14 f14Var) {
        f14 f14VarF = f();
        if (f14Var == f14VarF) {
            return;
        }
        throw new IllegalStateException(("Expected " + f14Var + " for key: " + (this.b.x.getShort(this.a) & 65535) + " found " + f14VarF + " instead.").toString());
    }

    public final double b() {
        a(f14.z);
        return this.b.x.getDouble(this.a + 4);
    }

    public final int c() {
        a(f14.y);
        return this.b.x.getInt(this.a + 4);
    }

    public final g14 d() {
        a(f14.B);
        int i = this.a + 4;
        f14[] f14VarArr = ReadableMapBuffer.A;
        ReadableMapBuffer readableMapBuffer = this.b;
        return readableMapBuffer.a(readableMapBuffer.x.getInt(i) + readableMapBuffer.c(readableMapBuffer.z));
    }

    public final String e() {
        a(f14.A);
        int i = this.a + 4;
        f14[] f14VarArr = ReadableMapBuffer.A;
        return this.b.f(i);
    }

    public final f14 f() {
        ByteBuffer byteBuffer = this.b.x;
        boolean zEnableAndroidTextMeasurementOptimizations = ak4.c.enableAndroidTextMeasurementOptimizations();
        int i = this.a;
        return zEnableAndroidTextMeasurementOptimizations ? ReadableMapBuffer.A[byteBuffer.getShort(i + 2) & 65535] : f14.values()[byteBuffer.getShort(i + 2) & 65535];
    }
}
