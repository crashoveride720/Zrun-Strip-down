package ml;

import bo.InterfaceC2014e;
import java.util.List;
import nl.C16499b;
import p035bp.InterfaceC2026d;
import p614rp.C18237m;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ml.f */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16060f {
    /* JADX INFO: renamed from: c */
    static /* synthetic */ InterfaceC2026d m81784c(InterfaceC16060f interfaceC16060f, int i10, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: queryById");
            return null;
        }
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return interfaceC16060f.mo81789g(i10);
    }

    /* JADX INFO: renamed from: b */
    Object mo81785b(InterfaceC2014e<? super Integer> interfaceC2014e);

    /* JADX INFO: renamed from: d */
    Object mo81786d(List<C16499b> list, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: e */
    Object mo81787e(C16499b c16499b, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: f */
    Object mo81788f(List<C16499b> list, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: g */
    InterfaceC2026d<List<C16499b>> mo81789g(int i10);

    /* JADX INFO: renamed from: h */
    Object mo81790h(InterfaceC2014e<? super List<C16499b>> interfaceC2014e);

    /* JADX INFO: renamed from: i */
    Object mo81791i(C16499b c16499b, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: j */
    Object mo81792j(C16499b c16499b, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
