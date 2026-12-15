package defpackage;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m02 implements k20 {
    public static m02 b(GifReader gifReader) throws mn2 {
        byte bPeek = gifReader.peek();
        if (bPeek == -7) {
            return new op2();
        }
        if (bPeek == 1) {
            nm0 nm0Var = new nm0(1);
            nm0Var.b = new ArrayList();
            return nm0Var;
        }
        if (bPeek == -2) {
            nm0 nm0Var2 = new nm0(0);
            nm0Var2.b = new ArrayList();
            return nm0Var2;
        }
        if (bPeek != -1) {
            throw new mn2();
        }
        kj kjVar = new kj();
        kjVar.a = -1;
        return kjVar;
    }
}
