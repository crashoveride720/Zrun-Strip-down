package p358h2;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.C0918c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: h2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C14107d implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final TextView f77905a;

    /* JADX INFO: renamed from: b */
    public C0918c.f f77906b;

    /* JADX INFO: renamed from: h2.d$a */
    public static class a extends C0918c.f {

        /* JADX INFO: renamed from: a */
        public final Reference<TextView> f77907a;

        /* JADX INFO: renamed from: b */
        public final Reference<C14107d> f77908b;

        public a(TextView textView, C14107d c14107d) {
            this.f77907a = new WeakReference(textView);
            this.f77908b = new WeakReference(c14107d);
        }

        @Override // androidx.emoji2.text.C0918c.f
        /* JADX INFO: renamed from: b */
        public void mo4701b() {
            CharSequence text;
            CharSequence charSequenceM4686p;
            super.mo4701b();
            TextView textView = this.f77907a.get();
            if (m74305c(textView, this.f77908b.get()) && textView.isAttachedToWindow() && text != (charSequenceM4686p = C0918c.m4673c().m4686p((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM4686p);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM4686p);
                textView.setText(charSequenceM4686p);
                if (charSequenceM4686p instanceof Spannable) {
                    C14107d.m74303b((Spannable) charSequenceM4686p, selectionStart, selectionEnd);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m74305c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public C14107d(TextView textView) {
        this.f77905a = textView;
    }

    /* JADX INFO: renamed from: b */
    public static void m74303b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C0918c.f m74304a() {
        if (this.f77906b == null) {
            this.f77906b = new a(this.f77905a, this);
        }
        return this.f77906b;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.f77905a.isInEditMode()) {
            return charSequence;
        }
        int iM4679e = C0918c.m4673c().m4679e();
        if (iM4679e != 0) {
            if (iM4679e == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.f77905a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return C0918c.m4673c().m4687q(charSequence, 0, charSequence.length());
            }
            if (iM4679e != 3) {
                return charSequence;
            }
        }
        C0918c.m4673c().m4690t(m74304a());
        return charSequence;
    }
}
