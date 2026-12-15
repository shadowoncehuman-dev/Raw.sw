package defpackage;

import android.graphics.drawable.Animatable;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rp5 extends af2 implements wt0 {
    public final /* synthetic */ EventDispatcher A;
    public final /* synthetic */ sp5 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp5(EventDispatcher eventDispatcher, sp5 sp5Var) {
        super(new mp5());
        this.A = eventDispatcher;
        this.B = sp5Var;
    }

    public final void a(Object obj, String str) {
        str.getClass();
    }

    public final void d(String str, Object obj, Animatable animatable) {
        wz2 wz2Var = (wz2) obj;
        str.getClass();
        if (wz2Var != null) {
            sp5 sp5Var = this.B;
            if (sp5Var.getImageSource$ReactAndroid() != null) {
                int iS = t73.s(sp5Var);
                int id = sp5Var.getId();
                j23 imageSource$ReactAndroid = sp5Var.getImageSource$ReactAndroid();
                d03 d03Var = new d03(iS, id, 2, null, imageSource$ReactAndroid != null ? imageSource$ReactAndroid.a : null, wz2Var.getWidth(), wz2Var.getHeight(), 0, 0);
                EventDispatcher eventDispatcher = this.A;
                eventDispatcher.e(d03Var);
                eventDispatcher.e(new d03(t73.s(sp5Var), sp5Var.getId(), 3));
            }
        }
    }

    public final void g(String str, Throwable th) {
        str.getClass();
        th.getClass();
        sp5 sp5Var = this.B;
        this.A.e(new d03(t73.s(sp5Var), sp5Var.getId(), 1, th.getMessage(), null, 0, 0, 0, 0));
    }

    public final void h(Object obj, String str) {
        str.getClass();
        sp5 sp5Var = this.B;
        this.A.e(new d03(t73.s(sp5Var), sp5Var.getId(), 4));
    }

    public final void j(String str) {
        str.getClass();
    }

    public final void n(String str, Throwable th) {
        str.getClass();
        th.getClass();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        int i2;
        sp5 sp5Var = this.B;
        if (sp5Var.getImageSource$ReactAndroid() == null) {
            i2 = i;
        } else {
            int iS = t73.s(sp5Var);
            int id = sp5Var.getId();
            j23 imageSource$ReactAndroid = sp5Var.getImageSource$ReactAndroid();
            i2 = i;
            this.A.e(new d03(iS, id, 5, null, imageSource$ReactAndroid != null ? imageSource$ReactAndroid.a : null, 0, 0, i2, 10000));
        }
        return super.onLevelChange(i2);
    }
}
