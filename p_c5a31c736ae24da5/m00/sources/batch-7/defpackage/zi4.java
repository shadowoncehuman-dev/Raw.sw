package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zi4 implements ThreadFactory {
    public final /* synthetic */ int a;
    public final String b;
    public final Object c;

    public zi4(String str, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = str;
                this.c = new AtomicInteger(1);
                break;
            default:
                this.c = Executors.defaultThreadFactory();
                this.b = str;
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.a;
        Object obj = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                Thread threadNewThread = ((ThreadFactory) obj).newThread(new a7(3, runnable));
                threadNewThread.setName(str);
                return threadNewThread;
            default:
                runnable.getClass();
                return new Thread(new h35(this, runnable), str + "-" + ((AtomicInteger) obj).getAndIncrement());
        }
    }
}
