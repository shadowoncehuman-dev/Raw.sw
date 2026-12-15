package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = SearchBarManager.REACT_CLASS)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J!\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b!\u0010\u0015J!\u0010#\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010\u0015J!\u0010$\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b$\u0010\u001dJ!\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b%\u0010\u001dJ!\u0010&\u001a" +
    "\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010\u001dJ\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0016H\u0016¢\u0006\u0004\b(\u0010\u0019J\u001b\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b-\u0010\u0012J\u0019\u0010.\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b.\u0010\u0012J\u0019\u0010/\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b/\u0010\u0012J!\u00101\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b1\u0010\u0019J#\u00103\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00102\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b3\u0010\u0015J\u0019\u00104\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b4\u0010\u0012J!\u00105\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b5\u0010\u0015J\u001f\u00107\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u0010\u0019J!\u00108\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u00106\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u0010\u0019J#\u00109\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b9\u0010\u0015J#\u0010:\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b:\u0010\u0015J#\u0010;\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b;\u0010\u0015J#\u0010<\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018" +
    "\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b<\u0010\u001dR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/swmansion/rnscreens/SearchBarManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lch6;", "<init>", "()V", "Lyw7;", "getDelegate", "()Lyw7;", "", "getName", "()Ljava/lang/String;", "Lz97;", "context", "createViewInstance", "(Lz97;)Lch6;", "view", "", "onAfterUpdateTransaction", "(Lch6;)V", "autoCapitalize", "setAutoCapitalize", "(Lch6;Ljava/lang/String;)V", "", "autoFocus", "setAutoFocus", "(Lch6;Z)V", "", "color", "setBarTintColor", "(Lch6;Ljava/lang/Integer;)V", "disableBackButtonOverride", "setDisableBackButtonOverride", "inputType", "setInputType", "placeholder", "setPlaceholder", "setTextColor", "setHeaderIconColor", "setHintTextColor", "shouldShowHintSearchIcon", "setShouldShowHintSearchIcon", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "blur", "focus", "clearText", "flag", "toggleCancelButton", "text", "setText", "cancelSearch", "setPlacement", "value", "setAllowToolbarIntegration", "setHideWhenScrolling", "setObscureBackground", "setHideNavigationBar", "setCancelButtonText", "setTintColor", "delegate", "Lyw7;", "Companion", "vg6", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SearchBarManager extends ViewGroupManager<ch6> implements jx7 {
    public static final vg6 Companion = new vg6();
    public static final String REACT_CLASS = "RNSSearchBar";
    private final yw7 delegate;

    public SearchBarManager() {
        super(null, 1, null);
        this.delegate = new ha(this, 22);
    }

    public /* bridge */ void blur(View view) {
        blur((ch6) view);
    }

    public /* bridge */ void cancelSearch(View view) {
        cancelSearch((ch6) view);
    }

    public /* bridge */ void clearText(View view) {
        clearText((ch6) view);
    }

    public ch6 createViewInstance(z97 context) {
        context.getClass();
        return new ch6(context);
    }

    public /* bridge */ void focus(View view) {
        focus((ch6) view);
    }

    public yw7 getDelegate() {
        return this.delegate;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return x14.T(new Pair[]{new Pair("topSearchBlur", x14.T(new Pair[]{new Pair("registrationName", "onSearchBlur")})), new Pair("topChangeText", x14.T(new Pair[]{new Pair("registrationName", "onChangeText")})), new Pair("topClose", x14.T(new Pair[]{new Pair("registrationName", "onClose")})), new Pair("topSearchFocus", x14.T(new Pair[]{new Pair("registrationName", "onSearchFocus")})), new Pair("topOpen", x14.T(new Pair[]{new Pair("registrationName", "onOpen")})), new Pair("topSearchButtonPress", x14.T(new Pair[]{new Pair("registrationName", "onSearchButtonPress")}))});
    }

    public String getName() {
        return REACT_CLASS;
    }

    public void onAfterUpdateTransaction(ch6 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        view.r();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.hy2
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setAllowToolbarIntegration(View view, boolean z) {
        setAllowToolbarIntegration((ch6) view, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (r2.equals("none") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r2.equals("systemDefault") != false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setAutoCapitalize(ch6 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L46
            int r0 = r2.hashCode()
            switch(r0) {
                case -721225454: goto L37;
                case 3387192: goto L2e;
                case 113318569: goto L23;
                case 490141296: goto L18;
                case 1245424234: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L40
        Ld:
            java.lang.String r0 = "characters"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            wg6 r0 = wg6.A
            goto L48
        L18:
            java.lang.String r0 = "sentences"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            wg6 r0 = wg6.z
            goto L48
        L23:
            java.lang.String r0 = "words"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            wg6 r0 = wg6.y
            goto L48
        L2e:
            java.lang.String r0 = "none"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            goto L46
        L37:
            java.lang.String r0 = "systemDefault"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            goto L46
        L40:
            java.lang.String r0 = "Forbidden auto capitalize value passed"
            jf4.p(r0)
            return
        L46:
            wg6 r0 = wg6.x
        L48:
            r1.setAutoCapitalize(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setAutoCapitalize(ch6, java.lang.String):void");
    }

    public void setAutoFocus(ch6 view, boolean autoFocus) {
        view.getClass();
        view.setAutoFocus(autoFocus);
    }

    public void setBarTintColor(ch6 view, Integer color) {
        view.getClass();
        view.setTintColor(color);
    }

    public /* bridge */ void setCancelButtonText(View view, String str) {
        setCancelButtonText((ch6) view, str);
    }

    public void setDisableBackButtonOverride(ch6 view, boolean disableBackButtonOverride) {
        view.getClass();
        view.setShouldOverrideBackButton(!disableBackButtonOverride);
    }

    public void setHeaderIconColor(ch6 view, Integer color) {
        view.getClass();
        view.setHeaderIconColor(color);
    }

    public /* bridge */ void setHideNavigationBar(View view, String str) {
        setHideNavigationBar((ch6) view, str);
    }

    public /* bridge */ void setHideWhenScrolling(View view, boolean z) {
        setHideWhenScrolling((ch6) view, z);
    }

    public void setHintTextColor(ch6 view, Integer color) {
        view.getClass();
        view.setHintTextColor(color);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r2.equals("text") != false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setInputType(ch6 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L3d
            int r0 = r2.hashCode()
            switch(r0) {
                case -1034364087: goto L2c;
                case 3556653: goto L23;
                case 96619420: goto L18;
                case 106642798: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L37
        Ld:
            java.lang.String r0 = "phone"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            zg6 r0 = bh6.y
            goto L3f
        L18:
            java.lang.String r0 = "email"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            xg6 r0 = bh6.A
            goto L3f
        L23:
            java.lang.String r0 = "text"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            goto L3d
        L2c:
            java.lang.String r0 = "number"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            yg6 r0 = bh6.z
            goto L3f
        L37:
            java.lang.String r0 = "Forbidden input type value"
            jf4.p(r0)
            return
        L3d:
            ah6 r0 = bh6.x
        L3f:
            r1.setInputType(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setInputType(ch6, java.lang.String):void");
    }

    public /* bridge */ void setObscureBackground(View view, String str) {
        setObscureBackground((ch6) view, str);
    }

    public void setPlaceholder(ch6 view, String placeholder) {
        view.getClass();
        if (placeholder != null) {
            view.setPlaceholder(placeholder);
        }
    }

    public /* bridge */ void setPlacement(View view, String str) {
        setPlacement((ch6) view, str);
    }

    public void setShouldShowHintSearchIcon(ch6 view, boolean shouldShowHintSearchIcon) {
        view.getClass();
        view.setShouldShowHintSearchIcon(shouldShowHintSearchIcon);
    }

    public /* bridge */ void setText(View view, String str) {
        setText((ch6) view, str);
    }

    public void setTextColor(ch6 view, Integer color) {
        view.getClass();
        view.setTextColor(color);
    }

    public /* bridge */ void setTintColor(View view, Integer num) {
        setTintColor((ch6) view, num);
    }

    public /* bridge */ void toggleCancelButton(View view, boolean z) {
        toggleCancelButton((ch6) view, z);
    }

    public void blur(ch6 view) {
        if (view != null) {
            view.l();
        }
    }

    public void cancelSearch(ch6 view) {
        if (view != null) {
            view.m();
        }
    }

    public void clearText(ch6 view) {
        if (view != null) {
            view.n();
        }
    }

    public void focus(ch6 view) {
        if (view != null) {
            view.o();
        }
    }

    public void setAllowToolbarIntegration(ch6 view, boolean value) {
        view.getClass();
    }

    public void setCancelButtonText(ch6 view, String value) {
    }

    public void setHideNavigationBar(ch6 view, String value) {
    }

    public void setHideWhenScrolling(ch6 view, boolean value) {
    }

    public void setObscureBackground(ch6 view, String value) {
    }

    public void setPlacement(ch6 view, String placeholder) {
        view.getClass();
    }

    public void setText(ch6 view, String text) {
        if (view != null) {
            view.p(text);
        }
    }

    public void setTintColor(ch6 view, Integer value) {
    }

    public void toggleCancelButton(ch6 view, boolean flag) {
    }

    public /* bridge */ void setAutoFocus(View view, boolean z) {
        setAutoFocus((ch6) view, z);
    }

    public /* bridge */ void setBarTintColor(View view, Integer num) {
        setBarTintColor((ch6) view, num);
    }

    public /* bridge */ void setHeaderIconColor(View view, Integer num) {
        setHeaderIconColor((ch6) view, num);
    }

    public /* bridge */ void setHintTextColor(View view, Integer num) {
        setHintTextColor((ch6) view, num);
    }

    public /* bridge */ void setShouldShowHintSearchIcon(View view, boolean z) {
        setShouldShowHintSearchIcon((ch6) view, z);
    }

    public /* bridge */ void setTextColor(View view, Integer num) {
        setTextColor((ch6) view, num);
    }

    public /* bridge */ void setPlaceholder(View view, String str) {
        setPlaceholder((ch6) view, str);
    }

    public /* bridge */ void setDisableBackButtonOverride(View view, boolean z) {
        setDisableBackButtonOverride((ch6) view, z);
    }

    public /* bridge */ void setInputType(View view, String str) {
        setInputType((ch6) view, str);
    }

    public /* bridge */ void setAutoCapitalize(View view, String str) {
        setAutoCapitalize((ch6) view, str);
    }
}
