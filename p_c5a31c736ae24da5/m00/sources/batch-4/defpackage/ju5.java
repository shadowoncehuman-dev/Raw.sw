package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ju5 {
    public final ArrayList a;

    /* JADX WARN: Code duplicated, block: B:10:0x0030 */
    /* JADX WARN: Code duplicated, block: B:12:0x0033 */
    /* JADX WARN: Code duplicated, block: B:14:0x003b */
    /* JADX WARN: Code duplicated, block: B:17:0x0041 */
    public ju5(Spanned spanned) {
        int length;
        int spanStart;
        int spanEnd;
        n73 n73Var;
        ArrayList arrayList = new ArrayList();
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
        clickableSpanArr.getClass();
        if (clickableSpanArr.length != 1) {
            if (clickableSpanArr.length > 1) {
                n73Var = new n73(1, spanned);
                if (clickableSpanArr.length > 1) {
                    Arrays.sort(clickableSpanArr, n73Var);
                }
            }
            length = clickableSpanArr.length;
            for (int i = 0; i < length; i++) {
                ClickableSpan clickableSpan = clickableSpanArr[i];
                spanStart = spanned.getSpanStart(clickableSpan);
                spanEnd = spanned.getSpanEnd(clickableSpan);
                if (spanStart == spanEnd && spanStart >= 0 && spanEnd >= 0 && spanStart <= spanned.length() && spanEnd <= spanned.length()) {
                    iu5 iu5Var = new iu5();
                    iu5Var.a = spanned.subSequence(spanStart, spanEnd).toString();
                    iu5Var.b = spanStart;
                    iu5Var.c = spanEnd;
                    iu5Var.d = i;
                    arrayList.add(iu5Var);
                }
            }
        } else {
            ClickableSpan clickableSpan2 = clickableSpanArr[0];
            int spanStart2 = spanned.getSpanStart(clickableSpan2);
            int spanEnd2 = spanned.getSpanEnd(clickableSpan2);
            if (spanStart2 != 0 || spanEnd2 != spanned.length()) {
                if (clickableSpanArr.length > 1) {
                    n73Var = new n73(1, spanned);
                    if (clickableSpanArr.length > 1) {
                        Arrays.sort(clickableSpanArr, n73Var);
                    }
                }
                length = clickableSpanArr.length;
                while (i < length) {
                    ClickableSpan clickableSpan3 = clickableSpanArr[i];
                    spanStart = spanned.getSpanStart(clickableSpan3);
                    spanEnd = spanned.getSpanEnd(clickableSpan3);
                    if (spanStart == spanEnd) {
                    }
                }
            }
        }
        this.a = arrayList;
    }

    public final iu5 a(int i) {
        for (iu5 iu5Var : this.a) {
            if (iu5Var.d == i) {
                return iu5Var;
            }
        }
        return null;
    }
}
