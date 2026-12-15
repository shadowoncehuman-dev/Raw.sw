package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import defpackage.go3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends go3 implements Function1 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ Canvas B;
    public final /* synthetic */ f x;
    public final /* synthetic */ Bitmap y;
    public final /* synthetic */ Matrix z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Bitmap bitmap, Matrix matrix, ArrayList arrayList, Canvas canvas) {
        super(1);
        this.x = fVar;
        this.y = bitmap;
        this.z = matrix;
        this.A = arrayList;
        this.B = canvas;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair pair;
        Integer numR;
        List listS;
        io.sentry.android.replay.viewhierarchy.h hVar = (io.sentry.android.replay.viewhierarchy.h) obj;
        f fVar = this.x;
        Lazy lazy = fVar.z;
        Lazy lazy2 = fVar.x;
        hVar.getClass();
        Rect rect = hVar.f;
        if (hVar.d && hVar.a > 0 && hVar.b > 0) {
            if (rect == null) {
                return Boolean.FALSE;
            }
            int iIntValue = -16777216;
            if (hVar instanceof io.sentry.android.replay.viewhierarchy.e) {
                List listS2 = hl0.S(rect);
                Bitmap bitmap = this.y;
                if (!bitmap.isRecycled() && !((Bitmap) lazy2.getValue()).isRecycled()) {
                    Rect rect2 = new Rect(rect);
                    RectF rectF = new RectF(rect2);
                    Matrix matrix = this.z;
                    if (matrix != null) {
                        matrix.mapRect(rectF);
                    }
                    rectF.round(rect2);
                    ((Canvas) fVar.y.getValue()).drawBitmap(bitmap, rect2, new Rect(0, 0, 1, 1), (Paint) null);
                    iIntValue = ((Bitmap) lazy2.getValue()).getPixel(0, 0);
                }
                pair = new Pair(listS2, Integer.valueOf(iIntValue));
            } else if (hVar instanceof io.sentry.android.replay.viewhierarchy.g) {
                io.sentry.android.replay.viewhierarchy.g gVar = (io.sentry.android.replay.viewhierarchy.g) hVar;
                m mVar = gVar.h;
                iIntValue = ((mVar == null || (numR = mVar.r()) == null) && (numR = gVar.i) == null) ? -16777216 : numR.intValue();
                int i = gVar.j;
                int i2 = gVar.k;
                if (mVar == null) {
                    listS = hl0.S(rect);
                } else {
                    ArrayList arrayList = new ArrayList();
                    int iM = mVar.m();
                    for (int i3 = 0; i3 < iM; i3++) {
                        int iT = (int) mVar.t(i3);
                        int iO = (int) mVar.o(i3);
                        int iA = mVar.a(i3);
                        int iK = mVar.k(i3);
                        Rect rect3 = new Rect();
                        rect3.left = rect.left + i + iT;
                        rect3.right = rect.left + i + iO;
                        int i4 = rect.top + i2 + iA;
                        rect3.top = i4;
                        rect3.bottom = (iK - iA) + i4;
                        arrayList.add(rect3);
                    }
                    listS = arrayList;
                }
                pair = new Pair(listS, Integer.valueOf(iIntValue));
            } else {
                pair = new Pair(hl0.S(rect), -16777216);
            }
            List list = (List) pair.x;
            ((Paint) lazy.getValue()).setColor(((Number) pair.y).intValue());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.B.drawRoundRect(new RectF((Rect) it.next()), 10.0f, 10.0f, (Paint) lazy.getValue());
            }
            this.A.addAll(list);
        }
        return Boolean.TRUE;
    }
}
