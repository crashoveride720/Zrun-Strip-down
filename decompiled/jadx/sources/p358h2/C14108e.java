package p358h2;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.C0918c;

/* JADX INFO: renamed from: h2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C14108e implements KeyListener {

    /* JADX INFO: renamed from: a */
    public final KeyListener f77909a;

    /* JADX INFO: renamed from: b */
    public final a f77910b;

    /* JADX INFO: renamed from: h2.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public boolean m74306a(Editable editable, int i10, KeyEvent keyEvent) {
            return C0918c.m4675g(editable, i10, keyEvent);
        }
    }

    public C14108e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i10) {
        this.f77909a.clearMetaKeyState(view, editable, i10);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f77909a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f77910b.m74306a(editable, i10, keyEvent) || this.f77909a.onKeyDown(view, editable, i10, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f77909a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i10, KeyEvent keyEvent) {
        return this.f77909a.onKeyUp(view, editable, i10, keyEvent);
    }

    public C14108e(KeyListener keyListener, a aVar) {
        this.f77909a = keyListener;
        this.f77910b = aVar;
    }
}
