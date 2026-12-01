package com.baidu.navisdk.pronavi.smallscreen.bucket.item;

import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6860d;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b;
import com.baidu.navisdk.pronavi.p154ui.speed.C6356a;
import com.baidu.navisdk.pronavi.smallscreen.speed.C5935a;
import com.baidu.navisdk.pronavi.smallscreen.speed.C5937c;
import com.baidu.navisdk.pronavi.smallscreen.utils.C5943a;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5924a extends C6010b {

    /* JADX INFO: renamed from: u */
    private final InterfaceC20227i f28106u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC20227i f28107v;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C5935a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28108a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C5978b c5978b) {
            super(0);
            this.f28108a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5935a invoke() {
            return new C5935a(this.f28108a, null, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C5937c> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5978b f28109a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C5978b c5978b) {
            super(0);
            this.f28109a = c5978b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5937c invoke() {
            return new C5937c(this.f28109a, null, 0, 6, null);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5924a(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
        c5978b.getClass();
        c6002c.getClass();
        lifecycleOwner.getClass();
        this.f28106u = C20228j.m95603a(new c(c5978b));
        this.f28107v = C20228j.m95603a(new b(c5978b));
        C5618y c5618y = (C5618y) c5978b.mo25969c(C5618y.class);
        if (c5618y != null) {
            c5618y.m27381d().observe(lifecycleOwner, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.smallscreen.bucket.item.d
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5924a.m28825a(this.f28116a, (C5618y.b) obj);
                }
            });
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b
    /* JADX INFO: renamed from: A */
    public C6356a mo28826A() {
        return (C6356a) this.f28106u.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b
    /* JADX INFO: renamed from: B */
    public int mo28827B() {
        return this.f28270a.m26176A().mo26157a(RouteGuideParams.RGKey.AssistInfo.Speed, C4662R.dimen.nsdk_rg_ss_2d_speed_view_size);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b
    /* JADX INFO: renamed from: a */
    public int mo28828a(C5618y c5618y) {
        return this.f28270a.m26176A().mo26157a(RouteGuideParams.RGKey.AssistInfo.Speed, C4662R.dimen.nsdk_rg_ss_green_speed_speed_text_size);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        C5943a c5943a = C5943a.f28130a;
        C5978b c5978b = this.f28270a;
        c5978b.getClass();
        return c5943a.m28892a(c5978b, C4662R.dimen.nsdk_rg_ss_navi_dimens_5dp);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b
    /* JADX INFO: renamed from: x */
    public int mo28829x() {
        return this.f28270a.m26176A().mo26157a("ace_speed", C4662R.dimen.nsdk_rg_ss_green_speed_height);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b
    /* JADX INFO: renamed from: y */
    public int mo28830y() {
        return this.f28270a.m26176A().mo26157a("ace_speed", C4662R.dimen.nsdk_rg_ss_green_speed_width);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.ace.C6010b
    /* JADX INFO: renamed from: z */
    public C6860d mo28831z() {
        return (C6860d) this.f28107v.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28825a(C5924a c5924a, C5618y.b bVar) {
        c5924a.getClass();
        c5924a.m29328E();
    }
}
