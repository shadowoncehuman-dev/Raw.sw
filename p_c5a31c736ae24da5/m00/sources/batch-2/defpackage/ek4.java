package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.ReadableArray;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lek4;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ek4 extends hf4 {
    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", ek4.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            lf4Var.l = "NativeModulesProxy";
            for (String str : fk4.a) {
                oq0 oq0Var = new oq0(str);
                oq0Var.b = new t4(this, str, 21, false);
                ((ru4) lf4Var).i.put(str, oq0Var);
            }
            ih7 ih7Var = ((ru4) lf4Var).a;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            Object obj = null;
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.i), ld4.z);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(String.class));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), ld4.A);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            Map map3 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(ReadableArray.class), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.a(ReadableArray.class, false, null)), ld4.B);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (!(z46Var3 instanceof z46)) {
                    obj = z46Var3;
                }
                lh7 lh7VarG3 = (lh7) obj;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(ReadableArray.class));
                }
                kdVar3 = new kd(lh7VarG3, ih7Var);
            }
            ((ru4) lf4Var).f.put("callMethod", new im("callMethod", new kd[]{kdVar, kdVar2, kdVar3}, new nd2(this, 4), 0));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }
}
