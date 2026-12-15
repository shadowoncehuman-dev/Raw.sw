package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r8 extends mr7 {
    public final /* synthetic */ int h;
    public final pj4 i;
    public final int[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(ReadableMap readableMap, pj4 pj4Var, int i) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        super(null);
        this.h = i;
        int i2 = 0;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                super(null);
                this.i = pj4Var;
                ReadableArray array = readableMap.getArray("input");
                if (array == null) {
                    iArr = new int[0];
                } else {
                    int size = array.size();
                    int[] iArr5 = new int[size];
                    while (i2 < size) {
                        iArr5[i2] = array.getInt(i2);
                        i2++;
                    }
                    iArr = iArr5;
                }
                this.j = iArr;
                break;
            case 2:
                super(null);
                this.i = pj4Var;
                ReadableArray array2 = readableMap.getArray("input");
                if (array2 == null) {
                    iArr2 = new int[0];
                } else {
                    int size2 = array2.size();
                    int[] iArr6 = new int[size2];
                    while (i2 < size2) {
                        iArr6[i2] = array2.getInt(i2);
                        i2++;
                    }
                    iArr2 = iArr6;
                }
                this.j = iArr2;
                break;
            case 3:
                super(null);
                this.i = pj4Var;
                ReadableArray array3 = readableMap.getArray("input");
                if (array3 == null) {
                    iArr3 = new int[0];
                } else {
                    int size3 = array3.size();
                    int[] iArr7 = new int[size3];
                    while (i2 < size3) {
                        iArr7[i2] = array3.getInt(i2);
                        i2++;
                    }
                    iArr3 = iArr7;
                }
                this.j = iArr3;
                break;
            default:
                this.i = pj4Var;
                ReadableArray array4 = readableMap.getArray("input");
                if (array4 == null) {
                    iArr4 = new int[0];
                } else {
                    int size4 = array4.size();
                    int[] iArr8 = new int[size4];
                    while (i2 < size4) {
                        iArr8[i2] = array4.getInt(i2);
                        i2++;
                    }
                    iArr4 = iArr8;
                }
                this.j = iArr4;
                break;
        }
    }

    public final String c() {
        int i = this.h;
        int[] iArr = this.j;
        switch (i) {
            case 0:
                return "AdditionAnimatedNode[" + ((rb) this).d + "]: input nodes: " + zk.i0(63, iArr) + " - super: " + super.c();
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return "DivisionAnimatedNode[" + ((rb) this).d + "]: input nodes: " + iArr + " - super: " + super.c();
            case 2:
                return "MultiplicationAnimatedNode[" + ((rb) this).d + "]: input nodes: " + iArr + " - super: " + super.c();
            default:
                return "SubtractionAnimatedNode[" + ((rb) this).d + "]: input nodes: " + iArr + " - super: " + super.c();
        }
    }

    public final void d() {
        int i = this.h;
        pj4 pj4Var = this.i;
        int[] iArr = this.j;
        int i2 = 0;
        switch (i) {
            case 0:
                ((mr7) this).e = 0.0d;
                int length = iArr.length;
                double dF = 0.0d;
                while (i2 < length) {
                    rb rbVarI = pj4Var.i(iArr[i2]);
                    if (!(rbVarI instanceof mr7)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.Add node");
                    }
                    dF += ((mr7) rbVarI).f();
                    i2++;
                }
                ((mr7) this).e = 0.0d + dF;
                return;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                int length2 = iArr.length;
                int i3 = 0;
                while (i2 < length2) {
                    int i4 = i3 + 1;
                    rb rbVarI2 = pj4Var.i(iArr[i2]);
                    if (rbVarI2 == null || !(rbVarI2 instanceof mr7)) {
                        throw new JSApplicationCausedNativeException(pa3.g(((rb) this).d, "Illegal node ID set as an input for Animated.divide node with Animated ID "));
                    }
                    double d = ((mr7) rbVarI2).e;
                    if (i3 == 0) {
                        ((mr7) this).e = d;
                    } else {
                        if (d == 0.0d) {
                            throw new JSApplicationCausedNativeException(pa3.g(((rb) this).d, "Detected a division by zero in Animated.divide node with Animated ID "));
                        }
                        ((mr7) this).e /= d;
                    }
                    i2++;
                    i3 = i4;
                }
                return;
            case 2:
                ((mr7) this).e = 1.0d;
                int length3 = iArr.length;
                while (i2 < length3) {
                    rb rbVarI3 = pj4Var.i(iArr[i2]);
                    if (rbVarI3 == null || !(rbVarI3 instanceof mr7)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.multiply node");
                    }
                    ((mr7) this).e *= ((mr7) rbVarI3).f();
                    i2++;
                }
                return;
            default:
                int length4 = iArr.length;
                while (i2 < length4) {
                    rb rbVarI4 = pj4Var.i(iArr[i2]);
                    if (rbVarI4 == null || !(rbVarI4 instanceof mr7)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.subtract node");
                    }
                    double dF2 = ((mr7) rbVarI4).f();
                    if (i2 == 0) {
                        ((mr7) this).e = dF2;
                    } else {
                        ((mr7) this).e -= dF2;
                    }
                    i2++;
                }
                return;
        }
    }
}
