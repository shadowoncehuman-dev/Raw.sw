package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ay3 implements k20 {
    public int a;
    public int b;
    public byte c;
    public byte d;

    @Override // defpackage.k20
    public final void a(GifReader gifReader) {
        this.a = gifReader.readUInt16();
        this.b = gifReader.readUInt16();
        this.c = gifReader.peek();
        this.d = gifReader.peek();
        gifReader.peek();
    }
}
