package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.records.ImageLoadEvent;
import expo.modules.image.records.ImageSource;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class do2 extends i47 implements Function2 {
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do2(ExpoImageViewWrapper expoImageViewWrapper, u21 u21Var, Object obj, int i, int i2, Drawable drawable, mh mhVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 0;
        this.B = expoImageViewWrapper;
        this.C = u21Var;
        this.A = obj;
        this.y = i;
        this.z = i2;
        this.D = drawable;
        this.E = mhVar;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.E;
        Object obj3 = this.D;
        switch (i) {
            case 0:
                return new do2((ExpoImageViewWrapper) this.B, (u21) this.C, this.A, this.y, this.z, (Drawable) obj3, (mh) obj2, rt0Var);
            case 1:
                do2 do2Var = new do2((bn5) obj3, (Function2) obj2, rt0Var, 1);
                do2Var.A = obj;
                return do2Var;
            default:
                return new do2((k71) obj3, (t78) obj2, rt0Var, 2);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((do2) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0169 */
    /* JADX WARN: Code duplicated, block: B:65:0x016c */
    /* JADX WARN: Code duplicated, block: B:69:0x0172 */
    /* JADX WARN: Code duplicated, block: B:72:0x0177 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object next;
        qf4 qf4Var;
        hf4 hf4Var;
        kz1 kz1Var;
        ?? r7;
        li4 li4Var;
        Throwable th;
        li4 li4Var2;
        li4 li4Var3;
        k71 k71Var;
        li4 li4Var4;
        t78 t78Var;
        Throwable th2;
        li4 li4Var5;
        int i = this.x;
        ov0 ov0Var = ov0.x;
        int i2 = 0;
        Object obj2 = this.E;
        Object obj3 = this.D;
        switch (i) {
            case 0:
                tn2.C(obj);
                rw7 onLoad$expo_image_release = ((ExpoImageViewWrapper) this.B).getOnLoad$expo_image_release();
                u21 u21Var = (u21) this.C;
                gz2.y.getClass();
                String strName = v60.q(u21Var).name();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = strName.toLowerCase(locale);
                lowerCase.getClass();
                Object obj4 = this.A;
                ((wq6) onLoad$expo_image_release).d(new ImageLoadEvent(lowerCase, new ImageSource(obj4.toString(), this.y, this.z, null, ((Drawable) obj3) instanceof Animatable)));
                if (!(obj4 instanceof a61)) {
                    Iterator it = ((mh) obj2).i.y.values().iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            next = null;
                        }
                        qf4Var = (qf4) next;
                        if (qf4Var != null) {
                            hf4Var = qf4Var.a;
                        } else {
                            hf4Var = null;
                        }
                        kz1Var = (kz1) (hf4Var instanceof kz1 ? hf4Var : null);
                        if (kz1Var != null) {
                            kz1Var.b(this.y, this.z, obj4.toString());
                        }
                    } while (!(((qf4) next).a instanceof kz1));
                    qf4Var = (qf4) next;
                    if (qf4Var != null) {
                        hf4Var = qf4Var.a;
                    } else {
                        hf4Var = null;
                    }
                    kz1Var = (kz1) (hf4Var instanceof kz1 ? hf4Var : null);
                    if (kz1Var != null) {
                        kz1Var.b(this.y, this.z, obj4.toString());
                    }
                }
                return Unit.INSTANCE;
            case 1:
                nv0 nv0Var = (nv0) this.A;
                int i3 = this.z;
                try {
                    if (i3 == 0) {
                        tn2.C(obj);
                        ni4 ni4Var = ((bn5) obj3).n;
                        Function function = (Function2) obj2;
                        this.A = nv0Var;
                        this.B = ni4Var;
                        this.C = (i47) function;
                        this.y = 0;
                        this.z = 1;
                        Object objE = ni4Var.e(this);
                        li4Var = ni4Var;
                        r7 = function;
                        if (objE == ov0Var) {
                            return ov0Var;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            li4Var2 = (li4) this.B;
                            try {
                                tn2.C(obj);
                                li4Var3 = li4Var2;
                                li4Var3.i(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th3) {
                                th = th3;
                                li4Var2.i(null);
                                throw th;
                            }
                        }
                        i2 = this.y;
                        Function2 function2 = (Function2) ((i47) this.C);
                        li4 li4Var6 = (li4) this.B;
                        tn2.C(obj);
                        r7 = function2;
                        li4Var = li4Var6;
                    }
                    this.A = null;
                    this.B = li4Var;
                    this.C = null;
                    this.y = i2;
                    this.z = 2;
                    if (r7.invoke(nv0Var, this) == ov0Var) {
                        return ov0Var;
                    }
                    li4Var3 = li4Var;
                    li4Var3.i(null);
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th = th4;
                    li4Var2 = li4Var;
                    li4Var2.i(null);
                    throw th;
                }
            default:
                int i4 = this.z;
                try {
                    if (i4 == 0) {
                        tn2.C(obj);
                        k71Var = (k71) obj3;
                        ni4 ni4Var2 = (ni4) k71Var.C;
                        t78 t78Var2 = (t78) obj2;
                        this.B = ni4Var2;
                        this.C = k71Var;
                        this.A = t78Var2;
                        this.y = 0;
                        this.z = 1;
                        if (ni4Var2.e(this) == ov0Var) {
                            return ov0Var;
                        }
                        li4Var4 = ni4Var2;
                        t78Var = t78Var2;
                    } else {
                        if (i4 != 1) {
                            if (i4 != 2) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            li4Var5 = (li4) this.B;
                            try {
                                tn2.C(obj);
                                li4Var5.i(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th5) {
                                th2 = th5;
                                li4Var5.i(null);
                                throw th2;
                            }
                        }
                        i2 = this.y;
                        t78Var = (t78) this.A;
                        k71Var = (k71) this.C;
                        li4Var4 = (li4) this.B;
                        tn2.C(obj);
                    }
                    zm0 zm0VarA = ua1.a();
                    g60 g60Var = (g60) k71Var.B;
                    wz6 wz6Var = new wz6(t78Var, zm0VarA);
                    this.B = li4Var4;
                    this.C = null;
                    this.A = null;
                    this.y = i2;
                    this.z = 2;
                    if (g60Var.c(this, wz6Var) == ov0Var) {
                        return ov0Var;
                    }
                    li4Var5 = li4Var4;
                    li4Var5.i(null);
                    return Unit.INSTANCE;
                } catch (Throwable th6) {
                    th2 = th6;
                    li4Var5 = li4Var4;
                    li4Var5.i(null);
                    throw th2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ do2(Object obj, Object obj2, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.D = obj;
        this.E = obj2;
    }
}
