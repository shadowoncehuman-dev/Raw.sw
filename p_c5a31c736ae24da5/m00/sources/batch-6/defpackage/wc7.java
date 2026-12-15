package defpackage;

import android.os.Trace;
import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wc7 extends ku1 {
    public static final d95 f = new d95(3);
    public MotionEvent a;
    public yc7 b;
    public short c;
    public float d;
    public float e;

    public final boolean canCoalesce() {
        yc7 yc7Var = this.b;
        sn2.c(yc7Var);
        int i = vc7.a[yc7Var.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return false;
        }
        if (i == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.b);
    }

    public final void dispatchModern(RCTModernEventEmitter rCTModernEventEmitter) {
        WritableMap[] writableMapArr;
        WritableMap writableMap;
        WritableMap[] writableMapArr2;
        rCTModernEventEmitter.getClass();
        if (this.a == null) {
            ReactSoftExceptionLogger.logSoftException("wc7", new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
            return;
        }
        Trace.beginSection(xq7.V("TouchesHelper.sentTouchEventModern(" + getEventName() + ")"));
        try {
            yc7 yc7Var = this.b;
            sn2.c(yc7Var);
            MotionEvent motionEvent = this.a;
            sn2.c(motionEvent);
            WritableMap[] writableMapArrI = eo7.i(this);
            int iOrdinal = yc7Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    int actionIndex = motionEvent.getActionIndex();
                    WritableMap writableMap2 = writableMapArrI[actionIndex];
                    writableMapArrI[actionIndex] = null;
                    writableMapArr2 = new WritableMap[]{writableMap2};
                } else if (iOrdinal == 2) {
                    writableMapArr2 = new WritableMap[writableMapArrI.length];
                    for (int i = 0; i < writableMapArrI.length; i++) {
                        WritableMap writableMap3 = writableMapArrI[i];
                        writableMapArr2[i] = writableMap3 != null ? writableMap3.copy() : null;
                    }
                } else {
                    if (iOrdinal != 3) {
                        throw new dp4();
                    }
                    writableMapArr = new WritableMap[0];
                }
                writableMapArrI = writableMapArr2;
                writableMapArr = writableMapArrI;
            } else {
                WritableMap writableMap4 = writableMapArrI[motionEvent.getActionIndex()];
                WritableMap[] writableMapArr3 = {writableMap4 != null ? writableMap4.copy() : null};
                writableMapArr = writableMapArrI;
                writableMapArrI = writableMapArr3;
            }
            int i2 = 0;
            while (i2 < writableMapArrI.length) {
                int i3 = i2 + 1;
                try {
                    WritableMap writableMap5 = writableMapArrI[i2];
                    if (writableMap5 != null) {
                        WritableMap writableMapCopy = writableMap5.copy();
                        WritableArray writableArrayCreateArray = Arguments.createArray();
                        for (WritableMap writableMap6 : writableMapArrI) {
                            if (writableMap6 != null) {
                                writableArrayCreateArray.pushMap(writableMap6.copy());
                            }
                        }
                        WritableArray writableArrayCreateArray2 = Arguments.createArray();
                        for (WritableMap writableMap7 : writableMapArr) {
                            if (writableMap7 != null) {
                                writableArrayCreateArray2.pushMap(writableMap7.copy());
                            }
                        }
                        writableMapCopy.putArray("changedTouches", writableArrayCreateArray);
                        writableMapCopy.putArray("touches", writableArrayCreateArray2);
                        writableMap = writableMapCopy;
                    } else {
                        writableMap = null;
                    }
                    rCTModernEventEmitter.receiveEvent(getSurfaceId(), getViewTag(), getEventName(), canCoalesce(), 0, writableMap, getEventCategory(), getTimestampMs());
                    i2 = i3;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final short getCoalescingKey() {
        return this.c;
    }

    public final int getEventCategory() {
        yc7 yc7Var = this.b;
        if (yc7Var == null) {
            return 2;
        }
        int iOrdinal = yc7Var.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return 4;
            }
            if (iOrdinal != 3) {
                c82.b();
                return 0;
            }
        }
        return 1;
    }

    public final String getEventName() {
        yc7 yc7Var = this.b;
        sn2.c(yc7Var);
        yc7.y.getClass();
        return yc7Var.x;
    }

    public final void onDispose() {
        MotionEvent motionEvent = this.a;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.a = null;
        try {
            f.c(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("wc7", e);
        }
    }
}
