package defpackage;

import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x77 {
    public static final HashMap e = new HashMap();
    public final String a;
    public final int b;
    public final int c;
    public final w77 d = new RejectedExecutionHandler() { // from class: w77
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminated() || threadPoolExecutor.isTerminating()) {
                return;
            }
            this.a.a("", true).execute(runnable);
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [w77] */
    public x77(String str) {
        this.a = str;
        mr5 mr5Var = mr5.b;
        JSONObject jSONObject = mr5Var.a;
        this.b = jSONObject != null ? jSONObject.optInt("android_task_executor_maximum_pool_size", 1) : 1;
        JSONObject jSONObject2 = mr5Var.a;
        this.c = jSONObject2 != null ? jSONObject2.optInt("android_task_executor_keep_alive_seconds", 3) : 3;
    }

    public static void c(String str) {
        HashMap map = e;
        synchronized (map) {
            try {
                ExecutorService executorService = (ExecutorService) map.get(str);
                if (executorService != null) {
                    executorService.shutdownNow();
                    map.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ExecutorService a(String str, boolean z) {
        ExecutorService executorServiceNewSingleThreadExecutor;
        String strB = b(str, z);
        HashMap map = e;
        synchronized (map) {
            try {
                ExecutorService executorService = (ExecutorService) map.get(strB);
                if (executorService != null) {
                    return executorService;
                }
                if (z) {
                    executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                } else {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, this.b, this.c, TimeUnit.SECONDS, new SynchronousQueue());
                    threadPoolExecutor.setRejectedExecutionHandler(this.d);
                    executorServiceNewSingleThreadExecutor = threadPoolExecutor;
                }
                map.put(strB, executorServiceNewSingleThreadExecutor);
                return executorServiceNewSingleThreadExecutor;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String b(String str, boolean z) {
        String str2 = this.a;
        return z ? bv0.i(str2, "TransactionalExecutor", str) : bv0.i(str2, "Executor", str);
    }
}
