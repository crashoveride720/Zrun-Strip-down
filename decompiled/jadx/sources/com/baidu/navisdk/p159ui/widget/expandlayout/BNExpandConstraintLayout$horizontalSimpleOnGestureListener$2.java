package com.baidu.navisdk.p159ui.widget.expandlayout;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.umeng.commonsdk.statistics.UMErrorCode;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;

/* JADX INFO: loaded from: classes3.dex */
public final class BNExpandConstraintLayout$horizontalSimpleOnGestureListener$2 extends AbstractC15528u implements InterfaceC16556a<C72071> {
    final /* synthetic */ BNExpandConstraintLayout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNExpandConstraintLayout$horizontalSimpleOnGestureListener$2(BNExpandConstraintLayout bNExpandConstraintLayout) {
        super(0);
        this.this$0 = bNExpandConstraintLayout;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout$horizontalSimpleOnGestureListener$2$1] */
    @Override // no.InterfaceC16556a
    public final C72071 invoke() {
        final BNExpandConstraintLayout bNExpandConstraintLayout = this.this$0;
        return new GestureDetector.SimpleOnGestureListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.BNExpandConstraintLayout$horizontalSimpleOnGestureListener$2.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
                motionEvent.getClass();
                motionEvent2.getClass();
                float x10 = motionEvent.getX();
                float x11 = motionEvent2.getX();
                float f12 = x11 - x10;
                float f13 = UMErrorCode.E_UM_BE_NOT_MAINPROCESS;
                if (f12 > f13 && Math.abs(f10) > 0) {
                    bNExpandConstraintLayout.open(true);
                    bNExpandConstraintLayout.notifyOnFlingStatusChange(BNExpandConstraintLayout.State.OPEN);
                    return true;
                }
                if (x10 - x11 <= f13 || Math.abs(f10) <= 0) {
                    return false;
                }
                bNExpandConstraintLayout.close(true);
                bNExpandConstraintLayout.notifyOnFlingStatusChange(BNExpandConstraintLayout.State.CLOSE);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
                motionEvent.getClass();
                motionEvent2.getClass();
                if (Math.abs(f10) < 150.0f) {
                    return true;
                }
                bNExpandConstraintLayout.mHasScroll = true;
                return true;
            }
        };
    }
}
