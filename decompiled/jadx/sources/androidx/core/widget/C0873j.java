package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.C0765d;
import androidx.core.view.InterfaceC0799l0;

/* JADX INFO: renamed from: androidx.core.widget.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0873j implements InterfaceC0799l0 {
    /* JADX INFO: renamed from: b */
    public static CharSequence m4458b(Context context, ClipData.Item item, int i10) {
        if ((i10 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    /* JADX INFO: renamed from: c */
    public static void m4459c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // androidx.core.view.InterfaceC0799l0
    /* JADX INFO: renamed from: a */
    public C0765d mo4215a(View view, C0765d c0765d) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c0765d);
        }
        if (c0765d.m4118d() == 2) {
            return c0765d;
        }
        ClipData clipDataM4116b = c0765d.m4116b();
        int iM4117c = c0765d.m4117c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z10 = false;
        for (int i10 = 0; i10 < clipDataM4116b.getItemCount(); i10++) {
            CharSequence charSequenceM4458b = m4458b(context, clipDataM4116b.getItemAt(i10), iM4117c);
            if (charSequenceM4458b != null) {
                if (z10) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceM4458b);
                } else {
                    m4459c(editable, charSequenceM4458b);
                    z10 = true;
                }
            }
        }
        return null;
    }
}
