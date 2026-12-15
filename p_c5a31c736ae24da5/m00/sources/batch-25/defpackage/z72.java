package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z72 extends v2 {
    public final /* synthetic */ b82 A;
    public final ArrayDeque z;

    public z72(b82 b82Var) {
        this.A = b82Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.z = arrayDeque;
        File file = (File) b82Var.b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new x72(file));
        } else {
            this.x = 2;
        }
    }

    @Override // defpackage.v2
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.z;
            a82 a82Var = (a82) arrayDeque.peek();
            if (a82Var == null) {
                file = null;
                break;
            }
            File fileA = a82Var.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(a82Var.a) || !fileA.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.x = 2;
        } else {
            this.y = file;
            this.x = 1;
        }
    }

    public final v72 b(File file) {
        int iOrdinal = ((h82) this.A.c).ordinal();
        if (iOrdinal == 0) {
            return new y72(this, file);
        }
        if (iOrdinal == 1) {
            return new w72(this, file);
        }
        c82.b();
        return null;
    }
}
