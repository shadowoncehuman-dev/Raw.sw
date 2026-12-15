package io.sentry.android.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.testranker.android.R;
import io.sentry.k5;
import io.sentry.l5;
import io.sentry.p5;
import io.sentry.r4;
import io.sentry.r5;
import io.sentry.r6;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p2 extends AlertDialog {
    public final l5 A;
    public k2 B;
    public o2 C;
    public t0 D;
    public Uri E;
    public boolean x;
    public io.sentry.protocol.w y;
    public DialogInterface.OnDismissListener z;

    public p2(Context context) {
        Activity activityA;
        super(context, 0);
        this.x = false;
        l5 feedbackOptions = r4.c().l().getFeedbackOptions();
        l5 l5Var = new l5();
        l5Var.a = false;
        l5Var.b = true;
        l5Var.c = false;
        l5Var.d = true;
        l5Var.e = true;
        l5Var.f = true;
        l5Var.g = false;
        l5Var.h = true;
        l5Var.a = feedbackOptions.a;
        l5Var.b = feedbackOptions.b;
        l5Var.c = feedbackOptions.c;
        l5Var.d = feedbackOptions.d;
        l5Var.e = feedbackOptions.e;
        l5Var.f = feedbackOptions.f;
        l5Var.g = feedbackOptions.g;
        l5Var.h = feedbackOptions.h;
        l5Var.i = feedbackOptions.i;
        l5Var.j = feedbackOptions.j;
        this.A = l5Var;
        p5.d().a("UserFeedbackWidget");
        l5 feedbackOptions2 = r4.c().l().getFeedbackOptions();
        if (!l5Var.g || feedbackOptions2.i.w() || (activityA = a(context)) == null) {
            return;
        }
        this.B = new k2(r4.c().l().getLogger());
        WeakReference weakReference = new WeakReference(activityA);
        this.B.c(activityA, new m60(this, 29, weakReference));
        Application application = activityA.getApplication();
        o2 o2Var = new o2(this, weakReference);
        this.C = o2Var;
        application.registerActivityLifecycleCallbacks(o2Var);
    }

    public static Activity a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static FeedbackShakeIntegration b() {
        k5 k5Var = r4.c().l().getFeedbackOptions().i;
        if (k5Var instanceof FeedbackShakeIntegration) {
            return (FeedbackShakeIntegration) k5Var;
        }
        return null;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        io.sentry.protocol.i0 i0VarT;
        super.onCreate(bundle);
        setContentView(R.layout.sentry_dialog_user_feedback);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(131072);
        }
        setCancelable(this.x);
        TextView textView = (TextView) findViewById(R.id.sentry_dialog_user_feedback_title);
        ImageView imageView = (ImageView) findViewById(R.id.sentry_dialog_user_feedback_logo);
        final TextView textView2 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_name);
        final EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_name);
        final TextView textView3 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_email);
        final EditText editText2 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_email);
        final TextView textView4 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_description);
        final EditText editText3 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_send);
        Button button2 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_cancel);
        final Button button3 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        button3.setVisibility(8);
        final l5 l5Var = this.A;
        button3.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.l2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p2 p2Var = this.x;
                if (p2Var.E != null) {
                    p2Var.E = null;
                    l5Var.getClass();
                    button3.setText("Add a screenshot");
                    return;
                }
                t0 t0Var = p2Var.D;
                if (t0Var != null) {
                    try {
                        t0Var.b();
                    } catch (LinkageError e) {
                        r4.c().l().getLogger().m(r5.ERROR, "Failed to launch the screenshot picker.", e);
                    } catch (Throwable th) {
                        io.sentry.util.c.t(th);
                        r4.c().l().getLogger().m(r5.ERROR, "Failed to launch the screenshot picker.", th);
                    }
                }
            }
        });
        if (l5Var.f) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        if (l5Var.b || l5Var.a) {
            textView2.setVisibility(0);
            editText.setVisibility(0);
            textView2.setText("Name");
            editText.setHint("Your Name");
            if (l5Var.a) {
                textView2.append(" (Required)");
            }
        } else {
            textView2.setVisibility(8);
            editText.setVisibility(8);
        }
        if (l5Var.d || l5Var.c) {
            textView3.setVisibility(0);
            editText2.setVisibility(0);
            textView3.setText("Email");
            editText2.setHint("your.email@example.org");
            if (l5Var.c) {
                textView3.append(" (Required)");
            }
        } else {
            textView3.setVisibility(8);
            editText2.setVisibility(8);
        }
        if (l5Var.e && (i0VarT = r4.c().s().T()) != null) {
            editText.setText(i0VarT.z);
            editText2.setText(i0VarT.x);
        }
        textView4.setText("Description");
        textView4.append(" (Required)");
        editText3.setHint("What's the bug? What did you expect?");
        textView.setText("Report a Bug");
        button.setText("Send Bug Report");
        button.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.m2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditText editText4 = editText;
                String strTrim = editText4.getText().toString().trim();
                EditText editText5 = editText2;
                String strTrim2 = editText5.getText().toString().trim();
                EditText editText6 = editText3;
                String strTrim3 = editText6.getText().toString().trim();
                boolean zIsEmpty = strTrim.isEmpty();
                l5 l5Var2 = l5Var;
                if (zIsEmpty && l5Var2.a) {
                    editText4.setError(textView2.getText());
                    return;
                }
                if (strTrim2.isEmpty() && l5Var2.c) {
                    editText5.setError(textView3.getText());
                    return;
                }
                if (strTrim3.isEmpty()) {
                    editText6.setError(textView4.getText());
                    return;
                }
                io.sentry.protocol.k kVar = new io.sentry.protocol.k(strTrim3);
                kVar.z = strTrim;
                kVar.y = strTrim2;
                p2 p2Var = this.x;
                io.sentry.protocol.w wVar = p2Var.y;
                if (wVar != null) {
                    kVar.B = wVar;
                }
                io.sentry.l0 l0Var = new io.sentry.l0();
                Uri uri = p2Var.E;
                if (uri != null) {
                    try {
                        ContentResolver contentResolver = p2Var.getContext().getContentResolver();
                        String type = contentResolver.getType(uri);
                        if (type == null) {
                            type = "image/png";
                        }
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                        if (extensionFromMimeType == null) {
                            extensionFromMimeType = "png";
                        }
                        l0Var.b.add(new io.sentry.a(new k60(contentResolver, 17, uri), "screenshot.".concat(extensionFromMimeType), type));
                    } catch (Throwable th) {
                        io.sentry.util.c.t(th);
                        r4.c().l().getLogger().m(r5.ERROR, "Failed to attach image to feedback.", th);
                    }
                }
                if (r4.c().t().u(kVar, l0Var).equals(io.sentry.protocol.w.y)) {
                    l5Var2.getClass();
                } else {
                    Context context = p2Var.getContext();
                    l5Var2.getClass();
                    Toast.makeText(context, "Thank you for your report!", 0).show();
                }
                p2Var.cancel();
            }
        });
        button2.setText("Cancel");
        button2.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.x.cancel();
            }
        });
        setOnDismissListener(this.z);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FeedbackShakeIntegration feedbackShakeIntegrationB = b();
        if (feedbackShakeIntegrationB != null) {
            feedbackShakeIntegrationB.i(this);
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        editText.getText().clear();
        editText.setError(null);
        r6 r6VarL = r4.c().l();
        Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        this.E = null;
        l5 l5Var = this.A;
        l5Var.getClass();
        button.setText("Add a screenshot");
        if (l5Var.h) {
            Activity activityA = a(getContext());
            if (activityA != null) {
                l5Var.j.getClass();
                if (io.sentry.util.h.a(r6VarL, "androidx.activity.ComponentActivity") && io.sentry.util.h.a(r6VarL, "androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia")) {
                    try {
                        this.D = t0.c(activityA, new e(this, r6VarL, button));
                    } catch (LinkageError e) {
                        r6VarL.getLogger().m(r5.INFO, "androidx.activity is too old for the screenshot picker.", e);
                    } catch (Throwable th) {
                        io.sentry.util.c.t(th);
                        r6VarL.getLogger().m(r5.ERROR, "Failed to register the screenshot picker.", th);
                    }
                }
            }
            if (this.D != null) {
                button.setVisibility(0);
            } else {
                button.setVisibility(8);
                r6VarL.getLogger().t(r5.WARNING, "Feedback screenshot button won't be shown. It requires the androidx.activity dependency and the feedback form being shown from a ComponentActivity.", new Object[0]);
            }
        }
        l5 feedbackOptions = r6VarL.getFeedbackOptions();
        FeedbackShakeIntegration feedbackShakeIntegrationB = b();
        Activity activityA2 = a(getContext());
        if (feedbackShakeIntegrationB != null && activityA2 != null) {
            feedbackShakeIntegrationB.C.add(new c1(activityA2, this));
            feedbackShakeIntegrationB.y.d();
        }
        feedbackOptions.getClass();
        r6VarL.getReplayController().p(Boolean.FALSE);
        this.y = r6VarL.getReplayController().i();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        t0 t0Var = this.D;
        if (t0Var != null) {
            ((x7) t0Var.x).b();
            this.D = null;
        }
        FeedbackShakeIntegration feedbackShakeIntegrationB = b();
        if (feedbackShakeIntegrationB != null) {
            feedbackShakeIntegrationB.i(this);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        super.setCancelable(z);
        this.x = z;
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
        r4.c().l().getFeedbackOptions().getClass();
        super.setOnDismissListener(this.z);
    }

    @Override // android.app.Dialog
    public final void show() {
        io.sentry.g1 g1VarC = r4.c();
        r6 r6VarL = g1VarC.l();
        if (g1VarC.isEnabled() && r6VarL.isEnabled()) {
            super.show();
        } else {
            r6VarL.getLogger().t(r5.WARNING, "Sentry is disabled. Feedback dialog won't be shown.", new Object[0]);
        }
    }
}
