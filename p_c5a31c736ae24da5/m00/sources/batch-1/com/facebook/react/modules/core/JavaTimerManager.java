package com.facebook.react.modules.core;

import android.util.SparseArray;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import defpackage.cb3;
import defpackage.lr2;
import defpackage.ya3;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class JavaTimerManager implements LifecycleEventListener, lr2 {
    public final rg1 A;
    public final Object B;
    public final Object C;
    public final SparseArray D;
    public final AtomicBoolean E;
    public final AtomicBoolean F;
    public final eb3 G;
    public final sz0 H;
    public cb3 I;
    public boolean J;
    public boolean K;
    public boolean L;
    public final PriorityQueue M;
    public final ReactApplicationContext x;
    public final ya3 y;
    public final jn5 z;

    public JavaTimerManager(ReactApplicationContext reactApplicationContext, ya3 ya3Var, jn5 jn5Var, rg1 rg1Var) {
        jn5Var.getClass();
        rg1Var.getClass();
        this.x = reactApplicationContext;
        this.y = ya3Var;
        this.z = jn5Var;
        this.A = rg1Var;
        this.B = new Object();
        this.C = new Object();
        this.D = new SparseArray();
        this.E = new AtomicBoolean(true);
        final int i = 0;
        this.F = new AtomicBoolean(false);
        this.G = new eb3(this);
        this.H = new sz0(1, this);
        final im0 im0Var = new im0(14);
        this.M = new PriorityQueue(11, new Comparator() { // from class: bb3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i2 = i;
                Object obj3 = im0Var;
                switch (i2) {
                    case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                        return ((Number) ((im0) obj3).invoke(obj, obj2)).intValue();
                    case 1:
                        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                        MaterialButton materialButton = (MaterialButton) obj;
                        MaterialButton materialButton2 = (MaterialButton) obj2;
                        int iCompareTo = Boolean.valueOf(materialButton.R).compareTo(Boolean.valueOf(materialButton2.R));
                        if (iCompareTo != 0) {
                            return iCompareTo;
                        }
                        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(materialButtonToggleGroup.indexOfChild(materialButton), materialButtonToggleGroup.indexOfChild(materialButton2));
                    default:
                        r44 r44Var = (r44) obj3;
                        return r44Var.a(obj2) - r44Var.a(obj);
                }
            }
        });
        reactApplicationContext.addLifecycleEventListener(this);
        WeakHashMap weakHashMap = kr2.g;
        q23.t(reactApplicationContext).a(this);
    }

    @Override // defpackage.lr2
    public final void a() {
        if (this.F.getAndSet(true)) {
            return;
        }
        if (!this.J) {
            this.z.b(in5.A, this.G);
            this.J = true;
        }
        synchronized (this.C) {
            if (this.L && !this.K) {
                this.z.b(in5.B, this.H);
                this.K = true;
            }
        }
    }

    @Override // defpackage.lr2
    public final void b(int i) {
        WeakHashMap weakHashMap = kr2.g;
        if (q23.t(this.x).d.isEmpty()) {
            this.F.set(false);
            c();
            d();
        }
    }

    public final void c() {
        WeakHashMap weakHashMap = kr2.g;
        kr2 kr2VarT = q23.t(this.x);
        if (this.J && this.E.get() && kr2VarT.d.isEmpty()) {
            this.z.d(in5.A, this.G);
            this.J = false;
        }
    }

    public void createTimer(int i, long j, boolean z) {
        db3 db3Var = new db3((System.nanoTime() / 1000000) + j, i, (int) j, z);
        synchronized (this.B) {
            this.M.add(db3Var);
            this.D.put(i, db3Var);
        }
    }

    public final void d() {
        if (!this.E.get() || this.F.get()) {
            return;
        }
        c();
    }

    public void deleteTimer(int i) {
        synchronized (this.B) {
            db3 db3Var = (db3) this.D.get(i);
            if (db3Var == null) {
                return;
            }
            this.D.remove(i);
            this.M.remove(db3Var);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        c();
        d();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        this.E.set(true);
        c();
        d();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        this.E.set(false);
        if (!this.J) {
            this.z.b(in5.A, this.G);
            this.J = true;
        }
        synchronized (this.C) {
            if (this.L && !this.K) {
                this.z.b(in5.B, this.H);
                this.K = true;
            }
        }
    }

    public void setSendIdleEvents(boolean z) {
        synchronized (this.C) {
            this.L = z;
        }
        UiThreadUtil.runOnUiThread(new ir(this, z, 1));
    }
}
