package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ti5 extends ki5 {
    public final /* synthetic */ Activity L;
    public final /* synthetic */ int M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti5(oi5 oi5Var, Activity activity, int i) {
        super(oi5Var);
        this.L = activity;
        this.M = i;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        if (((ki5) this).y == null) {
            return;
        }
        oi5 oi5Var = ((ki5) this).x;
        ViewGroup viewGroup = (ViewGroup) oi5Var.getThemedReactContext().a.getCurrentActivity().findViewById(R.id.content);
        if (viewGroup.getRootView() != oi5Var.getRootView()) {
            oi5Var.getRootView().setVisibility(0);
        } else {
            oi5Var.setVisibility(0);
        }
        Activity activity = this.L;
        activity.getWindow().clearFlags(512);
        viewGroup.removeView(((ki5) this).y);
        ((ki5) this).z.onCustomViewHidden();
        ((ki5) this).y = null;
        ((ki5) this).z = null;
        activity.setRequestedOrientation(this.M);
        z97 themedReactContext = oi5Var.getThemedReactContext();
        themedReactContext.getClass();
        themedReactContext.a.removeLifecycleEventListener(this);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        view.getClass();
        customViewCallback.getClass();
        if (((ki5) this).y != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        ((ki5) this).y = view;
        ((ki5) this).z = customViewCallback;
        Activity activity = this.L;
        activity.setRequestedOrientation(-1);
        ((ki5) this).y.setSystemUiVisibility(7942);
        activity.getWindow().setFlags(512, 512);
        ((ki5) this).y.setBackgroundColor(-16777216);
        oi5 oi5Var = ((ki5) this).x;
        ViewGroup viewGroup = (ViewGroup) oi5Var.getThemedReactContext().a.getCurrentActivity().findViewById(R.id.content);
        viewGroup.addView(((ki5) this).y, ki5.K);
        if (viewGroup.getRootView() != oi5Var.getRootView()) {
            oi5Var.getRootView().setVisibility(8);
        } else {
            oi5Var.setVisibility(8);
        }
        z97 themedReactContext = oi5Var.getThemedReactContext();
        themedReactContext.getClass();
        themedReactContext.a.addLifecycleEventListener(this);
    }
}
