package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import p646u1.C18922c;
import p646u1.C18939t;

/* JADX INFO: renamed from: com.google.android.material.textfield.t */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10515t {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f63798a;

    /* JADX INFO: renamed from: b */
    public final C10514s f63799b;

    /* JADX INFO: renamed from: c */
    public final Context f63800c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f63801d;

    public AbstractC10515t(C10514s c10514s) {
        this.f63798a = c10514s.f63768a;
        this.f63799b = c10514s;
        this.f63800c = c10514s.getContext();
        this.f63801d = c10514s.m61404r();
    }

    /* JADX INFO: renamed from: a */
    public void mo61299a(Editable editable) {
    }

    /* JADX INFO: renamed from: b */
    public void mo61424b(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* JADX INFO: renamed from: c */
    public int mo61300c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int mo61301d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo61302e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo61303f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public View.OnFocusChangeListener mo61304g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public C18922c.a mo61333h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo61334i(int i10) {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo61335j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo61336k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo61337l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo61338m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void mo61305n(EditText editText) {
    }

    /* JADX INFO: renamed from: o */
    public void mo61339o(View view, C18939t c18939t) {
    }

    /* JADX INFO: renamed from: p */
    public void mo61340p(View view, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: q */
    public void mo61306q(boolean z10) {
    }

    /* JADX INFO: renamed from: r */
    public final void m61425r() {
        this.f63799b.m61361L(false);
    }

    /* JADX INFO: renamed from: s */
    public void mo61307s() {
    }

    /* JADX INFO: renamed from: t */
    public boolean mo61341t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public void mo61308u() {
    }
}
