package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$attr;
import androidx.core.view.C0834u;
import androidx.lifecycle.C1021c1;
import p269d.C12911b0;
import p269d.DialogC12927r;
import p400j.AbstractC14702b;
import p430k5.C15242g;

/* JADX INFO: renamed from: androidx.appcompat.app.p */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0521p extends DialogC12927r implements InterfaceC0510e {

    /* JADX INFO: renamed from: d */
    public AbstractC0512g f1916d;

    /* JADX INFO: renamed from: e */
    public final C0834u.a f1917e;

    public DialogC0521p(Context context, int i10) {
        super(context, m1987e(context, i10));
        this.f1917e = new C0834u.a() { // from class: androidx.appcompat.app.o
            @Override // androidx.core.view.C0834u.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f1915a.m1990g(keyEvent);
            }
        };
        AbstractC0512g abstractC0512gM1988d = m1988d();
        abstractC0512gM1988d.mo1817Q(m1987e(context, i10));
        abstractC0512gM1988d.mo1882z(null);
    }

    /* JADX INFO: renamed from: e */
    public static int m1987e(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p269d.DialogC12927r, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1988d().mo1845e(view, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public AbstractC0512g m1988d() {
        if (this.f1916d == null) {
            this.f1916d = AbstractC0512g.m1970k(this, this);
        }
        return this.f1916d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m1988d().mo1789A();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C0834u.m4308e(this.f1917e, getWindow().getDecorView(), this, keyEvent);
    }

    /* JADX INFO: renamed from: f */
    public final void m1989f() {
        C1021c1.m5260a(getWindow().getDecorView(), this);
        C15242g.m78888a(getWindow().getDecorView(), this);
        C12911b0.m69755a(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i10) {
        return (T) m1988d().mo1860l(i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m1990g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: h */
    public boolean m1991h(int i10) {
        return m1988d().mo1803I(i10);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m1988d().mo1877w();
    }

    @Override // p269d.DialogC12927r, android.app.Dialog
    public void onCreate(Bundle bundle) {
        m1988d().mo1875v();
        super.onCreate(bundle);
        m1988d().mo1882z(bundle);
    }

    @Override // p269d.DialogC12927r, android.app.Dialog
    public void onStop() {
        super.onStop();
        m1988d().mo1799F();
    }

    @Override // androidx.appcompat.app.InterfaceC0510e
    public void onSupportActionModeFinished(AbstractC14702b abstractC14702b) {
    }

    @Override // androidx.appcompat.app.InterfaceC0510e
    public void onSupportActionModeStarted(AbstractC14702b abstractC14702b) {
    }

    @Override // androidx.appcompat.app.InterfaceC0510e
    public AbstractC14702b onWindowStartingSupportActionMode(AbstractC14702b.a aVar) {
        return null;
    }

    @Override // p269d.DialogC12927r, android.app.Dialog
    public void setContentView(int i10) {
        m1989f();
        m1988d().mo1806K(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(int i10) {
        super.setTitle(i10);
        m1988d().mo1819R(getContext().getString(i10));
    }

    @Override // p269d.DialogC12927r, android.app.Dialog
    public void setContentView(View view) {
        m1989f();
        m1988d().mo1808L(view);
    }

    @Override // p269d.DialogC12927r, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m1989f();
        m1988d().mo1810M(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m1988d().mo1819R(charSequence);
    }
}
