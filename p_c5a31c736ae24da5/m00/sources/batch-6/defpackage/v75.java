package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class v75 implements gu1 {
    public final /* synthetic */ x75 a;

    public /* synthetic */ v75(x75 x75Var) {
        this.a = x75Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x004f */
    /* JADX WARN: Code duplicated, block: B:30:0x0056 */
    /* JADX WARN: Code duplicated, block: B:32:0x005c */
    /* JADX WARN: Code duplicated, block: B:34:0x006a */
    /* JADX WARN: Code duplicated, block: B:37:0x0076 */
    /* JADX WARN: Code duplicated, block: B:39:0x0080 */
    /* JADX WARN: Code duplicated, block: B:42:0x0083 */
    /* JADX WARN: Code duplicated, block: B:44:0x0087 */
    /* JADX WARN: Code duplicated, block: B:49:0x0080 */
    /* JADX WARN: Code duplicated, block: B:50:? */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean a(int i, String str) {
        w75 w75Var;
        Object obj;
        Iterator it;
        str.getClass();
        x75 x75Var = this.a;
        String str2 = x75Var.b;
        if (str2 == null) {
            t73.J("_eventName");
            throw null;
        }
        if (str.equals(str2)) {
            switch (str.hashCode()) {
                case -1304584214:
                    if (str.equals("topPointerDown")) {
                        w75Var = x75Var.e;
                        if (w75Var != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        obj = w75Var.f.get(Integer.valueOf(w75Var.b));
                        if (obj != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            if (((cd7) it.next()).a == i) {
                                return true;
                            }
                        }
                    } else if (x75Var.getViewTag() == i) {
                        return true;
                    }
                    break;
                case -1304316135:
                    if (str.equals("topPointerMove")) {
                        w75Var = x75Var.e;
                        if (w75Var != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        obj = w75Var.f.get(Integer.valueOf(w75Var.b));
                        if (obj != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            if (((cd7) it.next()).a == i) {
                                return true;
                            }
                        }
                    } else if (x75Var.getViewTag() == i) {
                        return true;
                    }
                    break;
                case -1304250340:
                    if (str.equals("topPointerOver")) {
                        w75Var = x75Var.e;
                        if (w75Var != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        obj = w75Var.f.get(Integer.valueOf(w75Var.b));
                        if (obj != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            if (((cd7) it.next()).a == i) {
                                return true;
                            }
                        }
                    } else if (x75Var.getViewTag() == i) {
                        return true;
                    }
                    break;
                case -1065042973:
                    if (str.equals("topPointerUp")) {
                        w75Var = x75Var.e;
                        if (w75Var != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        obj = w75Var.f.get(Integer.valueOf(w75Var.b));
                        if (obj != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            if (((cd7) it.next()).a == i) {
                                return true;
                            }
                        }
                    } else if (x75Var.getViewTag() == i) {
                        return true;
                    }
                    break;
                case 383186882:
                    if (str.equals("topPointerCancel")) {
                        w75Var = x75Var.e;
                        if (w75Var != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        obj = w75Var.f.get(Integer.valueOf(w75Var.b));
                        if (obj != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            if (((cd7) it.next()).a == i) {
                                return true;
                            }
                        }
                    } else if (x75Var.getViewTag() == i) {
                        return true;
                    }
                    break;
                case 1343400710:
                    if (str.equals("topPointerOut")) {
                        w75Var = x75Var.e;
                        if (w75Var != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        obj = w75Var.f.get(Integer.valueOf(w75Var.b));
                        if (obj != null) {
                            a66.m("Required value was null.");
                            return false;
                        }
                        it = ((List) obj).iterator();
                        while (it.hasNext()) {
                            if (((cd7) it.next()).a == i) {
                                return true;
                            }
                        }
                    } else if (x75Var.getViewTag() == i) {
                        return true;
                    }
                    break;
                default:
                    if (x75Var.getViewTag() == i) {
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
