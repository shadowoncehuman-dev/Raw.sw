package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.Log;
import android.widget.FrameLayout;
import com.facebook.imageutils.JfifUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c71 {
    public int a;
    public int b;
    public Object c;
    public final Object d;
    public final Object e;
    public Object f;

    public c71(int i) {
        this.c = new s58(15);
        this.d = new c04(0);
        this.e = new HashMap();
        this.f = new HashMap();
        this.a = i;
    }

    public static boolean a(c71 c71Var) {
        return Objects.equals(((ue2) c71Var.c).n, "audio/raw");
    }

    public static int n(int i, int i2) {
        if (i == -1) {
            i = i2 - 1;
        }
        int iH = j93.h(i, 0, i2 - 1);
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 || iH == 0) {
                    return 4;
                }
                if (iH == 1) {
                    return 6;
                }
            } else if (iH == 0) {
                return 4;
            }
        }
        return 3;
    }

    public void b(Bitmap bitmap, float f) {
        RenderScript renderScript = (RenderScript) this.d;
        ScriptIntrinsicBlur scriptIntrinsicBlur = (ScriptIntrinsicBlur) this.e;
        try {
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap);
            if (bitmap.getHeight() != this.b || bitmap.getWidth() != this.a) {
                Allocation allocation = (Allocation) this.f;
                if (allocation != null) {
                    allocation.destroy();
                }
                this.f = Allocation.createTyped(renderScript, allocationCreateFromBitmap.getType());
                this.a = bitmap.getWidth();
                this.b = bitmap.getHeight();
            }
            scriptIntrinsicBlur.setRadius(Math.min(f, 25.0f));
            scriptIntrinsicBlur.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlur.forEach((Allocation) this.f);
            ((Allocation) this.f).copyTo(bitmap);
            allocationCreateFromBitmap.destroy();
        } catch (Exception e) {
            Log.e("BlurView", "RenderScript blur failed. Rendering unblurred snapshot", e);
        }
    }

    public void c(int i, Class cls) {
        NavigableMap navigableMapK = k(cls);
        Integer num = (Integer) navigableMapK.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapK.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapK.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public void d(int i) {
        while (this.b > i) {
            Object objU = ((s58) this.c).u();
            xq7.i(objU);
            t70 t70VarI = i(objU.getClass());
            this.b -= t70VarI.b() * t70VarI.a(objU);
            c(t70VarI.a(objU), objU.getClass());
            if (Log.isLoggable(t70VarI.c(), 2)) {
                Log.v(t70VarI.c(), "evicted: " + t70VarI.a(objU));
            }
        }
    }

    public synchronized ExecutorService e() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (((ThreadPoolExecutor) this.c) == null) {
                this.c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new oq7(rq7.g + " Dispatcher", false));
            }
            threadPoolExecutor = (ThreadPoolExecutor) this.c;
            threadPoolExecutor.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public void f(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        l();
    }

    public void g(nv5 nv5Var) {
        nv5Var.y.decrementAndGet();
        f((ArrayDeque) this.e, nv5Var);
    }

    public synchronized Object h(int i, Class cls) {
        b04 b04Var;
        int i2;
        try {
            Integer num = (Integer) k(cls).ceilingKey(Integer.valueOf(i));
            boolean z = num != null && ((i2 = this.b) == 0 || this.a / i2 >= 2 || num.intValue() <= i * 8);
            c04 c04Var = (c04) this.d;
            if (z) {
                int iIntValue = num.intValue();
                o85 o85VarH1 = (o85) ((ArrayDeque) c04Var.y).poll();
                if (o85VarH1 == null) {
                    o85VarH1 = c04Var.h1();
                }
                b04Var = (b04) o85VarH1;
                b04Var.b = iIntValue;
                b04Var.c = cls;
            } else {
                o85 o85VarH2 = (o85) ((ArrayDeque) c04Var.y).poll();
                if (o85VarH2 == null) {
                    o85VarH2 = c04Var.h1();
                }
                b04Var = (b04) o85VarH2;
                b04Var.b = i;
                b04Var.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return j(b04Var, cls);
    }

    public t70 i(Class cls) {
        t70 t70Var;
        HashMap map = (HashMap) this.f;
        t70 t70Var2 = (t70) map.get(cls);
        if (t70Var2 != null) {
            return t70Var2;
        }
        if (cls.equals(int[].class)) {
            t70Var = new t70(1);
        } else {
            if (!cls.equals(byte[].class)) {
                p70.s("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            t70Var = new t70(0);
        }
        map.put(cls, t70Var);
        return t70Var;
    }

    public Object j(b04 b04Var, Class cls) {
        t70 t70VarI = i(cls);
        Object objF = ((s58) this.c).f(b04Var);
        if (objF != null) {
            this.b -= t70VarI.b() * t70VarI.a(objF);
            c(t70VarI.a(objF), cls);
        }
        if (objF != null) {
            return objF;
        }
        if (Log.isLoggable(t70VarI.c(), 2)) {
            Log.v(t70VarI.c(), "Allocated " + b04Var.b + " bytes");
        }
        int i = b04Var.b;
        switch (t70VarI.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new byte[i];
            default:
                return new int[i];
        }
    }

    public NavigableMap k(Class cls) {
        HashMap map = (HashMap) this.e;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062 */
    public void l() {
        int size;
        int i;
        nv5 nv5Var;
        ExecutorService executorServiceE;
        byte[] bArr = rq7.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.d).iterator();
                it.getClass();
                while (it.hasNext()) {
                    nv5 nv5Var2 = (nv5) it.next();
                    if (((ArrayDeque) this.e).size() >= this.a) {
                        break;
                    }
                    if (nv5Var2.y.get() < this.b) {
                        it.remove();
                        nv5Var2.y.incrementAndGet();
                        arrayList.add(nv5Var2);
                        ((ArrayDeque) this.e).add(nv5Var2);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.e).size();
                    ((ArrayDeque) this.f).size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    nv5Var = (nv5) arrayList.get(i);
                    executorServiceE = e();
                    nv5Var.getClass();
                    qv5 qv5Var = nv5Var.z;
                    c71 c71Var = qv5Var.x.x;
                    byte[] bArr2 = rq7.a;
                    try {
                        try {
                            ((ThreadPoolExecutor) executorServiceE).execute(nv5Var);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e);
                            qv5Var.j(interruptedIOException);
                            nv5Var.x.onFailure(qv5Var, interruptedIOException);
                            qv5Var.x.x.g(nv5Var);
                        }
                    } catch (Throwable th) {
                        qv5Var.x.x.g(nv5Var);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        size = arrayList.size();
        while (i < size) {
            nv5Var = (nv5) arrayList.get(i);
            executorServiceE = e();
            nv5Var.getClass();
            qv5 qv5Var2 = nv5Var.z;
            c71 c71Var2 = qv5Var2.x.x;
            byte[] bArr3 = rq7.a;
            try {
                try {
                    ((ThreadPoolExecutor) executorServiceE).execute(nv5Var);
                } catch (RejectedExecutionException e2) {
                    InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                    interruptedIOException2.initCause(e2);
                    qv5Var2.j(interruptedIOException2);
                    nv5Var.x.onFailure(qv5Var2, interruptedIOException2);
                    qv5Var2.x.x.g(nv5Var);
                }
            } catch (Throwable th3) {
                qv5Var2.x.x.g(nv5Var);
                throw th3;
            }
        }
    }

    public synchronized void m(Object obj) {
        Class<?> cls = obj.getClass();
        t70 t70VarI = i(cls);
        int iA = t70VarI.a(obj);
        int iB = t70VarI.b() * iA;
        if (iB <= this.a / 2) {
            c04 c04Var = (c04) this.d;
            o85 o85VarH1 = (o85) ((ArrayDeque) c04Var.y).poll();
            if (o85VarH1 == null) {
                o85VarH1 = c04Var.h1();
            }
            b04 b04Var = (b04) o85VarH1;
            b04Var.b = iA;
            b04Var.c = cls;
            ((s58) this.c).s(b04Var, obj);
            NavigableMap navigableMapK = k(cls);
            Integer num = (Integer) navigableMapK.get(Integer.valueOf(b04Var.b));
            Integer numValueOf = Integer.valueOf(b04Var.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapK.put(numValueOf, Integer.valueOf(iIntValue));
            this.b += iB;
            d(this.a);
        }
    }

    public void o(int i) {
        if (i < 1) {
            p70.q(pa3.g(i, "max < 1: "));
            return;
        }
        synchronized (this) {
            this.b = i;
        }
        l();
    }

    public c71(Context context) {
        this.c = new Paint(2);
        this.a = -1;
        this.b = -1;
        RenderScript renderScriptCreate = RenderScript.create(context);
        this.d = renderScriptCreate;
        this.e = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    public c71() {
        this.a = 64;
        this.b = 5;
        this.d = new ArrayDeque();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
    }

    public c71(FrameLayout frameLayout, i1 i1Var) {
        this.c = frameLayout;
        this.d = i1Var;
        BottomSheetBehavior bottomSheetBehaviorE = BottomSheetBehavior.E(frameLayout);
        this.e = bottomSheetBehaviorE;
        this.a = 1;
        this.b = -1;
        this.f = new g40(3, this);
        bottomSheetBehaviorE.Q(true);
    }

    public c71(ue2 ue2Var, ue2 ue2Var2, int i, int i2, lq lqVar, sq sqVar) {
        this.c = ue2Var;
        this.d = ue2Var2;
        this.a = i;
        this.b = i2;
        this.e = lqVar;
        this.f = sqVar;
    }
}
