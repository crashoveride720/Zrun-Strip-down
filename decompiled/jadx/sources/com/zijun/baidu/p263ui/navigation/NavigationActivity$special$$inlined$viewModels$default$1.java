package com.zijun.baidu.p263ui.navigation;

import androidx.lifecycle.C1068z0;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p269d.ActivityC12919j;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationActivity$special$$inlined$viewModels$default$1 extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {
    final /* synthetic */ ActivityC12919j $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationActivity$special$$inlined$viewModels$default$1(ActivityC12919j activityC12919j) {
        super(0);
        this.$this_viewModels = activityC12919j;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // no.InterfaceC16556a
    public final C1068z0.c invoke() {
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }
}
