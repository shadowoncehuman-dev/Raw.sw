package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.github.penfeizhou.animation.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k18 extends gi2 {
    public o18 A;
    public final Paint t;
    public Paint u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public int z;

    public k18(b80 b80Var) {
        super(b80Var);
        Paint paint = new Paint();
        this.t = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public final int g() {
        return this.v;
    }

    public final Reader h(j18 j18Var) {
        return new n18(j18Var);
    }

    public final w68 j() {
        if (this.A == null) {
            this.A = new o18(7);
        }
        return this.A;
    }

    public final Rect p(Reader reader) throws m18 {
        ArrayList arrayList;
        n18 n18Var = (n18) reader;
        if (!n18Var.d("RIFF")) {
            throw new m18();
        }
        n18Var.skip(4L);
        if (!n18Var.d("WEBP")) {
            throw new m18();
        }
        ArrayList arrayList2 = new ArrayList();
        while (n18Var.available() > 0) {
            arrayList2.add(q40.A(n18Var));
        }
        Iterator it = arrayList2.iterator();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = ((gi2) this).c;
            if (!zHasNext) {
                break;
            }
            xw xwVar = (xw) it.next();
            if (xwVar instanceof ir7) {
                ir7 ir7Var = (ir7) xwVar;
                this.w = ir7Var.d;
                this.x = ir7Var.e;
                this.y = (ir7Var.c & 16) == 16;
                z2 = true;
            } else if (xwVar instanceof l) {
                l lVar = (l) xwVar;
                this.z = lVar.c;
                this.v = lVar.d;
                z = true;
            } else if (xwVar instanceof m) {
                arrayList.add(new bc(n18Var, (m) xwVar));
            }
        }
        if (!z) {
            if (!z2) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(n18Var.toInputStream(), null, options);
                this.w = options.outWidth;
                this.x = options.outHeight;
            }
            int i = this.w;
            int i2 = this.x;
            k07 k07Var = new k07(n18Var, 0);
            ((oh2) k07Var).frameWidth = i;
            ((oh2) k07Var).frameHeight = i2;
            arrayList.add(k07Var);
            this.v = 1;
        }
        Paint paint = new Paint();
        this.u = paint;
        paint.setAntiAlias(true);
        if (!this.y) {
            this.t.setColor(this.z);
        }
        return new Rect(0, 0, this.w, this.x);
    }

    public final void s(oh2 oh2Var) {
        Bitmap bitmapO;
        Bitmap bitmapO2;
        int i;
        if (((gi2) this).n != null && ((gi2) this).n.width() > 0 && ((gi2) this).n.height() > 0 && (bitmapO = o(((gi2) this).n.width() / ((gi2) this).i, ((gi2) this).n.height() / ((gi2) this).i)) != null) {
            Canvas canvas = (Canvas) ((gi2) this).l.get(bitmapO);
            if (canvas == null) {
                canvas = new Canvas(bitmapO);
                ((gi2) this).l.put(bitmapO, canvas);
            }
            Canvas canvas2 = canvas;
            ((gi2) this).m.rewind();
            bitmapO.copyPixelsFromBuffer(((gi2) this).m);
            int i2 = ((gi2) this).d;
            if (i2 != 0) {
                oh2 oh2Var2 = (oh2) ((gi2) this).c.get(i2 - 1);
                if ((oh2Var2 instanceof bc) && ((bc) oh2Var2).d) {
                    int i3 = oh2Var2.frameX;
                    float f = ((gi2) this).i;
                    int i4 = oh2Var2.frameY;
                    canvas2.drawRect((i3 * 2.0f) / f, (i4 * 2.0f) / f, ((i3 * 2) + oh2Var2.frameWidth) / f, ((i4 * 2) + oh2Var2.frameHeight) / f, this.t);
                }
            } else if (this.y) {
                canvas2.drawColor(0, PorterDuff.Mode.SRC);
            } else {
                canvas2.drawColor(this.z, PorterDuff.Mode.SRC);
            }
            int i5 = oh2Var.frameWidth;
            if (i5 <= 0 || (i = oh2Var.frameHeight) <= 0) {
                bitmapO2 = null;
            } else {
                int i6 = ((gi2) this).i;
                bitmapO2 = o(i5 / i6, i / i6);
            }
            Bitmap bitmap = bitmapO2;
            Paint paint = this.u;
            int i7 = ((gi2) this).i;
            if (this.A == null) {
                this.A = new o18(7);
            }
            q(oh2Var.draw(canvas2, paint, i7, bitmap, this.A));
            q(bitmap);
            ((gi2) this).m.rewind();
            bitmapO.copyPixelsToBuffer(((gi2) this).m);
            q(bitmapO);
        }
    }

    public final void r() {
    }
}
