package p358h2;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C0918c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: h2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C14110g implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final EditText f77916a;

    /* JADX INFO: renamed from: b */
    public final boolean f77917b;

    /* JADX INFO: renamed from: c */
    public C0918c.f f77918c;

    /* JADX INFO: renamed from: d */
    public int f77919d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e */
    public int f77920e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f77921f = true;

    /* JADX INFO: renamed from: h2.g$a */
    public static class a extends C0918c.f {

        /* JADX INFO: renamed from: a */
        public final Reference<EditText> f77922a;

        public a(EditText editText) {
            this.f77922a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.C0918c.f
        /* JADX INFO: renamed from: b */
        public void mo4701b() {
            super.mo4701b();
            C14110g.m74325b(this.f77922a.get(), 1);
        }
    }

    public C14110g(EditText editText, boolean z10) {
        this.f77916a = editText;
        this.f77917b = z10;
    }

    /* JADX INFO: renamed from: b */
    public static void m74325b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0918c.m4673c().m4686p(editableText);
            C14107d.m74303b(editableText, selectionStart, selectionEnd);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0918c.f m74326a() {
        if (this.f77918c == null) {
            this.f77918c = new a(this.f77916a);
        }
        return this.f77918c;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* JADX INFO: renamed from: c */
    public void m74327c(boolean z10) {
        if (this.f77921f != z10) {
            if (this.f77918c != null) {
                C0918c.m4673c().m4691u(this.f77918c);
            }
            this.f77921f = z10;
            if (z10) {
                m74325b(this.f77916a, C0918c.m4673c().m4679e());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m74328d() {
        if (this.f77921f) {
            return (this.f77917b || C0918c.m4677i()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f77916a.isInEditMode() || m74328d() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM4679e = C0918c.m4673c().m4679e();
        if (iM4679e != 0) {
            if (iM4679e == 1) {
                C0918c.m4673c().m4689s((Spannable) charSequence, i10, i10 + i12, this.f77919d, this.f77920e);
                return;
            } else if (iM4679e != 3) {
                return;
            }
        }
        C0918c.m4673c().m4690t(m74326a());
    }
}
