package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.facebook.react.bridge.Promise;
import com.facebook.react.fabric.interop.UIBlock;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ly7 implements oj7, UIBlock {
    public static final r41 n = new r41(9);
    public static final Object o = new Object();
    public static final Set p = Collections.newSetFromMap(new WeakHashMap());
    public final int a;
    public final String b;
    public final int c;
    public final double d;
    public final Integer e;
    public final Integer f;
    public final File g;
    public final String h;
    public final Promise i;
    public final Boolean j;
    public final boolean k;
    public final Activity l;
    public final Executor m;

    public ly7(int i, String str, int i2, double d, Integer num, Integer num2, File file, String str2, Boolean bool, Activity activity, boolean z, Promise promise, Executor executor) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = d;
        this.e = num;
        this.f = num2;
        this.g = file;
        this.h = str2;
        this.j = bool;
        this.l = activity;
        this.k = z;
        this.i = promise;
        this.m = executor;
    }

    public static void a(ly7 ly7Var, View view) throws IOException {
        String string;
        boolean z = -1 == ly7Var.c;
        boolean zEquals = "zip-base64".equals(ly7Var.h);
        r41 r41Var = n;
        jy7 jy7Var = new jy7((byte[]) r41Var.get());
        try {
            Point pointG = ly7Var.g(view, jy7Var);
            jy7Var.close();
            r41Var.set(jy7Var.i());
            int size = jy7Var.size();
            Locale locale = Locale.US;
            String str = pointG.x + ":" + pointG.y + "|";
            if (!z) {
                str = "";
            }
            if (zEquals) {
                Deflater deflater = new Deflater();
                try {
                    deflater.setInput(jy7Var.i(), 0, size);
                    deflater.finish();
                    jy7 jy7Var2 = new jy7(new byte[32]);
                    byte[] bArr = new byte[1024];
                    while (!deflater.finished()) {
                        jy7Var2.write(bArr, 0, deflater.deflate(bArr));
                    }
                    string = str + Base64.encodeToString(jy7Var2.i(), 0, jy7Var2.size(), 2);
                    deflater.end();
                } catch (Throwable th) {
                    deflater.end();
                    throw th;
                }
            } else {
                StringBuilder sbM = bv0.m(str);
                sbM.append(Base64.encodeToString(jy7Var.i(), 0, size, 2));
                string = sbM.toString();
            }
            ly7Var.i.resolve(string);
        } catch (Throwable th2) {
            jy7Var.close();
            throw th2;
        }
    }

    public static void b(ly7 ly7Var, View view) throws IOException {
        r41 r41Var = n;
        jy7 jy7Var = new jy7((byte[]) r41Var.get());
        try {
            ly7Var.g(view, jy7Var);
            jy7Var.close();
            r41Var.set(jy7Var.i());
            String strEncodeToString = Base64.encodeToString(jy7Var.i(), 0, jy7Var.size(), 2);
            String str = ly7Var.b;
            if ("jpg".equals(str)) {
                str = "jpeg";
            } else if ("webm".equals(str)) {
                str = "webp";
            }
            ly7Var.i.resolve("data:image/" + str + ";base64," + strEncodeToString);
        } catch (Throwable th) {
            jy7Var.close();
            throw th;
        }
    }

    public static void c(ly7 ly7Var, View view) throws IOException {
        File file = ly7Var.g;
        String string = Uri.fromFile(file).toString();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            r41 r41Var = n;
            jy7 jy7Var = new jy7((byte[]) r41Var.get());
            try {
                Point pointG = ly7Var.g(view, jy7Var);
                jy7Var.close();
                r41Var.set(jy7Var.i());
                int size = jy7Var.size();
                Locale locale = Locale.US;
                fileOutputStream.write((pointG.x + ":" + pointG.y + "|").getBytes(Charset.forName("US-ASCII")));
                fileOutputStream.write(jy7Var.i(), 0, size);
                fileOutputStream.close();
                ly7Var.i.resolve(string);
            } catch (Throwable th) {
                jy7Var.close();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static Bitmap d(int i, int i2) {
        synchronized (o) {
            try {
                for (Bitmap bitmap : p) {
                    if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                        p.remove(bitmap);
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                }
                return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(Canvas canvas, View view, View view2) {
        ArrayList arrayList = new ArrayList();
        if (view2 != view) {
            View view3 = view2;
            while (view3 != null && view3 != view) {
                arrayList.add(view3);
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            View view4 = (View) arrayList.get(size);
            int paddingTop = 0;
            float translationX = view4.getTranslationX() + view4.getLeft() + (view4 != view2 ? view4.getPaddingLeft() : 0);
            int top = view4.getTop();
            if (view4 != view2) {
                paddingTop = view4.getPaddingTop();
            }
            canvas.translate(translationX, view4.getTranslationY() + top + paddingTop);
            canvas.rotate(view4.getRotation(), view4.getPivotX(), view4.getPivotY());
            canvas.scale(view4.getScaleX(), view4.getScaleY(), view4.getPivotX(), view4.getPivotY());
        }
    }

    public static Bitmap f(SurfaceView surfaceView) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        if (surfaceView.getWidth() > 0 && surfaceView.getHeight() > 0) {
            Bitmap bitmapJ = j(surfaceView.getWidth(), surfaceView.getHeight());
            AtomicReference atomicReference = new AtomicReference(bitmapJ);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            AtomicInteger atomicInteger = new AtomicInteger(-1);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            try {
                PixelCopy.request(surfaceView, bitmapJ, new hy7(atomicInteger, countDownLatch, atomicBoolean, atomicReference), new Handler(Looper.getMainLooper()));
                try {
                    try {
                        if (countDownLatch.await(5L, TimeUnit.SECONDS) && atomicInteger.get() == 0) {
                            Bitmap bitmap5 = (Bitmap) atomicReference.getAndSet(null);
                            atomicBoolean.set(true);
                            if (countDownLatch.getCount() == 0 && (bitmap4 = (Bitmap) atomicReference.getAndSet(null)) != null) {
                                l(bitmap4);
                            }
                            return bitmap5;
                        }
                        atomicBoolean.set(true);
                        if (countDownLatch.getCount() == 0 && (bitmap3 = (Bitmap) atomicReference.getAndSet(null)) != null) {
                            l(bitmap3);
                            return null;
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        Log.e("ly7", "Interrupted PixelCopy for " + surfaceView, e);
                        atomicBoolean.set(true);
                        if (countDownLatch.getCount() == 0 && (bitmap = (Bitmap) atomicReference.getAndSet(null)) != null) {
                            l(bitmap);
                        }
                    }
                } catch (Throwable th) {
                    atomicBoolean.set(true);
                    if (countDownLatch.getCount() == 0 && (bitmap2 = (Bitmap) atomicReference.getAndSet(null)) != null) {
                        l(bitmap2);
                    }
                    throw th;
                }
            } catch (IllegalArgumentException e2) {
                l(bitmapJ);
                Log.e("ly7", "Cannot PixelCopy for " + surfaceView, e2);
            }
        }
        return null;
    }

    public static void h(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            h(viewGroup.getChildAt(i), arrayList);
        }
    }

    public static void i(ScrollView scrollView, int i, int i2) {
        scrollView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        scrollView.layout(scrollView.getLeft(), scrollView.getTop(), scrollView.getLeft() + i, scrollView.getTop() + i2);
    }

    public static Bitmap j(int i, int i2) {
        synchronized (o) {
            try {
                for (Bitmap bitmap : p) {
                    if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                        p.remove(bitmap);
                        bitmap.eraseColor(0);
                        return bitmap;
                    }
                }
                return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void k(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            float alpha = view.getAlpha();
            if (alpha > 0.0f && alpha < 1.0f && viewGroup.getChildCount() > 1 && view.hasOverlappingRendering() && view.getLayerType() == 0) {
                arrayList.add(view);
                view.setLayerType(1, null);
            }
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                k(viewGroup.getChildAt(i), arrayList);
            }
        }
    }

    public static void l(Bitmap bitmap) {
        synchronized (o) {
            p.add(bitmap);
        }
    }

    public static void n(oc7 oc7Var, AtomicBoolean atomicBoolean) {
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                oc7Var.c(atomicBoolean2);
                return;
            } finally {
                atomicBoolean.set(true);
            }
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicReference atomicReference = new AtomicReference();
        Handler handler = new Handler(Looper.getMainLooper());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        gy7 gy7Var = new gy7(atomicInteger, countDownLatch, oc7Var, atomicBoolean2, atomicReference, atomicBoolean);
        if (!handler.post(gy7Var)) {
            atomicBoolean.set(true);
            of7.n("Failed to post task to UI thread (looper exiting?)");
            return;
        }
        long jNanoTime = System.nanoTime() + 5000000000L;
        boolean z = false;
        while (true) {
            try {
                long jNanoTime2 = jNanoTime - System.nanoTime();
                if (jNanoTime2 <= 0) {
                    atomicBoolean2.set(true);
                    handler.removeCallbacks(gy7Var);
                    if (atomicInteger.compareAndSet(0, 2)) {
                        atomicBoolean.set(true);
                    }
                    Log.e("ly7", "Timed out waiting for UI thread after 5s");
                    throw new ky7("Timed out waiting for UI thread after 5s");
                }
                try {
                    if (countDownLatch.await(jNanoTime2, TimeUnit.NANOSECONDS)) {
                        Throwable th = (Throwable) atomicReference.get();
                        if (th == null) {
                            if (z) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                            return;
                        } else {
                            if (th instanceof RuntimeException) {
                                throw ((RuntimeException) th);
                            }
                            if (!(th instanceof Error)) {
                                throw new RuntimeException(th);
                            }
                            throw ((Error) th);
                        }
                    }
                } catch (InterruptedException unused) {
                    z = true;
                }
            } catch (Throwable th2) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
    }

    public final void execute(UIBlockViewResolver uIBlockViewResolver) {
        View viewResolveView;
        int i = this.a;
        try {
            if (i == -1) {
                viewResolveView = this.l.getWindow().getDecorView().findViewById(R.id.content);
            } else {
                if (uIBlockViewResolver == null) {
                    throw null;
                }
                viewResolveView = uIBlockViewResolver.resolveView(i);
            }
            if (viewResolveView == null) {
                Log.e("ly7", pa3.g(i, "No view found with reactTag: "), new AssertionError());
                m("No view found with reactTag: " + i, null);
                return;
            }
            try {
                this.m.execute(new jl2(this, viewResolveView, 24, false));
            } catch (RejectedExecutionException e) {
                m("Capture executor rejected the snapshot", e);
            }
        } catch (Throwable th) {
            Log.e("ly7", "Failed to resolve view for snapshot", th);
            m("Failed to resolve view for snapshot: " + (th.getMessage() != null ? th.getMessage() : th.toString()), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01a4 */
    /* JADX WARN: Multi-variable type inference failed */
    public final Point g(View view, OutputStream outputStream) throws Throwable {
        Throwable th;
        AtomicBoolean atomicBoolean;
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmap5;
        Integer num;
        Iterator it;
        boolean z;
        Bitmap bitmapF;
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        AtomicReference atomicReference3 = new AtomicReference();
        AtomicReference atomicReference4 = new AtomicReference();
        boolean z2 = false;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        try {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setDither(true);
            n(new oc7(this, view, atomicReference3, atomicReference, atomicReference4, atomicReference2, atomicBoolean2), atomicBoolean2);
            Bitmap bitmap6 = (Bitmap) atomicReference.get();
            try {
                Canvas canvas = (Canvas) atomicReference2.get();
                Point point = (Point) atomicReference3.get();
                try {
                    if (bitmap6 == null || canvas == null || point == null) {
                        throw new RuntimeException("Impossible to snapshot the view: capture aborted");
                    }
                    int i = point.x;
                    int i2 = point.y;
                    ArrayList arrayList = new ArrayList();
                    h(view, arrayList);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        View view2 = (View) it2.next();
                        if (!(view2 instanceof TextureView)) {
                            atomicBoolean = atomicBoolean2;
                            it = it2;
                            z = z2;
                            if ((view2 instanceof SurfaceView) && this.k && (bitmapF = f((SurfaceView) view2)) != null) {
                                int iSave = canvas.save();
                                try {
                                    e(canvas, view, view2);
                                    canvas.drawBitmap(bitmapF, 0.0f, 0.0f, paint);
                                    canvas.restoreToCount(iSave);
                                    l(bitmapF);
                                } catch (Throwable th2) {
                                    canvas.restoreToCount(iSave);
                                    l(bitmapF);
                                    throw th2;
                                }
                            }
                            z2 = z;
                            atomicBoolean2 = atomicBoolean;
                            it2 = it;
                        } else if (view2.getVisibility() != 0) {
                            continue;
                        } else {
                            TextureView textureView = (TextureView) view2;
                            boolean zIsOpaque = textureView.isOpaque();
                            atomicBoolean = atomicBoolean2;
                            Bitmap bitmapJ = j(view2.getWidth(), view2.getHeight());
                            int iSave2 = canvas.save();
                            it = it2;
                            z = false;
                            try {
                                textureView.setOpaque(false);
                                textureView.getBitmap(bitmapJ);
                                e(canvas, view, view2);
                                canvas.drawBitmap(bitmapJ, 0.0f, 0.0f, paint);
                                textureView.setOpaque(zIsOpaque);
                                canvas.restoreToCount(iSave2);
                                l(bitmapJ);
                                z2 = z;
                                atomicBoolean2 = atomicBoolean;
                                it2 = it;
                            } catch (Throwable th3) {
                                textureView.setOpaque(zIsOpaque);
                                canvas.restoreToCount(iSave2);
                                l(bitmapJ);
                                throw th3;
                            }
                        }
                    }
                    atomicBoolean = atomicBoolean2;
                    Integer num2 = this.e;
                    try {
                        if (num2 == null || (num = this.f) == null || (num2.intValue() == i && num.intValue() == i2)) {
                            bitmap4 = bitmap6;
                        } else {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap6, num2.intValue(), num.intValue(), true);
                            Bitmap bitmap7 = (Bitmap) atomicReference4.getAndSet(null);
                            if (bitmap7 != null) {
                                l(bitmap7);
                            }
                            point.x = bitmapCreateScaledBitmap.getWidth();
                            point.y = bitmapCreateScaledBitmap.getHeight();
                            bitmap4 = bitmapCreateScaledBitmap;
                        }
                        int i3 = this.c;
                        if (-1 == i3 && (outputStream instanceof jy7)) {
                            int byteCount = bitmap4.getByteCount();
                            jy7 jy7Var = (jy7) outputStream;
                            bitmap4.copyPixelsToBuffer(jy7Var.e(byteCount));
                            jy7Var.p(byteCount);
                        } else if (!bitmap4.compress(iy7.a[i3], (int) (this.d * 100.0d), outputStream)) {
                            throw new RuntimeException("Failed to encode snapshot bitmap");
                        }
                        if (atomicBoolean.get() && (bitmap5 = (Bitmap) atomicReference4.getAndSet(null)) != null) {
                            l(bitmap5);
                        }
                        if (bitmap4 != bitmap6) {
                            l(bitmap4);
                        }
                        return point;
                    } catch (Throwable th4) {
                        th = th4;
                        bitmap = bitmap6;
                        bitmap2 = num2;
                        if (atomicBoolean.get() && (bitmap3 = (Bitmap) atomicReference4.getAndSet(null)) != null) {
                            l(bitmap3);
                        }
                        if (bitmap2 != bitmap) {
                            l(bitmap2);
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    bitmap = bitmap6;
                    bitmap2 = bitmap6;
                    if (atomicBoolean.get()) {
                        l(bitmap3);
                    }
                    if (bitmap2 != bitmap) {
                        l(bitmap2);
                    }
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                atomicBoolean = atomicBoolean2;
            }
        } catch (Throwable th7) {
            th = th7;
            atomicBoolean = atomicBoolean2;
            bitmap = null;
            bitmap2 = 0;
        }
    }

    public final void m(String str, Throwable th) {
        File file = this.g;
        if (file != null) {
            file.delete();
        }
        Promise promise = this.i;
        if (th == null) {
            promise.reject("E_UNABLE_TO_SNAPSHOT", str);
        } else {
            promise.reject("E_UNABLE_TO_SNAPSHOT", str, th);
        }
    }
}
