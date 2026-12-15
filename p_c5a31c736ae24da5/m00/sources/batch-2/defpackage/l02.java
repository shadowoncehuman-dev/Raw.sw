package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l02 extends LinearLayout {
    private final mh appContext;
    private final ul6 shadowNodeProxy;
    private final boolean shouldUseAndroidLayout;
    private zz6 stateWrapper;

    public l02(Context context, mh mhVar) {
        super(context);
        this.appContext = mhVar;
        ul6 ul6Var = new ul6();
        new WeakReference(this);
        this.shadowNodeProxy = ul6Var;
    }

    public void clipToPaddingBox(Canvas canvas) {
        canvas.getClass();
        if (getClipToPadding()) {
            qx4.e(this, canvas, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        clipToPaddingBox(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void forceLayout() {
        super.forceLayout();
        if (getShouldUseAndroidLayout() && isAttachedToWindow() && isLaidOut()) {
            post(new k02(this, 1));
        }
    }

    public final mh getAppContext() {
        return this.appContext;
    }

    public final ul6 getShadowNodeProxy() {
        return this.shadowNodeProxy;
    }

    public boolean getShouldUseAndroidLayout() {
        return this.shouldUseAndroidLayout;
    }

    public final zz6 getStateWrapper() {
        return this.stateWrapper;
    }

    public final void measureAndLayout() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (getShouldUseAndroidLayout()) {
            post(new k02(this, 0));
        }
    }

    public final void setStateWrapper(zz6 zz6Var) {
        this.stateWrapper = zz6Var;
    }
}
