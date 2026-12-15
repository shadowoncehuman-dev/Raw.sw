package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pp3 implements Function1 {
    public final /* synthetic */ int x;
    public final rp3 y;

    public /* synthetic */ pp3(rp3 rp3Var, int i) {
        this.x = i;
        this.y = rp3Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0178 */
    /* JADX WARN: Code duplicated, block: B:56:0x019b */
    /* JADX WARN: Code duplicated, block: B:91:0x025f */
    public final Object invoke(Object obj) {
        zy5 gy5Var;
        zy5 xy5Var;
        int i = this.x;
        rp3 rp3Var = this.y;
        switch (i) {
            case 0:
                vi4 vi4Var = (vi4) obj;
                vi4Var.getClass();
                rp3 rp3Var2 = rp3Var.c;
                if (rp3Var2 != null) {
                    return (Collection) rp3Var2.f.invoke(vi4Var);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((m51) rp3Var.e.invoke()).c(vi4Var).iterator();
                while (it.hasNext()) {
                    qa3 qa3VarT = rp3Var.t((vy5) it.next());
                    if (rp3Var.r(qa3VarT)) {
                        ((ua3) rp3Var.b.x).g.getClass();
                        arrayList.add(qa3VarT);
                    }
                }
                rp3Var.j(vi4Var, arrayList);
                return arrayList;
            case 1:
                vi4 vi4Var2 = (vi4) obj;
                vi4Var2.getClass();
                rp3 rp3Var3 = rp3Var.c;
                if (rp3Var3 != null) {
                    return (rd5) rp3Var3.g.invoke(vi4Var2);
                }
                sy5 sy5VarD = ((m51) rp3Var.e.invoke()).d(vi4Var2);
                if (sy5VarD != null) {
                    Field field = sy5VarD.a;
                    if (!field.isEnumConstant()) {
                        yx5 yx5Var = new yx5();
                        boolean z = !Modifier.isFinal(((Field) sy5VarD.b()).getModifiers());
                        fk6 fk6Var = rp3Var.b;
                        zo3 zo3VarY = ve2.y(fk6Var, sy5VarD);
                        ua3 ua3Var = (ua3) fk6Var.x;
                        f51 f51VarQ = rp3Var.q();
                        bf1 bf1VarL = ek8.L(sy5VarD.e());
                        vi4 vi4VarC = sy5VarD.c();
                        ua3Var.j.getClass();
                        ta3 ta3VarR1 = ta3.r1(f51VarQ, zo3VarY, bf1VarL, z, vi4VarC, v60.r(sy5VarD), Modifier.isFinal(((Field) sy5VarD.b()).getModifiers()) && Modifier.isStatic(((Field) sy5VarD.b()).getModifiers()));
                        yx5Var.x = ta3VarR1;
                        ta3VarR1.n1(null, null, null, null);
                        t58 t58Var = (t58) fk6Var.A;
                        Type genericType = field.getGenericType();
                        genericType.getClass();
                        boolean z2 = genericType instanceof Class;
                        if (z2) {
                            Class cls = (Class) genericType;
                            if (cls.isPrimitive()) {
                                xy5Var = new xy5(cls);
                            } else {
                                if (!(genericType instanceof GenericArrayType) || (z2 && ((Class) genericType).isArray())) {
                                    gy5Var = new gy5(genericType);
                                } else {
                                    gy5Var = genericType instanceof WildcardType ? new cz5((WildcardType) genericType) : new oy5(genericType);
                                }
                                xy5Var = gy5Var;
                            }
                        } else {
                            if (genericType instanceof GenericArrayType) {
                                gy5Var = new gy5(genericType);
                            } else {
                                gy5Var = new gy5(genericType);
                            }
                            xy5Var = gy5Var;
                        }
                        vn3 vn3VarU = t58Var.U(xy5Var, ak4.x(mi7.y, false, null, 7));
                        if ((gn3.G(vn3VarU) || gn3.H(vn3VarU)) && Modifier.isFinal(((Field) sy5VarD.b()).getModifiers())) {
                            Modifier.isStatic(((Field) sy5VarD.b()).getModifiers());
                        }
                        td5 td5Var = (td5) yx5Var.x;
                        so3 so3VarP = rp3Var.p();
                        dr1 dr1Var = dr1.x;
                        td5Var.q1(vn3VarU, dr1Var, so3VarP, null, dr1Var);
                        f51 f51VarQ2 = rp3Var.q();
                        if ((f51VarQ2 instanceof if4 ? (if4) f51VarQ2 : null) != null) {
                            d57 d57Var = ua3Var.x;
                            td5 td5Var2 = (td5) yx5Var.x;
                            ((uo4) d57Var).getClass();
                            td5Var2.getClass();
                            yx5Var.x = td5Var2;
                        }
                        Object obj2 = yx5Var.x;
                        ds7 ds7Var = (ds7) obj2;
                        vn3 type = ((td5) obj2).getType();
                        if (ds7Var == null) {
                            ye1.a(65);
                            throw null;
                        }
                        if (type == null) {
                            ye1.a(66);
                            throw null;
                        }
                        int i2 = ye1.a;
                        if (!ds7Var.T() && !a51.n(type)) {
                            if (oi7.b(type)) {
                                ((td5) yx5Var.x).o1(null, new s4(rp3Var, sy5VarD, yx5Var, 4));
                            } else {
                                gn3 gn3VarE = af1.e(ds7Var);
                                if (gn3.G(type)) {
                                    ((td5) yx5Var.x).o1(null, new s4(rp3Var, sy5VarD, yx5Var, 4));
                                } else {
                                    ko4 ko4Var = xn3.a;
                                    if (ko4Var.a(gn3VarE.v(), type) || ko4Var.a(gn3VarE.k("Number").Z(), type) || ko4Var.a(gn3VarE.e(), type) || cn7.a(type)) {
                                        ((td5) yx5Var.x).o1(null, new s4(rp3Var, sy5VarD, yx5Var, 4));
                                    }
                                }
                            }
                        }
                        o71 o71Var = ua3Var.g;
                        rd5 rd5Var = (rd5) yx5Var.x;
                        o71Var.getClass();
                        if (rd5Var != null) {
                            return (rd5) yx5Var.x;
                        }
                        Object[] objArr = new Object[3];
                        switch (6) {
                            case 1:
                                objArr[0] = "member";
                                break;
                            case 2:
                            case 4:
                            case 6:
                            case 8:
                                objArr[0] = "descriptor";
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                objArr[0] = "element";
                                break;
                            case 5:
                                objArr[0] = "field";
                                break;
                            case 7:
                                objArr[0] = "javaClass";
                                break;
                            default:
                                objArr[0] = "fqName";
                                break;
                        }
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
                        switch (6) {
                            case 1:
                            case 2:
                                objArr[2] = "recordMethod";
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                            case 4:
                                objArr[2] = "recordConstructor";
                                break;
                            case 5:
                            case 6:
                                objArr[2] = "recordField";
                                break;
                            case 7:
                            case 8:
                                objArr[2] = "recordClass";
                                break;
                            default:
                                objArr[2] = "getClassResolvedFromSource";
                                break;
                        }
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
                    }
                }
                return null;
            case 2:
                vi4 vi4Var3 = (vi4) obj;
                vi4Var3.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) rp3Var.f.invoke(vi4Var3));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : linkedHashSet) {
                    String strL = zj4.l((wp6) obj3, 2);
                    Object arrayList2 = linkedHashMap.get(strL);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strL, arrayList2);
                    }
                    ((List) arrayList2).add(obj3);
                }
                for (List list : linkedHashMap.values()) {
                    if (list.size() != 1) {
                        Collection collectionM = ml6.M(list, di3.C);
                        linkedHashSet.removeAll(list);
                        linkedHashSet.addAll(collectionM);
                    }
                }
                rp3Var.m(linkedHashSet, vi4Var3);
                fk6 fk6Var2 = rp3Var.b;
                return gl0.b1(((ua3) fk6Var2.x).r.t(fk6Var2, linkedHashSet));
            default:
                vi4 vi4Var4 = (vi4) obj;
                vi4Var4.getClass();
                ArrayList arrayList3 = new ArrayList();
                Object objInvoke = rp3Var.g.invoke(vi4Var4);
                if (objInvoke != null) {
                    arrayList3.add(objInvoke);
                }
                rp3Var.n(vi4Var4, arrayList3);
                f51 f51VarQ3 = rp3Var.q();
                int i3 = ye1.a;
                if (ye1.m(f51VarQ3, wh0.B)) {
                    return gl0.b1(arrayList3);
                }
                fk6 fk6Var3 = rp3Var.b;
                return gl0.b1(((ua3) fk6Var3.x).r.t(fk6Var3, arrayList3));
        }
    }
}
