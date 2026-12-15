package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class nr6 extends y46 implements Function2 {
    public int A;
    public int B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ Iterator E;
    public Object y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr6(Iterator it, rt0 rt0Var) {
        super(2, rt0Var);
        this.E = it;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        nr6 nr6Var = new nr6(this.E, rt0Var);
        nr6Var.D = obj;
        return nr6Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((nr6) create((ej6) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        w56 w56Var;
        ej6 ej6Var = (ej6) this.D;
        int i6 = this.C;
        boolean z = true;
        ov0 ov0Var = ov0.x;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        i4 = this.B;
                        int i7 = this.A;
                        Iterator it2 = this.z;
                        w56 w56Var2 = (w56) this.y;
                        tn2.C(obj);
                        w56Var2.b();
                        while (true) {
                            int i8 = w56Var2.y;
                            Object[] objArr = w56Var2.x;
                            if (!it2.hasNext()) {
                                i5 = i7;
                                w56Var = w56Var2;
                                break;
                            }
                            Object next = it2.next();
                            boolean z2 = z;
                            if (w56Var2.a() == i8) {
                                a66.m("ring buffer is full");
                                return null;
                            }
                            int i9 = w56Var2.z;
                            int i10 = w56Var2.A;
                            objArr[(i9 + i10) % i8] = next;
                            w56Var2.A = i10 + 1;
                            if (w56Var2.a() == i8) {
                                if (w56Var2.A >= 900) {
                                    ArrayList arrayList2 = new ArrayList(w56Var2);
                                    this.D = ej6Var;
                                    this.y = w56Var2;
                                    this.z = it2;
                                    this.A = i7;
                                    this.B = i4;
                                    this.C = 3;
                                    ej6Var.b(arrayList2, this);
                                    return ov0Var;
                                }
                                int i11 = i8 + (i8 >> 1) + 1;
                                if (i11 > 900) {
                                    i11 = 900;
                                }
                                w56Var2 = new w56(w56Var2.A, w56Var2.z == 0 ? Arrays.copyOf(objArr, i11) : w56Var2.toArray(new Object[i11]));
                            }
                            z = z2;
                        }
                    } else if (i6 == 4) {
                        i4 = this.B;
                        i5 = this.A;
                        w56Var = (w56) this.y;
                        tn2.C(obj);
                        w56Var.b();
                    } else {
                        if (i6 != 5) {
                            a66.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    if (w56Var.A > 900) {
                        ArrayList arrayList3 = new ArrayList(w56Var);
                        this.D = ej6Var;
                        this.y = w56Var;
                        this.z = null;
                        this.A = i5;
                        this.B = i4;
                        this.C = 4;
                        ej6Var.b(arrayList3, this);
                        return ov0Var;
                    }
                    if (!w56Var.isEmpty()) {
                        this.D = null;
                        this.y = null;
                        this.z = null;
                        this.A = i5;
                        this.B = i4;
                        this.C = 5;
                        ej6Var.b(w56Var, this);
                        return ov0Var;
                    }
                }
                tn2.C(obj);
            } else {
                i = this.B;
                int i12 = this.A;
                Iterator it3 = this.z;
                tn2.C(obj);
                arrayList = new ArrayList(900);
                it = it3;
                i3 = i12;
                i2 = i;
            }
            return Unit.INSTANCE;
        }
        tn2.C(obj);
        i = 0;
        i2 = 0;
        arrayList = new ArrayList(900);
        it = this.E;
        i3 = 900;
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 900) {
                    this.D = ej6Var;
                    this.y = arrayList;
                    this.z = it;
                    this.A = i3;
                    this.B = i2;
                    this.C = 1;
                    ej6Var.b(arrayList, this);
                    return ov0Var;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.D = null;
            this.y = null;
            this.z = null;
            this.A = i3;
            this.B = i2;
            this.C = 2;
            ej6Var.b(arrayList, this);
            return ov0Var;
        }
        return Unit.INSTANCE;
    }
}
