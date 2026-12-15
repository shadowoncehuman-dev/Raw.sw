package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uo6 {
    public final List a;

    public uo6(List list) {
        this.a = gl0.b1(list);
        if (list.isEmpty()) {
            p70.s("[RNScreens] At least one detent must be provided.");
            throw null;
        }
        if (list.size() > 3) {
            p70.s("[RNScreens] Maximum of 3 detents supported.");
            throw null;
        }
        if (list.size() == 1) {
            double dDoubleValue = ((Number) list.get(0)).doubleValue();
            if ((0.0d > dDoubleValue || dDoubleValue > 1.0d) && dDoubleValue != -1.0d) {
                a66.g("[RNScreens] Detent value must be within 0.0 and 1.0, or SHEET_FIT_TO_CONTENTS should be defined, got ", dDoubleValue);
                throw null;
            }
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            double dDoubleValue2 = ((Number) it.next()).doubleValue();
            if (0.0d > dDoubleValue2 || dDoubleValue2 > 1.0d) {
                a66.g("[RNScreens] Detent values must be within 0.0 and 1.0, got ", dDoubleValue2);
                throw null;
            }
        }
        if (list.equals(gl0.V0(list))) {
            return;
        }
        p70.s("[RNScreens] Detents must be sorted in ascending order.");
        throw null;
    }

    public static int d(fe6 fe6Var) {
        se6 contentWrapper = fe6Var.getContentWrapper();
        if (contentWrapper == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(contentWrapper.getHeight());
        if (!contentWrapper.isLaidOut() && contentWrapper.getHeight() <= 0 && contentWrapper.getWidth() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final int a(int i, int i2, boolean z) {
        List list = this.a;
        if (list.size() < 3) {
            a66.m("[RNScreens] At least 3 detents required for expandedOffsetFromTop.");
            return 0;
        }
        int iDoubleValue = (int) ((1.0d - ((Number) list.get(2)).doubleValue()) * ((double) i));
        if (z) {
            i2 = 0;
        }
        return iDoubleValue + i2;
    }

    public final int b(int i, int i2) {
        double dDoubleValue = ((Number) this.a.get(i)).doubleValue();
        if (dDoubleValue != -1.0d) {
            return (int) (dDoubleValue * ((double) i2));
        }
        p70.s("[RNScreens] FIT_TO_CONTENTS is not supported by heightAt.");
        return 0;
    }

    public final int c(int i) {
        return b(this.a.size() - 1, i);
    }

    public final int e(int i) {
        int size = this.a.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    p70.s(bv0.f("[RNScreens] Invalid detentCount/index combination ", size, i, " / "));
                    return 0;
                }
                if (i == -1) {
                    return 5;
                }
                if (i == 0) {
                    return 4;
                }
                if (i == 1) {
                    return 6;
                }
                if (i != 2) {
                    p70.s(bv0.f("[RNScreens] Invalid detentCount/index combination ", size, i, " / "));
                    return 0;
                }
            } else {
                if (i == -1) {
                    return 5;
                }
                if (i == 0) {
                    return 4;
                }
                if (i != 1) {
                    p70.s(bv0.f("[RNScreens] Invalid detentCount/index combination ", size, i, " / "));
                    return 0;
                }
            }
        } else {
            if (i == -1) {
                return 5;
            }
            if (i != 0) {
                p70.s(bv0.f("[RNScreens] Invalid detentCount/index combination ", size, i, " / "));
                return 0;
            }
        }
        return 3;
    }
}
