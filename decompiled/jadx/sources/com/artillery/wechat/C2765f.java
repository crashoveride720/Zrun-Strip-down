package com.artillery.wechat;

import p379hq.C14420d;
import p614rp.C18237m;

/* JADX INFO: renamed from: com.artillery.wechat.f */
/* JADX INFO: loaded from: classes.dex */
public class C2765f extends AbstractC2746d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2765f(C14420d c14420d) {
        super(c14420d);
        c14420d.getClass();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2765f m11986a(C2765f c2765f, String str, Object obj, boolean z10, int i10, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: add");
            return null;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return c2765f.m11987b(str, obj, z10);
    }

    /* JADX INFO: renamed from: b */
    public final C2765f m11987b(String str, Object obj, boolean z10) {
        str.getClass();
        if (z10) {
            ((C14420d) m11858h()).mo75347l(str, obj);
        }
        return this;
    }
}
