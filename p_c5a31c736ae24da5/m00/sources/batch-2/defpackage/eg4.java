package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.testranker.android.R;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eg4 extends BaseAdapter {
    public static final int A = kq7.c(null).getMaximum(4);
    public static final int B = (kq7.c(null).getMaximum(7) + kq7.c(null).getMaximum(5)) - 1;
    public final dg4 x;
    public d74 y;
    public final wa0 z;

    public eg4(dg4 dg4Var, wa0 wa0Var) {
        this.x = dg4Var;
        this.z = wa0Var;
        throw null;
    }

    public final int a(int i) {
        do {
            i++;
            if (i > f()) {
                return -1;
            }
        } while (!e(i));
        return i;
    }

    public final int b(int i) {
        do {
            i--;
            if (i < c()) {
                return -1;
            }
        } while (!e(i));
        return i;
    }

    public final int c() {
        int firstDayOfWeek = this.z.B;
        dg4 dg4Var = this.x;
        Calendar calendar = dg4Var.x;
        int i = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i2 = i - firstDayOfWeek;
        return i2 < 0 ? i2 + dg4Var.A : i2;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public final Long getItem(int i) {
        if (i < c() || i > f()) {
            return null;
        }
        int iC = (i - c()) + 1;
        Calendar calendarA = kq7.a(this.x.x);
        calendarA.set(5, iC);
        return Long.valueOf(calendarA.getTimeInMillis());
    }

    public final boolean e(int i) {
        Long item = getItem(i);
        if (item != null) {
            return item.longValue() >= this.z.z.x;
        }
        return false;
    }

    public final int f() {
        return (c() + this.x.B) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return B;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.x.A;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005e */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.y == null) {
            this.y = new d74(context, 7);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iC = i - c();
        if (iC >= 0) {
            dg4 dg4Var = this.x;
            if (iC >= dg4Var.B) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                textView.setTag(dg4Var);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(iC + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        if (getItem(i) == null || textView == null) {
            return textView;
        }
        textView.getContext();
        kq7.b().getTimeInMillis();
        throw null;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
