package defpackage;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class go0 extends LayerDrawable {
    public final uv A;
    public final wv B;
    public final q30 C;
    public final Drawable D;
    public final List E;
    public final ry4 F;
    public k66 G;
    public s30 H;
    public final Context x;
    public final Drawable y;
    public final List z;

    public go0(Context context, Drawable drawable, List list, uv uvVar, wv wvVar, q30 q30Var, Drawable drawable2, List list2, ry4 ry4Var, k66 k66Var, s30 s30Var) {
        context.getClass();
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        if (drawable != null) {
            arrayList.add(drawable);
        }
        arrayList.addAll(new g24(list));
        if (uvVar != null) {
            arrayList.add(uvVar);
        }
        if (wvVar != null) {
            arrayList.add(wvVar);
        }
        if (q30Var != null) {
            arrayList.add(q30Var);
        }
        if (drawable2 != null) {
            arrayList.add(drawable2);
        }
        arrayList.addAll(new g24(list2));
        if (ry4Var != null) {
            arrayList.add(ry4Var);
        }
        super((Drawable[]) arrayList.toArray(new Drawable[0]));
        this.x = context;
        this.y = drawable;
        this.z = list;
        this.A = uvVar;
        this.B = wvVar;
        this.C = q30Var;
        this.D = drawable2;
        this.E = list2;
        this.F = ry4Var;
        this.G = k66Var;
        this.H = s30Var;
        setPaddingMode(1);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.getClass();
        s30 s30Var = this.H;
        if (s30Var == null || !s30Var.b()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        s30 s30Var2 = this.H;
        Context context = this.x;
        xo0 xo0VarC = s30Var2 != null ? s30Var2.c(getLayoutDirection(), context, getBounds().width(), getBounds().height()) : null;
        k66 k66Var = this.G;
        RectF rectFU = k66Var != null ? k66Var.u(context, getLayoutDirection()) : null;
        if (xo0VarC != null) {
            zu0 zu0Var = xo0VarC.c;
            zu0 zu0Var2 = xo0VarC.d;
            zu0 zu0Var3 = xo0VarC.b;
            zu0 zu0Var4 = xo0VarC.a;
            path.addRoundRect(new RectF(getBounds()), new float[]{ak4.E(zu0Var4.a + (rectFU != null ? rectFU.left : 0.0f)), ak4.E(zu0Var4.b + (rectFU != null ? rectFU.top : 0.0f)), ak4.E(zu0Var3.a + (rectFU != null ? rectFU.right : 0.0f)), ak4.E(zu0Var3.b + (rectFU != null ? rectFU.top : 0.0f)), ak4.E(zu0Var2.a + (rectFU != null ? rectFU.right : 0.0f)), ak4.E(zu0Var2.b + (rectFU != null ? rectFU.bottom : 0.0f)), ak4.E(zu0Var.a + (rectFU != null ? rectFU.left : 0.0f)), ak4.E(zu0Var.b + (rectFU != null ? rectFU.bottom : 0.0f))}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            m5.q(outline, path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
