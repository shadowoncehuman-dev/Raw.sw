package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e10 implements t36 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public e10(Resources resources, t36 t36Var) {
        this.a = 0;
        xq7.j(resources, "Argument must not be null");
        this.c = resources;
        this.b = t36Var;
    }

    @Override // defpackage.t36
    public final boolean a(Object obj, hy4 hy4Var) {
        switch (this.a) {
            case 0:
                return ((t36) this.b).a(obj, hy4Var);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    @Override // defpackage.t36
    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        boolean z;
        rw5 rw5Var;
        ov1 ov1Var;
        switch (this.a) {
            case 0:
                p36 p36VarB = ((t36) this.b).b(obj, i, i2, hy4Var);
                Resources resources = (Resources) this.c;
                if (p36VarB == null) {
                    return null;
                }
                return new y10(resources, p36VarB);
            case 1:
                p36 p36VarC = ((v36) this.b).c((Uri) obj, hy4Var);
                if (p36VarC == null) {
                    return null;
                }
                return f66.j((x10) this.c, (Drawable) ((sl1) p36VarC).get(), i, i2);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof rw5) {
                    rw5Var = (rw5) inputStream;
                    z = false;
                } else {
                    z = true;
                    rw5Var = new rw5(inputStream, (c71) this.c);
                }
                ArrayDeque arrayDeque = ov1.z;
                synchronized (arrayDeque) {
                    ov1Var = (ov1) arrayDeque.poll();
                    break;
                }
                if (ov1Var == null) {
                    ov1Var = new ov1();
                }
                ov1 ov1Var2 = ov1Var;
                ov1Var2.x = rw5Var;
                r3 r3Var = new r3(ov1Var2);
                p07 p07Var = new p07(rw5Var, ov1Var2);
                try {
                    ml1 ml1Var = (ml1) this.b;
                    ArrayList arrayList = ml1Var.d;
                    c71 c71Var = ml1Var.c;
                    n21 n21Var = new n21();
                    xq7.j(c71Var, "Argument must not be null");
                    n21Var.y = c71Var;
                    xq7.j(arrayList, "Argument must not be null");
                    n21Var.z = arrayList;
                    n21Var.x = new jm4(r3Var, c71Var);
                    y10 y10VarA = ml1Var.a(n21Var, i, i2, hy4Var, p07Var);
                    ov1Var2.y = null;
                    ov1Var2.x = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(ov1Var2);
                        break;
                    }
                    return y10VarA;
                } finally {
                    ov1Var2.y = null;
                    ov1Var2.x = null;
                    ArrayDeque arrayDeque2 = ov1.z;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(ov1Var2);
                        if (z) {
                            rw5Var.i();
                        }
                    }
                }
        }
    }

    public /* synthetic */ e10(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
