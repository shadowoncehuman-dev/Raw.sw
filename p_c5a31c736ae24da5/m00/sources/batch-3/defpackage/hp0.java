package defpackage;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hp0 {
    public int a;
    public int b;
    public int c;
    public int d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public final Object i;
    public final Object j;

    public hp0(vo4 vo4Var) {
        this.e = bj2.a(false);
        this.f = bj2.a(true);
        this.g = new ck4(8);
        this.h = new g68();
        this.i = wo4.G;
        this.j = new j18(12);
        this.a = 4;
        this.b = Integer.MAX_VALUE;
        this.d = 20;
        this.c = 8;
    }

    public hp0() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.i = cryptoInfo;
        this.j = new s58(cryptoInfo);
    }
}
