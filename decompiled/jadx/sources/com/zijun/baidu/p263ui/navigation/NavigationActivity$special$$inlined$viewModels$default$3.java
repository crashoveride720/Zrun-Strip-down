package com.zijun.baidu.p263ui.navigation;

import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p269d.ActivityC12919j;
import p448l2.AbstractC15623a;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationActivity$special$$inlined$viewModels$default$3 extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {
    final /* synthetic */ InterfaceC16556a $extrasProducer;
    final /* synthetic */ ActivityC12919j $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationActivity$special$$inlined$viewModels$default$3(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
        super(0);
        this.$extrasProducer = interfaceC16556a;
        this.$this_viewModels = activityC12919j;
    }

    @Override // no.InterfaceC16556a
    public final AbstractC15623a invoke() {
        AbstractC15623a abstractC15623a;
        InterfaceC16556a interfaceC16556a = this.$extrasProducer;
        return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : abstractC15623a;
    }
}
