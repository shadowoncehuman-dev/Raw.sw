package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class q95 {
    public static final lb3 a = new lb3(yq4.y, false);
    public static final lb3 b;
    public static final lb3 c;
    public static final LinkedHashMap d;

    static {
        yq4 yq4Var = yq4.z;
        b = new lb3(yq4Var, false);
        c = new lb3(yq4Var, true);
        String strConcat = "java/lang/".concat("Object");
        String strConcat2 = "java/util/function/".concat("Predicate");
        String strConcat3 = "java/util/function/".concat("Function");
        String strConcat4 = "java/util/function/".concat("Consumer");
        String strConcat5 = "java/util/function/".concat("BiFunction");
        String strConcat6 = "java/util/function/".concat("BiConsumer");
        String strConcat7 = "java/util/function/".concat("UnaryOperator");
        String strConcat8 = "java/util/".concat("stream/Stream");
        String strConcat9 = "java/util/".concat("Optional");
        bi0 bi0Var = new bi0(1);
        new d68(bi0Var, "java/util/".concat("Iterator"), 28, false).s("forEachRemaining", null, new n95(strConcat4, 0));
        new d68(bi0Var, "java/lang/".concat("Iterable"), 28, false).s("spliterator", null, new c72(16));
        d68 d68Var = new d68(bi0Var, "java/util/".concat("Collection"), 28, false);
        d68Var.s("removeIf", null, new n95(strConcat2, 17));
        d68Var.s("stream", null, new n95(strConcat8, 26));
        d68Var.s("parallelStream", null, new p95(strConcat8, 1));
        d68 d68Var2 = new d68(bi0Var, "java/util/".concat("List"), 28, false);
        d68Var2.s("replaceAll", null, new p95(strConcat7, 2));
        d68Var2.s("addFirst", "2.1", new p95(strConcat, 3));
        d68Var2.s("addLast", "2.1", new p95(strConcat, 4));
        d68Var2.s("removeFirst", "2.1", new p95(strConcat, 5));
        d68Var2.s("removeLast", "2.1", new p95(strConcat, 6));
        d68 d68Var3 = new d68(bi0Var, "java/util/".concat("LinkedList"), 28, false);
        d68Var3.s("addFirst", "2.1", new n95(strConcat, 1));
        d68Var3.s("addLast", "2.1", new n95(strConcat, 2));
        d68Var3.s("removeFirst", "2.1", new n95(strConcat, 3));
        d68Var3.s("removeLast", "2.1", new n95(strConcat, 4));
        d68 d68Var4 = new d68(bi0Var, "java/util/".concat("LinkedHashSet"), 28, false);
        d68Var4.s("addFirst", "2.2", new n95(strConcat, 5));
        d68Var4.s("addLast", "2.2", new n95(strConcat, 6));
        d68Var4.s("removeFirst", "2.2", new n95(strConcat, 7));
        d68Var4.s("removeLast", "2.2", new n95(strConcat, 8));
        d68Var4.s("getFirst", "2.2", new n95(strConcat, 9));
        d68Var4.s("getLast", "2.2", new n95(strConcat, 10));
        d68 d68Var5 = new d68(bi0Var, "java/util/".concat("Map"), 28, false);
        d68Var5.s("forEach", null, new n95(strConcat6, 11));
        d68Var5.s("putIfAbsent", null, new n95(strConcat, 12));
        d68Var5.s("replace", null, new n95(strConcat, 13));
        d68Var5.s("replace", null, new n95(strConcat, 14));
        d68Var5.s("replaceAll", null, new n95(strConcat5, 15));
        d68Var5.s("compute", null, new o95(strConcat, 0, strConcat5));
        d68Var5.s("computeIfAbsent", null, new o95(strConcat, 1, strConcat3));
        d68Var5.s("computeIfPresent", null, new o95(strConcat, 2, strConcat5));
        d68Var5.s("merge", null, new o95(strConcat, 3, strConcat5));
        d68 d68Var6 = new d68(bi0Var, "java/util/".concat("LinkedHashMap"), 28, false);
        d68Var6.s("putFirst", "2.2", new n95(strConcat, 16));
        d68Var6.s("putLast", "2.2", new n95(strConcat, 18));
        d68 d68Var7 = new d68(bi0Var, strConcat9, 28, false);
        d68Var7.s("empty", null, new n95(strConcat9, 19));
        d68Var7.s("of", null, new o95(strConcat, 4, strConcat9));
        d68Var7.s("ofNullable", null, new o95(strConcat, 5, strConcat9));
        d68Var7.s("get", null, new n95(strConcat, 20));
        d68Var7.s("ifPresent", null, new n95(strConcat4, 21));
        new d68(bi0Var, "java/lang/".concat("ref/Reference"), 28, false).s("get", null, new n95(strConcat, 22));
        new d68(bi0Var, strConcat2, 28, false).s("test", null, new n95(strConcat, 23));
        new d68(bi0Var, "java/util/function/".concat("BiPredicate"), 28, false).s("test", null, new n95(strConcat, 24));
        new d68(bi0Var, strConcat4, 28, false).s("accept", null, new n95(strConcat, 25));
        new d68(bi0Var, strConcat6, 28, false).s("accept", null, new n95(strConcat, 27));
        new d68(bi0Var, strConcat3, 28, false).s("apply", null, new n95(strConcat, 28));
        new d68(bi0Var, strConcat5, 28, false).s("apply", null, new n95(strConcat, 29));
        new d68(bi0Var, "java/util/function/".concat("Supplier"), 28, false).s("get", null, new p95(strConcat, 0));
        d = bi0Var.a;
    }
}
