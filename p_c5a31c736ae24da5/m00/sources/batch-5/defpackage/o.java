package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o extends gi2 {
    public t t;
    public int u;
    public final Paint v;
    public final n w;

    public o(b80 b80Var) {
        super(b80Var);
        Paint paint = new Paint();
        this.v = paint;
        n nVar = new n();
        nVar.b = new Rect();
        this.w = nVar;
        paint.setAntiAlias(true);
    }

    public final int g() {
        return this.u;
    }

    public final Reader h(j18 j18Var) {
        return new s(j18Var);
    }

    public final w68 j() {
        if (this.t == null) {
            this.t = new t(7);
        }
        return this.t;
    }

    public final Rect p(Reader reader) throws r {
        s sVar = (s) reader;
        if (!sVar.a("\u0089PNG") || !sVar.a("\r\n\u001a\n")) {
            throw new r();
        }
        ArrayList<ng0> arrayList = new ArrayList();
        while (sVar.available() > 0) {
            arrayList.add(x78.w(sVar));
        }
        ArrayList arrayList2 = new ArrayList();
        byte[] bArr = new byte[0];
        q qVar = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        for (ng0 ng0Var : arrayList) {
            boolean z2 = ng0Var instanceof aw2;
            if (z2) {
                Log.e("o", "chunk read reach to end");
                break;
            }
            if (ng0Var instanceof h) {
                this.u = ((h) ng0Var).c;
                z = true;
            } else {
                boolean z3 = ng0Var instanceof e12;
                ArrayList arrayList3 = ((gi2) this).c;
                if (z3) {
                    qVar = new q(sVar, (e12) ng0Var);
                    qVar.e = arrayList2;
                    qVar.c = bArr;
                    arrayList3.add(qVar);
                } else if (ng0Var instanceof f12) {
                    if (qVar != null) {
                        qVar.d.add(ng0Var);
                    }
                } else if (ng0Var instanceof zv2) {
                    if (!z) {
                        k07 k07Var = new k07(sVar, 1);
                        ((oh2) k07Var).frameWidth = i;
                        ((oh2) k07Var).frameHeight = i2;
                        arrayList3.add(k07Var);
                        this.u = 1;
                        break;
                    }
                    if (qVar != null) {
                        qVar.d.add(ng0Var);
                    }
                } else if (ng0Var instanceof ew2) {
                    ew2 ew2Var = (ew2) ng0Var;
                    i = ew2Var.c;
                    i2 = ew2Var.d;
                    bArr = ew2Var.e;
                } else if (!z2) {
                    arrayList2.add(ng0Var);
                }
            }
        }
        int i3 = i * i2;
        int i4 = ((gi2) this).i;
        ((gi2) this).m = ByteBuffer.allocate(((i3 / (i4 * i4)) + 1) * 4);
        int i5 = ((gi2) this).i;
        this.w.c = ByteBuffer.allocate(((i3 / (i5 * i5)) + 1) * 4);
        return new Rect(0, 0, i, i2);
    }

    public final void r() {
        this.w.c = null;
        this.t = null;
    }

    public final void s(oh2 oh2Var) {
        if (((gi2) this).n == null) {
            return;
        }
        try {
            Bitmap bitmapO = o(((gi2) this).n.width() / ((gi2) this).i, ((gi2) this).n.height() / ((gi2) this).i);
            Canvas canvas = (Canvas) ((gi2) this).l.get(bitmapO);
            if (canvas == null) {
                canvas = new Canvas(bitmapO);
                ((gi2) this).l.put(bitmapO, canvas);
            }
            Canvas canvas2 = canvas;
            if (oh2Var instanceof q) {
                ((gi2) this).m.rewind();
                bitmapO.copyPixelsFromBuffer(((gi2) this).m);
                if (((gi2) this).d == 0) {
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                } else {
                    canvas2.save();
                    canvas2.clipRect(this.w.b);
                    n nVar = this.w;
                    byte b = nVar.a;
                    if (b == 1) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else if (b == 2) {
                        nVar.c.rewind();
                        bitmapO.copyPixelsFromBuffer(this.w.c);
                    }
                    canvas2.restore();
                }
                if (((q) oh2Var).b == 2) {
                    n nVar2 = this.w;
                    if (nVar2.a != 2) {
                        nVar2.c.rewind();
                        bitmapO.copyPixelsToBuffer(this.w.c);
                    }
                }
                this.w.a = ((q) oh2Var).b;
                canvas2.save();
                if (((q) oh2Var).a == 0) {
                    int i = oh2Var.frameX;
                    int i2 = ((gi2) this).i;
                    int i3 = oh2Var.frameY;
                    canvas2.clipRect(i / i2, i3 / i2, (i + oh2Var.frameWidth) / i2, (i3 + oh2Var.frameHeight) / i2);
                    canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                Rect rect = this.w.b;
                int i4 = oh2Var.frameX;
                int i5 = ((gi2) this).i;
                int i6 = oh2Var.frameY;
                rect.set(i4 / i5, i6 / i5, (i4 + oh2Var.frameWidth) / i5, (i6 + oh2Var.frameHeight) / i5);
                canvas2.restore();
            }
            Bitmap bitmapO2 = o(oh2Var.frameWidth, oh2Var.frameHeight);
            Paint paint = this.v;
            int i7 = ((gi2) this).i;
            if (this.t == null) {
                this.t = new t(7);
            }
            q(oh2Var.draw(canvas2, paint, i7, bitmapO2, this.t));
            q(bitmapO2);
            ((gi2) this).m.rewind();
            bitmapO.copyPixelsToBuffer(((gi2) this).m);
            q(bitmapO);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
