package com.baidu.navisdk.ugc.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.widget.SoftKeyboardStateHelper;
import com.baidu.navisdk.ugc.C6466d;
import com.baidu.navisdk.ugc.quickinput.C6535b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.a */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC6467a extends DialogC6472f implements SoftKeyboardStateHelper.SoftKeyboardStateListener {

    /* JADX INFO: renamed from: c */
    private RelativeLayout f29850c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f29851d;

    /* JADX INFO: renamed from: e */
    private SoftKeyboardStateHelper f29852e;

    /* JADX INFO: renamed from: f */
    private SoftKeyboardStateHelper.SoftKeyboardStateListener f29853f;

    /* JADX INFO: renamed from: g */
    private ViewGroup f29854g;

    /* JADX INFO: renamed from: h */
    private ViewGroup.MarginLayoutParams f29855h;

    /* JADX INFO: renamed from: i */
    private View f29856i;

    /* JADX INFO: renamed from: j */
    private View f29857j;

    /* JADX INFO: renamed from: k */
    private TextView f29858k;

    /* JADX INFO: renamed from: l */
    private View f29859l;

    /* JADX INFO: renamed from: m */
    private EditText f29860m;

    /* JADX INFO: renamed from: n */
    private int f29861n;

    /* JADX INFO: renamed from: o */
    private View f29862o;

    /* JADX INFO: renamed from: p */
    private int f29863p;

    /* JADX INFO: renamed from: q */
    private C6535b f29864q;

    /* JADX INFO: renamed from: r */
    private int f29865r;

    /* JADX INFO: renamed from: s */
    private Runnable f29866s;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC6467a.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.a$b */
    public class b implements DialogInterface.OnShowListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.a$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DialogC6467a.this.m31550c();
            }
        }

        public b() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (DialogC6467a.this.f29860m != null) {
                DialogC6467a.this.f29860m.requestFocus();
                if (DialogC6467a.this.f29866s == null) {
                    DialogC6467a.this.f29866s = new a();
                }
                DialogC6467a.this.f29860m.postDelayed(DialogC6467a.this.f29866s, 150L);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.a$c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            DialogC6467a.this.m31547a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.a$d */
    public class d implements View.OnApplyWindowInsetsListener {
        public d() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            DialogC6467a.this.f29850c.setPadding(0, 0, 0, windowInsets.getInsets(WindowInsets.Type.ime()).bottom);
            return windowInsets;
        }
    }

    public DialogC6467a(Activity activity, C6468b c6468b) {
        View view;
        super(activity, C4662R.style.BNDialog);
        this.f29861n = -1;
        this.f29853f = c6468b.m31567f();
        this.f29856i = c6468b.m31566e();
        this.f29857j = c6468b.m31565d();
        this.f29858k = c6468b.m31563c();
        this.f29859l = c6468b.m31560b();
        this.f29860m = c6468b.m31554a();
        int iM31568g = c6468b.m31568g();
        this.f29863p = iM31568g;
        this.f29903a = iM31568g == 2;
        RelativeLayout relativeLayout = (RelativeLayout) JarUtils.inflate(activity, C4662R.layout.nsdk_layout_input_dialog, null);
        this.f29850c = relativeLayout;
        if (relativeLayout != null) {
            ViewGroup viewGroup = (ViewGroup) relativeLayout.findViewById(C4662R.id.input_container);
            this.f29851d = viewGroup;
            viewGroup.setBackgroundResource(c6468b.f29880i);
            SoftKeyboardStateHelper softKeyboardStateHelper = new SoftKeyboardStateHelper(activity, this.f29850c);
            this.f29852e = softKeyboardStateHelper;
            softKeyboardStateHelper.addSoftKeyboardStateListener(this);
            View view2 = this.f29856i;
            if (view2 != null && this.f29851d != null) {
                int height = view2.getHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f29856i.getLayoutParams();
                this.f29855h = marginLayoutParams;
                if (marginLayoutParams == null) {
                    this.f29855h = new ViewGroup.MarginLayoutParams(-1, height);
                }
                if (this.f29856i.getParent() != null && (this.f29856i.getParent() instanceof ViewGroup)) {
                    ViewGroup viewGroup2 = (ViewGroup) this.f29856i.getParent();
                    this.f29854g = viewGroup2;
                    this.f29861n = viewGroup2.indexOfChild(this.f29856i);
                    View view3 = new View(this.f29856i.getContext());
                    this.f29862o = view3;
                    view3.setLayoutParams(this.f29855h);
                    this.f29854g.removeView(this.f29856i);
                    this.f29854g.addView(this.f29862o, this.f29861n);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, height);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = this.f29855h;
                marginLayoutParams2.leftMargin = marginLayoutParams3.leftMargin;
                marginLayoutParams2.rightMargin = marginLayoutParams3.rightMargin;
                marginLayoutParams2.bottomMargin = marginLayoutParams3.bottomMargin;
                marginLayoutParams2.topMargin = marginLayoutParams3.topMargin;
                this.f29851d.addView(this.f29856i, marginLayoutParams2);
            }
            if (this.f29857j != null) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNInputDialog", "BNInputDialog(), activity = " + activity + " inputDialogParams = " + c6468b);
                }
                this.f29857j.setVisibility(8);
            }
            if (this.f29864q == null) {
                this.f29864q = new C6535b();
            }
            this.f29864q.m32577a(activity, this.f29850c, C4662R.id.input_container, c6468b.f29879h);
            if (this.f29860m != null && (view = this.f29859l) != null) {
                view.setVisibility(0);
                String string = this.f29860m.getText().toString();
                if (!TextUtils.isEmpty(string)) {
                    this.f29860m.setSelection(string.length());
                }
            }
            this.f29850c.setOnClickListener(new a());
            try {
                setContentView(this.f29850c);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f29865r = activity.getWindow().getAttributes().softInputMode;
            m31549b();
            setCanceledOnTouchOutside(true);
            setOnShowListener(new b());
            setOnDismissListener(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31547a() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("BNInputDialog", "hideSoftInput: ");
        }
        if (Build.VERSION.SDK_INT >= 30) {
            this.f29850c.setOnApplyWindowInsetsListener(null);
        } else {
            Window window = getWindow();
            if (window != null) {
                window.setSoftInputMode(this.f29865r);
            }
        }
        if (this.f29860m != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) C4665a.m20958c().m20959a().getSystemService("input_method");
            if (inputMethodManager != null && inputMethodManager.isActive(this.f29860m)) {
                inputMethodManager.hideSoftInputFromWindow(this.f29860m.getWindowToken(), 0);
            }
            this.f29860m.clearFocus();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m31549b() {
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m31550c() {
        EditText editText;
        if (!isShowing()) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("BNInputDialog", "showSoftInput dialog not showing: ");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38123e()) {
            enumC7268i2.m38128g("BNInputDialog", "showSoftInput: ");
        }
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                window.setDecorFitsSystemWindows(false);
                this.f29850c.setOnApplyWindowInsetsListener(new d());
            } else {
                window.setSoftInputMode(16);
            }
        }
        InputMethodManager inputMethodManager = (InputMethodManager) C4665a.m20958c().m20959a().getSystemService("input_method");
        if (inputMethodManager == null || (editText = this.f29860m) == null) {
            return;
        }
        boolean zRequestFocus = editText.requestFocus();
        if (enumC7268i2.m38111a()) {
            enumC7268i2.m38105a("BNInputDialog", "showSoftInput: " + zRequestFocus);
        }
        if (zRequestFocus) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        String strTrim;
        View view;
        EditText editText;
        Runnable runnable;
        super.dismiss();
        EditText editText2 = this.f29860m;
        if (editText2 != null && (runnable = this.f29866s) != null) {
            editText2.removeCallbacks(runnable);
        }
        if (this.f29863p == 2) {
            C6466d.m31543a(false);
        }
        SoftKeyboardStateHelper softKeyboardStateHelper = this.f29852e;
        if (softKeyboardStateHelper != null) {
            softKeyboardStateHelper.onDestroy();
            this.f29852e = null;
        }
        EditText editText3 = this.f29860m;
        if (editText3 == null || this.f29859l == null) {
            strTrim = null;
        } else {
            strTrim = (editText3.getText() == null || TextUtils.isEmpty(this.f29860m.getText().toString())) ? null : this.f29860m.getText().toString().trim();
            this.f29859l.setVisibility(8);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNInputDialog", "dismiss: inputEtContainer gone");
            }
        }
        TextView textView = this.f29858k;
        if (textView != null && this.f29857j != null && (editText = this.f29860m) != null) {
            if (strTrim != null) {
                textView.setText(strTrim);
                this.f29858k.setTextColor(this.f29860m.getCurrentTextColor());
            } else if (editText.getHint() != null) {
                this.f29858k.setText((CharSequence) null);
                this.f29858k.setHint(this.f29860m.getHint());
                this.f29858k.setHintTextColor(this.f29860m.getCurrentHintTextColor());
            }
            this.f29857j.setVisibility(0);
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNInputDialog", "dismiss: inputTvContainer visible");
            }
        }
        if (this.f29854g != null && (view = this.f29856i) != null && this.f29862o != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f29856i);
            }
            if (this.f29855h == null) {
                this.f29855h = new ViewGroup.MarginLayoutParams(-1, this.f29856i.getHeight());
            }
            this.f29854g.removeView(this.f29862o);
            this.f29854g.addView(this.f29856i, this.f29861n, this.f29855h);
            this.f29854g = null;
            this.f29862o = null;
            this.f29855h = null;
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("BNInputDialog", "dismiss: remove placeholderView and add  inputView done");
            }
        }
        C6535b c6535b = this.f29864q;
        if (c6535b != null) {
            c6535b.m32576a();
            this.f29864q = null;
        }
    }

    @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
    public void onSoftKeyboardClosed() {
        SoftKeyboardStateHelper.SoftKeyboardStateListener softKeyboardStateListener = this.f29853f;
        if (softKeyboardStateListener != null) {
            softKeyboardStateListener.onSoftKeyboardClosed();
        }
    }

    @Override // com.baidu.navisdk.ui.widget.SoftKeyboardStateHelper.SoftKeyboardStateListener
    public void onSoftKeyboardOpened(int i10) {
        SoftKeyboardStateHelper.SoftKeyboardStateListener softKeyboardStateListener = this.f29853f;
        if (softKeyboardStateListener != null) {
            softKeyboardStateListener.onSoftKeyboardOpened(i10);
        }
        C6535b c6535b = this.f29864q;
        if (c6535b != null) {
            c6535b.m32578b();
        }
    }

    @Override // com.baidu.navisdk.ugc.dialog.DialogC6472f, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
    }
}
