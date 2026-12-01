package com.zijun.baidu.p263ui.navigation;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$planDriveRoute$listener$1$onGetDrivingRouteResult$2 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$planDriveRoute$listener$1$onGetDrivingRouteResult$2", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
public final class C12212xbb117889 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ DrivingRouteLine $routeLine;
    int label;
    final /* synthetic */ NavigationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12212xbb117889(NavigationViewModel navigationViewModel, DrivingRouteLine drivingRouteLine, InterfaceC2014e<? super C12212xbb117889> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = navigationViewModel;
        this.$routeLine = drivingRouteLine;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new C12212xbb117889(this.this$0, this.$routeLine, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((C12212xbb117889) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2524c.m10689f();
        if (this.label != 0) {
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        C20234p.m95621b(obj);
        this.this$0._driveRouteLine.setValue(this.$routeLine);
        this.this$0._navigationState.setValue(NavigationState.READY);
        return C20221e0.f100007a;
    }
}
