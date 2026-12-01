package com.zijun.zrun.p266ui.device.smartRemind;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.AbstractC0901o;
import androidx.lifecycle.C1049q;
import bm.AbstractC1886s2;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.smartRemind.RemindSettingActivity;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p711wm.AbstractC19767p;
import p711wm.C19759j;
import p711wm.C19762k0;
import p711wm.C19776y;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class RemindSettingActivity extends AbstractActivityC12349a<AbstractC1886s2> {

    /* JADX INFO: renamed from: h */
    public int f71584h;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.smartRemind.RemindSettingActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.RemindSettingActivity$init$1$1", m71961f = "RemindSettingActivity.kt", m71962l = {57}, m71963m = "invokeSuspend")
    public static final class C12631a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71585h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractC19767p<? extends AbstractC0901o> f71586i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RemindSettingActivity f71587j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12631a(AbstractC19767p<? extends AbstractC0901o> abstractC19767p, RemindSettingActivity remindSettingActivity, InterfaceC2014e<? super C12631a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71586i = abstractC19767p;
            this.f71587j = remindSettingActivity;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12631a(this.f71586i, this.f71587j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12631a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71585h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC19767p<? extends AbstractC0901o> abstractC19767p = this.f71586i;
                    this.f71585h = 1;
                    if (abstractC19767p.mo94270s(this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("RemindSetting").mo80955c(e10, "保存提醒设置失败", new Object[0]);
            }
            this.f71587j.finish();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68594K(RemindSettingActivity remindSettingActivity, AbstractC19767p abstractC19767p, View view) {
        C20852i.m97865d(C1049q.m5330a(remindSettingActivity), null, null, new C12631a(abstractC19767p, remindSettingActivity, null), 3, null);
    }

    /* JADX INFO: renamed from: M */
    public final void m68595M(int i10) {
        this.f71584h = i10;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_remind_setting;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        final AbstractC19767p c19762k0;
        int i10 = this.f71584h;
        if (i10 == SmartRemindActivity.EnumC12633b.TARGET.ordinal()) {
            String string = getString(R.string.smart_remind_target_remind);
            string.getClass();
            Toolbar toolbar = getMBind().f8713B.f8961D;
            toolbar.getClass();
            m66921J(string, toolbar);
            c19762k0 = new C19762k0();
        } else if (i10 == SmartRemindActivity.EnumC12633b.DRINK.ordinal()) {
            String string2 = getString(R.string.smart_remind_drink_remind);
            string2.getClass();
            Toolbar toolbar2 = getMBind().f8713B.f8961D;
            toolbar2.getClass();
            m66921J(string2, toolbar2);
            c19762k0 = new C19759j();
        } else if (i10 == SmartRemindActivity.EnumC12633b.SEDENTARY.ordinal()) {
            String string3 = getString(R.string.smart_remind_sedentary_remind);
            string3.getClass();
            Toolbar toolbar3 = getMBind().f8713B.f8961D;
            toolbar3.getClass();
            m66921J(string3, toolbar3);
            c19762k0 = new C19776y();
        } else {
            String string4 = getString(R.string.smart_remind_target_remind);
            string4.getClass();
            Toolbar toolbar4 = getMBind().f8713B.f8961D;
            toolbar4.getClass();
            m66921J(string4, toolbar4);
            c19762k0 = new C19762k0();
        }
        getMBind().f8713B.f8958A.setVisibility(0);
        getMBind().f8713B.f8958A.setImageResource(R.mipmap.sure_icon);
        getMBind().f8713B.f8958A.setOnClickListener(new View.OnClickListener() { // from class: wm.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RemindSettingActivity.m68594K(this.f98507a, c19762k0, view);
            }
        });
        getSupportFragmentManager().m4873p().m5113b(R.id.frame, c19762k0).mo4963h();
    }
}
