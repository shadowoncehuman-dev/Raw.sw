package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nm0 extends m02 {
    public final /* synthetic */ int a;
    public ArrayList b;

    public /* synthetic */ nm0(int i) {
        this.a = i;
    }

    public final void a(GifReader gifReader) {
        int i = this.a;
        d41 d41Var = d41.b;
        switch (i) {
            case 0:
                break;
            default:
                gifReader.peek();
                gifReader.readUInt16();
                gifReader.readUInt16();
                gifReader.readUInt16();
                gifReader.readUInt16();
                gifReader.peek();
                gifReader.peek();
                gifReader.peek();
                gifReader.peek();
                while (true) {
                    d41 d41VarB = d41.b(gifReader);
                    if (d41VarB == d41Var) {
                        return;
                    } else {
                        this.b.add(d41VarB);
                    }
                }
                break;
        }
        while (true) {
            d41 d41VarB2 = d41.b(gifReader);
            if (d41VarB2 == d41Var) {
                return;
            } else {
                this.b.add(d41VarB2);
            }
        }
    }
}
