package defpackage;

import kotlin.Lazy;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xy6 extends ei7 {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;

    public xy6(ai7 ai7Var) {
        ai7Var.getClass();
        this.b = ai7Var;
        this.c = ej2.A(fq3.y, new th6(2, this));
    }

    public static /* synthetic */ void e(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i == 3) {
            objArr[2] = "replaceType";
        } else if (i != 4 && i != 5) {
            if (i != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final fs7 a() {
        switch (this.a) {
            case 0:
                return fs7.B;
            default:
                fs7 fs7Var = (fs7) this.b;
                if (fs7Var != null) {
                    return fs7Var;
                }
                e(4);
                throw null;
        }
    }

    public final vn3 b() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                return (vn3) ((Lazy) obj).getValue();
            default:
                vn3 vn3Var = (vn3) obj;
                if (vn3Var != null) {
                    return vn3Var;
                }
                e(5);
                throw null;
        }
    }

    public final boolean c() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final ei7 d(bo3 bo3Var) {
        switch (this.a) {
            case 0:
                bo3Var.getClass();
                return this;
            default:
                if (bo3Var == null) {
                    e(6);
                    throw null;
                }
                fs7 fs7Var = (fs7) this.b;
                vn3 vn3Var = (vn3) this.c;
                bo3Var.getClass();
                vn3Var.getClass();
                return new xy6(vn3Var, fs7Var);
        }
    }

    public xy6(vn3 vn3Var, fs7 fs7Var) {
        if (fs7Var == null) {
            e(0);
            throw null;
        }
        if (vn3Var != null) {
            this.b = fs7Var;
            this.c = vn3Var;
        } else {
            e(1);
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xy6(vn3 vn3Var) {
        this(vn3Var, fs7.z);
        if (vn3Var != null) {
        } else {
            e(2);
            throw null;
        }
    }
}
