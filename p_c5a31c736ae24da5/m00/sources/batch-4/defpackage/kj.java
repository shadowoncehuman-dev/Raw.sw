package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kj extends m02 {
    public int a;
    public String b;

    public final void a(GifReader gifReader) {
        byte bPeek = gifReader.peek();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bPeek; i++) {
            sb.append((char) gifReader.peek());
        }
        String string = sb.toString();
        this.b = string;
        boolean zEquals = "NETSCAPE2.0".equals(string);
        d41 d41Var = d41.b;
        if (!zEquals) {
            while (d41.b(gifReader) != d41Var) {
            }
            return;
        }
        if ((gifReader.peek() & 255) == 3 && (gifReader.peek() & 255) == 1) {
            this.a = gifReader.readUInt16();
        }
        while (d41.b(gifReader) != d41Var) {
        }
    }
}
