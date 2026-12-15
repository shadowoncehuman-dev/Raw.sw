package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.network.NetworkingModule;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ud0 implements gc5 {
    public int x;
    public long y;
    public Object z;

    public ud0(int i, URL url, long j) {
        this.x = i;
        this.z = url;
        this.y = j;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d */
    public synchronized boolean a() {
        boolean z;
        if (this.x != 0) {
            ((br7) this.z).a.getClass();
            if (System.currentTimeMillis() > this.y) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        return z;
    }

    public synchronized void b(int i) {
        long jMin;
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            synchronized (this) {
                this.x = 0;
            }
            return;
        }
        this.x++;
        synchronized (this) {
            if (i == 429 || (i >= 500 && i < 600)) {
                double dPow = Math.pow(2.0d, this.x);
                ((br7) this.z).getClass();
                jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), 1800000.0d);
            } else {
                jMin = 86400000;
            }
            ((br7) this.z).a.getClass();
            this.y = System.currentTimeMillis() + jMin;
        }
        return;
        throw th;
    }

    public void d(long j, long j2, boolean z) {
        long jNanoTime = System.nanoTime();
        if (!z) {
            yn4 yn4Var = NetworkingModule.Companion;
            long j3 = this.y;
            yn4Var.getClass();
            if (j3 + 100000000 >= jNanoTime) {
                return;
            }
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.z;
        int i = this.x;
        if (reactApplicationContext != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(writableArrayCreateArray);
            readableArrayBuilder.add(i);
            readableArrayBuilder.add((int) j);
            readableArrayBuilder.add((int) j2);
            reactApplicationContext.emitDeviceEvent("didSendNetworkData", writableArrayCreateArray);
        }
        this.y = jNanoTime;
    }
}
