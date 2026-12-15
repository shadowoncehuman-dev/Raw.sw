package defpackage;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class w2 implements id3, d61, ho0 {
    public final ArrayList a = new ArrayList();
    public boolean b;
    public final sc3 c;
    public final String d;
    public final bd3 e;

    public w2(sc3 sc3Var, String str) {
        this.c = sc3Var;
        this.d = str;
        this.e = sc3Var.a;
    }

    public final float A() {
        return J(S());
    }

    public final long B(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return M(Q(pj6Var, i));
    }

    public final double C() {
        return I(S());
    }

    public abstract md3 D(String str);

    public final md3 E() {
        md3 md3VarD;
        String str = (String) gl0.K0(this.a);
        return (str == null || (md3VarD = D(str)) == null) ? R() : md3VarD;
    }

    public final boolean F(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (md3VarD instanceof me3) {
            me3 me3Var = (me3) md3VarD;
            try {
                x43 x43Var = od3.a;
                Boolean boolB = e17.b(me3Var.a());
                if (boolB != null) {
                    return boolB.booleanValue();
                }
                V(me3Var, "boolean", str);
                throw null;
            } catch (IllegalArgumentException unused) {
                V(me3Var, "boolean", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        jz5 jz5Var = iz5.a;
        sb.append(jz5Var.b(me3.class).j());
        sb.append(", but had ");
        sb.append(jz5Var.b(md3VarD.getClass()).j());
        sb.append(" as the serialized body of boolean at element: ");
        sb.append(U(str));
        throw pb6.c(-1, md3VarD.toString(), sb.toString());
    }

    public final byte G(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (!(md3VarD instanceof me3)) {
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(me3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarD.getClass()).j());
            sb.append(" as the serialized body of byte at element: ");
            sb.append(U(str));
            throw pb6.c(-1, md3VarD.toString(), sb.toString());
        }
        me3 me3Var = (me3) md3VarD;
        try {
            long jG = od3.g(me3Var);
            Byte bValueOf = (-128 > jG || jG > 127) ? null : Byte.valueOf((byte) jG);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            V(me3Var, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            V(me3Var, "byte", str);
            throw null;
        }
    }

    public final char H(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (!(md3VarD instanceof me3)) {
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(me3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarD.getClass()).j());
            sb.append(" as the serialized body of char at element: ");
            sb.append(U(str));
            throw pb6.c(-1, md3VarD.toString(), sb.toString());
        }
        me3 me3Var = (me3) md3VarD;
        try {
            String strA = me3Var.a();
            strA.getClass();
            int length = strA.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strA.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            V(me3Var, "char", str);
            throw null;
        }
    }

    public final double I(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (!(md3VarD instanceof me3)) {
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(me3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarD.getClass()).j());
            sb.append(" as the serialized body of double at element: ");
            sb.append(U(str));
            throw pb6.c(-1, md3VarD.toString(), sb.toString());
        }
        me3 me3Var = (me3) md3VarD;
        try {
            x43 x43Var = od3.a;
            double d = Double.parseDouble(me3Var.a());
            bd3 bd3Var = this.c.a;
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            Double dValueOf = Double.valueOf(d);
            String string = E().toString();
            string.getClass();
            throw pb6.d(-1, pb6.V(dValueOf, str, string));
        } catch (IllegalArgumentException unused) {
            V(me3Var, "double", str);
            throw null;
        }
    }

    public final float J(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (!(md3VarD instanceof me3)) {
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(me3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarD.getClass()).j());
            sb.append(" as the serialized body of float at element: ");
            sb.append(U(str));
            throw pb6.c(-1, md3VarD.toString(), sb.toString());
        }
        me3 me3Var = (me3) md3VarD;
        try {
            x43 x43Var = od3.a;
            float f = Float.parseFloat(me3Var.a());
            bd3 bd3Var = this.c.a;
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            Float fValueOf = Float.valueOf(f);
            String string = E().toString();
            string.getClass();
            throw pb6.d(-1, pb6.V(fValueOf, str, string));
        } catch (IllegalArgumentException unused) {
            V(me3Var, "float", str);
            throw null;
        }
    }

    public final d61 K(Object obj, pj6 pj6Var) {
        String str = (String) obj;
        str.getClass();
        pj6Var.getClass();
        if (!z07.a(pj6Var)) {
            this.a.add(str);
            return this;
        }
        md3 md3VarD = D(str);
        String strA = pj6Var.a();
        if (md3VarD instanceof me3) {
            String strA2 = ((me3) md3VarD).a();
            sc3 sc3Var = this.c;
            sc3Var.getClass();
            strA2.getClass();
            return new jd3(new wd7(strA2), sc3Var);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        jz5 jz5Var = iz5.a;
        sb.append(jz5Var.b(me3.class).j());
        sb.append(", but had ");
        sb.append(jz5Var.b(md3VarD.getClass()).j());
        sb.append(" as the serialized body of ");
        sb.append(strA);
        sb.append(" at element: ");
        sb.append(U(str));
        throw pb6.c(-1, md3VarD.toString(), sb.toString());
    }

    public final int L(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (!(md3VarD instanceof me3)) {
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(me3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarD.getClass()).j());
            sb.append(" as the serialized body of int at element: ");
            sb.append(U(str));
            throw pb6.c(-1, md3VarD.toString(), sb.toString());
        }
        me3 me3Var = (me3) md3VarD;
        try {
            long jG = od3.g(me3Var);
            Integer numValueOf = (-2147483648L > jG || jG > 2147483647L) ? null : Integer.valueOf((int) jG);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            V(me3Var, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            V(me3Var, "int", str);
            throw null;
        }
    }

    public final long M(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (md3VarD instanceof me3) {
            me3 me3Var = (me3) md3VarD;
            try {
                return od3.g(me3Var);
            } catch (IllegalArgumentException unused) {
                V(me3Var, "long", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        jz5 jz5Var = iz5.a;
        sb.append(jz5Var.b(me3.class).j());
        sb.append(", but had ");
        sb.append(jz5Var.b(md3VarD.getClass()).j());
        sb.append(" as the serialized body of long at element: ");
        sb.append(U(str));
        throw pb6.c(-1, md3VarD.toString(), sb.toString());
    }

    public final short N(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (!(md3VarD instanceof me3)) {
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(me3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarD.getClass()).j());
            sb.append(" as the serialized body of short at element: ");
            sb.append(U(str));
            throw pb6.c(-1, md3VarD.toString(), sb.toString());
        }
        me3 me3Var = (me3) md3VarD;
        try {
            long jG = od3.g(me3Var);
            Short shValueOf = (-32768 > jG || jG > 32767) ? null : Short.valueOf((short) jG);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            V(me3Var, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            V(me3Var, "short", str);
            throw null;
        }
    }

    public final String O(Object obj) {
        String str = (String) obj;
        str.getClass();
        md3 md3VarD = D(str);
        if (!(md3VarD instanceof me3)) {
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(me3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarD.getClass()).j());
            sb.append(" as the serialized body of string at element: ");
            sb.append(U(str));
            throw pb6.c(-1, md3VarD.toString(), sb.toString());
        }
        me3 me3Var = (me3) md3VarD;
        if (!(me3Var instanceof zd3)) {
            StringBuilder sbN = bv0.n("Expected string value for a non-null key '", str, "', got null literal instead at element: ");
            sbN.append(U(str));
            throw pb6.c(-1, E().toString(), sbN.toString());
        }
        zd3 zd3Var = (zd3) me3Var;
        if (zd3Var.x) {
            return zd3Var.z;
        }
        bd3 bd3Var = this.c.a;
        StringBuilder sbN2 = bv0.n("String literal for key '", str, "' should be quoted at element: ");
        sbN2.append(U(str));
        sbN2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw pb6.c(-1, E().toString(), sbN2.toString());
    }

    public String P(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return pj6Var.e(i);
    }

    public final String Q(pj6 pj6Var, int i) {
        pj6Var.getClass();
        String strP = P(pj6Var, i);
        strP.getClass();
        return strP;
    }

    public abstract md3 R();

    public final Object S() {
        ArrayList arrayList = this.a;
        Object objRemove = arrayList.remove(hl0.K(arrayList));
        this.b = true;
        return objRemove;
    }

    public final String T() {
        ArrayList arrayList = this.a;
        return arrayList.isEmpty() ? "$" : gl0.H0(arrayList, ".", "$.", null, null, 60);
    }

    public final String U(String str) {
        str.getClass();
        return T() + '.' + str;
    }

    public final void V(me3 me3Var, String str, String str2) {
        throw pb6.c(-1, E().toString(), "Failed to parse literal '" + me3Var + "' as " + (u17.h0(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + U(str2));
    }

    public void a(pj6 pj6Var) {
        pj6Var.getClass();
    }

    public ho0 b(pj6 pj6Var) {
        pj6Var.getClass();
        md3 md3VarE = E();
        a51 a51VarK = pj6Var.k();
        boolean zD = t73.d(a51VarK, w17.s);
        sc3 sc3Var = this.c;
        if (zD || (a51VarK instanceof b85)) {
            String strA = pj6Var.a();
            if (md3VarE instanceof vc3) {
                return new ve3(sc3Var, (vc3) md3VarE);
            }
            StringBuilder sb = new StringBuilder("Expected ");
            jz5 jz5Var = iz5.a;
            sb.append(jz5Var.b(vc3.class).j());
            sb.append(", but had ");
            sb.append(jz5Var.b(md3VarE.getClass()).j());
            sb.append(" as the serialized body of ");
            sb.append(strA);
            sb.append(" at element: ");
            sb.append(T());
            throw pb6.c(-1, md3VarE.toString(), sb.toString());
        }
        if (!t73.d(a51VarK, w17.t)) {
            String strA2 = pj6Var.a();
            if (md3VarE instanceof ge3) {
                return new ue3(sc3Var, (ge3) md3VarE, this.d, 8);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            jz5 jz5Var2 = iz5.a;
            sb2.append(jz5Var2.b(ge3.class).j());
            sb2.append(", but had ");
            sb2.append(jz5Var2.b(md3VarE.getClass()).j());
            sb2.append(" as the serialized body of ");
            sb2.append(strA2);
            sb2.append(" at element: ");
            sb2.append(T());
            throw pb6.c(-1, md3VarE.toString(), sb2.toString());
        }
        pj6 pj6VarE = f66.e(pj6Var.g(0), sc3Var.b);
        a51 a51VarK2 = pj6VarE.k();
        if (!(a51VarK2 instanceof ab5) && !t73.d(a51VarK2, vj6.s)) {
            throw pb6.b(pj6VarE);
        }
        String strA3 = pj6Var.a();
        if (md3VarE instanceof ge3) {
            return new we3(sc3Var, (ge3) md3VarE);
        }
        StringBuilder sb3 = new StringBuilder("Expected ");
        jz5 jz5Var3 = iz5.a;
        sb3.append(jz5Var3.b(ge3.class).j());
        sb3.append(", but had ");
        sb3.append(jz5Var3.b(md3VarE.getClass()).j());
        sb3.append(" as the serialized body of ");
        sb3.append(strA3);
        sb3.append(" at element: ");
        sb3.append(T());
        throw pb6.c(-1, md3VarE.toString(), sb3.toString());
    }

    public final sc3 c() {
        return this.c;
    }

    public final Object d(ek3 ek3Var) {
        ek3Var.getClass();
        if (!(ek3Var instanceof tg6)) {
            return ek3Var.c(this);
        }
        bd3 bd3Var = this.c.a;
        dr0.q(ek3Var);
        throw null;
    }

    public final d61 e(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return K(Q(ya5Var, i), ya5Var.g(i));
    }

    public final boolean f() {
        return F(S());
    }

    public final char g() {
        return H(S());
    }

    public final char i(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return H(Q(ya5Var, i));
    }

    public final float j(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return J(Q(ya5Var, i));
    }

    public final md3 k() {
        return E();
    }

    public final byte l(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return G(Q(ya5Var, i));
    }

    public final String m(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return O(Q(pj6Var, i));
    }

    public final int n() {
        return L(S());
    }

    public final short o(ya5 ya5Var, int i) {
        ya5Var.getClass();
        return N(Q(ya5Var, i));
    }

    public final d61 p(pj6 pj6Var) {
        pj6Var.getClass();
        if (gl0.K0(this.a) != null) {
            return K(S(), pj6Var);
        }
        return new oe3(this.c, R(), this.d).p(pj6Var);
    }

    public final Object q(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        this.a.add(Q(pj6Var, i));
        Object objD = d(ek3Var);
        if (!this.b) {
            S();
        }
        this.b = false;
        return objD;
    }

    public final int r(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return L(Q(pj6Var, i));
    }

    public final String s() {
        return O(S());
    }

    public final long t() {
        return M(S());
    }

    public boolean u() {
        return !(E() instanceof ce3);
    }

    public final Object v(pj6 pj6Var, int i, ek3 ek3Var, Object obj) {
        pj6Var.getClass();
        ek3Var.getClass();
        this.a.add(Q(pj6Var, i));
        Object objD = (ek3Var.d().isNullable() || u()) ? d(ek3Var) : null;
        if (!this.b) {
            S();
        }
        this.b = false;
        return objD;
    }

    public final boolean w(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return F(Q(pj6Var, i));
    }

    public final byte x() {
        return G(S());
    }

    public final double y(pj6 pj6Var, int i) {
        pj6Var.getClass();
        return I(Q(pj6Var, i));
    }

    public final short z() {
        return N(S());
    }
}
