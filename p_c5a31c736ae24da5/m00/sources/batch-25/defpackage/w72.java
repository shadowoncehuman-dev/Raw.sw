package defpackage;

import java.io.File;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w72 extends v72 {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ z72 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w72(z72 z72Var, File file) {
        super(file);
        this.f = z72Var;
    }

    public final File a() {
        boolean z = this.e;
        File file = ((a82) this).a;
        if (!z && this.c == null) {
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null) {
                Function2 function2 = (Function2) this.f.A.d;
                if (function2 != null) {
                    function2.invoke(file, new c5(file, null, "Cannot list files in a directory"));
                }
                this.e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr == null || this.d >= fileArr.length) {
            if (this.b) {
                return null;
            }
            this.b = true;
            return file;
        }
        fileArr.getClass();
        int i = this.d;
        this.d = i + 1;
        return fileArr[i];
    }
}
