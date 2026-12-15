package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.network.NetworkingModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class do4 implements gc5 {
    public final /* synthetic */ int A;
    public long x = System.nanoTime();
    public final /* synthetic */ String y;
    public final /* synthetic */ ReactApplicationContext z;

    public do4(String str, ReactApplicationContext reactApplicationContext, int i) {
        this.y = str;
        this.z = reactApplicationContext;
        this.A = i;
    }

    @Override // defpackage.gc5
    public final void d(long j, long j2, boolean z) {
        long jNanoTime = System.nanoTime();
        if (!z) {
            yn4 yn4Var = NetworkingModule.Companion;
            long j3 = this.x;
            yn4Var.getClass();
            if (j3 + 100000000 >= jNanoTime) {
                return;
            }
        }
        if (t73.d(this.y, "text")) {
            return;
        }
        ReactApplicationContext reactApplicationContext = this.z;
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(this.A);
            readableArrayBuilder.add((int) j);
            readableArrayBuilder.add((int) j2);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkDataProgress", writableArrayCreateArray);
        }
        this.x = jNanoTime;
    }
}
