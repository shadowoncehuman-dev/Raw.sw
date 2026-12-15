package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.ad2;
import defpackage.gr3;
import defpackage.w43;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class EmojiCompatInitializer implements w43 {
    @Override // defpackage.w43
    public final Object create(Context context) {
        Object objS;
        ad2 ad2Var = new ad2(new h10(context));
        ad2Var.a = 1;
        if (fq1.k == null) {
            synchronized (fq1.j) {
                try {
                    if (fq1.k == null) {
                        fq1.k = new fq1(ad2Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        n21 n21VarV = n21.v(context);
        n21VarV.getClass();
        synchronized (n21.B) {
            try {
                objS = ((HashMap) n21VarV.x).get(ProcessLifecycleInitializer.class);
                if (objS == null) {
                    objS = n21VarV.s(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ir3 ir3VarJ = ((gr3) objS).j();
        ir3VarJ.a(new gq1(this, ir3VarJ));
        return Boolean.TRUE;
    }

    @Override // defpackage.w43
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
