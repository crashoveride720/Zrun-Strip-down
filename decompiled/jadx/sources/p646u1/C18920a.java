package p646u1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: u1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18920a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final int f96144a;

    /* JADX INFO: renamed from: b */
    public final C18939t f96145b;

    /* JADX INFO: renamed from: c */
    public final int f96146c;

    public C18920a(int i10, C18939t c18939t, int i11) {
        this.f96144a = i10;
        this.f96145b = c18939t;
        this.f96146c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f96144a);
        this.f96145b.m91970X(this.f96146c, bundle);
    }
}
