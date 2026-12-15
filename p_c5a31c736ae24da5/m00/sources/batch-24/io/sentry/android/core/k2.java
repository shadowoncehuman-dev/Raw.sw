package io.sentry.android.core;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.ILogger;
import io.sentry.p4;
import io.sentry.r5;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k2 implements SensorEventListener {
    public SensorManager a;
    public Sensor b;
    public HandlerThread c;
    public Handler d;
    public volatile i2 e;
    public ILogger f;
    public boolean g;
    public final hd4 h = new hd4();

    public k2(ILogger iLogger) {
        this.f = iLogger;
    }

    public final synchronized void a() {
        this.g = true;
        d();
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.c = null;
            this.d = null;
        }
    }

    public final synchronized void b(Context context) {
        try {
            if (this.g) {
                return;
            }
            if (this.a == null) {
                this.a = (SensorManager) context.getSystemService("sensor");
            }
            SensorManager sensorManager = this.a;
            if (sensorManager != null && this.b == null) {
                this.b = sensorManager.getDefaultSensor(1, false);
            }
            if (this.b != null && this.c == null) {
                HandlerThread handlerThread = new HandlerThread("sentry-shake");
                this.c = handlerThread;
                handlerThread.start();
                this.d = new Handler(this.c.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(Context context, i2 i2Var) {
        if (this.g) {
            return;
        }
        this.e = i2Var;
        b(context);
        SensorManager sensorManager = this.a;
        if (sensorManager == null) {
            this.f.t(r5.WARNING, "SensorManager is not available. Shake detection disabled.", new Object[0]);
            return;
        }
        Sensor sensor = this.b;
        if (sensor == null) {
            this.f.t(r5.WARNING, "Accelerometer sensor not available. Shake detection disabled.", new Object[0]);
        } else {
            sensorManager.registerListener(this, sensor, 3, this.d);
        }
    }

    public final synchronized void d() {
        try {
            this.e = null;
            SensorManager sensorManager = this.a;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            Handler handler = this.d;
            if (handler != null) {
                handler.post(new p4(10, this));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        int i2;
        j2 j2Var;
        int i3;
        j2 j2Var2;
        int i4 = 1;
        if (sensorEvent.sensor.getType() != 1) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        boolean z = Math.sqrt((double) ((f3 * f3) + ((f2 * f2) + (f * f)))) > 13.0d;
        hd4 hd4Var = this.h;
        long j = sensorEvent.timestamp;
        t0 t0Var = (t0) hd4Var.c;
        long j2 = j - 500000000;
        while (true) {
            i = hd4Var.a;
            if (i >= 4 && (j2Var2 = (j2) hd4Var.d) != null) {
                i2 = i4;
                if (j2 - j2Var2.a <= 0) {
                    break;
                }
                if (j2Var2.b) {
                    hd4Var.b -= i2;
                }
                hd4Var.a = i - 1;
                j2 j2Var3 = j2Var2.c;
                hd4Var.d = j2Var3;
                if (j2Var3 == null) {
                    hd4Var.e = null;
                }
                j2Var2.c = (j2) t0Var.x;
                t0Var.x = j2Var2;
                i4 = i2;
            } else {
                i2 = i4;
                break;
            }
        }
        j2 j2Var4 = (j2) t0Var.x;
        if (j2Var4 == null) {
            j2Var4 = new j2();
        } else {
            t0Var.x = j2Var4.c;
        }
        j2Var4.a = j;
        j2Var4.b = z;
        j2Var4.c = null;
        j2 j2Var5 = (j2) hd4Var.e;
        if (j2Var5 != null) {
            j2Var5.c = j2Var4;
        }
        hd4Var.e = j2Var4;
        if (((j2) hd4Var.d) == null) {
            hd4Var.d = j2Var4;
        }
        hd4Var.a = i + i2;
        if (z) {
            hd4Var.b += i2;
        }
        hd4 hd4Var2 = this.h;
        j2 j2Var6 = (j2) hd4Var2.e;
        if (j2Var6 == null || (j2Var = (j2) hd4Var2.d) == null || (i3 = hd4Var2.a) < 4 || j2Var6.a - j2Var.a < 250000000 || hd4Var2.b < (i3 >> 1) + (i3 >> 2)) {
            return;
        }
        while (true) {
            j2 j2Var7 = (j2) hd4Var2.d;
            if (j2Var7 == null) {
                break;
            }
            hd4Var2.d = j2Var7.c;
            t0 t0Var2 = (t0) hd4Var2.c;
            j2Var7.c = (j2) t0Var2.x;
            t0Var2.x = j2Var7;
        }
        hd4Var2.e = null;
        hd4Var2.a = 0;
        hd4Var2.b = 0;
        i2 i2Var = this.e;
        if (i2Var != null) {
            i2Var.b();
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
