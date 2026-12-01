package com.zijun.baidu.p263ui.navigation;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$setupSuggestionListener$1$onGetSuggestionResult$1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$setupSuggestionListener$1$onGetSuggestionResult$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
public final class C12227xc98709cf extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ List<PoiItem> $poiItems;
    int label;
    final /* synthetic */ NavigationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12227xc98709cf(NavigationViewModel navigationViewModel, List<PoiItem> list, InterfaceC2014e<? super C12227xc98709cf> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = navigationViewModel;
        this.$poiItems = list;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new C12227xc98709cf(this.this$0, this.$poiItems, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((C12227xc98709cf) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2524c.m10689f();
        if (this.label != 0) {
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        C20234p.m95621b(obj);
        this.this$0._poiSearchResults.setValue(this.$poiItems);
        return C20221e0.f100007a;
    }
}
