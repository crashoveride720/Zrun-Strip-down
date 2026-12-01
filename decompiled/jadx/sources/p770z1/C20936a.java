package p770z1;

import android.text.Spanned;
import android.widget.TextView;

/* JADX INFO: renamed from: z1.a */
/* JADX INFO: loaded from: classes.dex */
public class C20936a {
    /* JADX INFO: renamed from: a */
    public static boolean m98116a(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence == null) != (charSequence2 == null)) {
            return true;
        }
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        if (length != charSequence2.length()) {
            return true;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m98117b(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (charSequence instanceof Spanned) {
                if (charSequence.equals(text)) {
                    return;
                }
            } else if (!m98116a(charSequence, text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m98118c(TextView textView, float f10) {
        textView.setTextSize(0, f10);
    }
}
