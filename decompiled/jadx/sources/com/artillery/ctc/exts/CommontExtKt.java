package com.artillery.ctc.exts;

import androidx.annotation.Keep;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes.dex */
public final class CommontExtKt {
    @Keep
    public static final void tryCatch(InterfaceC16567l<? super Exception, C20221e0> interfaceC16567l, InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16567l.getClass();
        interfaceC16556a.getClass();
        try {
            interfaceC16556a.invoke();
        } catch (Exception e10) {
            interfaceC16567l.invoke(e10);
        }
    }
}
