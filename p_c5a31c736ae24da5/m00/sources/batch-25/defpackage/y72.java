package defpackage;

import java.io.File;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y72 extends v72 {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ z72 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y72(z72 z72Var, File file) {
        super(file);
        this.e = z72Var;
    }

    public final File a() {
        Function2 function2;
        boolean z = this.b;
        File file = ((a82) this).a;
        if (!z) {
            this.b = true;
            return file;
        }
        File[] fileArr = this.c;
        if (fileArr != null && this.d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null && (function2 = (Function2) this.e.A.d) != null) {
                function2.invoke(file, new c5(file, null, "Cannot list files in a directory"));
            }
            File[] fileArr2 = this.c;
            if (fileArr2 == null || fileArr2.length == 0) {
                return null;
            }
        }
        File[] fileArr3 = this.c;
        fileArr3.getClass();
        int i = this.d;
        this.d = i + 1;
        return fileArr3[i];
    }
}
