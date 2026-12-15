package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.worklets.Serializable;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a80 extends jp4 {
    public final /* synthetic */ int a;

    public /* synthetic */ a80(int i) {
        this.a = i;
    }

    @Override // defpackage.jp4, defpackage.hh7
    public boolean a() {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return false;
            case 1:
                return true;
            case 2:
                return false;
            default:
                return super.a();
        }
    }

    @Override // defpackage.hh7
    public final ExpectedType c() {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new ExpectedType(new aw0[]{aw0.K});
            case 1:
                k68.a();
                return new ExpectedType(new aw0[]{aw0.Y});
            case 2:
                return new ExpectedType(new aw0[]{aw0.R, aw0.B});
            default:
                return new ExpectedType(new aw0[]{aw0.T});
        }
    }

    @Override // defpackage.jp4
    public final Object d(Object obj, mh mhVar, boolean z) throws jq7, zv1, q83 {
        switch (this.a) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return (byte[]) obj;
            case 1:
                return (Serializable) obj;
            case 2:
                int iAsInt = obj instanceof Dynamic ? ((Dynamic) obj).asInt() : ((Integer) obj).intValue();
                r04 r04Var = mhVar.b;
                if (r04Var == null) {
                    throw new zv1();
                }
                qi2 qi2Var = r04Var.f;
                LinkedHashMap linkedHashMap = (LinkedHashMap) qi2Var.A;
                if (!linkedHashMap.containsKey(new rn6(iAsInt)) && iAsInt != 0 && iAsInt < qi2Var.y) {
                    throw new jq7("Cannot use shared object that was already released", null);
                }
                Pair pair = (Pair) linkedHashMap.get(new rn6(iAsInt));
                SharedObject sharedObject = pair != null ? (SharedObject) pair.x : null;
                if (sharedObject != null) {
                    return sharedObject;
                }
                throw new q83("Cannot convert provided JavaScriptObject to the SharedObject, because it doesn't contain valid id", null);
            default:
                return Unit.INSTANCE;
        }
    }
}
