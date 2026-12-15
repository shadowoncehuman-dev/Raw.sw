package defpackage;

import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nw4 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ tw4 y;

    public /* synthetic */ nw4(tw4 tw4Var, int i) {
        this.x = i;
        this.y = tw4Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 */
    public final Object invoke(Object obj) {
        mw4 mw4Var;
        int i = this.x;
        Object obj2 = null;
        tw4 tw4Var = this.y;
        nv nvVar = (nv) obj;
        switch (i) {
            case 0:
                nvVar.getClass();
                dk dkVar = tw4Var.b;
                ListIterator listIterator = dkVar.listIterator(dkVar.a());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    if (((mw4) objPrevious).x) {
                        obj2 = objPrevious;
                        mw4Var = (mw4) obj2;
                        if (tw4Var.c != null) {
                            tw4Var.c();
                        }
                        tw4Var.c = mw4Var;
                        if (mw4Var != null) {
                            mw4Var.d(nvVar);
                        }
                        break;
                    }
                }
                mw4Var = (mw4) obj2;
                if (tw4Var.c != null) {
                    tw4Var.c();
                }
                tw4Var.c = mw4Var;
                if (mw4Var != null) {
                    mw4Var.d(nvVar);
                }
                break;
            default:
                nvVar.getClass();
                mw4 mw4Var2 = tw4Var.c;
                if (mw4Var2 == null) {
                    dk dkVar2 = tw4Var.b;
                    ListIterator listIterator2 = dkVar2.listIterator(dkVar2.a());
                    while (listIterator2.hasPrevious()) {
                        Object objPrevious2 = listIterator2.previous();
                        if (((mw4) objPrevious2).x) {
                            obj2 = objPrevious2;
                            mw4Var2 = (mw4) obj2;
                        }
                    }
                    mw4Var2 = (mw4) obj2;
                }
                if (mw4Var2 != null) {
                    mw4Var2.c(nvVar);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
