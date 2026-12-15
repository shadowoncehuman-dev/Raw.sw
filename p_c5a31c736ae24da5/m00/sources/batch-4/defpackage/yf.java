package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class yf extends ImageView {
    public final k8 x;
    public final qi2 y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        sb7.a(context);
        this.z = false;
        y97.a(this, getContext());
        k8 k8Var = new k8(this);
        this.x = k8Var;
        k8Var.m(attributeSet, i);
        qi2 qi2Var = new qi2(this);
        this.y = qi2Var;
        qi2Var.L(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.b();
        }
        qi2 qi2Var = this.y;
        if (qi2Var != null) {
            qi2Var.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        k8 k8Var = this.x;
        if (k8Var != null) {
            return k8Var.j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        k8 k8Var = this.x;
        if (k8Var != null) {
            return k8Var.k();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        zp0 zp0Var;
        qi2 qi2Var = this.y;
        if (qi2Var == null || (zp0Var = (zp0) qi2Var.A) == null) {
            return null;
        }
        return (ColorStateList) zp0Var.z;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        zp0 zp0Var;
        qi2 qi2Var = this.y;
        if (qi2Var == null || (zp0Var = (zp0) qi2Var.A) == null) {
            return null;
        }
        return (PorterDuff.Mode) zp0Var.A;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.y.z).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.p(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        qi2 qi2Var = this.y;
        if (qi2Var != null) {
            qi2Var.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        qi2 qi2Var = this.y;
        if (qi2Var != null && drawable != null && !this.z) {
            qi2Var.y = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (qi2Var != null) {
            qi2Var.c();
            if (this.z) {
                return;
            }
            ImageView imageView = (ImageView) qi2Var.z;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(qi2Var.y);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.z = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        qi2 qi2Var = this.y;
        if (qi2Var != null) {
            ImageView imageView = (ImageView) qi2Var.z;
            if (i != 0) {
                Drawable drawableO = l70.o(imageView.getContext(), i);
                if (drawableO != null) {
                    zl1.a(drawableO);
                }
                imageView.setImageDrawable(drawableO);
            } else {
                imageView.setImageDrawable(null);
            }
            qi2Var.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        qi2 qi2Var = this.y;
        if (qi2Var != null) {
            qi2Var.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.w(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.x(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        qi2 qi2Var = this.y;
        if (qi2Var != null) {
            if (((zp0) qi2Var.A) == null) {
                qi2Var.A = new zp0();
            }
            zp0 zp0Var = (zp0) qi2Var.A;
            zp0Var.z = colorStateList;
            zp0Var.y = true;
            qi2Var.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        qi2 qi2Var = this.y;
        if (qi2Var != null) {
            if (((zp0) qi2Var.A) == null) {
                qi2Var.A = new zp0();
            }
            zp0 zp0Var = (zp0) qi2Var.A;
            zp0Var.A = mode;
            zp0Var.x = true;
            qi2Var.c();
        }
    }

    public yf(Context context) {
        this(context, null, 0);
    }
}
