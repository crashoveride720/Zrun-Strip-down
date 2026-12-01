package com.zijun.zrun.p266ui.device.wechatremind;

import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1888s4;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import p789zl.C21295i;

/* JADX INFO: loaded from: classes5.dex */
public final class WhatsAppRemindActivity extends AbstractActivityC12349a<AbstractC1888s4> {
    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_whatsapp_remind;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        if (!C21295i.f103124a.m99218d()) {
            finish();
            return;
        }
        String string = getString(R.string.whatsapp_remind_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8726A.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
    }
}
