package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import com.github.penfeizhou.animation.gif.decode.GifFrame;
import com.github.penfeizhou.animation.gif.io.GifReader;
import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zm2 extends gi2 {
    public nn2 t;
    public final Paint u;
    public int v;
    public final r21 w;
    public int x;

    public zm2(b80 b80Var) {
        super(b80Var);
        this.t = new nn2();
        Paint paint = new Paint();
        this.u = paint;
        this.v = 0;
        this.w = new r21();
        this.x = 1;
        paint.setAntiAlias(true);
    }

    public final int c(int i, int i2) {
        return 1;
    }

    public final int g() {
        return this.x;
    }

    public final Reader h(j18 j18Var) {
        return new GifReader(j18Var);
    }

    public final w68 j() {
        if (this.t == null) {
            this.t = new nn2();
        }
        return this.t;
    }

    public final Rect p(Reader reader) {
        GifReader gifReader = (GifReader) reader;
        r21 r21Var = this.w;
        t78.m(gifReader);
        ArrayList<k20> arrayList = new ArrayList();
        ay3 ay3Var = new ay3();
        ay3Var.a(gifReader);
        arrayList.add(ay3Var);
        byte b = ay3Var.c;
        if ((b & 128) == 128) {
            am0 am0Var = new am0(2 << (b & 7));
            am0Var.a(gifReader);
            arrayList.add(am0Var);
        }
        while (true) {
            try {
                byte bPeek = gifReader.peek();
                if (bPeek == 59) {
                    break;
                }
                k20 kz2Var = bPeek != 33 ? bPeek != 44 ? null : new kz2() : m02.b(gifReader);
                if (kz2Var == null) {
                    throw new mn2();
                }
                kz2Var.a(gifReader);
                arrayList.add(kz2Var);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        int i = -1;
        am0 am0Var2 = null;
        op2 op2Var = null;
        int i2 = 0;
        int i3 = 0;
        for (k20 k20Var : arrayList) {
            if (k20Var instanceof ay3) {
                ay3 ay3Var2 = (ay3) k20Var;
                i2 = ay3Var2.a;
                i3 = ay3Var2.b;
                if ((ay3Var2.c & 128) == 128) {
                    i = ay3Var2.d & 255;
                }
            } else if (k20Var instanceof am0) {
                am0Var2 = (am0) k20Var;
            } else if (k20Var instanceof op2) {
                op2Var = (op2) k20Var;
            } else if (k20Var instanceof kz2) {
                ((gi2) this).c.add(new GifFrame(gifReader, am0Var2, op2Var, (kz2) k20Var));
            } else if (k20Var instanceof kj) {
                kj kjVar = (kj) k20Var;
                if ("NETSCAPE2.0".equals(kjVar.b)) {
                    int i4 = kjVar.a;
                    if (i4 == 0) {
                        this.x = 0;
                    } else if (i4 > 0) {
                        this.x = i4 + 1;
                    }
                }
            }
        }
        long j = ((gi2) this).i;
        long j2 = (((((long) i2) * ((long) i3)) / (j * j)) + 1) * 4;
        int i5 = (int) j2;
        try {
            ((gi2) this).m = ByteBuffer.allocate(i5);
            r21Var.x = ByteBuffer.allocate(i5);
            if (am0Var2 != null && i >= 0) {
                int[] iArr = am0Var2.a;
                if (i < iArr.length) {
                    int i6 = iArr[i];
                    this.v = Color.rgb(i6 & 255, (i6 >> 8) & 255, (i6 >> 16) & 255);
                }
            }
            return new Rect(0, 0, i2, i3);
        } catch (OutOfMemoryError e2) {
            Log.e("GifDecoder", String.format("OutOfMemoryError in GifDecoder: Buffer needed: %.2fMB (%,d bytes)", Double.valueOf(j2 / 1048576.0d), Long.valueOf(j2)));
            ((gi2) this).m = null;
            r21Var.x = null;
            throw e2;
        }
    }

    public final void r() {
        this.w.x = null;
        this.t = null;
    }

    public final void s(oh2 oh2Var) {
        GifFrame gifFrame = (GifFrame) oh2Var;
        Bitmap bitmapO = o(((gi2) this).n.width() / ((gi2) this).i, ((gi2) this).n.height() / ((gi2) this).i);
        Canvas canvas = (Canvas) ((gi2) this).l.get(bitmapO);
        if (canvas == null) {
            canvas = new Canvas(bitmapO);
            ((gi2) this).l.put(bitmapO, canvas);
        }
        ((gi2) this).m.rewind();
        bitmapO.copyPixelsFromBuffer(((gi2) this).m);
        int i = !gifFrame.transparencyFlag() ? this.v : 0;
        int i2 = ((gi2) this).d;
        if (i2 == 0) {
            bitmapO.eraseColor(i);
        } else {
            GifFrame gifFrame2 = (GifFrame) ((gi2) this).c.get(i2 - 1);
            canvas.save();
            int i3 = ((oh2) gifFrame2).frameX;
            int i4 = ((gi2) this).i;
            int i5 = ((oh2) gifFrame2).frameY;
            canvas.clipRect(i3 / i4, i5 / i4, (i3 + ((oh2) gifFrame2).frameWidth) / i4, (i5 + ((oh2) gifFrame2).frameHeight) / i4);
            int i6 = gifFrame2.disposalMethod;
            if (i6 == 2) {
                canvas.drawColor(this.v, PorterDuff.Mode.CLEAR);
            } else if (i6 == 3) {
                ((ByteBuffer) this.w.x).rewind();
                canvas.drawColor(this.v, PorterDuff.Mode.CLEAR);
                Bitmap bitmapO2 = o(((gi2) this).n.width() / ((gi2) this).i, ((gi2) this).n.height() / ((gi2) this).i);
                bitmapO2.copyPixelsFromBuffer((ByteBuffer) this.w.x);
                canvas.drawBitmap(bitmapO2, 0.0f, 0.0f, this.u);
                q(bitmapO2);
            }
            canvas.restore();
            if (gifFrame.disposalMethod == 3 && gifFrame2.disposalMethod != 3) {
                ((gi2) this).m.rewind();
                ((ByteBuffer) this.w.x).rewind();
                ((ByteBuffer) this.w.x).put(((gi2) this).m);
            }
        }
        int i7 = oh2Var.frameWidth;
        int i8 = ((gi2) this).i;
        Bitmap bitmapO3 = o(i7 / i8, oh2Var.frameHeight / i8);
        Paint paint = this.u;
        int i9 = ((gi2) this).i;
        if (this.t == null) {
            this.t = new nn2();
        }
        gifFrame.draw(canvas, paint, i9, bitmapO3, this.t);
        canvas.drawColor(i, PorterDuff.Mode.DST_OVER);
        q(bitmapO3);
        ((gi2) this).m.rewind();
        bitmapO.copyPixelsToBuffer(((gi2) this).m);
        q(bitmapO);
    }
}
