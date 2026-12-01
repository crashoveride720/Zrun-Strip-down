package com.baidu.navisdk.pronavi.smallscreen.bucket.item;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6028b;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed.C6057b;
import com.baidu.navisdk.pronavi.p154ui.intervalspeed.C6197b;
import com.baidu.navisdk.pronavi.smallscreen.intervalSpeed.C5931a;
import com.baidu.navisdk.pronavi.smallscreen.utils.C5943a;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5925b extends C6028b {
    static {
        new a(null);
    }

    public C5925b(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6028b, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        C6057b.a aVarM29520d;
        viewGroup.getClass();
        context.getClass();
        if (m29414x() == null) {
            C5978b c5978b = this.f28270a;
            c5978b.getClass();
            m29412a(new C5931a(c5978b));
        }
        C6197b c6197bM29414x = m29414x();
        if (c6197bM29414x != null) {
            c6197bM29414x.m30283b(this.f28270a.m26182G());
        }
        C6197b c6197bM29414x2 = m29414x();
        c6197bM29414x2.getClass();
        C5978b c5978b2 = this.f28270a;
        c5978b2.getClass();
        C6057b c6057b = (C6057b) this.f28270a.mo25969c(C6057b.class);
        if (c6057b == null || (aVarM29520d = c6057b.m29520d()) == null) {
            aVarM29520d = C6057b.a.COMMON;
        }
        return c6197bM29414x2.m30277a(c5978b2, viewGroup, 1, aVarM29520d);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6028b, com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: b */
    public int mo28705b(int i10, int i11) {
        C5943a c5943a = C5943a.f28130a;
        C5978b c5978b = this.f28270a;
        c5978b.getClass();
        return c5943a.m28892a(c5978b, C4662R.dimen.nsdk_rg_ss_navi_dimens_5dp);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.intervalspeed.C6028b
    /* JADX INFO: renamed from: y */
    public void mo28832y() {
        C6197b c6197bM29414x = m29414x();
        if (c6197bM29414x != null) {
            c6197bM29414x.m30287h();
        }
        this.f28270a.m20786j().m19141e("RGSSBucketGroupComponent").m19123a(1017).m19124a((Object) 52).m19126a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.bucket.item.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
