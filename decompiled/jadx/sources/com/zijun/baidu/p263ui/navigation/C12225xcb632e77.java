package com.zijun.baidu.p263ui.navigation;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.mapapi.model.LatLng;
import no.InterfaceC16571p;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationViewModel$setupGeoCoderListener$1$onGetReverseGeoCodeResult$1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$setupGeoCoderListener$1$onGetReverseGeoCodeResult$1", m71961f = "NavigationViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
public final class C12225xcb632e77 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ String $city;
    int label;
    final /* synthetic */ NavigationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12225xcb632e77(NavigationViewModel navigationViewModel, String str, InterfaceC2014e<? super C12225xcb632e77> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = navigationViewModel;
        this.$city = str;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new C12225xcb632e77(this.this$0, this.$city, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((C12225xcb632e77) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2524c.m10689f();
        if (this.label != 0) {
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        C20234p.m95621b(obj);
        InterfaceC2058w interfaceC2058w = this.this$0._cityName;
        String str = this.$city;
        str.getClass();
        interfaceC2058w.setValue(str);
        if (this.this$0._startPoint.getValue() == null && NavigationViewModel.currentLatLng != null) {
            InterfaceC2058w interfaceC2058w2 = this.this$0._startPoint;
            LatLng latLng = NavigationViewModel.currentLatLng;
            latLng.getClass();
            String str2 = this.$city;
            str2.getClass();
            interfaceC2058w2.setValue(new LocationInfo(latLng, "我的位置", str2));
        }
        return C20221e0.f100007a;
    }
}
