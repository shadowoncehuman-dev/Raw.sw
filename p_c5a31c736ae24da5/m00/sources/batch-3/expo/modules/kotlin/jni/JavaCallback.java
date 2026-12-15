package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.notifications.service.NotificationsService;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u0007\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\fH\u0082 ¢\u0006\u0004\b\u0007\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0007\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0010H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0013J \u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0016J&\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0017H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0019H\u0082 ¢\u0006\u0004\b\u0007\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001bH\u0082 ¢\u0006\u0004\b\u0007\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001dH\u0082 ¢\u0006\u0004\b\u0007\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001fH\u0082 ¢\u0006\u0004\b\u0007\u0010 J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020!H\u0082 ¢\u0006\u0004\b\u0007\u0010\"J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020#H\u0082 ¢\u0006\u0004\b\u0007\u0010$J\"\u0010\u0007\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00122\u0006\u0010&\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0007\u0010'J\u0018\u0010)\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020(H\u0082 ¢\u0006\u0004\b)\u0010*J\u0018\u0010,\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020+H\u0082 ¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020.H\u0082 ¢\u0006\u0004\b/\u00100J\u0018\u00102\u001a\u00020\u00062\u0006\u0010\n\u001a\u000201H\u0082 ¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104¨\u00065"},
    d2 = {"Lexpo/modules/kotlin/jni/JavaCallback;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "mHybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "invokeNative", "()V", "", "result", "(I)V", "", "(Z)V", "", "(D)V", "", "(F)V", "", "(Ljava/lang/String;)V", "", "", "(Ljava/util/Collection;)V", "", "(Ljava/util/Map;)V", "Lcom/facebook/react/bridge/WritableNativeArray;", "(Lcom/facebook/react/bridge/WritableNativeArray;)V", "Lcom/facebook/react/bridge/WritableNativeMap;", "(Lcom/facebook/react/bridge/WritableNativeMap;)V", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "(Lexpo/modules/kotlin/sharedobjects/SharedObject;)V", "Lexpo/modules/kotlin/jni/ArrayBuffer;", "(Lexpo/modules/kotlin/jni/ArrayBuffer;)V", "Lexpo/modules/kotlin/jni/JavaScriptArrayBuffer;", "(Lexpo/modules/kotlin/jni/JavaScriptArrayBuffer;)V", "Lexpo/modules/kotlin/jni/NativeArrayBuffer;", "(Lexpo/modules/kotlin/jni/NativeArrayBuffer;)V", "code", "errorMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "", "invokeIntArray", "([I)V", "", "invokeLongArray", "([J)V", "", "invokeFloatArray", "([F)V", "", "invokeDoubleArray", "([D)V", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class JavaCallback implements Destructible {
    private final HybridData mHybridData;

    public JavaCallback(HybridData hybridData) {
        hybridData.getClass();
        this.mHybridData = hybridData;
    }

    private final native void invokeDoubleArray(double[] result);

    private final native void invokeFloatArray(float[] result);

    private final native void invokeIntArray(int[] result);

    private final native void invokeLongArray(long[] result);

    private final native void invokeNative();

    private final native void invokeNative(double result);

    private final native void invokeNative(float result);

    private final native void invokeNative(int result);

    private final native void invokeNative(WritableNativeArray result);

    private final native void invokeNative(WritableNativeMap result);

    private final native void invokeNative(ArrayBuffer result);

    private final native void invokeNative(JavaScriptArrayBuffer result);

    private final native void invokeNative(NativeArrayBuffer result);

    private final native void invokeNative(SharedObject result);

    private final native void invokeNative(String result);

    private final native void invokeNative(String code, String errorMessage);

    private final native void invokeNative(Collection<? extends Object> result);

    private final native void invokeNative(Map<String, ? extends Object> result);

    private final native void invokeNative(boolean result);

    public final void a() {
        try {
            invokeNative();
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void b(double d) {
        try {
            invokeNative(d);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void c(float f) {
        try {
            invokeNative(f);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void d(int i) {
        try {
            invokeNative(i);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    @Override // expo.modules.kotlin.jni.Destructible
    public final HybridData e() {
        return this.mHybridData;
    }

    public final void f(Object obj) {
        try {
            Object objH = uo4.h(2, obj);
            if (objH == null) {
                invokeNative();
                return;
            }
            if (objH instanceof Integer) {
                invokeNative(((Number) objH).intValue());
                return;
            }
            if (objH instanceof Boolean) {
                invokeNative(((Boolean) objH).booleanValue());
                return;
            }
            if (objH instanceof Double) {
                invokeNative(((Number) objH).doubleValue());
                return;
            }
            if (objH instanceof Float) {
                invokeNative(((Number) objH).floatValue());
                return;
            }
            if (objH instanceof String) {
                invokeNative((String) objH);
                return;
            }
            if (objH instanceof Collection) {
                invokeNative((Collection<? extends Object>) objH);
                return;
            }
            if (objH instanceof Map) {
                invokeNative((Map<String, ? extends Object>) objH);
                return;
            }
            if (objH instanceof WritableNativeArray) {
                invokeNative((WritableNativeArray) objH);
                return;
            }
            if (objH instanceof WritableNativeMap) {
                invokeNative((WritableNativeMap) objH);
                return;
            }
            if (objH instanceof SharedObject) {
                invokeNative((SharedObject) objH);
                return;
            }
            if (objH instanceof ArrayBuffer) {
                invokeNative((ArrayBuffer) objH);
                return;
            }
            if (objH instanceof JavaScriptArrayBuffer) {
                invokeNative((JavaScriptArrayBuffer) objH);
                return;
            }
            if (objH instanceof NativeArrayBuffer) {
                invokeNative((NativeArrayBuffer) objH);
                return;
            }
            if (objH instanceof int[]) {
                invokeIntArray((int[]) objH);
                return;
            }
            if (objH instanceof long[]) {
                invokeLongArray((long[]) objH);
                return;
            }
            if (objH instanceof float[]) {
                invokeFloatArray((float[]) objH);
            } else {
                if (objH instanceof double[]) {
                    invokeDoubleArray((double[]) objH);
                    return;
                }
                throw new UnexpectedException("Unknown type: " + objH.getClass(), null);
            }
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void finalize() {
        this.mHybridData.resetNative();
    }

    public final void g(String str) {
        str.getClass();
        try {
            invokeNative(str);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void h(String str, String str2) {
        try {
            invokeNative(str, str2);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void i(Collection collection) {
        collection.getClass();
        try {
            invokeNative(un2.Y(collection));
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void j(Map map) {
        map.getClass();
        try {
            invokeNative(un2.a0(map));
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }

    public final void k(boolean z) {
        try {
            invokeNative(z);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            lx3 lx3Var = su0.a;
            lx3Var.getClass();
            lx3Var.b(ix3.D, "Invalidated JavaCallback was invoked", th);
        }
    }
}
