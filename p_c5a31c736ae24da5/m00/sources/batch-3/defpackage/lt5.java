package defpackage;

import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class lt5 implements kt5 {
    public static final ka2 b;
    public final m78 a;

    static {
        long jJni_YGConfigNewJNI = YogaNative.jni_YGConfigNewJNI();
        ka2 ka2Var = new ka2(2);
        ka2Var.b = jJni_YGConfigNewJNI;
        if (jJni_YGConfigNewJNI == 0) {
            a66.m("Failed to allocate native memory");
            return;
        }
        b = ka2Var;
        YogaNative.jni_YGConfigSetPointScaleFactorJNI(jJni_YGConfigNewJNI, 0.0f);
        YogaNative.jni_YGConfigSetErrataJNI(ka2Var.b, Integer.MAX_VALUE);
    }

    public lt5() {
        float[] fArr = new float[9];
        ka2 ka2Var = b;
        ka2Var.getClass();
        long jJni_YGNodeNewWithConfigJNI = YogaNative.jni_YGNodeNewWithConfigJNI(ka2Var.b);
        m78 m78Var = new m78();
        if (jJni_YGNodeNewWithConfigJNI == 0) {
            a66.m("Failed to allocate native memory");
            throw null;
        }
        ((YogaNodeJNIBase) m78Var).y = jJni_YGNodeNewWithConfigJNI;
        ((YogaNodeJNIBase) m78Var).x = ka2Var;
        this.a = m78Var;
        Arrays.fill(fArr, Float.NaN);
    }

    public final void a(g78 g78Var) {
        m78 m78Var = this.a;
        m78Var.getClass();
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(((YogaNodeJNIBase) m78Var).y, g78Var.x);
    }

    public final void b(g78 g78Var) {
        m78 m78Var = this.a;
        m78Var.getClass();
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(((YogaNodeJNIBase) m78Var).y, g78Var.x);
    }

    public final void c(g78 g78Var) {
        m78 m78Var = this.a;
        m78Var.getClass();
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(((YogaNodeJNIBase) m78Var).y, g78Var.x);
    }

    public final void d(h78 h78Var) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(((YogaNodeJNIBase) this.a).y, h78Var.x);
    }

    public final void e(i78 i78Var) {
        m78 m78Var = this.a;
        m78Var.getClass();
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(((YogaNodeJNIBase) m78Var).y, i78Var.x);
    }

    public final void f(q78 q78Var) {
        m78 m78Var = this.a;
        m78Var.getClass();
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(((YogaNodeJNIBase) m78Var).y, q78Var.x);
    }

    public final void g(j78 j78Var) {
        m78 m78Var = this.a;
        m78Var.getClass();
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(((YogaNodeJNIBase) m78Var).y, j78Var.x);
    }

    public final void h(n78 n78Var) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(((YogaNodeJNIBase) this.a).y, n78Var.x);
    }

    public final void i(o78 o78Var) {
        m78 m78Var = this.a;
        m78Var.getClass();
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(((YogaNodeJNIBase) m78Var).y, o78Var.x);
    }

    public final String toString() {
        return "[null 0]";
    }
}
