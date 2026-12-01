package com.zijun.baidu.p263ui.navigation;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p035bp.InterfaceC2057v;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$routePlanWithBikeParam$1$onRoutePlanSuccess$1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$routePlanWithBikeParam$1$onRoutePlanSuccess$1", m71961f = "NavigationViewModel.kt", m71962l = {1048}, m71963m = "invokeSuspend")
public final class C12217xe015af4c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ int $naviMode;
    int label;
    final /* synthetic */ NavigationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12217xe015af4c(NavigationViewModel navigationViewModel, int i10, InterfaceC2014e<? super C12217xe015af4c> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = navigationViewModel;
        this.$naviMode = i10;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new C12217xe015af4c(this.this$0, this.$naviMode, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((C12217xe015af4c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM10689f = C2524c.m10689f();
        int i10 = this.label;
        if (i10 == 0) {
            C20234p.m95621b(obj);
            this.this$0._navigationState.setValue(NavigationState.NAVIGATING);
            InterfaceC2057v interfaceC2057v = this.this$0._uiEvents;
            NavigationViewModel.UiEvent.NavigateToGuide navigateToGuide = new NavigationViewModel.UiEvent.NavigateToGuide((NavigationType) this.this$0._navigationType.getValue(), this.$naviMode);
            this.label = 1;
            if (interfaceC2057v.emit(navigateToGuide, this) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        return C20221e0.f100007a;
    }
}
