package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import defpackage.fq3;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f implements Closeable {
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public f() {
        d dVar = d.y;
        fq3 fq3Var = fq3.z;
        this.x = ej2.A(fq3Var, dVar);
        this.y = ej2.A(fq3Var, new h52(6, this));
        this.z = ej2.A(fq3Var, d.z);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Lazy lazy = this.x;
        if (!lazy.b() || ((Bitmap) lazy.getValue()).isRecycled()) {
            return;
        }
        ((Bitmap) lazy.getValue()).recycle();
    }

    public final List e(Bitmap bitmap, io.sentry.android.replay.viewhierarchy.h hVar, Matrix matrix) {
        bitmap.getClass();
        if (bitmap.isRecycled()) {
            return dr1.x;
        }
        ArrayList arrayList = new ArrayList();
        Canvas canvas = new Canvas(bitmap);
        if (matrix != null) {
            canvas.setMatrix(matrix);
        }
        hVar.a(new e(this, bitmap, matrix, arrayList, canvas));
        return arrayList;
    }
}
