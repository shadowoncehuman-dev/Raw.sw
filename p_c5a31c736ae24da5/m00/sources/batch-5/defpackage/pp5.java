package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pp5 extends jy {
    public final /* synthetic */ sp5 c;

    public pp5(sp5 sp5Var) {
        this.c = sp5Var;
    }

    public final s71 a(Bitmap bitmap, k45 k45Var) {
        k45Var.getClass();
        sp5 sp5Var = this.c;
        Rect rect = new Rect(0, 0, sp5Var.getWidth(), sp5Var.getHeight());
        md6 md6Var = sp5Var.M;
        Matrix matrix = sp5.b0;
        md6Var.a(matrix, rect, bitmap.getWidth(), bitmap.getHeight(), 0.0f, 0.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = sp5Var.N;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        s71 s71VarA = k45Var.a(sp5Var.getWidth(), sp5Var.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            new Canvas((Bitmap) s71VarA.J()).drawRect(rect, paint);
            return s71VarA.clone();
        } finally {
            s71VarA.close();
        }
    }
}
