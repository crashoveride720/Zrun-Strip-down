package com.artillery.wechat;

import p379hq.C14424h;
import p614rp.C18237m;

/* JADX INFO: renamed from: com.artillery.wechat.g */
/* JADX INFO: loaded from: classes.dex */
public class C2766g extends AbstractC2746d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2766g(C14424h c14424h) {
        super(c14424h);
        c14424h.getClass();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2766g m11988a(C2766g c2766g, String str, Object obj, boolean z10, int i10, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: add");
            return null;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return c2766g.m11990b(str, obj, z10);
    }

    /* JADX INFO: renamed from: b */
    public final C2766g m11990b(String str, Object obj, boolean z10) {
        str.getClass();
        if (z10) {
            ((C14424h) m11858h()).mo75347l(str, obj);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final C2766g m11989b(String str) {
        str.getClass();
        ((C14424h) m11858h()).m75354C(str);
        return this;
    }
}
