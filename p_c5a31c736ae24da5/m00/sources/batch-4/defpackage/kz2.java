package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kz2 implements k20 {
    public int a;
    public int b;
    public int c;
    public int d;
    public byte e;
    public am0 f;
    public int g;
    public int h;

    public final void a(GifReader gifReader) {
        this.a = gifReader.readUInt16();
        this.b = gifReader.readUInt16();
        this.c = gifReader.readUInt16();
        this.d = gifReader.readUInt16();
        byte bPeek = gifReader.peek();
        this.e = bPeek;
        if ((bPeek & 128) == 128) {
            am0 am0Var = new am0(2 << (bPeek & 15));
            this.f = am0Var;
            am0Var.a(gifReader);
        }
        this.g = gifReader.peek() & 255;
        this.h = gifReader.position();
        while (true) {
            byte bPeek2 = gifReader.peek();
            if (bPeek2 == 0) {
                return;
            } else {
                gifReader.skip(bPeek2 & 255);
            }
        }
    }
}
