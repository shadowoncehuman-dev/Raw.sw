package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class md8 {
    public final r57 a;
    public fk6 b;
    public final zu4 c;
    public final hv7 d;

    public md8() {
        r57 r57Var = new r57();
        this.a = r57Var;
        this.b = ((fk6) r57Var.z).X();
        this.c = new zu4();
        this.d = new hv7(5);
        da8 da8Var = new da8(this, 1);
        bo2 bo2Var = (bo2) r57Var.B;
        bo2Var.a.put("internal.registerCallback", da8Var);
        bo2Var.a.put("internal.eventLogger", new da8(this, 0));
    }

    public final boolean a(na8 na8Var) throws ee8 {
        zu4 zu4Var = this.c;
        try {
            zu4Var.y = na8Var;
            zu4Var.z = na8Var.clone();
            ((ArrayList) zu4Var.A).clear();
            ((fk6) this.a.A).Z("runtime.counter", new gb8(Double.valueOf(0.0d)));
            this.d.d(this.b.X(), zu4Var);
            return (((na8) zu4Var.z).equals((na8) zu4Var.y) && ((ArrayList) zu4Var.A).isEmpty()) ? false : true;
        } catch (Throwable th) {
            throw new ee8(th);
        }
    }

    public final void b(ij8 ij8Var) throws ee8 {
        jb8 jb8Var;
        try {
            r57 r57Var = this.a;
            this.b = ((fk6) r57Var.z).X();
            if (r57Var.W(this.b, (kj8[]) ij8Var.o().toArray(new kj8[0])) instanceof eb8) {
                throw new IllegalStateException("Program loading failed");
            }
            for (ej8 ej8Var : ij8Var.p().o()) {
                List listP = ej8Var.p();
                String strO = ej8Var.o();
                Iterator it = listP.iterator();
                while (it.hasNext()) {
                    vb8 vb8VarW = r57Var.W(this.b, new kj8[]{(kj8) it.next()});
                    if (!(vb8VarW instanceof pb8)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    fk6 fk6Var = this.b;
                    if (fk6Var.Y(strO)) {
                        vb8 vb8VarB0 = fk6Var.b0(strO);
                        if (!(vb8VarB0 instanceof jb8)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strO)));
                        }
                        jb8Var = (jb8) vb8VarB0;
                    } else {
                        jb8Var = null;
                    }
                    if (jb8Var == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strO)));
                    }
                    jb8Var.e(this.b, Collections.singletonList(vb8VarW));
                }
            }
        } catch (Throwable th) {
            throw new ee8(th);
        }
    }
}
