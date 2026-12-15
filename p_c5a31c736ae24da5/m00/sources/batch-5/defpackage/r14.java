package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r14 extends rg7 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public r14(Class cls) {
        this.a = 2;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new jd5(2, cls))) {
                Enum r5 = (Enum) field.get(null);
                String strName = r5.name();
                String string = r5.toString();
                ak6 ak6Var = (ak6) field.getAnnotation(ak6.class);
                if (ak6Var != null) {
                    strName = ak6Var.value();
                    for (String str : ak6Var.alternate()) {
                        ((HashMap) this.b).put(str, r5);
                    }
                }
                ((HashMap) this.b).put(strName, r5);
                ((HashMap) this.c).put(string, r5);
                ((HashMap) this.d).put(r5, strName);
            }
        } catch (IllegalAccessException e) {
            p70.g(e);
            throw null;
        }
    }

    public final Object a(re3 re3Var) throws IOException {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                rg7 rg7Var = (rg7) ((r14) obj2).c;
                rg7 rg7Var2 = (rg7) ((r14) obj).c;
                int iO0 = re3Var.o0();
                if (iO0 == 9) {
                    re3Var.K();
                    return null;
                }
                Map map = (Map) ((ou4) this.d).t0();
                if (iO0 == 1) {
                    re3Var.t0();
                    while (re3Var.hasNext()) {
                        re3Var.t0();
                        Object objA = rg7Var2.a(re3Var);
                        if (map.put(objA, rg7Var.a(re3Var)) != null) {
                            throw new te3(pa3.h(objA, "duplicate key: "));
                        }
                        re3Var.n0();
                    }
                    re3Var.n0();
                } else {
                    re3Var.l();
                    while (re3Var.hasNext()) {
                        vo4.L.getClass();
                        int i2 = re3Var.E;
                        if (i2 == 0) {
                            i2 = re3Var.i();
                        }
                        if (i2 == 13) {
                            re3Var.E = 9;
                        } else if (i2 == 12) {
                            re3Var.E = 8;
                        } else {
                            if (i2 != 14) {
                                a66.n(pa3.q(re3Var.o0()), re3Var.B(), "Expected a name but was ");
                                return null;
                            }
                            re3Var.E = 10;
                        }
                        Object objA2 = rg7Var2.a(re3Var);
                        if (map.put(objA2, rg7Var.a(re3Var)) != null) {
                            throw new te3(pa3.h(objA2, "duplicate key: "));
                        }
                    }
                    re3Var.j();
                }
                return map;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return ((rg7) obj2).a(re3Var);
            default:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString = re3Var.nextString();
                Enum r4 = (Enum) ((HashMap) obj).get(strNextString);
                return r4 == null ? (Enum) ((HashMap) obj2).get(strNextString) : r4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005f */
    public final void b(df3 df3Var, Object obj) {
        int i = this.a;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                r14 r14Var = (r14) obj2;
                if (map == null) {
                    df3Var.w();
                } else {
                    df3Var.l();
                    for (Map.Entry entry : map.entrySet()) {
                        df3Var.p(String.valueOf(entry.getKey()));
                        r14Var.b(df3Var, entry.getValue());
                    }
                    df3Var.j();
                }
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                rg7 rg7Var = (rg7) obj2;
                Type type = (Type) obj3;
                Type type2 = (obj == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : obj.getClass();
                if (type2 != type) {
                    rg7 rg7VarC = ((vp2) this.b).c(new li7(type2));
                    if (rg7VarC instanceof sz5) {
                        rg7 rg7Var2 = rg7Var;
                        while (rg7Var2 instanceof up2) {
                            rg7 rg7Var3 = ((up2) rg7Var2).a;
                            if (rg7Var3 == null) {
                                a66.m("Adapter for type with cyclic dependency has been used before dependency has been resolved");
                                break;
                            } else if (rg7Var3 != rg7Var2) {
                                rg7Var2 = rg7Var3;
                            } else if (rg7Var2 instanceof sz5) {
                                rg7Var = rg7VarC;
                            }
                        }
                        if (rg7Var2 instanceof sz5) {
                            rg7Var = rg7VarC;
                        }
                    } else {
                        rg7Var = rg7VarC;
                    }
                }
                rg7Var.b(df3Var, obj);
                break;
            default:
                Enum r5 = (Enum) obj;
                df3Var.m0(r5 == null ? null : (String) ((HashMap) obj3).get(r5));
                break;
        }
    }

    public r14(vp2 vp2Var, rg7 rg7Var, Type type) {
        this.a = 1;
        this.b = vp2Var;
        this.c = rg7Var;
        this.d = type;
    }

    public r14(fl0 fl0Var, vp2 vp2Var, Type type, rg7 rg7Var, Type type2, rg7 rg7Var2, ou4 ou4Var) {
        this.a = 0;
        this.b = new r14(vp2Var, rg7Var, type);
        this.c = new r14(vp2Var, rg7Var2, type2);
        this.d = ou4Var;
    }
}
