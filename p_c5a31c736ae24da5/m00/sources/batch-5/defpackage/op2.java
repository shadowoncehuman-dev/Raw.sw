package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class op2 extends m02 {
    public byte a;
    public int b;
    public int c;

    public final void a(GifReader gifReader) throws mn2 {
        gifReader.peek();
        this.a = gifReader.peek();
        this.b = gifReader.readUInt16();
        this.c = gifReader.peek() & 255;
        if (gifReader.peek() != 0) {
            throw new mn2();
        }
    }
}
