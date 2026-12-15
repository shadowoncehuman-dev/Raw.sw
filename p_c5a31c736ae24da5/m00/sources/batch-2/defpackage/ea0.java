package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ea0 implements rx {
    public static final ea0 z = new ea0(new ia0(Integer.MIN_VALUE, false, true), 0.0f);
    public float x;
    public Object y;

    public ea0(ia0 ia0Var, float f) {
        this.y = ia0Var;
        this.x = f;
    }

    public void a(Dynamic dynamic) {
        boolean zIsNull = dynamic.isNull();
        p78 p78Var = p78.y;
        if (zIsNull) {
            this.y = p78Var;
            this.x = Float.NaN;
            return;
        }
        if (dynamic.getType() != ReadableType.String) {
            if (dynamic.getType() == ReadableType.Number) {
                this.y = p78.z;
                this.x = ak4.E((float) dynamic.asDouble());
                return;
            } else {
                this.y = p78Var;
                this.x = Float.NaN;
                return;
            }
        }
        String strAsString = dynamic.asString();
        if (t73.d(strAsString, "auto")) {
            this.y = p78.B;
            this.x = Float.NaN;
        } else {
            if (strAsString != null && u17.a0(strAsString, "%", false)) {
                this.y = p78.A;
                this.x = Float.parseFloat(strAsString.substring(0, strAsString.length() - 1));
                return;
            }
            g12.s("ReactNative", "Unknown value: " + strAsString);
            this.y = p78Var;
            this.x = Float.NaN;
        }
    }

    @Override // defpackage.rx
    public boolean h(float f) {
        if (this.x == f) {
            return true;
        }
        this.x = f;
        return false;
    }

    @Override // defpackage.rx
    public boolean isEmpty() {
        return false;
    }

    @Override // defpackage.rx
    public gl3 j() {
        return (gl3) this.y;
    }

    @Override // defpackage.rx
    public boolean m(float f) {
        return !((gl3) this.y).c();
    }

    @Override // defpackage.rx
    public float v() {
        return ((gl3) this.y).a();
    }

    @Override // defpackage.rx
    public float z() {
        return ((gl3) this.y).b();
    }
}
