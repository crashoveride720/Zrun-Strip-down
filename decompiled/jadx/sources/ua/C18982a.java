package ua;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ua.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C18982a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final Integer f96469a;

    /* JADX INFO: renamed from: b */
    public final Typeface f96470b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16567l<View, C20221e0> f96471c;

    public /* synthetic */ C18982a(Integer num, Typeface typeface, InterfaceC16567l interfaceC16567l, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : typeface, (i10 & 4) != 0 ? null : interfaceC16567l);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        view.getClass();
        InterfaceC16567l<View, C20221e0> interfaceC16567l = this.f96471c;
        if (interfaceC16567l != null) {
            interfaceC16567l.invoke(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        Integer num = this.f96469a;
        if (num != null) {
            textPaint.setColor(num.intValue());
        }
        Typeface typeface = this.f96470b;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18982a(Integer num, Typeface typeface, InterfaceC16567l<? super View, C20221e0> interfaceC16567l) {
        this.f96469a = num;
        this.f96470b = typeface;
        this.f96471c = interfaceC16567l;
    }
}
