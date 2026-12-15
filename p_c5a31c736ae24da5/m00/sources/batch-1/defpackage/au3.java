package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class au3 {
    public static final AtomicLong g = new AtomicLong();
    public final f31 a;
    public final Uri b;
    public final Map c;
    public final long d;
    public final long e;
    public final long f;

    public au3(f31 f31Var, Uri uri, Map map, long j, long j2, long j3) {
        this.a = f31Var;
        this.b = uri;
        this.c = map;
        this.d = j;
        this.e = j2;
        this.f = j3;
    }

    public au3(f31 f31Var, long j) {
        this(f31Var, f31Var.a, Collections.EMPTY_MAP, j, 0L, 0L);
    }
}
