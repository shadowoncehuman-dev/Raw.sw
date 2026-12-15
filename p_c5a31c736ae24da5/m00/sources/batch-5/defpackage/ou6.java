package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ou6 extends GLSurfaceView {
    public static final /* synthetic */ int I = 0;
    public final oy4 A;
    public final Handler B;
    public final od6 C;
    public SurfaceTexture D;
    public Surface E;
    public boolean F;
    public boolean G;
    public boolean H;
    public final CopyOnWriteArrayList x;
    public final SensorManager y;
    public final Sensor z;

    public ou6(Context context) {
        super(context, null);
        this.x = new CopyOnWriteArrayList();
        this.B = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.y = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.z = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        od6 od6Var = new od6();
        this.C = od6Var;
        nu6 nu6Var = new nu6(this, od6Var);
        View.OnTouchListener ed7Var = new ed7(context, nu6Var);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.A = new oy4(windowManager.getDefaultDisplay(), ed7Var, nu6Var);
        this.F = true;
        setEGLContextClientVersion(2);
        setRenderer(nu6Var);
        setOnTouchListener(ed7Var);
    }

    public final void a() {
        boolean z = this.F && this.G;
        Sensor sensor = this.z;
        if (sensor == null || z == this.H) {
            return;
        }
        oy4 oy4Var = this.A;
        SensorManager sensorManager = this.y;
        if (z) {
            sensorManager.registerListener(oy4Var, sensor, 0);
        } else {
            sensorManager.unregisterListener(oy4Var);
        }
        this.H = z;
    }

    public nc0 getCameraMotionListener() {
        return this.C;
    }

    public xt7 getVideoFrameMetadataListener() {
        return this.C;
    }

    public Surface getVideoSurface() {
        return this.E;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B.post(new h35(18, this));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.G = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.G = true;
        a();
    }

    public void setDefaultStereoMode(int i) {
        this.C.H = i;
    }

    public void setUseSensorRotation(boolean z) {
        this.F = z;
        a();
    }
}
