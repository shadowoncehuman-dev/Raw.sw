package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gs3 extends AbstractSet {
    public final /* synthetic */ int x;
    public final /* synthetic */ is3 y;

    public /* synthetic */ gs3(is3 is3Var, int i) {
        this.x = i;
        this.y = is3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.x;
        is3 is3Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                is3Var.clear();
                break;
            default:
                is3Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        hs3 hs3VarA;
        int i = this.x;
        is3 is3Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                hs3 hs3Var = null;
                if (key != null) {
                    try {
                        hs3VarA = is3Var.a(key, false);
                    } catch (ClassCastException unused) {
                        hs3VarA = null;
                    }
                    break;
                } else {
                    hs3VarA = null;
                }
                if (hs3VarA != null && Objects.equals(hs3VarA.E, entry.getValue())) {
                    hs3Var = hs3VarA;
                }
                return hs3Var != null;
            default:
                return is3Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.x;
        is3 is3Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new fs3(is3Var, 0);
            default:
                return new fs3(is3Var, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        hs3 hs3VarA;
        int i = this.x;
        hs3 hs3VarA2 = null;
        is3 is3Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                if (key != null) {
                    try {
                        hs3VarA = is3Var.a(key, false);
                    } catch (ClassCastException unused) {
                        hs3VarA = null;
                    }
                    break;
                } else {
                    hs3VarA = null;
                }
                if (hs3VarA != null && Objects.equals(hs3VarA.E, entry.getValue())) {
                    hs3VarA2 = hs3VarA;
                }
                if (hs3VarA2 == null) {
                    return false;
                }
                is3Var.c(hs3VarA2, true);
                return true;
            default:
                if (obj != null) {
                    try {
                        hs3VarA2 = is3Var.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (hs3VarA2 != null) {
                    is3Var.c(hs3VarA2, true);
                }
                return hs3VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.x;
        is3 is3Var = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return is3Var.A;
    }
}
