package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ub extends Drawable.ConstantState {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ub(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.a) {
            case 0:
                return ((Drawable.ConstantState) this.b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.a) {
            case 0:
                return ((Drawable.ConstantState) this.b).getChangingConfigurations();
            case 1:
                return ((Drawable.ConstantState) this.b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                vb vbVar = new vb(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) obj).newDrawable();
                ((js7) vbVar).x = drawableNewDrawable;
                drawableNewDrawable.setCallback(vbVar.C);
                return vbVar;
            case 1:
                Drawable drawableNewDrawable2 = ((Drawable.ConstantState) obj).newDrawable();
                drawableNewDrawable2.getClass();
                return new ap4(drawableNewDrawable2);
            default:
                return new bn2(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                vb vbVar = new vb(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) obj).newDrawable(resources);
                ((js7) vbVar).x = drawableNewDrawable;
                drawableNewDrawable.setCallback(vbVar.C);
                return vbVar;
            case 1:
                Drawable drawableNewDrawable2 = ((Drawable.ConstantState) obj).newDrawable(resources);
                drawableNewDrawable2.getClass();
                return new ap4(drawableNewDrawable2);
            default:
                return new bn2(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.a) {
            case 0:
                vb vbVar = new vb(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources, theme);
                ((js7) vbVar).x = drawableNewDrawable;
                drawableNewDrawable.setCallback(vbVar.C);
                return vbVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
