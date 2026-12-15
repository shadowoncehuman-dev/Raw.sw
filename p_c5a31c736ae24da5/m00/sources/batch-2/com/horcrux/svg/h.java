package com.horcrux.svg;

import android.graphics.Bitmap;
import com.facebook.react.bridge.ReactContext;
import com.horcrux.svg.events.SvgLoadEvent;
import defpackage.ex;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h extends ex {
    public final /* synthetic */ i a;

    public h(i iVar) {
        this.a = iVar;
    }

    @Override // defpackage.ex
    public final void e(v21 v21Var) {
        this.a.G.set(false);
        g12.v(((n1) v21Var).d(), "RNSVG: fetchDecodedImage failed!", new Object[0]);
    }

    @Override // defpackage.ex
    public final void f(n1 n1Var) {
        if (n1Var.g()) {
            s71 s71Var = (s71) n1Var.a();
            try {
                g((s71Var == null || !(s71Var.J() instanceof t71)) ? null : ((t71) s71Var.J()).B);
            } finally {
                s71.w(s71Var);
            }
        }
    }

    public final void g(Bitmap bitmap) {
        i iVar = this.a;
        ReactContext reactContext = iVar.mContext;
        iVar.getId();
        t73.o(reactContext).e(new SvgLoadEvent(t73.s(iVar), iVar.getId(), iVar.mContext, iVar.B, bitmap.getWidth(), bitmap.getHeight()));
        iVar.G.set(false);
        SvgView svgView = iVar.getSvgView();
        if (svgView != null) {
            svgView.invalidate();
        }
    }
}
