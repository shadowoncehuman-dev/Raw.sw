package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cv {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(cv.class, "notCompletedCount$volatile");
    public final lc1[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public cv(lc1[] lc1VarArr) {
        this.a = lc1VarArr;
        this.notCompletedCount$volatile = lc1VarArr.length;
    }
}
