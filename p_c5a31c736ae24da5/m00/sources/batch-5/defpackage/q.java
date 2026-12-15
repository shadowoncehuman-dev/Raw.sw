package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q extends oh2 {
    public static final byte[] f = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] g = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
    public static final ThreadLocal h = new ThreadLocal();
    public final byte a;
    public final byte b;
    public byte[] c;
    public final ArrayList d;
    public ArrayList e;

    public q(s sVar, e12 e12Var) {
        super(sVar);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.a = e12Var.j;
        this.b = e12Var.i;
        int i = e12Var.g * 1000;
        short s = e12Var.h;
        int i2 = i / (s == 0 ? (short) 100 : s);
        ((oh2) this).frameDuration = i2;
        if (i2 < 10) {
            ((oh2) this).frameDuration = 100;
        }
        ((oh2) this).frameWidth = e12Var.c;
        ((oh2) this).frameHeight = e12Var.d;
        ((oh2) this).frameX = e12Var.e;
        ((oh2) this).frameY = e12Var.f;
    }

    public final int a(t tVar) {
        int i;
        Iterator it = this.e.iterator();
        int i2 = 33;
        while (it.hasNext()) {
            i2 += ((ng0) it.next()).a + 12;
        }
        ArrayList<ng0> arrayList = this.d;
        for (ng0 ng0Var : arrayList) {
            if (ng0Var instanceof zv2) {
                i = ng0Var.a + 12;
            } else if (ng0Var instanceof f12) {
                i = ng0Var.a + 8;
            }
            i2 = i + i2;
        }
        int i3 = i2 + 12;
        tVar.X0(i3);
        ((ByteBuffer) ((ko8) tVar).y).put(f);
        tVar.i1(13);
        int iPosition = ((ByteBuffer) ((ko8) tVar).y).position();
        tVar.h1(ew2.f);
        tVar.i1(((oh2) this).frameWidth);
        tVar.i1(((oh2) this).frameHeight);
        ((ByteBuffer) ((ko8) tVar).y).put(this.c);
        ThreadLocal threadLocal = h;
        CRC32 crc32 = (CRC32) threadLocal.get();
        if (crc32 == null) {
            crc32 = new CRC32();
            threadLocal.set(crc32);
        }
        crc32.reset();
        crc32.update(((ByteBuffer) ((ko8) tVar).y).array(), iPosition, 17);
        tVar.i1((int) crc32.getValue());
        for (ng0 ng0Var2 : this.e) {
            if (!(ng0Var2 instanceof aw2)) {
                ((s) ((oh2) this).reader).reset();
                ((s) ((oh2) this).reader).skip(ng0Var2.b);
                ((s) ((oh2) this).reader).read(((ByteBuffer) ((ko8) tVar).y).array(), ((ByteBuffer) ((ko8) tVar).y).position(), ng0Var2.a + 12);
                int i4 = ng0Var2.a + 12;
                ByteBuffer byteBuffer = (ByteBuffer) ((ko8) tVar).y;
                byteBuffer.position(byteBuffer.position() + i4);
            }
        }
        for (ng0 ng0Var3 : arrayList) {
            if (ng0Var3 instanceof zv2) {
                ((s) ((oh2) this).reader).reset();
                ((s) ((oh2) this).reader).skip(ng0Var3.b);
                ((s) ((oh2) this).reader).read(((ByteBuffer) ((ko8) tVar).y).array(), ((ByteBuffer) ((ko8) tVar).y).position(), ng0Var3.a + 12);
                int i5 = ng0Var3.a + 12;
                ByteBuffer byteBuffer2 = (ByteBuffer) ((ko8) tVar).y;
                byteBuffer2.position(byteBuffer2.position() + i5);
            } else if (ng0Var3 instanceof f12) {
                tVar.i1(ng0Var3.a - 4);
                int iPosition2 = ((ByteBuffer) ((ko8) tVar).y).position();
                tVar.h1(zv2.c);
                ((s) ((oh2) this).reader).reset();
                ((s) ((oh2) this).reader).skip(ng0Var3.b + 12);
                ((s) ((oh2) this).reader).read(((ByteBuffer) ((ko8) tVar).y).array(), ((ByteBuffer) ((ko8) tVar).y).position(), ng0Var3.a - 4);
                int i6 = ng0Var3.a - 4;
                ByteBuffer byteBuffer3 = (ByteBuffer) ((ko8) tVar).y;
                byteBuffer3.position(byteBuffer3.position() + i6);
                crc32.reset();
                crc32.update(((ByteBuffer) ((ko8) tVar).y).array(), iPosition2, ng0Var3.a);
                tVar.i1((int) crc32.getValue());
            }
        }
        ((ByteBuffer) ((ko8) tVar).y).put(g);
        return i3;
    }

    public final Bitmap draw(Canvas canvas, Paint paint, int i, Bitmap bitmap, w68 w68Var) {
        Bitmap bitmapDecodeByteArray;
        t tVar = (t) w68Var;
        try {
            int iA = a(tVar);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            options.inMutable = true;
            options.inBitmap = bitmap;
            byte[] bArrArray = ((ByteBuffer) ((ko8) tVar).y).array();
            try {
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrArray, 0, iA, options);
            } catch (IllegalArgumentException unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = false;
                options2.inSampleSize = i;
                options2.inMutable = true;
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrArray, 0, iA, options2);
            }
            Rect rect = ((oh2) this).srcRect;
            rect.left = 0;
            rect.top = 0;
            rect.right = bitmapDecodeByteArray.getWidth();
            ((oh2) this).srcRect.bottom = bitmapDecodeByteArray.getHeight();
            Rect rect2 = ((oh2) this).dstRect;
            float f2 = i;
            float f3 = ((oh2) this).frameX / f2;
            rect2.left = (int) f3;
            rect2.top = (int) (((oh2) this).frameY / f2);
            rect2.right = (int) (f3 + bitmapDecodeByteArray.getWidth());
            ((oh2) this).dstRect.bottom = (int) ((((oh2) this).frameY / f2) + bitmapDecodeByteArray.getHeight());
            canvas.drawBitmap(bitmapDecodeByteArray, ((oh2) this).srcRect, ((oh2) this).dstRect, paint);
            return bitmapDecodeByteArray;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
