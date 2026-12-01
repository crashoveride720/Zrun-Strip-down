package com.baidu.navisdk.module.newguide.settings.viewholder;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.AbstractC1154b0;
import androidx.recyclerview.widget.C1163h;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.module.newguide.settings.C5144h;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.newguide.settings.voice.C5174a;
import com.baidu.navisdk.module.newguide.settings.voice.C5176c;
import com.baidu.navisdk.module.newguide.settings.voice.C5177d;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.recyclerview.RecycleViewDivider;
import com.baidu.navisdk.pronavi.jmode.p144ui.DialogC5717a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5167g extends C5144h.b {

    /* JADX INFO: renamed from: b */
    private final Context f25055b;

    /* JADX INFO: renamed from: c */
    private final View f25056c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5146a f25057d;

    /* JADX INFO: renamed from: e */
    private final TextView f25058e;

    /* JADX INFO: renamed from: f */
    private final RecyclerView f25059f;

    /* JADX INFO: renamed from: g */
    private final View f25060g;

    /* JADX INFO: renamed from: h */
    private final Group f25061h;

    /* JADX INFO: renamed from: i */
    private final TextView f25062i;

    /* JADX INFO: renamed from: j */
    private final C5177d.a f25063j;

    /* JADX INFO: renamed from: k */
    private final C5177d f25064k;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.g$b */
    public static final class b implements InterfaceC1017b0<ArrayList<C5176c>> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<C5176c> arrayList) {
            C5167g.this.m24198a(arrayList);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.g$c */
    public static final class c implements InterfaceC1017b0<C5176c> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5176c c5176c) {
            if (c5176c == null || !c5176c.m24355g()) {
                C5167g.this.f25061h.setVisibility(8);
            } else {
                C5167g.this.f25061h.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.g$d */
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5167g.this.m24204c().mo23979q().m24295s();
            C7411b.m39083r().m39087a("31.0.1.1604", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.g$e */
    public static final class e implements C5177d.a {
        public e() {
        }

        /* JADX INFO: renamed from: b */
        private final void m24208b(C5176c c5176c) {
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            if (voiceInterfaceImplProxyM21165o != null) {
                C5167g c5167g = C5167g.this;
                if (!voiceInterfaceImplProxyM21165o.getCurrentVoice().equals(c5176c.m24350c())) {
                    if (c5176c.m24355g() && !voiceInterfaceImplProxyM21165o.isTaskDownloadFinish(c5176c.m24350c())) {
                        voiceInterfaceImplProxyM21165o.downloadVoice(c5176c.m24350c(), 8, "BNRouteGuideFragment");
                    } else if ("putonghua99".equals(c5176c.m24350c()) || voiceInterfaceImplProxyM21165o.isTaskDownloadFinish(c5176c.m24350c())) {
                        TTSPlayerControl.stopVoiceTTSOutput();
                        voiceInterfaceImplProxyM21165o.switchVoice(c5176c.m24350c());
                    } else {
                        if (!C7257c0.m38017d(c5167g.m24205d())) {
                            TipTool.onCreateToastDialog(c5167g.m24205d(), "当前网络异常 ");
                            return;
                        }
                        voiceInterfaceImplProxyM21165o.downloadVoice(c5176c.m24350c());
                    }
                }
                C7411b.m39083r().m39086a("31.0.1.1606", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, c5176c.m24350c());
            }
        }

        @Override // com.baidu.navisdk.module.newguide.settings.voice.C5177d.a
        /* JADX INFO: renamed from: a */
        public void mo24209a(C5176c c5176c) {
            c5176c.getClass();
            if (C4678c.m21147p().m21165o() != null) {
                m24208b(c5176c);
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5167g(Context context, View view, C5144h.a aVar, View.OnClickListener onClickListener, BNSettingNewTextRadioGroup.InterfaceC5374a interfaceC5374a, InterfaceC5146a interfaceC5146a) {
        super(7, view, aVar);
        context.getClass();
        onClickListener.getClass();
        interfaceC5374a.getClass();
        interfaceC5146a.getClass();
        this.f25055b = context;
        this.f25056c = view;
        this.f25057d = interfaceC5146a;
        view.getClass();
        View viewFindViewById = view.findViewById(C4662R.id.more);
        viewFindViewById.getClass();
        this.f25058e = (TextView) viewFindViewById;
        view.getClass();
        View viewFindViewById2 = view.findViewById(C4662R.id.recyclerview);
        viewFindViewById2.getClass();
        this.f25059f = (RecyclerView) viewFindViewById2;
        view.getClass();
        View viewFindViewById3 = view.findViewById(C4662R.id.contentView);
        viewFindViewById3.getClass();
        this.f25060g = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C4662R.id.set_name_group);
        viewFindViewById4.getClass();
        this.f25061h = (Group) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C4662R.id.to_set);
        viewFindViewById5.getClass();
        this.f25062i = (TextView) viewFindViewById5;
        e eVar = new e();
        this.f25063j = eVar;
        this.f25064k = new C5177d(context, eVar);
        m24201e();
        m24203b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m24198a(ArrayList<C5176c> arrayList) {
        if (arrayList == null) {
            this.f25060g.setVisibility(8);
            return;
        }
        ArrayList<C5176c> arrayList2 = new ArrayList<>(arrayList);
        this.f25060g.setVisibility(0);
        C1163h.e eVarM6256c = C1163h.m6256c(new C5174a(this.f25064k.m24372b(), arrayList2), true);
        eVarM6256c.getClass();
        this.f25064k.m24371a(arrayList2);
        eVarM6256c.m6268c(this.f25064k);
    }

    /* JADX INFO: renamed from: e */
    private final void m24201e() {
        this.f25060g.setVisibility(8);
        RecyclerView.AbstractC1131m itemAnimator = this.f25059f.getItemAnimator();
        if (itemAnimator == null) {
            C3582i.m15514a("null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
            return;
        }
        ((AbstractC1154b0) itemAnimator).m6164R(false);
        this.f25064k.setHasStableIds(true);
        this.f25059f.setAdapter(this.f25064k);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f25055b);
        linearLayoutManager.setOrientation(0);
        this.f25059f.setLayoutManager(linearLayoutManager);
        this.f25059f.addItemDecoration(new RecycleViewDivider(this.f25055b, 0, C7080b.m37804d(C4662R.dimen.navi_dimens_6dp), C7080b.m37796b(C4662R.color.nsdk_rg_navi_frame_transparent)));
        m24202f();
        this.f25058e.setOnClickListener(new d());
        m24194a(this.f25061h, new View.OnClickListener() { // from class: com.baidu.navisdk.module.newguide.settings.viewholder.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5167g.m24196a(this.f25072a, view);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private final void m24202f() {
        String strM38134a = C7269i0.m38129a(this.f25055b).m38134a(SettingParams.Key.J_MODE_NAME, "");
        strM38134a.getClass();
        int length = strM38134a.length();
        TextView textView = this.f25062i;
        if (length > 0) {
            textView.setText(strM38134a.concat(" >"));
        } else {
            textView.setText("去设置 >");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24203b() {
        C5173a c5173aMo23979q = this.f25057d.mo23979q();
        LifecycleOwner lifecycleOwnerMo23980s = this.f25057d.mo23980s();
        if (C4820j.m21710e()) {
            c5173aMo23979q.m24287k().observe(lifecycleOwnerMo23980s, new b());
            c5173aMo23979q.m24265b().observe(lifecycleOwnerMo23980s, new c());
        }
    }

    /* JADX INFO: renamed from: d */
    public final Context m24205d() {
        return this.f25055b;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC5146a m24204c() {
        return this.f25057d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m24196a(final C5167g c5167g, View view) {
        c5167g.getClass();
        C7411b.m39083r().m39087a("31.0.1.1604", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        DialogC5717a dialogC5717a = new DialogC5717a(c5167g.f25055b);
        dialogC5717a.setTitleText("希望叶悠悠如何称呼我");
        dialogC5717a.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.baidu.navisdk.module.newguide.settings.viewholder.l
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C5167g.m24195a(this.f25073a, dialogInterface);
            }
        });
        dialogC5717a.show();
        C7411b.m39083r().mo21702a("31.0.1.1605", "1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m24195a(C5167g c5167g, DialogInterface dialogInterface) {
        c5167g.getClass();
        c5167g.m24202f();
    }

    /* JADX INFO: renamed from: a */
    private final void m24194a(Group group, View.OnClickListener onClickListener) {
        int[] referencedIds = group.getReferencedIds();
        referencedIds.getClass();
        for (int i10 : referencedIds) {
            group.getRootView().findViewById(i10).setOnClickListener(onClickListener);
        }
    }
}
