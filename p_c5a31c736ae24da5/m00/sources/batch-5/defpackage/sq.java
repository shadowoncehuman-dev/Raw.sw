package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sq {
    public final e33 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public sq(e33 e33Var) {
        this.a = e33Var;
        tq tqVar = tq.e;
        this.d = false;
    }

    public final void a() {
        uq uqVar = uq.b;
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = false;
        long jK = uqVar.a;
        int i = 0;
        while (true) {
            e33 e33Var = this.a;
            if (i >= e33Var.size()) {
                break;
            }
            wq wqVar = (wq) e33Var.get(i);
            new uq(jK);
            wqVar.flush();
            if (wqVar.e()) {
                jK = wqVar.k(jK);
                t78.s(jK >= 0);
                arrayList.add(wqVar);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= b(); i2++) {
            this.c[i2] = ((wq) arrayList.get(i2)).g();
        }
    }

    public final int b() {
        return this.c.length - 1;
    }

    public final boolean c() {
        return this.d && ((wq) this.b.get(b())).f() && !this.c[b()].hasRemaining();
    }

    public final boolean d() {
        return !this.b.isEmpty();
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= b(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    wq wqVar = (wq) arrayList.get(i);
                    if (!wqVar.f()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : wq.a;
                        long jRemaining = byteBuffer2.remaining();
                        wqVar.h(byteBuffer2);
                        this.c[i] = wqVar.g();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < b()) {
                        ((wq) arrayList.get(i + 1)).j();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq)) {
            return false;
        }
        e33 e33Var = ((sq) obj).a;
        e33 e33Var2 = this.a;
        if (e33Var2.size() != e33Var.size()) {
            return false;
        }
        for (int i = 0; i < e33Var2.size(); i++) {
            if (e33Var2.get(i) != e33Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
