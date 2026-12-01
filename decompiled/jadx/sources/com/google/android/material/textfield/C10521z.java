package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R$drawable;
import com.google.android.material.R$string;

/* JADX INFO: renamed from: com.google.android.material.textfield.z */
/* JADX INFO: loaded from: classes4.dex */
public class C10521z extends AbstractC10515t {

    /* JADX INFO: renamed from: e */
    public int f63849e;

    /* JADX INFO: renamed from: f */
    public EditText f63850f;

    /* JADX INFO: renamed from: g */
    public final View.OnClickListener f63851g;

    public C10521z(C10514s c10514s, int i10) {
        super(c10514s);
        this.f63849e = R$drawable.design_password_eye;
        this.f63851g = new View.OnClickListener() { // from class: com.google.android.material.textfield.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10521z.m61498v(this.f63848a, view);
            }
        };
        if (i10 != 0) {
            this.f63849e = i10;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m61498v(C10521z c10521z, View view) {
        EditText editText = c10521z.f63850f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        boolean zM61500w = c10521z.m61500w();
        EditText editText2 = c10521z.f63850f;
        if (zM61500w) {
            editText2.setTransformationMethod(null);
        } else {
            editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            c10521z.f63850f.setSelection(selectionEnd);
        }
        c10521z.m61425r();
    }

    /* JADX INFO: renamed from: x */
    public static boolean m61499x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: b */
    public void mo61424b(CharSequence charSequence, int i10, int i11, int i12) {
        m61425r();
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: c */
    public int mo61300c() {
        return R$string.password_toggle_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: d */
    public int mo61301d() {
        return this.f63849e;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo61303f() {
        return this.f63851g;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: l */
    public boolean mo61337l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: m */
    public boolean mo61338m() {
        return !m61500w();
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: n */
    public void mo61305n(EditText editText) {
        this.f63850f = editText;
        m61425r();
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: s */
    public void mo61307s() {
        if (m61499x(this.f63850f)) {
            this.f63850f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.AbstractC10515t
    /* JADX INFO: renamed from: u */
    public void mo61308u() {
        EditText editText = this.f63850f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m61500w() {
        EditText editText = this.f63850f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }
}
