package io.sentry.android.replay;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import defpackage.go3;
import defpackage.pj2;
import io.github.expo.kolibri.binary.BinaryTag;
import io.sentry.p4;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends go3 implements pj2 {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a y;
    public static final a z;
    public final /* synthetic */ int x;

    static {
        int i = 0;
        y = new a(i, 0);
        z = new a(i, 1);
        A = new a(i, 2);
        B = new a(i, 3);
        C = new a(i, 4);
        D = new a(i, 5);
        E = new a(i, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i, int i2) {
        super(i);
        this.x = i2;
    }

    @Override // defpackage.pj2
    public final Object invoke() throws NoSuchFieldException {
        Method method;
        switch (this.x) {
            case BinaryTag.BOOLEAN /* 0 */:
                return new wz5("_[a-z]");
            case 1:
                y yVar = new y();
                new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new p4(16, yVar));
                return yVar;
            case BinaryTag.INT /* 2 */:
                Lazy lazy = d0.a;
                Class cls = (Class) d0.a.getValue();
                if (cls == null) {
                    return null;
                }
                Field declaredField = cls.getDeclaredField("mViews");
                declaredField.setAccessible(true);
                return declaredField;
            case BinaryTag.LONG /* 3 */:
                try {
                    return Class.forName("android.view.WindowManagerGlobal");
                } catch (Throwable th) {
                    Log.w("WindowManagerSpy", th);
                    return null;
                }
            case BinaryTag.FLOAT /* 4 */:
                Lazy lazy2 = d0.a;
                Class cls2 = (Class) d0.a.getValue();
                if (cls2 == null || (method = cls2.getMethod("getInstance", null)) == null) {
                    return null;
                }
                return method.invoke(null, null);
            case BinaryTag.DOUBLE /* 5 */:
                try {
                    return Class.forName("com.android.internal.policy.DecorView");
                } catch (Throwable th2) {
                    Log.d("WindowSpy", "Unexpected exception loading DecorView on API " + Build.VERSION.SDK_INT, th2);
                    return null;
                }
            default:
                Class cls3 = (Class) j0.a.getValue();
                if (cls3 == null) {
                    return null;
                }
                try {
                    Field declaredField2 = cls3.getDeclaredField("mWindow");
                    declaredField2.setAccessible(true);
                    return declaredField2;
                } catch (NoSuchFieldException e) {
                    Log.d("WindowSpy", "Unexpected exception retrieving " + cls3 + "#mWindow on API " + Build.VERSION.SDK_INT, e);
                    return null;
                }
        }
    }
}
