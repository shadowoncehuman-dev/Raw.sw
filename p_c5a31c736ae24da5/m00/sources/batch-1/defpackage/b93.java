package defpackage;

import com.facebook.imageutils.JfifUtil;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b93 extends em7 {
    public final /* synthetic */ int A;
    public final Iterator B;
    public final /* synthetic */ Object C;
    public int y;
    public Object z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b93(il6 il6Var) {
        this();
        this.A = 1;
        this.C = il6Var;
        this.B = il6Var.x.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        t78.s(this.y != 4);
        int iY = bv0.y(this.y);
        if (iY == 0) {
            return true;
        }
        if (iY != 2) {
            this.y = 4;
            int i = this.A;
            Object obj = null;
            Object obj2 = this.C;
            Iterator it = this.B;
            switch (i) {
                case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                    while (true) {
                        if (!it.hasNext()) {
                            this.y = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((s95) obj2).apply(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
                default:
                    while (true) {
                        if (!it.hasNext()) {
                            this.y = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((il6) obj2).y.contains(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
            }
            this.z = obj;
            if (this.y != 3) {
                this.y = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            of7.c();
            return null;
        }
        this.y = 2;
        Object obj = this.z;
        this.z = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b93(Iterator it, s95 s95Var) {
        this();
        this.A = 0;
        this.B = it;
        this.C = s95Var;
    }

    public b93() {
        super(0);
        this.y = 2;
    }
}
