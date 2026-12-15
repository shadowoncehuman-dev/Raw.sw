package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vb extends js7 implements Animatable {
    public j6 A = null;
    public ArrayList B = null;
    public final sb C = new sb(this);
    public final tb y = new tb();
    public final Context z;

    public vb(Context context) {
        this.z = context;
    }

    @Override // android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        tb tbVar = this.y;
        tbVar.a.draw(canvas);
        if (tbVar.b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getAlpha() : this.y.a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.y.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getColorFilter() : this.y.a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((js7) this).x != null) {
            return new ub(0, ((js7) this).x.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getIntrinsicHeight() : this.y.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getIntrinsicWidth() : this.y.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.getOpacity() : this.y.a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        tb tbVar;
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            tbVar = this.y;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayU = tn2.u(resources, theme, attributeSet, ve2.e);
                    int resourceId = typedArrayU.getResourceId(0, 0);
                    if (resourceId != 0) {
                        ss7 ss7Var = new ss7();
                        ThreadLocal threadLocal = i46.a;
                        ((js7) ss7Var).x = resources.getDrawable(resourceId, theme);
                        new rs7(((js7) ss7Var).x.getConstantState());
                        ss7Var.C = false;
                        ss7Var.setCallback(this.C);
                        ss7 ss7Var2 = tbVar.a;
                        if (ss7Var2 != null) {
                            ss7Var2.setCallback(null);
                        }
                        tbVar.a = ss7Var;
                    }
                    typedArrayU.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, ve2.f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.z;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            a66.m("Context can't be null when inflating animators");
                            return;
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(tbVar.a.y.b.o.get(string));
                        if (tbVar.c == null) {
                            tbVar.c = new ArrayList();
                            tbVar.d = new ok(0);
                        }
                        tbVar.c.add(animatorLoadAnimator);
                        tbVar.d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (tbVar.b == null) {
            tbVar.b = new AnimatorSet();
        }
        tbVar.b.playTogether(tbVar.c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.isAutoMirrored() : this.y.a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.y.b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.isStateful() : this.y.a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.y.a.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.setLevel(i) : this.y.a.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = ((js7) this).x;
        return drawable != null ? drawable.setState(iArr) : this.y.a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.y.a.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.y.a.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.y.a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            this.y.a.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.y.a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.y.a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.y.a.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        tb tbVar = this.y;
        if (tbVar.b.isStarted()) {
            return;
        }
        tbVar.b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = ((js7) this).x;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.y.b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
