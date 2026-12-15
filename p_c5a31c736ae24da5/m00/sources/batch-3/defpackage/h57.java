package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h57 extends View {
    public final /* synthetic */ ViewGroup x;
    public final /* synthetic */ i57 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h57(i57 i57Var, Context context, ViewGroup viewGroup) {
        super(context);
        this.y = i57Var;
        this.x = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        i57 i57Var = this.y;
        ArrayList arrayList = i57Var.b;
        Drawable background = this.x.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (i57Var.e != color) {
            i57Var.e = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ArrayList arrayList2 = ((ae5) arrayList.get(size)).a;
                int size2 = arrayList2.size() - 1;
                if (size2 >= 0) {
                    throw d37.h(size2, arrayList2);
                }
            }
        }
    }
}
