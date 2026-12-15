package defpackage;

import expo.modules.webview.DomWebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class rk1 extends i47 implements Function2 {
    public final /* synthetic */ String A;
    public int x;
    public final /* synthetic */ DomWebView y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk1(DomWebView domWebView, int i, String str, rt0 rt0Var) {
        super(2, rt0Var);
        this.y = domWebView;
        this.z = i;
        this.A = str;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new rk1(this.y, this.z, this.A, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((rk1) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.x;
        if (i != 0) {
            if (i == 1) {
                tn2.C(obj);
                return obj;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tn2.C(obj);
        String str = this.A;
        str.getClass();
        this.x = 1;
        Object objAccess$nativeJsiEvalSync = DomWebView.access$nativeJsiEvalSync(this.y, this.z, str, this);
        ov0 ov0Var = ov0.x;
        return objAccess$nativeJsiEvalSync == ov0Var ? ov0Var : objAccess$nativeJsiEvalSync;
    }
}
