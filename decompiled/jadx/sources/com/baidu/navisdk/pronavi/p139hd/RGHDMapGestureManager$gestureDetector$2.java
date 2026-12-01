package com.baidu.navisdk.pronavi.p139hd;

import android.view.GestureDetector;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHDMapGestureManager$gestureDetector$2 extends AbstractC15528u implements InterfaceC16556a<GestureDetector> {
    final /* synthetic */ RGHDMapGestureManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHDMapGestureManager$gestureDetector$2(RGHDMapGestureManager rGHDMapGestureManager) {
        super(0);
        this.this$0 = rGHDMapGestureManager;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // no.InterfaceC16556a
    public final GestureDetector invoke() {
        return new GestureDetector(this.this$0.f27253c, this.this$0.m27411e());
    }
}
