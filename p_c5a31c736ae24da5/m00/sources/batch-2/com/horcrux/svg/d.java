package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import defpackage.o82;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends o82 {
    public static final Pattern B = Pattern.compile("[0-9.-]+");
    public float A;
    public ReadableArray z;

    @Override // defpackage.o82
    public final Bitmap i(HashMap map, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFlags(129);
        paint.setStyle(Paint.Style.FILL);
        float f = this.A;
        ReadableArray readableArray = this.z;
        if (readableArray.getInt(0) == 0) {
            if (readableArray.size() == 2) {
                int iIntValue = readableArray.getType(1) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(1), getContext()).intValue() : readableArray.getInt(1);
                paint.setColor((iIntValue & 16777215) | (Math.round((iIntValue >>> 24) * f) << 24));
            } else {
                paint.setARGB((int) (readableArray.size() > 4 ? readableArray.getDouble(4) * ((double) f) * 255.0d : f * 255.0f), (int) (readableArray.getDouble(1) * 255.0d), (int) (readableArray.getDouble(2) * 255.0d), (int) (readableArray.getDouble(3) * 255.0d));
            }
        }
        canvas.drawPaint(paint);
        return bitmapCreateBitmap;
    }

    public final void k(ReadableMap readableMap) {
        if (readableMap == null) {
            this.z = null;
            invalidate();
            return;
        }
        int i = readableMap.getInt("type");
        if (i == 0) {
            ReadableType type = readableMap.getType("payload");
            if (type.equals(ReadableType.Number)) {
                this.z = JavaOnlyArray.of(new Object[]{0, Integer.valueOf(readableMap.getInt("payload"))});
            } else if (type.equals(ReadableType.Map)) {
                this.z = JavaOnlyArray.of(new Object[]{0, readableMap.getMap("payload")});
            }
        } else if (i == 1) {
            this.z = JavaOnlyArray.of(new Object[]{1, readableMap.getString("brushRef")});
        } else {
            this.z = JavaOnlyArray.of(new Object[]{Integer.valueOf(i)});
        }
        invalidate();
    }
}
