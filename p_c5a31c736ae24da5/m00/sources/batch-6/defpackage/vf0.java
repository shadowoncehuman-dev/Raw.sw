package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vf0 implements jw5 {
    public final Context x;

    public /* synthetic */ vf0(Context context) {
        this.x = context;
    }

    public boolean j(UnsatisfiedLinkError unsatisfiedLinkError, ks6[] ks6VarArr) {
        if (!(unsatisfiedLinkError instanceof js6)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/app missing libraries.");
        File file = new File(this.x.getApplicationInfo().nativeLibraryDir);
        if (!file.exists()) {
            Log.e("SoLoader", "Native library directory " + file + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (ks6 ks6Var : ks6VarArr) {
            if (ks6Var instanceof hw) {
                hw hwVar = (hw) ks6Var;
                try {
                    for (jm7 jm7Var : hwVar.f()) {
                        if (!new File(file, jm7Var.x).exists()) {
                            arrayList.add(jm7Var.x);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Log.e("SoLoader", "Missing libraries from " + file + ": " + arrayList.toString() + ", will run prepare on tbe backup so source");
                        hwVar.d(0);
                        break;
                    }
                    Log.e("SoLoader", "No libraries missing from " + file);
                    return false;
                } catch (Exception e) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/app failure ", e);
                    return false;
                }
            }
        }
        for (ks6 ks6Var2 : ks6VarArr) {
            if ((ks6Var2 instanceof fi1) && !(ks6Var2 instanceof hw)) {
                fi1 fi1Var = (fi1) ks6Var2;
                fi1Var.b = 1 | fi1Var.b;
            }
        }
        Log.e("SoLoader", "Successfully recovered from /data/app disk failure.");
        return true;
    }
}
