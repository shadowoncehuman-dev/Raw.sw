package com.facebook.react.views.textinput;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.method.QwertyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.razorpay.rn.RazorpayModuleImpl;
import defpackage.cu5;
import defpackage.dr0;
import defpackage.dr1;
import defpackage.du5;
import defpackage.eg6;
import defpackage.nu5;
import defpackage.to;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@iq5(name = ReactTextInputManager.REACT_CLASS)
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0017\u0018\u0000 ½\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002¾\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001a0\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J)\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b!\u0010\"J)\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢" +
    "\u0006\u0004\b!\u0010#J\u001f\u0010&\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u001aH\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u00102\u001a\u00020+H\u0007¢\u0006\u0004\b3\u0010.J!\u00105\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b5\u00101J!\u00107\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b7\u00101J!\u00109\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b<\u00101J\u001f\u0010?\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bB\u00101J\u001f\u0010D\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010C\u001a\u00020=H\u0007¢\u0006\u0004\bD\u0010@J!\u0010F\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bF\u00101J\u001f\u0010H\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010G\u001a\u00020=H\u0007¢\u0006\u0004\bH\u0010@J\u001f\u0010J\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010I\u001a\u00020=H\u0007¢\u0006\u0004\bJ\u0010@J\u001f\u0010L\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010K\u001a\u00020=H\u0007¢\u0006\u0004\bL\u0010@J\u001f\u0010N\u001a\u00020 2\u0006\u0010$\u001a\u00020" +
    "\u00022\u0006\u0010M\u001a\u00020+H\u0007¢\u0006\u0004\bN\u0010.J\u001f\u0010P\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010O\u001a\u00020=H\u0007¢\u0006\u0004\bP\u0010@J!\u0010R\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bR\u00101J!\u0010T\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bT\u0010UJ!\u0010V\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bV\u0010UJ!\u0010W\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bW\u0010UJ!\u0010X\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bX\u0010UJ\u001f\u0010Z\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020=H\u0007¢\u0006\u0004\bZ\u0010@J\u001f\u0010\\\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010[\u001a\u00020=H\u0007¢\u0006\u0004\b\\\u0010@J\u001f\u0010^\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010]\u001a\u00020=H\u0007¢\u0006\u0004\b^\u0010@J!\u0010_\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b_\u0010UJ!\u0010a\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010`\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\ba\u0010UJ!\u0010c\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bc\u00101J!\u0010e\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\be\u00101J!\u0010g\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bg\u00101J\u001f\u0010i\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010h\u001a\u00020\u001aH\u0007¢\u0006\u0004\bi\u0010*J\u001f\u0010k\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010j\u001a\u00020=H\u0007¢\u0006\u0004\bk" +
    "\u0010@J\u001f\u0010m\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010l\u001a\u00020\u001aH\u0007¢\u0006\u0004\bm\u0010*J!\u0010o\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010n\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bo\u0010UJ!\u0010q\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010p\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bq\u00101J!\u0010s\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010r\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0004\bs\u0010tJ\u001f\u0010v\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010u\u001a\u00020=H\u0007¢\u0006\u0004\bv\u0010@J\u001f\u0010x\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010w\u001a\u00020=H\u0007¢\u0006\u0004\bx\u0010@J\u001f\u0010{\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010z\u001a\u00020yH\u0007¢\u0006\u0004\b{\u0010|J!\u0010~\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010}\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b~\u00101J#\u0010\u0080\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010\u007f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0080\u0001\u00101J$\u0010\u0082\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0005\b\u0082\u0001\u0010:J\"\u0010\u0084\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0083\u0001\u001a\u00020=H\u0007¢\u0006\u0005\b\u0084\u0001\u0010@J$\u0010\u0086\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0086\u0001\u00101J,\u0010\u0089\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020\u001a2\u0007\u0010\u0088\u0001\u001a\u00020+H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J$\u0010\u008c\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u008c\u0001\u00101J\"\u0010\u008d\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022" +
    "\u0007\u0010\u008d\u0001\u001a\u00020=H\u0007¢\u0006\u0005\b\u008d\u0001\u0010@J\"\u0010\u008f\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u008e\u0001\u001a\u00020=H\u0007¢\u0006\u0005\b\u008f\u0001\u0010@J$\u0010\u0091\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0091\u0001\u00101J,\u0010\u0093\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020\u001a2\u0007\u0010\u0092\u0001\u001a\u00020+H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u008a\u0001J-\u0010\u0094\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020\u001a2\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J$\u0010\u0097\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0097\u0001\u00101J\u001a\u0010\u0098\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J$\u0010\u009c\u0001\u001a\u00020 2\u0007\u0010\u009a\u0001\u001a\u00020\t2\u0007\u0010\u009b\u0001\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001d\u0010\u009e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0018J>\u0010£\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u009f\u0001\u001a\u00020\u001a2\u0007\u0010 \u0001\u001a\u00020\u001a2\u0007\u0010¡\u0001\u001a\u00020\u001a2\u0007\u0010¢\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J0\u0010©\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010$\u001a\u00020\u00022\b\u0010¦\u0001\u001a\u00030¥\u00012\b\u0010¨\u0001\u001a\u00030§\u0001H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J.\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010$\u001a\u00020\u00022\b\u0010¦\u0001\u001a\u00030¥\u00012\b\u0010¬\u0001\u001a\u00030«\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®" +
    "\u0001J'\u0010\u00ad\u0001\u001a\u00030±\u00012\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010°\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u00ad\u0001\u0010²\u0001J \u0010B\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010³\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0004\bB\u0010*J0\u0010¶\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0014\u0010µ\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00060´\u0001\"\u00020\u0006H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001R)\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0010\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001¨\u0006¿\u0001"}, d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lfo5;", "Loo3;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lz97;", "context", "createViewInstance", "(Lz97;)Lfo5;", "createShadowNodeInstance", "()Loo3;", "Lnu5;", "reactTextViewManagerCallback", "(Lnu5;)Loo3;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "", "", "getExportedCustomBubblingEventTypeConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "", "getCommandsMap", "reactEditText", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "", "receiveCommand", "(Lfo5;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lfo5;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "view", "extraData", "updateExtraData", "(Lfo5;Ljava/lang/Object;)V", "lineHeight", "setLineHeight", "(Lfo5;I)V", "", "fontSize", "setFontSize", "(Lfo5;F)V", "fontFamily", "setFontFamily", "(Lfo5;Ljava/lang/String;)V", "maxFontSizeMultiplier", "setMaxFontSizeMultiplier", "fontWeight", "setFontWeight", "fontStyle", "setFontStyle", "fontVariant", "setFontVariant", "(Lfo5;Lcom/facebook/react/bridge/ReadableArray;)V", "fontVariationSettings", "setFontVariationSettings", "", "includepad", "setIncludeFontPadding", "(Lfo5;Z)V", "value", "setImportantForAutofill",
    "onSelectionChange", "setOnSelectionChange", "submitBehavior", "setSubmitBehavior", "onContentSizeChange", "setOnContentSizeChange", "onScroll", "setOnScroll", "onKeyPress", "setOnKeyPress", "letterSpacing", "setLetterSpacing", "allowFontScaling", "setAllowFontScaling", "placeholder", "setPlaceholder", "color", "setPlaceholderTextColor", "(Lfo5;Ljava/lang/Integer;)V", "setSelectionColor", "setSelectionHandleColor", "setCursorColor", "caretHidden", "setCaretHidden", "contextMenuHidden", "setContextMenuHidden", "selectTextOnFocus", "setSelectTextOnFocus", "setColor", "underlineColor", "setUnderlineColor", "textAlign", "setTextAlign", "textAlignVertical", "setTextAlignVertical", "resource", "setInlineImageLeft", "padding", "setInlineImagePadding", "editable", "setEditable", "numLines", "setNumLines", "maxLength", "setMaxLength", "autoComplete", "setTextContentType", "autoCorrect", "setAutoCorrect", "(Lfo5;Ljava/lang/Boolean;)V", "multiline", "setMultiline", "password", "setSecureTextEntry", "Lcom/facebook/react/bridge/Dynamic;", "autoCapitalize", "setAutoCapitalize", "(Lfo5;Lcom/facebook/react/bridge/Dynamic;)V", "keyboardType", "setKeyboardType", "returnKeyType", "setReturnKeyType", "acceptDragAndDropTypes", "setAcceptDragAndDropTypes", "disableFullscreenUI", "setDisableFullscreenUI", "returnKeyLabel", "setReturnKeyLabel", "index", "borderRadius", "setBorderRadius", "(Lfo5;IF)V", "borderStyle", "setBorderStyle", "showKeyboardOnFocus", "autoFocus", "setAutoFocus", "textDecorationLineString", "setTextDecorationLine", "width", "setBorderWidth", "setBorderColor", "(Lfo5;ILjava/lang/Integer;)V", "overflow", "setOverflow", "onAfterUpdateTransaction", "(Lfo5;)V", "reactContext", "editText", "addEventEmitters", "(Lz97;Lfo5;)V", "getExportedViewConstants", "left", "top", "right", "bottom", "setPadding", "(Lfo5;IIII)V", "Lot5;", "props", "Lzz6;", "stateWrapper", "updateState", "(Lfo5;Lot5;Lzz6;)Ljava/lang/Object;", "Lg14;", "state", "getReactTextUpdate", "(Lfo5;Lot5;Lg14;)Ljava/lang/Object;", "text", "mostRecentEventCount",
    "Lfu5;", "(Ljava/lang/String;I)Lfu5;", "mode", "", "hints", "setAutofillHints", "(Lfo5;[Ljava/lang/String;)V", "Lnu5;", "getReactTextViewManagerCallback", "()Lnu5;", "setReactTextViewManagerCallback", "(Lnu5;)V", "Companion", "cu5", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactTextInputManager extends BaseViewManager<fo5, oo3> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    private static final String TAG = "ReactTextInputManager";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    private nu5 reactTextViewManagerCallback;
    public static final cu5 Companion = new cu5();
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP = x14.U(new Pair[]{new Pair("2fa-app-otp", "2faAppOTPCode"), new Pair("birthdate-day", "birthDateDay"), new Pair("birthdate-full", "birthDateFull"), new Pair("birthdate-month", "birthDateMonth"), new Pair("birthdate-year", "birthDateYear"), new Pair("cc-csc", "creditCardSecurityCode"), new Pair("cc-exp", "creditCardExpirationDate"), new Pair("cc-exp-day", "creditCardExpirationDay"), new Pair("cc-exp-month", "creditCardExpirationMonth"), new Pair("cc-exp-year", "creditCardExpirationYear"), new Pair("cc-number", "creditCardNumber"), new Pair("email", "emailAddress"), new Pair("email-otp", "emailOTPCode"), new Pair("flight-confirmation-code", "flightConfirmationCode"), new Pair("flight-number", "flightNumber"), new Pair("gender", "gender"), new Pair("gift-card-number", "giftCardNumber"), new Pair("gift-card-pin", "giftCardPIN"), new Pair("loyalty-account-number", "loyaltyAccountNumber"), new Pair(RazorpayModuleImpl.MAP_KEY_WALLET_NAME, "personName"), new Pair("name-family", "personFamilyName"), new Pair("name-given", "personGivenName"), new Pair("name-middle", "personMiddleName"), new Pair("name-middle-initial", "personMiddleInitial"), new Pair("name-prefix", "personNamePrefix"), new Pair("name-suffix", "personNameSuffix"), new Pair("password", "password"), new Pair("password-new", "newPassword"), new Pair("postal-address", "postalAddress"), new Pair("postal-address-country", "addressCountry"), new Pair("postal-address-dependent-locality", "dependentLocality"), new Pair("postal-address-extended", "extendedAddress"), new Pair("postal-address-extended-postal-code", "extendedPostalCode"), new Pair("postal-address-locality", "addressLocality"), new Pair("postal-address-region", "addressRegion"), new Pair("postal-address-unit", "aptNumber"), new Pair("postal-code", "postalCode"), new Pair("promo-code", "promoCode"), new Pair("street-address", "streetAddress"), new Pair("sms-otp", "smsOTPCode"), new Pair("tel", "phoneNumber"), new Pair("tel-country-code", "phoneCountryCode"), new Pair("tel-national", "phoneNational"), new Pair("tel-device", "phoneNumberDevice"), new Pair("upi-vpa", "upiVirtualPaymentAddress"), new Pair("wifi-password", "wifiPassword"), new Pair("username", "username"), new Pair("username-new", "newUsername")});
    private static final InputFilter[] EMPTY_FILTERS = new InputFilter[0];
    private static final String[] DRAWABLE_HANDLE_RESOURCES = {"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
    private static final String[] DRAWABLE_HANDLE_FIELDS = {"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$2(z97 z97Var, fo5 fo5Var, View view, boolean z) {
        int i = z97Var.b;
        Companion.getClass();
        EventDispatcher eventDispatcherN = t73.n(z97Var);
        if (z) {
            eventDispatcherN.e(new r20(i, fo5Var.getId(), 3));
        } else {
            eventDispatcherN.e(new r20(i, fo5Var.getId(), 0));
            eventDispatcherN.e(new zt5(i, fo5Var.getId(), String.valueOf(fo5Var.getText()), 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addEventEmitters$lambda$3(fo5 fo5Var, z97 z97Var, TextView textView, int i, KeyEvent keyEvent) {
        boolean zEquals;
        if ((i & 255) != 0 || i == 0) {
            boolean zE = fo5Var.e();
            boolean zK = fo5Var.k();
            String str = fo5Var.M;
            if (str == null) {
                zEquals = !fo5Var.e();
            } else {
                zEquals = str.equals("blurAndSubmit");
            }
            if (zK) {
                Companion.getClass();
                t73.n(z97Var).e(new zt5(z97Var.b, fo5Var.getId(), String.valueOf(fo5Var.getText()), 2));
            }
            if (zEquals) {
                fo5Var.d();
            }
            if (!zEquals && !zK && zE && i != 5 && i != 7) {
                return false;
            }
        }
        return true;
    }

    private final void setAutofillHints(fo5 view, String... hints) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        lo4.n(view, (String[]) Arrays.copyOf(hints, hints.length));
    }

    public void addEventEmitters(z97 reactContext, fo5 editText) {
        reactContext.getClass();
        editText.getClass();
        Companion.getClass();
        editText.setEventDispatcher(t73.n(reactContext));
        editText.addTextChangedListener(new du5(reactContext, editText));
        editText.setOnFocusChangeListener(new au5(reactContext, 0, editText));
        editText.setOnEditorActionListener(new bu5(reactContext, editText));
    }

    public oo3 createShadowNodeInstance() {
        return new oo3();
    }

    public fo5 createViewInstance(z97 context) {
        context.getClass();
        fo5 fo5Var = new fo5(context);
        fo5Var.setInputType(fo5Var.getInputType() & (-131073));
        fo5Var.setReturnKeyType("done");
        fo5Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return fo5Var;
    }

    public Map<String, Integer> getCommandsMap() {
        return x14.U(new Pair[]{new Pair("focusTextInput", 1), new Pair("blurTextInput", 2)});
    }

    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(x14.U(new Pair[]{new Pair("topSubmitEditing", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onSubmitEditing"), new Pair("captured", "onSubmitEditingCapture")})))), new Pair("topEndEditing", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onEndEditing"), new Pair("captured", "onEndEditingCapture")})))), new Pair("topKeyPress", y14.R(new Pair("phasedRegistrationNames", x14.U(new Pair[]{new Pair("bubbled", "onKeyPress"), new Pair("captured", "onKeyPressCapture")}))))}));
        return exportedCustomBubblingEventTypeConstants;
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        eg6.x.getClass();
        exportedCustomDirectEventTypeConstants.putAll(y14.R(new Pair(ck4.h(eg6.A), bv0.p("registrationName", "onScroll"))));
        return exportedCustomDirectEventTypeConstants;
    }

    public Map<String, Object> getExportedViewConstants() {
        return y14.R(new Pair("AutoCapitalizationType", x14.U(new Pair[]{new Pair("none", 0), new Pair("characters", 4096), new Pair("words", 8192), new Pair("sentences", 16384)})));
    }

    public String getName() {
        return REACT_CLASS;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:54:0x00de */
    /* JADX WARN: Code duplicated, block: B:7:0x004b */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d3, code lost:
    
        if (r4.equals("justify") == false) goto L54;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getReactTextUpdate(fo5 r17, ot5 r18, g14 r19) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.getReactTextUpdate(fo5, ot5, g14):java.lang.Object");
    }

    public final nu5 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    public Class<? extends oo3> getShadowNodeClass() {
        return oo3.class;
    }

    public void onAfterUpdateTransaction(fo5 view) {
        view.getClass();
        super.onAfterUpdateTransaction((View) view);
        Companion.getClass();
        int stagedAutoCapitalize$ReactAndroid = (view.getStagedInputType() & 15) == 1 ? view.getStagedAutoCapitalize$ReactAndroid() | (view.getStagedInputType() & (-28673)) : view.getStagedInputType() & (-16385);
        if (view.getStagedInputType() != stagedAutoCapitalize$ReactAndroid) {
            view.setStagedInputType(stagedAutoCapitalize$ReactAndroid);
        }
        if (view.getInputType() != view.K) {
            int selectionStart = view.getSelectionStart();
            int selectionEnd = view.getSelectionEnd();
            view.setInputType(view.K);
            view.f(selectionStart, selectionEnd);
        }
        view.h();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void receiveCommand(fo5 reactEditText, String commandId, ReadableArray args) {
        reactEditText.getClass();
        commandId.getClass();
        switch (commandId.hashCode()) {
            case -1699362314:
                if (!commandId.equals("blurTextInput")) {
                    return;
                }
                break;
            case 3027047:
                if (!commandId.equals("blur")) {
                    return;
                }
                break;
            case 97604824:
                if (!commandId.equals("focus")) {
                    return;
                }
                reactEditText.j();
                return;
            case 1427010500:
                if (commandId.equals("setTextAndSelection")) {
                    if (args == null) {
                        a66.m("Required value was null.");
                        return;
                    }
                    int i = args.getInt(0);
                    if (i == UNSET) {
                        return;
                    }
                    int i2 = args.getInt(2);
                    int i3 = args.getInt(3);
                    if (i3 == UNSET) {
                        i3 = i2;
                    }
                    if (!args.isNull(1)) {
                        fu5 reactTextUpdate = getReactTextUpdate(args.getString(1), i);
                        reactTextUpdate.getClass();
                        reactEditText.F = true;
                        reactEditText.g(reactTextUpdate);
                        reactEditText.F = false;
                    }
                    if (i >= reactEditText.I) {
                        reactEditText.f(i2, i3);
                        return;
                    }
                    return;
                }
                return;
            case 1690703013:
                if (!commandId.equals("focusTextInput")) {
                    return;
                }
                reactEditText.j();
                return;
            default:
                return;
        }
        reactEditText.d();
    }

    @ls5(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(fo5 view, ReadableArray acceptDragAndDropTypes) {
        view.getClass();
        if (acceptDragAndDropTypes == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = acceptDragAndDropTypes.size();
        for (int i = 0; i < size; i++) {
            String string = acceptDragAndDropTypes.getString(i);
            if (string != null) {
                arrayList.add(string);
            }
        }
        view.setDragAndDropFilter(arrayList);
    }

    @ls5(defaultBoolean = true, name = "allowFontScaling")
    public final void setAllowFontScaling(fo5 view, boolean allowFontScaling) {
        view.getClass();
        view.setAllowFontScaling(allowFontScaling);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003d */
    @ls5(name = "autoCapitalize")
    public final void setAutoCapitalize(fo5 view, Dynamic autoCapitalize) {
        int iAsInt;
        String strAsString;
        view.getClass();
        autoCapitalize.getClass();
        if (autoCapitalize.getType() == ReadableType.Number) {
            iAsInt = autoCapitalize.asInt();
        } else if (autoCapitalize.getType() == ReadableType.String && (strAsString = autoCapitalize.asString()) != null) {
            switch (strAsString.hashCode()) {
                case 3387192:
                    if (!strAsString.equals("none")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 0;
                    }
                    break;
                case 113318569:
                    if (!strAsString.equals("words")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 8192;
                    }
                    break;
                case 490141296:
                    strAsString.equals("sentences");
                    iAsInt = 16384;
                    break;
                case 1245424234:
                    if (!strAsString.equals("characters")) {
                        iAsInt = 16384;
                    } else {
                        iAsInt = 4096;
                    }
                    break;
                default:
                    iAsInt = 16384;
                    break;
            }
        } else {
            iAsInt = 16384;
        }
        view.setStagedAutoCapitalize$ReactAndroid(iAsInt);
    }

    @ls5(name = "autoCorrect")
    public final void setAutoCorrect(fo5 view, Boolean autoCorrect) {
        int i;
        view.getClass();
        cu5 cu5Var = Companion;
        if (t73.d(autoCorrect, Boolean.TRUE)) {
            i = 32768;
        } else {
            i = t73.d(autoCorrect, Boolean.FALSE) ? 524288 : 0;
        }
        cu5Var.getClass();
        cu5.c(view, 557056, i);
    }

    @ls5(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(fo5 view, boolean autoFocus) {
        view.getClass();
        view.setAutoFocus(autoFocus);
    }

    @ms5(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(fo5 view, int index, Integer color) {
        view.getClass();
        qx4.M(view, zx3.y, color);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(fo5 view, int index, float borderRadius) {
        view.getClass();
        qx4.N(view, (r30) r30.L.get(index), Float.isNaN(borderRadius) ? null : new pq3(borderRadius, qq3.x));
    }

    @ls5(name = "borderStyle")
    public final void setBorderStyle(fo5 view, String borderStyle) {
        t30 t30VarL;
        view.getClass();
        if (borderStyle != null) {
            t30.x.getClass();
            t30VarL = pr2.l(borderStyle);
        } else {
            t30VarL = null;
        }
        qx4.O(view, t30VarL);
    }

    @ms5(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(fo5 view, int index, float width) {
        view.getClass();
        qx4.P(view, (zx3) zx3.L.get(index), Float.valueOf(width));
    }

    @ls5(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(fo5 view, boolean caretHidden) {
        view.getClass();
        if (view.getStagedInputType() == 32 && cu5.b(Companion)) {
            return;
        }
        view.setCursorVisible(!caretHidden);
    }

    @ls5(customType = "Color", name = "color")
    public final void setColor(fo5 view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColor});
        typedArrayObtainStyledAttributes.getClass();
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            view.setTextColor(colorStateList);
        } else {
            Context context2 = view.getContext();
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException(dr0.i("Could not get default text color from View Context: ", context2 != null ? context2.getClass().getCanonicalName() : "null")));
        }
    }

    @ls5(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(fo5 view, boolean contextMenuHidden) {
        view.getClass();
        view.setContextMenuHidden(contextMenuHidden);
    }

    @ls5(customType = "Color", name = "cursorColor")
    public final void setCursorColor(fo5 view, Integer color) {
        view.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            Drawable textCursorDrawable = view.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                if (color != null) {
                    textCursorDrawable.setColorFilter(new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN));
                } else {
                    textCursorDrawable.clearColorFilter();
                }
                view.setTextCursorDrawable(textCursorDrawable);
                return;
            }
            return;
        }
        if (i == 28) {
            return;
        }
        try {
            Field declaredField = fo5.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(view);
            if (i2 == 0) {
                return;
            }
            Drawable drawable = view.getContext().getDrawable(i2);
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            if (drawableMutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                drawableMutate.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                drawableMutate.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawableMutate, drawableMutate});
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    @ls5(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(fo5 view, boolean disableFullscreenUI) {
        view.getClass();
        view.setDisableFullscreenUI(disableFullscreenUI);
    }

    @ls5(defaultBoolean = true, name = "editable")
    public final void setEditable(fo5 view, boolean editable) {
        view.getClass();
        view.setEnabled(editable);
    }

    @ls5(name = "fontFamily")
    public final void setFontFamily(fo5 view, String fontFamily) {
        view.getClass();
        view.setFontFamily(fontFamily);
    }

    @ls5(defaultFloat = 14.0f, name = "fontSize")
    public final void setFontSize(fo5 view, float fontSize) {
        view.getClass();
        view.setFontSize(fontSize);
    }

    @ls5(name = "fontStyle")
    public final void setFontStyle(fo5 view, String fontStyle) {
        view.getClass();
        view.setFontStyle(fontStyle);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "fontVariant")
    public final void setFontVariant(fo5 view, ReadableArray fontVariant) {
        String strH0;
        view.getClass();
        if (fontVariant == null || fontVariant.size() == 0) {
            strH0 = null;
        } else {
            ArrayList arrayList = new ArrayList();
            int size = fontVariant.size();
            for (int i = 0; i < size; i++) {
                String string = fontVariant.getString(i);
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1983120972:
                            if (string.equals("stylistic-thirteen")) {
                                arrayList.add("'ss13'");
                            }
                            break;
                        case -1933522176:
                            if (string.equals("stylistic-fifteen")) {
                                arrayList.add("'ss15'");
                            }
                            break;
                        case -1534462052:
                            if (string.equals("stylistic-eighteen")) {
                                arrayList.add("'ss18'");
                            }
                            break;
                        case -1195362251:
                            if (string.equals("proportional-nums")) {
                                arrayList.add("'pnum'");
                            }
                            break;
                        case -1061392823:
                            if (string.equals("lining-nums")) {
                                arrayList.add("'lnum'");
                            }
                            break;
                        case -899039099:
                            if (string.equals("historical-ligatures")) {
                                arrayList.add("'hlig'");
                            }
                            break;
                        case -771984547:
                            if (string.equals("tabular-nums")) {
                                arrayList.add("'tnum'");
                            }
                            break;
                        case -672279417:
                            if (string.equals("discretionary-ligatures")) {
                                arrayList.add("'dlig'");
                            }
                            break;
                        case -659678800:
                            if (string.equals("oldstyle-nums")) {
                                arrayList.add("'onum'");
                            }
                            break;
                        case 249095901:
                            if (string.equals("no-contextual")) {
                                arrayList.add("'calt' off");
                            }
                            break;
                        case 273808209:
                            if (string.equals("contextual")) {
                                arrayList.add("'calt'");
                            }
                            break;
                        case 289909490:
                            if (string.equals("no-common-ligatures")) {
                                arrayList.add("'liga' off");
                                arrayList.add("'clig' off");
                            }
                            break;
                        case 296506098:
                            if (string.equals("stylistic-eight")) {
                                arrayList.add("'ss08'");
                            }
                            break;
                        case 309330544:
                            if (string.equals("stylistic-seven")) {
                                arrayList.add("'ss07'");
                            }
                            break;
                        case 310339585:
                            if (string.equals("stylistic-three")) {
                                arrayList.add("'ss03'");
                            }
                            break;
                        case 604478526:
                            if (string.equals("stylistic-eleven")) {
                                arrayList.add("'ss11'");
                            }
                            break;
                        case 915975441:
                            if (string.equals("no-historical-ligatures")) {
                                arrayList.add("'hlig' off");
                            }
                            break;
                        case 979426287:
                            if (string.equals("stylistic-five")) {
                                arrayList.add("'ss05'");
                            }
                            break;
                        case 979432035:
                            if (string.equals("stylistic-four")) {
                                arrayList.add("'ss04'");
                            }
                            break;
                        case 979664367:
                            if (string.equals("stylistic-nine")) {
                                arrayList.add("'ss09'");
                            }
                            break;
                        case 1001434505:
                            if (string.equals("stylistic-one")) {
                                arrayList.add("'ss01'");
                            }
                            break;
                        case 1001438213:
                            if (string.equals("stylistic-six")) {
                                arrayList.add("'ss06'");
                            }
                            break;
                        case 1001439040:
                            if (string.equals("stylistic-ten")) {
                                arrayList.add("'ss10'");
                            }
                            break;
                        case 1001439599:
                            if (string.equals("stylistic-two")) {
                                arrayList.add("'ss02'");
                            }
                            break;
                        case 1030714463:
                            if (string.equals("stylistic-sixteen")) {
                                arrayList.add("'ss16'");
                            }
                            break;
                        case 1044065430:
                            if (string.equals("stylistic-twelve")) {
                                arrayList.add("'ss12'");
                            }
                            break;
                        case 1044067310:
                            if (string.equals("stylistic-twenty")) {
                                arrayList.add("'ss20'");
                            }
                            break;
                        case 1082592379:
                            if (string.equals("no-discretionary-ligatures")) {
                                arrayList.add("'dlig' off");
                            }
                            break;
                        case 1183323111:
                            if (string.equals("small-caps")) {
                                arrayList.add("'smcp'");
                            }
                            break;
                        case 1223989350:
                            if (string.equals("common-ligatures")) {
                                arrayList.add("'liga'");
                                arrayList.add("'clig'");
                            }
                            break;
                        case 1463562569:
                            if (string.equals("stylistic-nineteen")) {
                                arrayList.add("'ss19'");
                            }
                            break;
                        case 1648446397:
                            if (string.equals("stylistic-fourteen")) {
                                arrayList.add("'ss14'");
                            }
                            break;
                        case 2097122634:
                            if (string.equals("stylistic-seventeen")) {
                                arrayList.add("'ss17'");
                            }
                            break;
                    }
                }
            }
            strH0 = gl0.H0(arrayList, ", ", null, null, null, 62);
        }
        view.setFontFeatureSettings(strH0);
    }

    @ls5(name = "fontVariationSettings")
    public final void setFontVariationSettings(fo5 view, String fontVariationSettings) {
        view.getClass();
        view.setReactFontVariationSettings$ReactAndroid(fontVariationSettings);
    }

    @ls5(name = "fontWeight")
    public final void setFontWeight(fo5 view, String fontWeight) {
        view.getClass();
        view.setFontWeight(fontWeight);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004a */
    @ls5(name = "importantForAutofill")
    public final void setImportantForAutofill(fo5 view, String value) {
        int i;
        view.getClass();
        if (value == null) {
            i = 0;
        } else {
            int iHashCode = value.hashCode();
            if (iHashCode != 3521) {
                if (iHashCode != 119527) {
                    if (iHashCode != 1723649149) {
                        if (iHashCode == 1828836387 && value.equals("yesExcludeDescendants")) {
                            i = 4;
                        } else {
                            i = 0;
                        }
                    } else if (value.equals("noExcludeDescendants")) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                } else if (value.equals("yes")) {
                    i = 1;
                } else {
                    i = 0;
                }
            } else if (value.equals("no")) {
                i = 2;
            } else {
                i = 0;
            }
        }
        setImportantForAutofill(view, i);
    }

    @ls5(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(fo5 view, boolean includepad) {
        view.getClass();
        view.setIncludeFontPadding(includepad);
    }

    @ls5(name = "inlineImageLeft")
    public final void setInlineImageLeft(fo5 view, String resource) {
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        view.setCompoundDrawablesWithIntrinsicBounds(w36.b(context, resource), 0, 0, 0);
    }

    @ls5(name = "inlineImagePadding")
    public final void setInlineImagePadding(fo5 view, int padding) {
        view.getClass();
        view.setCompoundDrawablePadding(padding);
    }

    @ls5(name = "keyboardType")
    public final void setKeyboardType(fo5 view, String keyboardType) {
        int i;
        view.getClass();
        if (KEYBOARD_TYPE_NUMERIC.equalsIgnoreCase(keyboardType)) {
            i = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (KEYBOARD_TYPE_NUMBER_PAD.equalsIgnoreCase(keyboardType)) {
            i = 2;
        } else if (KEYBOARD_TYPE_DECIMAL_PAD.equalsIgnoreCase(keyboardType)) {
            i = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (KEYBOARD_TYPE_EMAIL_ADDRESS.equalsIgnoreCase(keyboardType)) {
            if (cu5.b(Companion)) {
                view.setCursorVisible(false);
            }
            i = 33;
        } else if (KEYBOARD_TYPE_PHONE_PAD.equalsIgnoreCase(keyboardType)) {
            i = 3;
        } else if (KEYBOARD_TYPE_VISIBLE_PASSWORD.equalsIgnoreCase(keyboardType)) {
            i = 144;
        } else {
            i = KEYBOARD_TYPE_URI.equalsIgnoreCase(keyboardType) ? 16 : 1;
        }
        cu5 cu5Var = Companion;
        cu5Var.getClass();
        cu5.c(view, 15, i);
        cu5.a(cu5Var, view);
    }

    @ls5(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(fo5 view, float letterSpacing) {
        view.getClass();
        view.setLetterSpacingPt(letterSpacing);
    }

    @ls5(defaultFloat = 0.0f, name = "lineHeight")
    public final void setLineHeight(fo5 view, int lineHeight) {
        view.getClass();
        view.setLineHeight(lineHeight);
    }

    @ls5(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public final void setMaxFontSizeMultiplier(fo5 view, float maxFontSizeMultiplier) {
        view.getClass();
        view.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 */
    @ls5(name = "maxLength")
    public final void setMaxLength(fo5 view, Integer maxLength) {
        view.getClass();
        InputFilter[] filters = view.getFilters();
        InputFilter[] inputFilterArr = EMPTY_FILTERS;
        if (maxLength == null) {
            filters.getClass();
            if (filters.length == 0) {
                filters = inputFilterArr;
            } else {
                LinkedList linkedList = new LinkedList();
                a3 a3Var = new a3(filters);
                while (a3Var.hasNext()) {
                    InputFilter inputFilter = (InputFilter) a3Var.next();
                    if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                        linkedList.add(inputFilter);
                    }
                }
                if (linkedList.isEmpty()) {
                    filters = inputFilterArr;
                } else {
                    filters = (InputFilter[]) linkedList.toArray(new InputFilter[0]);
                }
            }
        } else {
            filters.getClass();
            if (filters.length == 0) {
                filters = new InputFilter[]{new InputFilter.LengthFilter(maxLength.intValue())};
            } else {
                int length = filters.length;
                boolean z = false;
                for (int i = 0; i < length; i++) {
                    if (filters[i] instanceof InputFilter.LengthFilter) {
                        filters[i] = new InputFilter.LengthFilter(maxLength.intValue());
                        z = true;
                    }
                }
                if (!z) {
                    inputFilterArr = new InputFilter[filters.length + 1];
                    System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                    filters[filters.length] = new InputFilter.LengthFilter(maxLength.intValue());
                    filters = inputFilterArr;
                }
            }
        }
        view.setFilters(filters);
    }

    @ls5(defaultBoolean = false, name = "multiline")
    public final void setMultiline(fo5 view, boolean multiline) {
        view.getClass();
        cu5 cu5Var = Companion;
        int i = multiline ? 0 : 131072;
        int i2 = multiline ? 131072 : 0;
        cu5Var.getClass();
        cu5.c(view, i, i2);
    }

    @ls5(defaultInt = 1, name = "numberOfLines")
    public final void setNumLines(fo5 view, int numLines) {
        view.getClass();
        view.setLines(numLines);
    }

    @ls5(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(fo5 view, boolean onContentSizeChange) {
        view.getClass();
        if (onContentSizeChange) {
            view.setContentSizeWatcher(new yt5(view, 0));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @ls5(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(fo5 view, boolean onKeyPress) {
        view.getClass();
        view.setOnKeyPress(onKeyPress);
    }

    @ls5(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(fo5 view, boolean onScroll) {
        view.getClass();
        if (onScroll) {
            view.setScrollWatcher(new yt5(view, 1));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @ls5(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(fo5 view, boolean onSelectionChange) {
        view.getClass();
        if (onSelectionChange) {
            view.setSelectionWatcher$ReactAndroid(new yt5(view, 2));
        } else {
            view.setSelectionWatcher$ReactAndroid(null);
        }
    }

    @ls5(name = "overflow")
    public final void setOverflow(fo5 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
        to.E(view, z75.B, view.getOverflow$ReactAndroid());
    }

    public void setPadding(fo5 view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    @ls5(name = "placeholder")
    public final void setPlaceholder(fo5 view, String placeholder) {
        view.getClass();
        view.setPlaceholder(placeholder);
    }

    @ls5(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(fo5 view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setHintTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHint});
        typedArrayObtainStyledAttributes.getClass();
        view.setHintTextColor(typedArrayObtainStyledAttributes.getColorStateList(0));
    }

    public final void setReactTextViewManagerCallback(nu5 nu5Var) {
        this.reactTextViewManagerCallback = nu5Var;
    }

    @ls5(name = "returnKeyLabel")
    public final void setReturnKeyLabel(fo5 view, String returnKeyLabel) {
        view.getClass();
        view.setImeActionLabel(returnKeyLabel, IME_ACTION_ID);
    }

    @ls5(name = "returnKeyType")
    public final void setReturnKeyType(fo5 view, String returnKeyType) {
        view.getClass();
        view.setReturnKeyType(returnKeyType);
    }

    @ls5(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(fo5 view, boolean password) {
        view.getClass();
        cu5 cu5Var = Companion;
        int i = password ? 128 : 0;
        cu5Var.getClass();
        cu5.c(view, 144, i);
        cu5.a(cu5Var, view);
    }

    @ls5(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(fo5 view, boolean selectTextOnFocus) {
        view.getClass();
        view.setSelectTextOnFocus(selectTextOnFocus);
    }

    @ls5(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(fo5 view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setHighlightColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setHighlightColor(vj8.k(context));
    }

    @ls5(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(fo5 view, Integer color) {
        view.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            Drawable textSelectHandle = view.getTextSelectHandle();
            Drawable drawableMutate = textSelectHandle != null ? textSelectHandle.mutate() : null;
            if (drawableMutate == null) {
                a66.m("Required value was null.");
                return;
            }
            Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
            Drawable drawableMutate2 = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
            if (drawableMutate2 == null) {
                a66.m("Required value was null.");
                return;
            }
            Drawable textSelectHandleRight = view.getTextSelectHandleRight();
            Drawable drawableMutate3 = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
            if (drawableMutate3 == null) {
                a66.m("Required value was null.");
                return;
            }
            if (color != null) {
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN);
                drawableMutate.setColorFilter(blendModeColorFilter);
                drawableMutate2.setColorFilter(blendModeColorFilter);
                drawableMutate3.setColorFilter(blendModeColorFilter);
            } else {
                drawableMutate.clearColorFilter();
                drawableMutate2.clearColorFilter();
                drawableMutate3.clearColorFilter();
            }
            view.setTextSelectHandle(drawableMutate);
            view.setTextSelectHandleLeft(drawableMutate2);
            view.setTextSelectHandleRight(drawableMutate3);
            return;
        }
        if (i == 28) {
            return;
        }
        int length = DRAWABLE_HANDLE_RESOURCES.length;
        for (int i2 = 0; i2 < length; i2++) {
            try {
                Field declaredField = fo5.class.getDeclaredField(DRAWABLE_HANDLE_RESOURCES[i2]);
                declaredField.setAccessible(true);
                int i3 = declaredField.getInt(view);
                if (i3 == 0) {
                    return;
                }
                Drawable drawable = view.getContext().getDrawable(i3);
                Drawable drawableMutate4 = drawable != null ? drawable.mutate() : null;
                if (drawableMutate4 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (color != null) {
                    drawableMutate4.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
                } else {
                    drawableMutate4.clearColorFilter();
                }
                Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(view);
                if (obj == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Field declaredField3 = obj.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i2]);
                declaredField3.setAccessible(true);
                declaredField3.set(obj, drawableMutate4);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
        }
    }

    @ls5(name = "submitBehavior")
    public final void setSubmitBehavior(fo5 view, String submitBehavior) {
        view.getClass();
        view.setSubmitBehavior(submitBehavior);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        if (r4.equals("auto") == false) goto L42;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "textAlign")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlign(fo5 r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            java.lang.String r2 = "justify"
            boolean r2 = r2.equals(r4)
            r0 = 3
            r1 = 26
            if (r2 == 0) goto L19
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r1) goto L15
            lo4.l(r3)
        L15:
            r3.setGravityHorizontal$ReactAndroid(r0)
            return
        L19:
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r1) goto L20
            lo4.z(r3)
        L20:
            r2 = 0
            if (r4 == 0) goto L8b
            int r1 = r4.hashCode()
            switch(r1) {
                case -1364013995: goto L6f;
                case 100571: goto L5f;
                case 3005871: goto L56;
                case 3317767: goto L49;
                case 108511772: goto L3b;
                case 109757538: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L77
        L2b:
            java.lang.String r0 = "start"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L34
            goto L77
        L34:
            r2 = 8388611(0x800003, float:1.1754948E-38)
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L3b:
            java.lang.String r0 = "right"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L44
            goto L77
        L44:
            r2 = 5
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L49:
            java.lang.String r1 = "left"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L52
            goto L77
        L52:
            r3.setGravityHorizontal$ReactAndroid(r0)
            return
        L56:
            java.lang.String r0 = "auto"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8b
            goto L77
        L5f:
            java.lang.String r0 = "end"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L68
            goto L77
        L68:
            r2 = 8388613(0x800005, float:1.175495E-38)
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L6f:
            java.lang.String r0 = "center"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L86
        L77:
            java.lang.String r0 = "Invalid textAlign: "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            g12.s(r0, r4)
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L86:
            r2 = 1
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L8b:
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlign(fo5, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r3.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ls5(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlignVertical(fo5 r2, java.lang.String r3) {
        /*
            r1 = this;
            r2.getClass()
            r1 = 0
            if (r3 == 0) goto L52
            int r0 = r3.hashCode()
            switch(r0) {
                case -1383228885: goto L35;
                case -1364013995: goto L26;
                case 115029: goto L17;
                case 3005871: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L3d
        Le:
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L52
            goto L3d
        L17:
            java.lang.String r0 = "top"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L20
            goto L3d
        L20:
            r1 = 48
            r2.setGravityVertical$ReactAndroid(r1)
            return
        L26:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2f
            goto L3d
        L2f:
            r1 = 16
            r2.setGravityVertical$ReactAndroid(r1)
            return
        L35:
            java.lang.String r0 = "bottom"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
        L3d:
            java.lang.String r0 = "Invalid textAlignVertical: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            g12.s(r0, r3)
            r2.setGravityVertical$ReactAndroid(r1)
            return
        L4c:
            r1 = 80
            r2.setGravityVertical$ReactAndroid(r1)
            return
        L52:
            r2.setGravityVertical$ReactAndroid(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlignVertical(fo5, java.lang.String):void");
    }

    @ls5(name = "autoComplete")
    public final void setTextContentType(fo5 view, String autoComplete) {
        view.getClass();
        if (autoComplete == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if ("off".equals(autoComplete)) {
            setImportantForAutofill(view, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (!map.containsKey(autoComplete)) {
            g12.s("ReactNative", "Invalid autoComplete: ".concat(autoComplete));
            setImportantForAutofill(view, 2);
            return;
        }
        String[] strArr = new String[1];
        String str = map.get(autoComplete);
        if (str == null) {
            a66.m("Required value was null.");
        } else {
            strArr[0] = str;
            setAutofillHints(view, strArr);
        }
    }

    @ls5(name = "textDecorationLine")
    public final void setTextDecorationLine(fo5 view, String textDecorationLineString) {
        List listS;
        Collection collectionX0;
        view.getClass();
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (textDecorationLineString == null) {
            return;
        }
        Pattern patternCompile = Pattern.compile(" ");
        patternCompile.getClass();
        m17.B0(0);
        Matcher matcher = patternCompile.matcher(textDecorationLineString);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(textDecorationLineString.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(textDecorationLineString.subSequence(iEnd, textDecorationLineString.length()).toString());
            listS = arrayList;
        } else {
            listS = hl0.S(textDecorationLineString.toString());
        }
        if (listS.isEmpty()) {
            collectionX0 = dr1.x;
            break;
        }
        ListIterator listIterator = listS.listIterator(listS.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    collectionX0 = gl0.X0(listIterator.nextIndex() + 1, listS);
                    break;
                }
            } else {
                collectionX0 = dr1.x;
                break;
            }
        }
        for (String str : (String[]) collectionX0.toArray(new String[0])) {
            if (t73.d(str, "underline")) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (t73.d(str, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @ls5(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(fo5 view, Integer underlineColor) {
        view.getClass();
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable drawableMutate = background.mutate();
                if (drawableMutate == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                background = drawableMutate;
            } catch (NullPointerException e) {
                g12.h(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e);
            }
        }
        if (underlineColor == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(underlineColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @ls5(defaultBoolean = true, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(fo5 view, boolean showKeyboardOnFocus) {
        view.getClass();
        view.setShowSoftInputOnFocus(showKeyboardOnFocus);
    }

    public void updateExtraData(fo5 view, Object extraData) {
        int length;
        view.getClass();
        extraData.getClass();
        if (extraData instanceof fu5) {
            if (view.getSelectionStart() == view.getSelectionEnd()) {
                Editable text = view.getText();
                length = ((fu5) extraData).a.length() - ((text != null ? text.length() : 0) - view.getSelectionStart());
            } else {
                length = UNSET;
            }
            int i = length;
            fu5 fu5Var = (fu5) extraData;
            view.g(fu5Var);
            if (fu5Var.b >= view.I) {
                view.f(length, i);
            }
        }
    }

    public Object updateState(fo5 view, ot5 props, zz6 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        QwertyKeyListener qwertyKeyListener = fo5.q0;
        if (view.getStateWrapper() == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(view, props, stateDataMapBuffer);
        }
        return null;
    }

    public final oo3 createShadowNodeInstance(nu5 reactTextViewManagerCallback) {
        return new oo3();
    }

    private final void setImportantForAutofill(fo5 view, int mode) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        lo4.m(view, mode);
    }

    public void receiveCommand(fo5 reactEditText, int commandId, ReadableArray args) {
        reactEditText.getClass();
        if (commandId == 1) {
            receiveCommand(reactEditText, "focus", args);
        } else if (commandId == 2) {
            receiveCommand(reactEditText, "blur", args);
        } else {
            if (commandId != 4) {
                return;
            }
            receiveCommand(reactEditText, "setTextAndSelection", args);
        }
    }

    private final fu5 getReactTextUpdate(String text, int mostRecentEventCount) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) text);
        return new fu5(spannableStringBuilder, mostRecentEventCount, 0, 0, 0);
    }
}
