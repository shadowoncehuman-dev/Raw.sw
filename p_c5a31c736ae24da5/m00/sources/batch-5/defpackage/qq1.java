package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qq1 extends hj7 {
    public final TextView h;
    public final mq1 i;
    public boolean j = true;

    public qq1(TextView textView) {
        this.h = textView;
        this.i = new mq1(textView);
    }

    public final void K(boolean z) {
        if (z) {
            TextView textView = this.h;
            textView.setTransformationMethod(S(textView.getTransformationMethod()));
        }
    }

    public final void L(boolean z) {
        this.j = z;
        TextView textView = this.h;
        textView.setTransformationMethod(S(textView.getTransformationMethod()));
        textView.setFilters(q(textView.getFilters()));
    }

    public final TransformationMethod S(TransformationMethod transformationMethod) {
        if (this.j) {
            return ((transformationMethod instanceof uq1) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new uq1(transformationMethod);
        }
        return transformationMethod instanceof uq1 ? ((uq1) transformationMethod).x : transformationMethod;
    }

    public final InputFilter[] q(InputFilter[] inputFilterArr) {
        if (!this.j) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof mq1) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            mq1 mq1Var = this.i;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = mq1Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == mq1Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    public final boolean y() {
        return this.j;
    }
}
