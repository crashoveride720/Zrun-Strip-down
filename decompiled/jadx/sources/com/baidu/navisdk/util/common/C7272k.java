package com.baidu.navisdk.util.common;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11807bt;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p687vo.C19614g0;
import p687vo.C19626o;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C7272k {

    /* JADX INFO: renamed from: a */
    public static final C7272k f34785a = new C7272k();

    private C7272k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final CharSequence m38153a(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (TextUtils.isEmpty(charSequence)) {
            return "";
        }
        CharSequence charSequenceM93873J0 = charSequence;
        while (i10 < i11) {
            if (f34785a.m38154a(charSequence.charAt(i10))) {
                charSequenceM93873J0.getClass();
                charSequenceM93873J0 = C19614g0.m93873J0(charSequenceM93873J0, i10, i10 + 1, C11807bt.f67018aB);
            } else if (C19614g0.m93895a0("[犭凵巛冖氵廴纟讠礻亻钅宀亠忄辶弋饣刂阝冫卩疒艹疋豸冂匸扌丬屮衤勹彳彡]", charSequence, false, 2, null)) {
                charSequenceM93873J0.getClass();
                charSequenceM93873J0 = C19614g0.m93873J0(charSequenceM93873J0, i10, i10 + 1, C11807bt.f67018aB);
            }
            i10++;
        }
        charSequenceM93873J0.getClass();
        return new C19626o(C11807bt.f67018aB).m93976h(charSequenceM93873J0, "");
    }

    /* JADX INFO: renamed from: a */
    public final InputFilter m38156a() {
        return new InputFilter() { // from class: com.baidu.navisdk.util.common.y0
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
                return C7272k.m38153a(charSequence, i10, i11, spanned, i12, i13);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private final boolean m38154a(char c10) {
        Pattern patternCompile = Pattern.compile("[^一-龥]");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(String.valueOf(c10));
        matcher.getClass();
        return matcher.find();
    }
}
