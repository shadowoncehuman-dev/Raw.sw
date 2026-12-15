package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n73 implements Comparator {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ n73(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.x;
        Object obj3 = this.y;
        switch (i) {
            case 0:
                vn3 vn3Var = (vn3) obj;
                Function1 function1 = (Function1) obj3;
                vn3Var.getClass();
                String string = function1.invoke(vn3Var).toString();
                vn3 vn3Var2 = (vn3) obj2;
                vn3Var2.getClass();
                return a51.c(string, function1.invoke(vn3Var2).toString());
            default:
                Spanned spanned = (Spanned) obj3;
                return a51.c(Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj)), Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj2)));
        }
    }
}
