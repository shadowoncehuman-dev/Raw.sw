package defpackage;

import expo.modules.screenorientation.enums.OrientationAttr;
import expo.modules.screenorientation.enums.OrientationLock;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class py4 {
    public static OrientationLock a(int i) {
        OrientationAttr.Companion.getClass();
        try {
            for (OrientationAttr orientationAttr : OrientationAttr.values()) {
                if (orientationAttr.getValue() == i) {
                    return orientationAttr.toOrientationLock$expo_screen_orientation_release();
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (NoSuchElementException unused) {
            throw new a83(bv0.g("Platform orientation ", i, " is not a valid Android orientation attr"));
        }
    }

    public static boolean b(int i) {
        for (OrientationLock orientationLock : OrientationLock.values()) {
            if (orientationLock.getValue() == i) {
                if (i == OrientationLock.Other.getValue() || i == OrientationLock.Unknown.getValue()) {
                    break;
                }
                return true;
            }
        }
        return false;
    }
}
