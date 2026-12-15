package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d41 implements k20 {
    public static final d41 b = new d41(0);
    public final int a;

    public d41(int i) {
        this.a = i;
    }

    public static d41 b(GifReader gifReader) {
        int iPeek = gifReader.peek() & 255;
        if (iPeek == 0) {
            return b;
        }
        d41 d41Var = new d41(iPeek);
        gifReader.position();
        gifReader.skip(iPeek);
        return d41Var;
    }

    public final void a(GifReader gifReader) {
        gifReader.skip(this.a);
    }
}
