package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class my implements Iterable, ni3 {
    public final /* synthetic */ Iterator x;
    public final /* synthetic */ oy y;
    public final /* synthetic */ ReactApplicationContext z;

    public my(Iterator it, oy oyVar, ReactApplicationContext reactApplicationContext) {
        this.x = it;
        this.y = oyVar;
        this.z = reactApplicationContext;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ny(this.x, this.y, this.z);
    }
}
