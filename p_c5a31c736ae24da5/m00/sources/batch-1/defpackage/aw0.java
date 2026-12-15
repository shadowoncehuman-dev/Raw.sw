package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.ArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.jni.worklets.Worklet;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.util.List;
import java.util.Map;

/* JADX WARN: Enum visitor error
ooo0oOOo0o0Oo.OOOO000oooO0O: Init of enum field 'z' uses external variables
	at oO0oooOO000.o0o0oOO0O00O00o.OooO0o0O00OOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
	at jadx.core.dex.visitors.EnumVisitor.O0Oo00Oo00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:133)
	at jadx.core.dex.visitors.EnumVisitor.OOoo0Oooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:80)
	at jadx.core.dex.visitors.EnumVisitor.O0o0o00o0ooo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:52)
	at jadx.core.dex.visitors.EnumVisitor.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:46)
	at jadx.core.dex.visitors.EnumVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:139)
	at jadx.core.dex.visitors.EnumVisitor.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:7)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aw0 {
    public static final aw0 A;
    public static final aw0 B;
    public static final aw0 C;
    public static final aw0 D;
    public static final aw0 E;
    public static final aw0 F;
    public static final aw0 G;
    public static final aw0 H;
    public static final aw0 I;
    public static final aw0 J;
    public static final aw0 K;
    public static final aw0 L;
    public static final aw0 M;
    public static final aw0 N;
    public static final aw0 O;
    public static final aw0 P;
    public static final aw0 Q;
    public static final aw0 R;
    public static final aw0 S;
    public static final aw0 T;
    public static final aw0 U;
    public static final aw0 V;
    public static final aw0 W;
    public static final aw0 X;
    public static final aw0 Y;
    public static final aw0 Z;
    public static final /* synthetic */ aw0[] a0;
    public static final aw0 z;
    public final nh3 x;
    public final int y;

    static {
        jz5 jz5Var = iz5.a;
        aw0 aw0Var = new aw0("NONE", 0, jz5Var.b(Void.class), 0);
        z = aw0Var;
        aw0 aw0Var2 = new aw0("DOUBLE", 1, jz5Var.b(Double.TYPE));
        A = aw0Var2;
        Class cls = Integer.TYPE;
        aw0 aw0Var3 = new aw0("INT", 2, jz5Var.b(cls));
        B = aw0Var3;
        aw0 aw0Var4 = new aw0("LONG", 3, jz5Var.b(Long.TYPE));
        C = aw0Var4;
        aw0 aw0Var5 = new aw0("FLOAT", 4, jz5Var.b(Float.TYPE));
        D = aw0Var5;
        aw0 aw0Var6 = new aw0("BOOLEAN", 5, jz5Var.b(Boolean.TYPE));
        E = aw0Var6;
        aw0 aw0Var7 = new aw0("STRING", 6, jz5Var.b(String.class));
        F = aw0Var7;
        aw0 aw0Var8 = new aw0("JS_OBJECT", 7, jz5Var.b(JavaScriptObject.class));
        G = aw0Var8;
        aw0 aw0Var9 = new aw0("JS_VALUE", 8, jz5Var.b(JavaScriptValue.class));
        H = aw0Var9;
        aw0 aw0Var10 = new aw0("READABLE_ARRAY", 9, jz5Var.b(ReadableArray.class));
        I = aw0Var10;
        aw0 aw0Var11 = new aw0("READABLE_MAP", 10, jz5Var.b(ReadableMap.class));
        J = aw0Var11;
        aw0 aw0Var12 = new aw0("UINT8_TYPED_ARRAY", 11, jz5Var.b(byte[].class));
        K = aw0Var12;
        aw0 aw0Var13 = new aw0("TYPED_ARRAY", 12, jz5Var.b(si7.class));
        L = aw0Var13;
        aw0 aw0Var14 = new aw0("PRIMITIVE_ARRAY", 13, jz5Var.b(Object[].class));
        M = aw0Var14;
        aw0 aw0Var15 = new aw0("ARRAY", 14, jz5Var.b(Object[].class));
        N = aw0Var15;
        aw0 aw0Var16 = new aw0("LIST", 15, jz5Var.b(List.class));
        O = aw0Var16;
        aw0 aw0Var17 = new aw0("MAP", 16, jz5Var.b(Map.class));
        P = aw0Var17;
        aw0 aw0Var18 = new aw0("VIEW_TAG", 17, jz5Var.b(cls));
        Q = aw0Var18;
        aw0 aw0Var19 = new aw0("SHARED_OBJECT_ID", 18, jz5Var.b(cls));
        R = aw0Var19;
        aw0 aw0Var20 = new aw0("JS_FUNCTION", 19, jz5Var.b(JavaScriptFunction.class));
        S = aw0Var20;
        aw0 aw0Var21 = new aw0("ANY", 20, jz5Var.b(Object.class));
        T = aw0Var21;
        aw0 aw0Var22 = new aw0("NULLABLE", 21, jz5Var.b(Object.class));
        U = aw0Var22;
        aw0 aw0Var23 = new aw0("VALUE_OR_UNDEFINED", 22, jz5Var.b(ValueOrUndefined.class));
        V = aw0Var23;
        aw0 aw0Var24 = new aw0("JS_ARRAY_BUFFER", 23, jz5Var.b(JavaScriptArrayBuffer.class));
        W = aw0Var24;
        aw0 aw0Var25 = new aw0("NATIVE_ARRAY_BUFFER", 24, jz5Var.b(NativeArrayBuffer.class));
        X = aw0Var25;
        aw0 aw0Var26 = new aw0("SERIALIZABLE", 25, jz5Var.b(Worklet.class));
        Y = aw0Var26;
        aw0 aw0Var27 = new aw0("ARRAY_BUFFER", 26, jz5Var.b(ArrayBuffer.class));
        Z = aw0Var27;
        a0 = new aw0[]{aw0Var, aw0Var2, aw0Var3, aw0Var4, aw0Var5, aw0Var6, aw0Var7, aw0Var8, aw0Var9, aw0Var10, aw0Var11, aw0Var12, aw0Var13, aw0Var14, aw0Var15, aw0Var16, aw0Var17, aw0Var18, aw0Var19, aw0Var20, aw0Var21, aw0Var22, aw0Var23, aw0Var24, aw0Var25, aw0Var26, aw0Var27};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public aw0(String str, int i, nh3 nh3Var) {
        int i2 = ak4.d;
        ak4.d = i2 + 1;
        this(str, i, nh3Var, 1 << i2);
    }

    public static aw0 valueOf(String str) {
        return (aw0) Enum.valueOf(aw0.class, str);
    }

    public static aw0[] values() {
        return (aw0[]) a0.clone();
    }

    public aw0(String str, int i, nh3 nh3Var, int i2) {
        super(str, i);
        this.x = nh3Var;
        this.y = i2;
    }
}
