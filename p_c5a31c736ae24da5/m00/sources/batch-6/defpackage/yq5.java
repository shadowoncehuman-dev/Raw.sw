package defpackage;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yq5 {
    public static ReactApplicationContext b;
    public static final ThreadPoolExecutor c;
    public static final ThreadPoolExecutor d;
    public static boolean e;
    public static final SparseArray f;
    public final yv4 a;

    static {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c = new ThreadPoolExecutor(5, 10, 5000L, timeUnit, linkedBlockingQueue);
        new LinkedBlockingQueue();
        d = new ThreadPoolExecutor(2, 10, 5000L, timeUnit, linkedBlockingQueue);
        e = false;
        f = new SparseArray();
    }

    public yq5(ReactApplicationContext reactApplicationContext) {
        yv4 yv4VarA = zv4.b;
        if (yv4VarA == null) {
            yv4VarA = zv4.a();
            zv4.b = yv4VarA;
        }
        this.a = yv4VarA;
        reactApplicationContext.getClass();
        ze2 ze2Var = new ze2();
        eu0 eu0Var = (eu0) yv4VarA.G;
        jm4 jm4Var = new jm4(ze2Var);
        qn5 qn5Var = (qn5) eu0Var;
        qn5Var.getClass();
        qn5Var.x = jm4Var;
        b = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(new vq5());
    }
}
