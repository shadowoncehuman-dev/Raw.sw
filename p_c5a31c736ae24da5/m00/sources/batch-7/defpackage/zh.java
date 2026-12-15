package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zh implements Runnable {
    public final /* synthetic */ int x;
    public static final zh y = new zh(0);
    public static final /* synthetic */ zh z = new zh(3);
    public static final /* synthetic */ zh A = new zh(4);

    public /* synthetic */ zh(int i) {
        this.x = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            case 1:
                try {
                    int i = hd7.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (fq1.k != null) {
                        fq1.a().c();
                        break;
                    }
                    return;
                } finally {
                    int i2 = hd7.a;
                    Trace.endSection();
                }
            case 2:
                return;
            case 3:
                nk8.i.incrementAndGet();
                return;
            default:
                nk8.i.incrementAndGet();
                return;
        }
    }

    private final void a() {
    }
}
