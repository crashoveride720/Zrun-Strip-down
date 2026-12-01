package com.baidu.navisdk.ugc.dialog;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.SoftKeyboardStateHelper;
import com.baidu.navisdk.ugc.quickinput.C6534a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Locale;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.dialog.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6468b {

    /* JADX INFO: renamed from: a */
    private View f29872a;

    /* JADX INFO: renamed from: b */
    private View f29873b;

    /* JADX INFO: renamed from: c */
    private TextView f29874c;

    /* JADX INFO: renamed from: d */
    private View f29875d;

    /* JADX INFO: renamed from: e */
    private EditText f29876e;

    /* JADX INFO: renamed from: f */
    private SoftKeyboardStateHelper.SoftKeyboardStateListener f29877f;

    /* JADX INFO: renamed from: g */
    private int f29878g = 0;

    /* JADX INFO: renamed from: h */
    public C6534a f29879h = new C6534a();

    /* JADX INFO: renamed from: i */
    public int f29880i = C4662R.color.ugc_rg_transparent;

    /* JADX INFO: renamed from: a */
    public void m31555a(int i10) {
        if (i10 == 1 || i10 == 2) {
            this.f29879h.f30698a = i10;
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38122e("UgcModule_Others", String.format(Locale.getDefault(), "BNInputDialogParams orientation value is %d, the value must %d or %d", Integer.valueOf(i10), 1, 2));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m31561b(int i10) {
        this.f29878g = i10;
        this.f29879h.f30703f = i10;
    }

    /* JADX INFO: renamed from: c */
    public void m31564c(View view) {
        this.f29872a = view;
    }

    /* JADX INFO: renamed from: d */
    public View m31565d() {
        return this.f29873b;
    }

    /* JADX INFO: renamed from: e */
    public View m31566e() {
        return this.f29872a;
    }

    /* JADX INFO: renamed from: f */
    public SoftKeyboardStateHelper.SoftKeyboardStateListener m31567f() {
        return this.f29877f;
    }

    /* JADX INFO: renamed from: g */
    public int m31568g() {
        return this.f29878g;
    }

    /* JADX INFO: renamed from: c */
    public TextView m31563c() {
        return this.f29874c;
    }

    /* JADX INFO: renamed from: b */
    public View m31560b() {
        return this.f29875d;
    }

    /* JADX INFO: renamed from: b */
    public void m31562b(View view) {
        this.f29873b = view;
    }

    /* JADX INFO: renamed from: a */
    public void m31556a(View view) {
        this.f29875d = view;
    }

    /* JADX INFO: renamed from: a */
    public EditText m31554a() {
        return this.f29876e;
    }

    /* JADX INFO: renamed from: a */
    public void m31557a(EditText editText) {
        this.f29876e = editText;
        this.f29879h.f30705h = editText;
    }

    /* JADX INFO: renamed from: a */
    public void m31559a(SoftKeyboardStateHelper.SoftKeyboardStateListener softKeyboardStateListener) {
        this.f29877f = softKeyboardStateListener;
    }

    /* JADX INFO: renamed from: a */
    public void m31558a(TextView textView) {
        this.f29874c = textView;
    }
}
