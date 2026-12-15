package defpackage;

import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class gl0 extends ml0 {
    public static Object A0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return B0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        a66.k("Collection is empty.");
        return null;
    }

    public static Object B0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        a66.k("List is empty.");
        return null;
    }

    public static Object C0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object D0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object E0(int i, List list) {
        list.getClass();
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static final void F0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) throws IOException {
        iterable.getClass();
        appendable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        appendable.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                appendable.append(charSequence);
            }
            vv.c(appendable, obj, function1);
        }
        appendable.append(charSequence3);
    }

    public static /* synthetic */ void G0(Iterable iterable, StringBuilder sb, String str, String str2, String str3, Function1 function1, int i) throws IOException {
        if ((i & 2) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 4) != 0 ? "" : str2;
        String str6 = (i & 8) != 0 ? "" : str3;
        if ((i & 64) != 0) {
            function1 = null;
        }
        F0(iterable, sb, str4, str5, str6, "...", function1);
    }

    public static String H0(Iterable iterable, String str, String str2, String str3, Function1 function1, int i) throws IOException {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            function1 = null;
        }
        iterable.getClass();
        StringBuilder sb = new StringBuilder();
        F0(iterable, sb, str4, str5, str6, "...", function1);
        return sb.toString();
    }

    public static Object I0(Collection collection) {
        if (collection instanceof List) {
            return J0((List) collection);
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            a66.k("Collection is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object J0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        a66.k("List is empty.");
        return null;
    }

    public static Object K0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static ArrayList L0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return N0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        ml0.n0(arrayList, iterable);
        ml0.n0(arrayList, iterable2);
        return arrayList;
    }

    public static ArrayList M0(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return O0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        ml0.n0(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList N0(Collection collection, Iterable iterable) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            ml0.n0(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList O0(Collection collection, Object obj) {
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List P0(List list) {
        list.getClass();
        if (list.size() <= 1) {
            return b1(list);
        }
        List listD1 = d1(list);
        Collections.reverse(listD1);
        return listD1;
    }

    public static Object Q0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return R0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            a66.k("Collection is empty.");
            return null;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        p70.s("Collection has more than one element.");
        return null;
    }

    public static Object R0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            a66.k("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        p70.s("List has more than one element.");
        return null;
    }

    public static Object S0(Collection collection) {
        collection.getClass();
        if (collection instanceof List) {
            List list = (List) collection;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object T0(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List U0(List list, l63 l63Var) {
        list.getClass();
        l63Var.getClass();
        return l63Var.isEmpty() ? dr1.x : b1(list.subList(((j63) l63Var).x, ((j63) l63Var).y + 1));
    }

    public static List V0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listD1 = d1(iterable);
            if (((ArrayList) listD1).size() > 1) {
                Collections.sort(listD1);
            }
            return listD1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return b1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static List W0(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listD1 = d1(iterable);
            ll0.l0(comparator, listD1);
            return listD1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return b1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static List X0(int i, List list) {
        list.getClass();
        if (i < 0) {
            p70.q(bv0.g("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return dr1.x;
        }
        if (i >= list.size()) {
            return b1(list);
        }
        if (i == 1) {
            return hl0.S(A0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return hl0.W(arrayList);
    }

    public static byte[] Y0(List list) {
        byte[] bArr = new byte[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr[i] = ((Number) it.next()).byteValue();
            i++;
        }
        return bArr;
    }

    public static void Z0(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static int[] a1(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List b1(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return hl0.W(d1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return dr1.x;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return hl0.S(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static ArrayList c1(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    public static final List d1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        Z0(iterable, arrayList);
        return arrayList;
    }

    public static Set e1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Z0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set f1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return ml6.O(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(y14.Q(collection.size()));
                Z0(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Z0(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : ml6.O(linkedHashSet2.iterator().next());
            }
        }
        return ir1.x;
    }

    public static bl g1(List list) {
        list.getClass();
        return new bl(4, new jd(11, list));
    }

    public static ArrayList h1(List list, List list2) {
        list.getClass();
        list2.getClass();
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(il0.j0(list, 10), il0.j0(list2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static final int r0(int i, List list) {
        if (i >= 0 && i <= list.size() - 1) {
            return (list.size() - 1) - i;
        }
        StringBuilder sbL = d37.l("Element index ", i, " must be in range [");
        sbL.append(new l63(0, list.size() - 1, 1));
        sbL.append("].");
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static final int s0(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbL = d37.l("Position index ", i, " must be in range [");
        sbL.append(new l63(0, list.size(), 1));
        sbL.append("].");
        throw new IndexOutOfBoundsException(sbL.toString());
    }

    public static t56 t0(List list) {
        list.getClass();
        return new t56(list);
    }

    public static cl u0(Iterable iterable) {
        iterable.getClass();
        return new cl(1, iterable);
    }

    public static double v0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double dFloatValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i++;
            if (i < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i);
    }

    public static boolean w0(Iterable iterable, Object obj) {
        int iIndexOf;
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i = 0;
            for (Object obj2 : iterable) {
                if (i < 0) {
                    hl0.c0();
                    throw null;
                }
                if (t73.d(obj, obj2)) {
                    iIndexOf = i;
                } else {
                    i++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static List x0(int i, List list) {
        if (i < 0) {
            p70.q(bv0.g("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return b1(list);
        }
        int size = list.size() - i;
        if (size <= 0) {
            return dr1.x;
        }
        if (size == 1) {
            return hl0.S(I0(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i < size2) {
                arrayList.add(list.get(i));
                i++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static List y0(List list) {
        list.getClass();
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return X0(size, list);
    }

    public static Object z0(Iterable iterable, int i) {
        iterable.getClass();
        boolean z = iterable instanceof List;
        if (z) {
            return ((List) iterable).get(i);
        }
        nl0 nl0Var = new nl0(i);
        if (z) {
            List list = (List) iterable;
            if (i >= 0 && i < list.size()) {
                return list.get(i);
            }
            nl0Var.invoke(Integer.valueOf(i));
            throw null;
        }
        if (i < 0) {
            nl0Var.invoke(Integer.valueOf(i));
            throw null;
        }
        int i2 = 0;
        for (Object obj : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return obj;
            }
            i2 = i3;
        }
        nl0Var.invoke(Integer.valueOf(i));
        throw null;
    }
}
