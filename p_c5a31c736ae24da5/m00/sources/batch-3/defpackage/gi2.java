package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.github.penfeizhou.animation.io.Reader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class gi2 {
    public static final Rect s = new Rect();
    public final b80 a;
    public final Handler b;
    public int e;
    public ByteBuffer m;
    public volatile Rect n;
    public final ArrayList c = new ArrayList();
    public int d = -1;
    public final HashSet f = new HashSet();
    public final AtomicBoolean g = new AtomicBoolean(true);
    public final di2 h = new di2(this, 0);
    public int i = 1;
    public final HashSet j = new HashSet();
    public final Object k = new Object();
    public final WeakHashMap l = new WeakHashMap();
    public w68 o = j();
    public Reader p = null;
    public boolean q = false;
    public volatile int r = 1;

    public gi2(b80 b80Var) {
        Looper mainLooper;
        this.a = b80Var;
        ba5 ba5Var = rh2.a;
        int andIncrement = ((AtomicInteger) ba5Var.y).getAndIncrement() % 4;
        ArrayList arrayList = (ArrayList) ba5Var.x;
        if (andIncrement >= arrayList.size()) {
            HandlerThread handlerThread = new HandlerThread(pa3.g(andIncrement, "FrameDecoderExecutor-"));
            handlerThread.start();
            arrayList.add(handlerThread);
            mainLooper = handlerThread.getLooper();
            if (mainLooper == null) {
                mainLooper = Looper.getMainLooper();
            }
        } else if (arrayList.get(andIncrement) == null || (mainLooper = ((HandlerThread) arrayList.get(andIncrement)).getLooper()) == null) {
            mainLooper = Looper.getMainLooper();
        }
        this.b = new Handler(mainLooper);
    }

    public final boolean a() {
        if (!n() || f() == 0) {
            return false;
        }
        if (g() <= 0 || this.e < g() - 1 || (this.e == g() - 1 && this.d < f() - 1)) {
            return true;
        }
        this.q = true;
        return false;
    }

    public final Rect b() {
        if (this.n == null) {
            if (this.r == 4) {
                Log.e("gi2", "In finishing,do not interrupt");
            }
            Thread threadCurrentThread = Thread.currentThread();
            this.b.post(new jl2(this, threadCurrentThread, 10, false));
            LockSupport.park(threadCurrentThread);
        }
        return this.n == null ? s : this.n;
    }

    public int c(int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
            int iMin = Math.min(b().width() / i, b().height() / i2);
            while (true) {
                int i4 = i3 * 2;
                if (i4 > iMin) {
                    break;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    public oh2 d(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.c;
        if (i >= arrayList.size()) {
            return null;
        }
        return (oh2) arrayList.get(i);
    }

    public Bitmap e() {
        if (this.r != 1) {
            Log.e("gi2", ",stop first");
            return null;
        }
        this.r = 2;
        this.g.compareAndSet(true, false);
        if (this.c.size() == 0) {
            Reader reader = this.p;
            if (reader == null) {
                ByteBuffer byteBuffer = this.a.x;
                byteBuffer.position(0);
                this.p = h(new j18(byteBuffer));
            } else {
                reader.reset();
            }
            k(p(this.p));
        }
        this.d = -1;
        while (this.d < 0 && a()) {
            u();
        }
        this.m.rewind();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(b().width() / i(), b().height() / i(), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(this.m);
        m();
        return bitmapCreateBitmap;
    }

    public int f() {
        return this.c.size();
    }

    public abstract int g();

    public abstract Reader h(j18 j18Var);

    public int i() {
        return this.i;
    }

    public abstract w68 j();

    public final void k(Rect rect) {
        this.n = rect;
        long jWidth = ((long) rect.width()) * ((long) rect.height());
        int i = this.i;
        long j = ((jWidth / (((long) i) * ((long) i))) + 1) * 4;
        try {
            this.m = ByteBuffer.allocate((int) j);
            if (this.o == null) {
                this.o = j();
            }
        } catch (OutOfMemoryError e) {
            Log.e("gi2", String.format("OutOfMemoryError in FrameSeqDecoder: Buffer needed: %.2fMB (%,d bytes)", Double.valueOf(j / 1048576.0d), Long.valueOf(j)));
            this.m = null;
            this.n = s;
            throw e;
        }
    }

    public final void l() {
        this.g.compareAndSet(true, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (f() == 0) {
                try {
                    Reader reader = this.p;
                    if (reader == null) {
                        ByteBuffer byteBuffer = this.a.x;
                        byteBuffer.position(0);
                        this.p = h(new j18(byteBuffer));
                    } else {
                        reader.reset();
                    }
                    k(p(this.p));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            Log.i("gi2", " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.r = 2;
            if (g() != 0 && this.q) {
                Log.i("gi2", " No need to started");
                return;
            }
            this.d = -1;
            this.b.removeCallbacks(this.h);
            this.h.run();
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                Message.obtain(((ph2) it.next()).D, 1).sendToTarget();
            }
        } catch (Throwable th2) {
            Log.i("gi2", " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.r = 2;
            throw th2;
        }
    }

    public final void m() {
        this.b.removeCallbacks(this.h);
        this.c.clear();
        synchronized (this.k) {
            try {
                for (Bitmap bitmap : this.j) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                this.j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.m != null) {
            this.m = null;
        }
        this.l.clear();
        try {
            Reader reader = this.p;
            if (reader != null) {
                reader.close();
                this.p = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        r();
        this.r = 1;
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            Message.obtain(((ph2) it.next()).D, 2).sendToTarget();
        }
    }

    public final boolean n() {
        return this.r == 2 || this.r == 3;
    }

    public final Bitmap o(int i, int i2) {
        synchronized (this.k) {
            try {
                Iterator it = this.j.iterator();
                Bitmap bitmapCreateBitmap = null;
                while (it.hasNext()) {
                    int i3 = i * i2 * 4;
                    Bitmap bitmap = (Bitmap) it.next();
                    if (bitmap != null && bitmap.getAllocationByteCount() >= i3) {
                        it.remove();
                        if (bitmap.getWidth() != i || bitmap.getHeight() != i2) {
                            if (i > 0 && i2 > 0) {
                                bitmap.reconfigure(i, i2, Bitmap.Config.ARGB_8888);
                            }
                        }
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                    bitmapCreateBitmap = bitmap;
                }
                if (i <= 0 || i2 <= 0) {
                    return null;
                }
                try {
                    try {
                        bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (OutOfMemoryError e2) {
                    e2.printStackTrace();
                }
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Rect p(Reader reader);

    public final void q(Bitmap bitmap) {
        synchronized (this.k) {
            try {
                if (bitmap != null) {
                    this.j.add(bitmap);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void r();

    public abstract void s(oh2 oh2Var);

    public final void t() {
        if (this.n == s) {
            return;
        }
        if (this.r == 2 || this.r == 3) {
            Log.i("gi2", " Already started");
            return;
        }
        if (this.r == 4) {
            Log.e("gi2", " Processing,wait for finish at ".concat(dr0.w(this.r)));
        }
        this.r = 3;
        if (Looper.myLooper() == this.b.getLooper()) {
            l();
        } else {
            this.b.post(new di2(this, 2));
        }
    }

    public final long u() {
        int i = this.d + 1;
        this.d = i;
        if (i >= f()) {
            this.d = 0;
            this.e++;
        }
        oh2 oh2VarD = d(this.d);
        if (oh2VarD == null) {
            return 0L;
        }
        s(oh2VarD);
        return oh2VarD.frameDuration;
    }

    public final void v() {
        if (this.n == s) {
            return;
        }
        if (this.r == 4 || this.r == 1) {
            Log.i("gi2", "No need to stop");
            return;
        }
        if (this.r == 3) {
            Log.e("gi2", "Processing,wait for finish at ".concat(dr0.w(this.r)));
        }
        this.r = 4;
        if (Looper.myLooper() == this.b.getLooper()) {
            m();
        } else {
            this.b.post(new di2(this, 3));
        }
    }
}
