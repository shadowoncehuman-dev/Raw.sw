package com.swmansion.reanimated.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import android.view.Display;
import com.swmansion.reanimated.nativeProxy.SensorSetter;
import com.swmansion.reanimated.pseudoSelectors.ExtraWindowObserverBridge;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0019H\u0002J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/swmansion/reanimated/sensor/ReanimatedSensorListener;", "Landroid/hardware/SensorEventListener;", "setter", "Lcom/swmansion/reanimated/nativeProxy/SensorSetter;", "interval", "", "display", "Landroid/view/Display;", "sensorType", "Lcom/swmansion/reanimated/sensor/ReanimatedSensorType;", "<init>", "(Lcom/swmansion/reanimated/nativeProxy/SensorSetter;DLandroid/view/Display;Lcom/swmansion/reanimated/sensor/ReanimatedSensorType;)V",
    "lastRead", "didWarnAboutMislabeledEvent", "", "rotation", "", "orientation", "quaternion", "onSensorChanged", "", "event", "Landroid/hardware/SensorEvent;", "onAccuracyChanged", "sensor", "Landroid/hardware/Sensor;", "accuracy", "", "warnOnceAboutMislabeledEvent", "eventSensor", "rotationData", "values", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReanimatedSensorListener implements SensorEventListener {
    private boolean didWarnAboutMislabeledEvent;
    private final Display display;
    private final double interval;
    private double lastRead;
    private final float[] orientation;
    private final float[] quaternion;
    private final float[] rotation;
    private final ReanimatedSensorType sensorType;
    private final SensorSetter setter;

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReanimatedSensorType.values().length];
            try {
                iArr[ReanimatedSensorType.ROTATION_VECTOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReanimatedSensorType.GYROSCOPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReanimatedSensorType.MAGNETIC_FIELD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReanimatedSensorType.GRAVITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReanimatedSensorType.ACCELEROMETER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ReanimatedSensorListener(SensorSetter sensorSetter, double d, Display display, ReanimatedSensorType reanimatedSensorType) {
        sensorSetter.getClass();
        display.getClass();
        reanimatedSensorType.getClass();
        this.setter = sensorSetter;
        this.interval = d;
        this.display = display;
        this.sensorType = reanimatedSensorType;
        this.lastRead = System.currentTimeMillis();
        this.rotation = new float[9];
        this.orientation = new float[3];
        this.quaternion = new float[4];
    }

    private final float[] rotationData(float[] values) {
        SensorManager.getQuaternionFromVector(this.quaternion, values);
        SensorManager.getRotationMatrixFromVector(this.rotation, values);
        SensorManager.getOrientation(this.rotation, this.orientation);
        float[] fArr = this.quaternion;
        float f = fArr[1];
        float f2 = fArr[3];
        float f3 = -fArr[2];
        float f4 = fArr[0];
        float[] fArr2 = this.orientation;
        return new float[]{f, f2, f3, f4, -fArr2[0], -fArr2[1], fArr2[2]};
    }

    private final void warnOnceAboutMislabeledEvent(Sensor eventSensor) {
        if (this.didWarnAboutMislabeledEvent || eventSensor.getType() == this.sensorType.getType()) {
            return;
        }
        this.didWarnAboutMislabeledEvent = true;
        ReanimatedSensorType reanimatedSensorType = this.sensorType;
        Log.w(ExtraWindowObserverBridge.TAG, "Sensor " + reanimatedSensorType + " (type " + reanimatedSensorType.getType() + ") receives events from \"" + eventSensor.getName() + "\" (type " + eventSensor.getType() + ").");
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        sensor.getClass();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        int i;
        float[] fArrRotationData;
        event.getClass();
        double dCurrentTimeMillis = System.currentTimeMillis();
        if (dCurrentTimeMillis - this.lastRead < this.interval) {
            return;
        }
        this.lastRead = dCurrentTimeMillis;
        Sensor sensor = event.sensor;
        sensor.getClass();
        warnOnceAboutMislabeledEvent(sensor);
        int rotation = this.display.getRotation();
        if (rotation == 1) {
            i = 90;
        } else if (rotation != 2) {
            i = rotation != 3 ? 0 : 270;
        } else {
            i = 180;
        }
        float[] fArr = event.values;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.sensorType.ordinal()];
        if (i2 == 1) {
            fArr.getClass();
            fArrRotationData = rotationData(fArr);
        } else if (i2 == 2 || i2 == 3) {
            fArrRotationData = new float[]{fArr[0], fArr[1], fArr[2]};
        } else {
            if (i2 != 4 && i2 != 5) {
                c82.b();
                return;
            }
            fArrRotationData = new float[]{-fArr[0], -fArr[1], -fArr[2]};
        }
        this.setter.sensorSetter(fArrRotationData, i);
    }
}
