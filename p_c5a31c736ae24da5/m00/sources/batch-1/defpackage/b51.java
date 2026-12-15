package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b51 extends View {
    public final Paint A;
    public List B;
    public final Paint x;
    public final HashMap y;
    public final HashMap z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b51(z97 z97Var) {
        super(z97Var);
        z97Var.getClass();
        Paint paint = new Paint();
        this.x = paint;
        this.y = new HashMap();
        this.z = new HashMap();
        Paint paint2 = new Paint();
        this.A = paint2;
        this.B = new ArrayList();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(6.0f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-859248897);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        for (Object obj : this.y.values()) {
            obj.getClass();
            id7 id7Var = (id7) obj;
            int i = id7Var.c;
            Paint paint = this.x;
            paint.setColor(i);
            canvas.drawRect(id7Var.b, paint);
            int i2 = id7Var.a;
            po poVar = new po(i2, 2, this);
            Integer numValueOf = Integer.valueOf(i2);
            HashMap map = this.z;
            if (!map.containsKey(numValueOf)) {
                map.put(Integer.valueOf(i2), poVar);
                UiThreadUtil.runOnUiThread(poVar, 2000L);
            }
        }
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            canvas.drawRect((RectF) it.next(), this.A);
        }
    }

    public final void setHighlightedElementsRectangles(List<RectF> list) {
        list.getClass();
        this.B = list;
        invalidate();
    }

    public final void setTraceUpdates(List<id7> list) {
        list.getClass();
        for (id7 id7Var : list) {
            int i = id7Var.a;
            Integer numValueOf = Integer.valueOf(i);
            HashMap map = this.z;
            if (map.containsKey(numValueOf)) {
                Runnable runnable = (Runnable) map.get(Integer.valueOf(i));
                if (runnable != null) {
                    UiThreadUtil.removeOnUiThread(runnable);
                }
                map.remove(Integer.valueOf(i));
            }
            this.y.put(Integer.valueOf(i), id7Var);
        }
        invalidate();
    }
}
