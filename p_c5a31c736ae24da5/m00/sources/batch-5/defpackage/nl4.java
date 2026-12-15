package defpackage;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nl4 extends jb4 {
    public final int A;
    public final Class z;

    public nl4(Context context, Class cls, int i) {
        super(context);
        this.z = cls;
        this.A = i;
    }

    public final mb4 a(int i, int i2, int i3, CharSequence charSequence) {
        int size = ((jb4) this).f.size() + 1;
        int i4 = this.A;
        if (size <= i4) {
            w();
            mb4 mb4VarA = super.a(i, i2, i3, charSequence);
            v();
            return mb4VarA;
        }
        String simpleName = this.z.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i4);
        sb.append(". Limit can be checked with ");
        p70.s(bv0.j(sb, simpleName, "#getMaxItemCount()"));
        return null;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.z.getSimpleName().concat(" does not support submenus"));
    }
}
