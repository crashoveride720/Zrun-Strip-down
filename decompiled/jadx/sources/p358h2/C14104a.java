package p358h2;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import p630t1.C18595i;

/* JADX INFO: renamed from: h2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C14104a {

    /* JADX INFO: renamed from: a */
    public final b f77895a;

    /* JADX INFO: renamed from: b */
    public int f77896b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    public int f77897c = 0;

    /* JADX INFO: renamed from: h2.a$a */
    public static class a extends b {

        /* JADX INFO: renamed from: a */
        public final EditText f77898a;

        /* JADX INFO: renamed from: b */
        public final C14110g f77899b;

        public a(EditText editText, boolean z10) {
            this.f77898a = editText;
            C14110g c14110g = new C14110g(editText, z10);
            this.f77899b = c14110g;
            editText.addTextChangedListener(c14110g);
            editText.setEditableFactory(C14105b.getInstance());
        }

        @Override // p358h2.C14104a.b
        /* JADX INFO: renamed from: a */
        public KeyListener mo74297a(KeyListener keyListener) {
            if (keyListener instanceof C14108e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C14108e(keyListener);
        }

        @Override // p358h2.C14104a.b
        /* JADX INFO: renamed from: b */
        public InputConnection mo74298b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof C14106c ? inputConnection : new C14106c(this.f77898a, inputConnection, editorInfo);
        }

        @Override // p358h2.C14104a.b
        /* JADX INFO: renamed from: c */
        public void mo74299c(boolean z10) {
            this.f77899b.m74327c(z10);
        }
    }

    /* JADX INFO: renamed from: h2.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public KeyListener mo74297a(KeyListener keyListener) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public InputConnection mo74298b(InputConnection inputConnection, EditorInfo editorInfo) {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo74299c(boolean z10) {
            throw null;
        }
    }

    public C14104a(EditText editText, boolean z10) {
        C18595i.m90008h(editText, "editText cannot be null");
        this.f77895a = new a(editText, z10);
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m74294a(KeyListener keyListener) {
        return this.f77895a.mo74297a(keyListener);
    }

    /* JADX INFO: renamed from: b */
    public InputConnection m74295b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f77895a.mo74298b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: c */
    public void m74296c(boolean z10) {
        this.f77895a.mo74299c(z10);
    }
}
