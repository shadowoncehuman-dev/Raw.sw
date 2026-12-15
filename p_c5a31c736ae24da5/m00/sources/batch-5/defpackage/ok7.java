package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ok7 implements Executor {
    public static final ok7 x;
    public static final Handler y;
    public static final /* synthetic */ ok7[] z;

    static {
        ok7 ok7Var = new ok7("INSTANCE", 0);
        x = ok7Var;
        z = new ok7[]{ok7Var};
        y = new Handler(Looper.getMainLooper());
    }

    public static ok7 valueOf(String str) {
        return (ok7) Enum.valueOf(ok7.class, str);
    }

    public static ok7[] values() {
        return (ok7[]) z.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        y.post(runnable);
    }
}
