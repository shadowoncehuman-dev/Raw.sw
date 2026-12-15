package com.github.penfeizhou.animation.gif.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class GifFrame extends oh2 {
    private static final int DEFAULT_DELAY = 10;
    private static final ThreadLocal<byte[]> sDataBlock;
    public final am0 colorTable;
    public final int disposalMethod;
    private final int imageDataOffset;
    private final boolean interlace;
    private final int lzwMinCodeSize;
    public final int transparentColorIndex;

    static {
        System.loadLibrary("animation-decoder-gif");
        sDataBlock = new ThreadLocal<>();
    }

    public GifFrame(GifReader gifReader, am0 am0Var, op2 op2Var, kz2 kz2Var) {
        super(gifReader);
        if (op2Var != null) {
            byte b = op2Var.a;
            this.disposalMethod = (b >> 2) & 7;
            int i = op2Var.b;
            ((oh2) this).frameDuration = (i <= 0 ? 10 : i) * 10;
            if ((b & 1) == 1) {
                this.transparentColorIndex = op2Var.c;
            } else {
                this.transparentColorIndex = -1;
            }
        } else {
            this.disposalMethod = 0;
            this.transparentColorIndex = -1;
        }
        ((oh2) this).frameX = kz2Var.a;
        ((oh2) this).frameY = kz2Var.b;
        ((oh2) this).frameWidth = kz2Var.c;
        ((oh2) this).frameHeight = kz2Var.d;
        byte b2 = kz2Var.e;
        this.interlace = (b2 & 64) == 64;
        if ((b2 & 128) == 128) {
            this.colorTable = kz2Var.f;
        } else {
            this.colorTable = am0Var;
        }
        this.lzwMinCodeSize = kz2Var.g;
        this.imageDataOffset = kz2Var.h;
    }

    private native void uncompressLZW(GifReader gifReader, int[] iArr, int i, int[] iArr2, int i2, int i3, int i4, boolean z, byte[] bArr);

    public Bitmap draw(Canvas canvas, Paint paint, int i, Bitmap bitmap, nn2 nn2Var) {
        try {
            nn2Var.a((((oh2) this).frameWidth * ((oh2) this).frameHeight) / (i * i));
            encode(nn2Var.x.array(), i);
            bitmap.copyPixelsFromBuffer(nn2Var.x.rewind());
            Rect rect = ((oh2) this).srcRect;
            rect.left = 0;
            rect.top = 0;
            rect.right = bitmap.getWidth();
            ((oh2) this).srcRect.bottom = bitmap.getHeight();
            Rect rect2 = ((oh2) this).dstRect;
            int i2 = ((oh2) this).frameX;
            float f = i;
            rect2.left = (int) (i2 / f);
            rect2.top = (int) (((oh2) this).frameY / f);
            rect2.right = (int) ((i2 / f) + bitmap.getWidth());
            ((oh2) this).dstRect.bottom = (int) ((((oh2) this).frameY / f) + bitmap.getHeight());
            canvas.drawBitmap(bitmap, ((oh2) this).srcRect, ((oh2) this).dstRect, paint);
            return bitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return bitmap;
        }
    }

    public void encode(int[] iArr, int i) {
        ((GifReader) ((oh2) this).reader).reset();
        ((GifReader) ((oh2) this).reader).skip(this.imageDataOffset);
        ThreadLocal<byte[]> threadLocal = sDataBlock;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[255];
            threadLocal.set(bArr);
        }
        uncompressLZW((GifReader) ((oh2) this).reader, this.colorTable.a, this.transparentColorIndex, iArr, ((oh2) this).frameWidth / i, ((oh2) this).frameHeight / i, this.lzwMinCodeSize, this.interlace, bArr);
    }

    public boolean transparencyFlag() {
        return this.transparentColorIndex >= 0;
    }
}
