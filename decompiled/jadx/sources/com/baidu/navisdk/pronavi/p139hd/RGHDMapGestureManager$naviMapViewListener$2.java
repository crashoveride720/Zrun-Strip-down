package com.baidu.navisdk.pronavi.p139hd;

import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.NaviMapViewListener;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHDMapGestureManager$naviMapViewListener$2 extends AbstractC15528u implements InterfaceC16556a<C56241> {
    final /* synthetic */ RGHDMapGestureManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHDMapGestureManager$naviMapViewListener$2(RGHDMapGestureManager rGHDMapGestureManager) {
        super(0);
        this.this$0 = rGHDMapGestureManager;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.baidu.navisdk.pronavi.hd.RGHDMapGestureManager$naviMapViewListener$2$1] */
    @Override // no.InterfaceC16556a
    public final C56241 invoke() {
        final RGHDMapGestureManager rGHDMapGestureManager = this.this$0;
        return new NaviMapViewListener() { // from class: com.baidu.navisdk.pronavi.hd.RGHDMapGestureManager$naviMapViewListener$2.1
            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void onAction(int i10, Object obj) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDMapGesture", "onAction " + i10 + " and " + obj);
                }
                rGHDMapGestureManager.m27403a(i10, obj);
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public boolean onItemClick(String str, int i10, int i11) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (!enumC7268i.m38120d()) {
                    return false;
                }
                enumC7268i.m38122e("RGHDMapGesture", "onItemClick " + str + ',' + i10 + ',' + i11);
                return false;
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void onMapAnimationFinish() {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDMapGesture", "onMapAnimationFinish");
                }
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void onMapRenderModeChange(int i10) {
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public Point onTapInterception(Point point) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDMapGesture", "onTapInterception " + point);
                }
                return point;
            }

            @Override // com.baidu.platform.comapi.map.NaviMapViewListener
            public void resizeScreen(int i10, int i11) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHDMapGesture", "resizeScreen " + i10 + ',' + i11);
                }
            }
        };
    }
}
