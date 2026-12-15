package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class am0 implements k20 {
    public final int[] a;

    public am0(int i) {
        this.a = new int[i];
    }

    @Override // defpackage.k20
    public final void a(GifReader gifReader) {
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                return;
            }
            byte bPeek = gifReader.peek();
            int i2 = bPeek & 255;
            iArr[i] = i2 | ((gifReader.peek() & 255) << 8) | ((gifReader.peek() & 255) << 16) | (-16777216);
            i++;
        }
    }
}
