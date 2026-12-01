package p358h2;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.C0918c;

/* JADX INFO: renamed from: h2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C14106c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final TextView f77903a;

    /* JADX INFO: renamed from: b */
    public final a f77904b;

    /* JADX INFO: renamed from: h2.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m74301a(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
            return C0918c.m4674f(inputConnection, editable, i10, i11, z10);
        }

        /* JADX INFO: renamed from: b */
        public void m74302b(EditorInfo editorInfo) {
            if (C0918c.m4677i()) {
                C0918c.m4673c().m4692v(editorInfo);
            }
        }
    }

    public C14106c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, a aVar) {
        super(inputConnection, false);
        this.f77903a = textView;
        this.f77904b = aVar;
        aVar.m74302b(editorInfo);
    }

    /* JADX INFO: renamed from: a */
    public final Editable m74300a() {
        return this.f77903a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        return this.f77904b.m74301a(this, m74300a(), i10, i11, false) || super.deleteSurroundingText(i10, i11);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        return this.f77904b.m74301a(this, m74300a(), i10, i11, true) || super.deleteSurroundingTextInCodePoints(i10, i11);
    }

    public C14106c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }
}
