package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e93 implements Iterator {
    public static final e93 x;
    public static final /* synthetic */ e93[] y;

    static {
        e93 e93Var = new e93("INSTANCE", 0);
        x = e93Var;
        y = new e93[]{e93Var};
    }

    public static e93 valueOf(String str) {
        return (e93) Enum.valueOf(e93.class, str);
    }

    public static e93[] values() {
        return (e93[]) y.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        t78.r("no calls to next() since the last call to remove()", false);
    }
}
