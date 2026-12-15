package com.facebook.react.uimanager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import defpackage.ak4;
import defpackage.ax7;
import defpackage.g14;
import defpackage.jx7;
import defpackage.uu5;
import defpackage.yw7;
import defpackage.zz6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import kt5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ViewManager<T extends View, C extends kt5> extends BaseJavaModule {
    private static final String TAG = "ViewManager";
    private yw7 mDelegate;
    private Map<Integer, Stack<T>> mRecyclableViews;

    public ViewManager() {
        super(null);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    private yw7 getOrCreateViewManagerDelegate() {
        yw7 yw7Var = this.mDelegate;
        if (yw7Var != null) {
            return yw7Var;
        }
        yw7 delegate = getDelegate();
        this.mDelegate = delegate;
        return delegate;
    }

    private Stack<T> getRecyclableViewStack(int i, boolean z) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map == null) {
            return null;
        }
        if (z && !map.containsKey(Integer.valueOf(i))) {
            this.mRecyclableViews.put(Integer.valueOf(i), new Stack<>());
        }
        return this.mRecyclableViews.get(Integer.valueOf(i));
    }

    public C createShadowNodeInstance() {
        throw new RuntimeException("ViewManager subclasses must implement createShadowNodeInstance()");
    }

    public T createView(int i, z97 z97Var, ot5 ot5Var, zz6 zz6Var, u93 u93Var) {
        uu5 uu5Var = (T) createViewInstance(i, z97Var, ot5Var, zz6Var);
        if (uu5Var instanceof uu5) {
            uu5Var.setOnInterceptTouchEventListener(u93Var);
        }
        return uu5Var;
    }

    public T createViewInstance(int i, z97 z97Var, ot5 ot5Var, zz6 zz6Var) {
        T t;
        Object objUpdateState;
        Stack<T> recyclableViewStack = getRecyclableViewStack(z97Var.b, true);
        if (recyclableViewStack == null || recyclableViewStack.empty()) {
            t = (T) createViewInstance(z97Var);
        } else {
            T tPop = recyclableViewStack.pop();
            if (ak4.c.enableViewRecycling() && tPop.getParent() != null) {
                ((ViewGroup) tPop.getParent()).removeView(tPop);
            }
            t = (T) recycleView(z97Var, tPop);
        }
        t.setId(i);
        addEventEmitters(z97Var, t);
        if (ot5Var != null) {
            updateProperties(t, ot5Var);
        }
        if (zz6Var != null && (objUpdateState = updateState(t, ot5Var, zz6Var)) != null) {
            updateExtraData(t, objUpdateState);
        }
        return t;
    }

    public abstract T createViewInstance(z97 z97Var);

    public boolean experimental_isPrefetchingEnabled() {
        return ak4.c.enableImagePrefetchingAndroid();
    }

    public Map<String, Integer> getCommandsMap() {
        return null;
    }

    public yw7 getDelegate() {
        if (this instanceof jx7) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("ViewManager using codegen must override getDelegate method (name: " + getName() + ")."));
        }
        p07 p07Var = new p07();
        p07Var.x = this;
        HashMap map = cx7.a;
        p07Var.y = cx7.c(getClass());
        return p07Var;
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return null;
    }

    public Map<String, Object> getExportedViewConstants() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public abstract String getName();

    public Map<String, String> getNativeProps() {
        Class<?> cls = getClass();
        Class<? extends C> shadowNodeClass = getShadowNodeClass();
        HashMap map = cx7.a;
        HashMap map2 = new HashMap();
        for (rx7 rx7Var : cx7.c(cls).a.values()) {
            map2.put(rx7Var.a, rx7Var.b);
        }
        if (shadowNodeClass != null) {
            HashMap map3 = cx7.b;
            ax7 ax7Var = (ax7) map3.get(shadowNodeClass);
            if (ax7Var == null) {
                ax7Var = (ax7) cx7.b(shadowNodeClass);
                if (ax7Var == null) {
                    ax7Var = new ax7(shadowNodeClass);
                }
                map3.put(shadowNodeClass, ax7Var);
            }
            for (rx7 rx7Var2 : ax7Var.a.values()) {
                map2.put(rx7Var2.a, rx7Var2.b);
            }
        }
        return map2;
    }

    public abstract Class<? extends C> getShadowNodeClass();

    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f, l78 l78Var, float f2, l78 l78Var2, float[] fArr) {
        return 0L;
    }

    public void onDropViewInstance(T t) {
        View viewPrepareToRecycleView;
        Context context = t.getContext();
        if (context == null) {
            g12.g(TAG, "onDropViewInstance: view [" + t.getId() + "] has a null context");
            return;
        }
        if (!(context instanceof z97)) {
            g12.g(TAG, "onDropViewInstance: view [" + t.getId() + "] has a context that is not a ThemedReactContext: " + context);
            return;
        }
        z97 z97Var = (z97) context;
        Stack<T> recyclableViewStack = getRecyclableViewStack(z97Var.b, false);
        if (recyclableViewStack == null || (viewPrepareToRecycleView = prepareToRecycleView(z97Var, t)) == null) {
            return;
        }
        recyclableViewStack.push(viewPrepareToRecycleView);
    }

    public void onSurfaceStopped(int i) {
        Map<Integer, Stack<T>> map = this.mRecyclableViews;
        if (map != null) {
            map.remove(Integer.valueOf(i));
        }
    }

    public abstract T prepareToRecycleView(z97 z97Var, T t);

    public void receiveCommand(T t, String str, ReadableArray readableArray) {
        getOrCreateViewManagerDelegate().i0(t, str, readableArray);
    }

    public void setupViewRecycling() {
        if (ak4.c.enableViewRecycling()) {
            this.mRecyclableViews = new HashMap();
        }
    }

    public void trimMemory() {
        if (this.mRecyclableViews != null) {
            this.mRecyclableViews = new HashMap();
        }
    }

    public abstract void updateExtraData(T t, Object obj);

    public void updateProperties(T t, ot5 ot5Var) {
        yw7 orCreateViewManagerDelegate = getOrCreateViewManagerDelegate();
        Iterator<Map.Entry<String, Object>> entryIterator = ot5Var.a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            orCreateViewManagerDelegate.o0(t, next.getKey(), next.getValue());
        }
        onAfterUpdateTransaction(t);
    }

    public Object updateState(T t, ot5 ot5Var, zz6 zz6Var) {
        return null;
    }

    public C createShadowNodeInstance(ReactApplicationContext reactApplicationContext) {
        return (C) createShadowNodeInstance();
    }

    @Deprecated
    public void receiveCommand(T t, int i, ReadableArray readableArray) {
    }

    public ViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mDelegate = null;
        this.mRecyclableViews = null;
    }

    public void onAfterUpdateTransaction(T t) {
    }

    public void addEventEmitters(z97 z97Var, T t) {
    }

    public T recycleView(z97 z97Var, T t) {
        return t;
    }

    public void experimental_prefetchResources(int i, z97 z97Var, g14 g14Var) {
    }

    public void setPadding(T t, int i, int i2, int i3, int i4) {
    }
}
