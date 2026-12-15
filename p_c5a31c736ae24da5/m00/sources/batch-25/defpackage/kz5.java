package defpackage;

import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class kz5 extends jz5 {
    public static hi3 k(hb0 hb0Var) {
        ci3 owner = hb0Var.getOwner();
        return owner instanceof hi3 ? (hi3) owner : zq1.y;
    }

    @Override // defpackage.jz5
    public final ki3 a(xk2 xk2Var) {
        hi3 hi3VarK = k(xk2Var);
        String name = xk2Var.getName();
        String signature = xk2Var.getSignature();
        Object boundReceiver = xk2Var.getBoundReceiver();
        name.getClass();
        signature.getClass();
        return new mi3(hi3VarK, name, signature, null, boundReceiver);
    }

    @Override // defpackage.jz5
    public final nh3 b(Class cls) {
        return ua0.a(cls);
    }

    @Override // defpackage.jz5
    public final ci3 c(Class cls) {
        ba5 ba5Var = ua0.a;
        cls.getClass();
        return (ci3) ua0.b.D0(cls);
    }

    @Override // defpackage.jz5
    public final si3 d(ji4 ji4Var) {
        return new ui3(k(ji4Var), ji4Var.getName(), ji4Var.getSignature(), ji4Var.getBoundReceiver());
    }

    @Override // defpackage.jz5
    public final kj3 e(jw3 jw3Var) {
        return new nj3(k(jw3Var), jw3Var.getName(), jw3Var.getSignature(), jw3Var.getBoundReceiver());
    }

    @Override // defpackage.jz5
    public final oj3 f(vd5 vd5Var) {
        return new rj3(k(vd5Var), vd5Var.getName(), vd5Var.getSignature(), vd5Var.getBoundReceiver());
    }

    @Override // defpackage.jz5
    public final sj3 g(wd5 wd5Var) {
        return new vj3(k(wd5Var), wd5Var.getName(), wd5Var.getSignature());
    }

    @Override // defpackage.jz5
    public final String h(mk2 mk2Var) throws l83 {
        mi3 mi3VarB;
        Metadata metadata = (Metadata) mk2Var.getClass().getAnnotation(Metadata.class);
        mi3 mi3Var = null;
        if (metadata != null) {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 != null) {
                String[] strArrD2 = metadata.d2();
                q02 q02Var = bh3.a;
                strArrD2.getClass();
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(y00.a(strArrD1));
                q02 q02Var2 = bh3.a;
                gg3 gg3VarG = bh3.g(byteArrayInputStream, strArrD2);
                q02 q02Var3 = bh3.a;
                pg3 pg3Var = af5.W;
                pg3Var.getClass();
                rk0 rk0Var = new rk0(byteArrayInputStream);
                s3 s3Var = (s3) pg3Var.b(rk0Var, q02Var3);
                try {
                    rk0Var.a(0);
                    if (!s3Var.b()) {
                        l83 l83Var = new l83(new pl7().getMessage());
                        l83Var.x = s3Var;
                        throw l83Var;
                    }
                    af5 af5Var = (af5) s3Var;
                    td4 td4Var = new td4(metadata.mv(), (metadata.xi() & 8) != 0);
                    Class<?> cls = mk2Var.getClass();
                    yf5 yf5Var = af5Var.N;
                    yf5Var.getClass();
                    mi3Var = new mi3(zq1.y, (wp6) uq7.f(cls, af5Var, gg3VarG, new ki7(yf5Var), td4Var, fz5.x));
                } catch (l83 e) {
                    e.x = s3Var;
                    throw e;
                }
            }
        }
        if (mi3Var == null || (mi3VarB = uq7.b(mi3Var)) == null) {
            return super.h(mk2Var);
        }
        se1 se1Var = oz5.a;
        tk2 tk2VarR = mi3VarB.r();
        StringBuilder sb = new StringBuilder();
        oz5.a(tk2VarR, sb);
        List listK = tk2VarR.K();
        listK.getClass();
        gl0.G0(listK, sb, ", ", "(", ")", di3.R, 48);
        sb.append(" -> ");
        vn3 returnType = tk2VarR.getReturnType();
        returnType.getClass();
        sb.append(oz5.a.W(returnType));
        return sb.toString();
    }

    @Override // defpackage.jz5
    public final String i(go3 go3Var) {
        return h(go3Var);
    }

    @Override // defpackage.jz5
    public final fk3 j(nh3 nh3Var, List list, boolean z) {
        if (!(nh3Var instanceof fh0)) {
            return oc8.m(nh3Var, list, z, Collections.EMPTY_LIST);
        }
        Class clsA = ((fh0) nh3Var).a();
        ba5 ba5Var = ua0.a;
        clsA.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return z ? (fk3) ua0.d.D0(clsA) : (fk3) ua0.c.D0(clsA);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ua0.e.D0(clsA);
        Pair pair = new Pair(list, Boolean.valueOf(z));
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            hk3 hk3VarM = oc8.m(ua0.a(clsA), list, z, dr1.x);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pair, hk3VarM);
            obj = objPutIfAbsent == null ? hk3VarM : objPutIfAbsent;
        }
        return (fk3) obj;
    }
}
