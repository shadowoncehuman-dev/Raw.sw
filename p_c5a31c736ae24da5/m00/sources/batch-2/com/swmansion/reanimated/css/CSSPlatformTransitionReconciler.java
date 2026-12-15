package com.swmansion.reanimated.css;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R0\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0015j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swmansion/reanimated/css/CSSPlatformTransitionReconciler;", "", "Lkotlin/Function0;", "", "beforeDraw", "<init>", "(Lpj2;)V", "Landroid/view/ViewTreeObserver;", "observer", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "listener", "", "retire", "(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnPreDrawListener;)V", "Landroid/view/View;", "view", "track", "(Landroid/view/View;)V", "invalidate", "()V", "Lpj2;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "tracked", "Ljava/util/HashMap;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CSSPlatformTransitionReconciler {
    private final pj2 beforeDraw;
    private final HashMap<ViewTreeObserver, ViewTreeObserver.OnPreDrawListener> tracked;

    public CSSPlatformTransitionReconciler(pj2 pj2Var) {
        pj2Var.getClass();
        this.beforeDraw = pj2Var;
        this.tracked = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retire(ViewTreeObserver observer, ViewTreeObserver.OnPreDrawListener listener) {
        if (observer.isAlive()) {
            observer.removeOnPreDrawListener(listener);
        }
        this.tracked.remove(observer);
    }

    private static final boolean track$lambda$0(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.getClass();
        return !viewTreeObserver.isAlive();
    }

    public final void invalidate() {
        for (Map.Entry<ViewTreeObserver, ViewTreeObserver.OnPreDrawListener> entry : this.tracked.entrySet()) {
            ViewTreeObserver key = entry.getKey();
            ViewTreeObserver.OnPreDrawListener value = entry.getValue();
            if (key.isAlive()) {
                key.removeOnPreDrawListener(value);
            }
        }
        this.tracked.clear();
    }

    public final void track(View view) {
        view.getClass();
        Set<ViewTreeObserver> setKeySet = this.tracked.keySet();
        setKeySet.getClass();
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            if (track$lambda$0((ViewTreeObserver) it.next())) {
                it.remove();
            }
        }
        if (view.isAttachedToWindow()) {
            final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (!viewTreeObserver.isAlive() || this.tracked.containsKey(viewTreeObserver)) {
                return;
            }
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.swmansion.reanimated.css.CSSPlatformTransitionReconciler$track$listener$1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    if (((Boolean) this.this$0.beforeDraw.invoke()).booleanValue()) {
                        return true;
                    }
                    CSSPlatformTransitionReconciler cSSPlatformTransitionReconciler = this.this$0;
                    ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                    viewTreeObserver2.getClass();
                    cSSPlatformTransitionReconciler.retire(viewTreeObserver2, this);
                    return true;
                }
            };
            this.tracked.put(viewTreeObserver, onPreDrawListener);
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
        }
    }
}
