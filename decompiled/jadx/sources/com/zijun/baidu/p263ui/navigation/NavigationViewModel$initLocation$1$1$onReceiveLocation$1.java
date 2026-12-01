package com.zijun.baidu.p263ui.navigation;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.model.LatLng;
import no.InterfaceC16571p;
import p035bp.InterfaceC2057v;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationViewModel$initLocation$1$1$onReceiveLocation$1", m71961f = "NavigationViewModel.kt", m71962l = {313}, m71963m = "invokeSuspend")
public final class NavigationViewModel$initLocation$1$1$onReceiveLocation$1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ LatLng $latLng;
    final /* synthetic */ BDLocation $location;
    int label;
    final /* synthetic */ NavigationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationViewModel$initLocation$1$1$onReceiveLocation$1(NavigationViewModel navigationViewModel, LatLng latLng, BDLocation bDLocation, InterfaceC2014e<? super NavigationViewModel$initLocation$1$1$onReceiveLocation$1> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = navigationViewModel;
        this.$latLng = latLng;
        this.$location = bDLocation;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new NavigationViewModel$initLocation$1$1$onReceiveLocation$1(this.this$0, this.$latLng, this.$location, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((NavigationViewModel$initLocation$1$1$onReceiveLocation$1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM10689f = C2524c.m10689f();
        int i10 = this.label;
        if (i10 == 0) {
            C20234p.m95621b(obj);
            this.this$0._currentLocation.setValue(new LocationInfo(this.$latLng, null, null, 6, null));
            if (this.this$0._startPoint.getValue() == null) {
                String addrStr = this.$location.getAddrStr();
                String city = this.$location.getCity();
                if (city == null) {
                    city = "深圳市";
                }
                if (addrStr == null || addrStr.length() == 0) {
                    this.this$0.latLngToAddress(this.$latLng);
                } else {
                    this.this$0._cityName.setValue(city);
                    this.this$0._startPoint.setValue(new LocationInfo(this.$latLng, "我的位置", city));
                }
            }
            if (this.this$0.firstLocation) {
                this.this$0.firstLocation = false;
                InterfaceC2057v interfaceC2057v = this.this$0._uiEvents;
                NavigationViewModel.UiEvent.ZoomMapToLocation zoomMapToLocation = new NavigationViewModel.UiEvent.ZoomMapToLocation(this.$latLng, 20.0f);
                this.label = 1;
                if (interfaceC2057v.emit(zoomMapToLocation, this) == objM10689f) {
                    return objM10689f;
                }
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
