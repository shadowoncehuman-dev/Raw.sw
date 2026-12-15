package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface h44 {
    void a();

    void b(int i, hp0 hp0Var, long j, int i2);

    void c(Bundle bundle);

    void d(int i, int i2, long j, int i3);

    void e(int i);

    void flush();

    default void g(j03 j03Var) {
        j03Var.run();
    }

    MediaFormat h();

    void i();

    void j(int i, long j);

    int k();

    int l(MediaCodec.BufferInfo bufferInfo);

    void m(int i);

    ByteBuffer o(int i);

    void p(Surface surface);

    default boolean q(rr5 rr5Var) {
        return false;
    }

    ByteBuffer r(int i);

    void s(ArrayList arrayList);

    void t(x44 x44Var, Handler handler);

    void u(ArrayList arrayList);
}
