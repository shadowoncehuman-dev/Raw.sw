package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.github.penfeizhou.animation.io.Reader;
import org.aomedia.avif.android.AvifDecoder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q0 extends gi2 {
    public AvifDecoder t;

    public final oh2 d(int i) {
        s0 s0Var = new s0(null);
        s0Var.a = i;
        ((oh2) s0Var).frameDuration = (int) (this.t.getFrameDurations()[i] * 1000.0d);
        return s0Var;
    }

    public final Bitmap e() {
        if (this.t == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(b().width(), b().height(), Bitmap.Config.ARGB_8888);
        this.t.nthFrame(0, bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public final int f() {
        AvifDecoder avifDecoder = this.t;
        if (avifDecoder == null) {
            return 0;
        }
        return avifDecoder.getFrameCount();
    }

    public final int g() {
        AvifDecoder avifDecoder = this.t;
        if (avifDecoder == null) {
            return 0;
        }
        if (avifDecoder.getFrameCount() == 1) {
            return 1;
        }
        return this.t.getRepetitionCount();
    }

    public final Reader h(j18 j18Var) {
        return new t0(j18Var);
    }

    public final int i() {
        return 1;
    }

    public final /* bridge */ /* synthetic */ w68 j() {
        return null;
    }

    public final Rect p(Reader reader) {
        this.t = AvifDecoder.create(((t0) reader).a());
        return new Rect(0, 0, this.t.getWidth(), this.t.getHeight());
    }

    public final void r() {
        AvifDecoder avifDecoder = this.t;
        if (avifDecoder != null) {
            avifDecoder.release();
            this.t = null;
        }
    }

    public final void s(oh2 oh2Var) {
        Bitmap bitmapO = o(this.t.getWidth(), this.t.getHeight());
        AvifDecoder avifDecoder = this.t;
        if (avifDecoder == null) {
            return;
        }
        int i = ((gi2) this).d;
        int i2 = ((s0) oh2Var).a;
        if (i != i2) {
            avifDecoder.nthFrame(i2, bitmapO);
        } else if (i == 0) {
            avifDecoder.nthFrame(0, bitmapO);
        } else {
            avifDecoder.nextFrame(bitmapO);
        }
        ((gi2) this).m.rewind();
        try {
            bitmapO.copyPixelsToBuffer(((gi2) this).m);
        } catch (Exception e) {
            e.printStackTrace();
        }
        q(bitmapO);
    }
}
