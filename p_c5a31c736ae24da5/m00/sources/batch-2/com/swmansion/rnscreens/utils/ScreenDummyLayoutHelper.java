package com.swmansion.rnscreens.utils;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.ea0;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\nJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "", "fontSize", "", "isTitleEmpty", "applyTopInset", "", "computeDummyLayout", "(IZZ)F", "ue6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenDummyLayoutHelper implements LifecycleEventListener {
    public static final ue6 G = new ue6();
    public static WeakReference H = new WeakReference(null);
    public float A;
    public int B;
    public ea0 C;
    public WeakReference D;
    public ve6 E;
    public volatile boolean F;
    public CoordinatorLayout x;
    public oe y;
    public Toolbar z;

    private final synchronized float computeDummyLayout(int fontSize, boolean isTitleEmpty, boolean applyTopInset) {
        int i;
        if (!this.F) {
            Object obj = this.D.get();
            if (obj == null) {
                throw new IllegalArgumentException("[RNScreens] Context was null-ed before dummy layout was initialized");
            }
            if (!b((ReactApplicationContext) obj)) {
                Log.e("ScreenDummyLayoutHelper", "[RNScreens] Failed to late-init layout while computing header height. This is most likely a race-condition-bug in react-native-screens, please file an issue at https://github.com/software-mansion/react-native-screens/issues");
                return 0.0f;
            }
        }
        ea0 ea0Var = this.C;
        ia0 ia0Var = new ia0(fontSize, isTitleEmpty, applyTopInset);
        ea0Var.getClass();
        ia0 ia0Var2 = (ia0) ea0Var.y;
        if (ia0Var2.a != Integer.MIN_VALUE && ia0Var2.equals(ia0Var)) {
            return this.C.x;
        }
        CoordinatorLayout coordinatorLayout = this.x;
        oe oeVar = this.y;
        Toolbar toolbar = this.z;
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.D.get();
        Activity currentActivity = reactApplicationContext != null ? reactApplicationContext.getCurrentActivity() : null;
        if (coordinatorLayout != null && oeVar != null && toolbar != null && currentActivity != null) {
            View decorView = currentActivity.getWindow().getDecorView();
            decorView.getClass();
            if (applyTopInset) {
                WeakHashMap weakHashMap = nw7.a;
                h48 h48VarA = gw7.a(decorView);
                if (h48VarA == null) {
                    i = 0;
                } else {
                    i = h48VarA.a.h(647).b;
                }
            } else {
                i = 0;
            }
            int width = decorView.getWidth();
            int height = decorView.getHeight();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(width, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(height, 1073741824);
            if (isTitleEmpty) {
                toolbar.setTitle("");
                toolbar.setContentInsetStartWithNavigation(0);
            } else {
                toolbar.setTitle("FontSize123!#$");
                toolbar.setContentInsetStartWithNavigation(this.B);
            }
            of6.i0.getClass();
            TextView textViewF = bj4.f(toolbar);
            if (textViewF != null) {
                textViewF.setTextSize(fontSize != -1 ? fontSize : this.A);
            }
            coordinatorLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            coordinatorLayout.layout(0, 0, width, height);
            float fA = ak4.A(oeVar.getHeight() + i);
            this.C = new ea0(new ia0(fontSize, isTitleEmpty, applyTopInset), fA);
            return fA;
        }
        return 0.0f;
    }

    public static final ScreenDummyLayoutHelper getInstance() {
        return G.getInstance();
    }

    public final void a(Activity activity) {
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(activity);
        oe oeVar = new oe(activity);
        oeVar.setLayoutParams(new iu0(-1, -2));
        Toolbar toolbar = new Toolbar(activity);
        toolbar.setTitle("FontSize123!#$");
        me meVar = new me(-2);
        meVar.a = 0;
        toolbar.setLayoutParams(meVar);
        of6.i0.getClass();
        TextView textViewF = bj4.f(toolbar);
        if (textViewF == null) {
            a66.m("[RNScreens] Failed to find TextView in children of Toolbar");
            return;
        }
        this.A = textViewF.getTextSize();
        this.B = toolbar.getContentInsetStartWithNavigation();
        oeVar.addView(toolbar);
        View view = new View(activity);
        view.setLayoutParams(new iu0(-1, -1));
        coordinatorLayout.addView(oeVar);
        coordinatorLayout.addView(view);
        this.x = coordinatorLayout;
        this.y = oeVar;
        this.z = toolbar;
        this.F = true;
    }

    public final boolean b(ReactApplicationContext reactApplicationContext) {
        if (this.F) {
            return true;
        }
        if (!reactApplicationContext.hasCurrentActivity()) {
            return false;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            p70.s("[RNScreens] Attempt to use context detached from activity. This could happen only due to race-condition.");
            return false;
        }
        synchronized (this) {
            if (this.F) {
                return true;
            }
            a(currentActivity);
            if (this.E == null) {
                this.E = new ve6(currentActivity, this);
                currentActivity.getApplication().registerActivityLifecycleCallbacks(this.E);
            }
            return true;
        }
    }

    public final void onHostDestroy() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.D.get();
        if (reactApplicationContext != null) {
            reactApplicationContext.removeLifecycleEventListener(this);
        }
    }

    public final void onHostResume() {
        ReactApplicationContext reactApplicationContext;
        vm5 vm5Var = new vm5(3);
        Object obj = this.D.get();
        if (obj != null) {
            reactApplicationContext = (ReactApplicationContext) obj;
        } else {
            p70.q(vm5Var.invoke());
            reactApplicationContext = null;
        }
        if (b(reactApplicationContext)) {
            reactApplicationContext.removeLifecycleEventListener(this);
        } else {
            Log.w("ScreenDummyLayoutHelper", "[RNScreens] Failed to initialise dummy layout in onHostResume.");
        }
    }

    public final void onHostPause() {
    }
}
