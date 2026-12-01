package com.artillery.wechat.exts;

import androidx.annotation.Keep;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p687vo.C19604b0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes.dex */
public final class BasicTypeExtsKt {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ long m11963a(Long l10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return orEmpty(l10, j10);
    }

    @Keep
    public static final long orEmpty(Long l10, long j10) {
        return l10 != null ? l10.longValue() : j10;
    }

    @Keep
    public static final String orEmpty2String(Long l10, String str) {
        String string;
        str.getClass();
        return (l10 == null || (string = l10.toString()) == null) ? str : string;
    }

    @Keep
    public static final int orEmptyInt(String str, int i10) {
        Integer numM93802v;
        return (str == null || (numM93802v = C19604b0.m93802v(str)) == null) ? i10 : numM93802v.intValue();
    }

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

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m11964a(Long l10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        return orEmpty2String(l10, str);
    }
}
