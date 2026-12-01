package com.baidu.navisdk.p159ui.routeguide.brule;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.sceneguide.C4361b;
import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.C4466c;
import com.baidu.navisdk.behavrules.p125sp.C4504b;
import com.baidu.navisdk.behavrules.scene.C4500b;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.module.asr.EnumC4974d;
import com.baidu.navisdk.module.brule.C4987a;
import com.baidu.navisdk.module.brule.C4988b;
import com.baidu.navisdk.module.brule.business.C4990b;
import com.baidu.navisdk.module.brule.business.util.C4991a;
import com.baidu.navisdk.module.carlogo.control.C5009b;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5023f;
import com.baidu.navisdk.module.dynamicui.C5054b;
import com.baidu.navisdk.module.dynamicui.model.C5075b;
import com.baidu.navisdk.module.dynamicui.p129i.InterfaceC5072b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.brule.action.C6786a;
import com.baidu.navisdk.p159ui.routeguide.brule.action.C6787b;
import com.baidu.navisdk.p159ui.routeguide.brule.action.C6788c;
import com.baidu.navisdk.p159ui.routeguide.brule.data.C6791a;
import com.baidu.navisdk.p159ui.routeguide.brule.data.C6792b;
import com.baidu.navisdk.p159ui.routeguide.brule.event.C6793a;
import com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6794a;
import com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6795b;
import com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6796c;
import com.baidu.navisdk.p159ui.routeguide.brule.matchpage.C6797d;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6785a {

    /* JADX INFO: renamed from: b */
    private static C6785a f32148b;

    /* JADX INFO: renamed from: a */
    private C6793a f32149a = new C6793a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.a$a */
    public class a implements C4990b.b {
        public a(C6785a c6785a) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.a$b */
    public class b implements InterfaceC5072b {
        public b() {
        }

        @Override // com.baidu.navisdk.module.dynamicui.p129i.InterfaceC5072b
        /* JADX INFO: renamed from: a */
        public void mo23351a(C5075b c5075b) {
            C6785a.this.m34251a(c5075b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.a$c */
    public class c implements InterfaceC5023f {
        public c(C6785a c6785a) {
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5023f
        /* JADX INFO: renamed from: a */
        public void mo23051a(int i10, String str) {
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5023f
        /* JADX INFO: renamed from: b */
        public void mo23052b(int i10, String str) {
            C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
            if (c7008cM34236m != null) {
                c7008cM34236m.m37249e().mo21257a();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m34253c() {
        C5054b.m23304b().m23306a("tesla_voice_and_carlogo", new b());
    }

    /* JADX INFO: renamed from: d */
    public static C6785a m34254d() {
        if (f32148b == null) {
            f32148b = new C6785a();
        }
        return f32148b;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0084  */
    /* JADX INFO: renamed from: a */
    public void m34255a() {
        String str;
        C4504b.m19856a(C4665a.m20958c().m20959a()).m19859b();
        C4987a.m22820l().m22823a(System.currentTimeMillis());
        C4991a.m22843c().m22844a();
        BNRoutePlaner.getInstance().m20481a((AbstractC4584a) this.f32149a, true);
        if (this.f32149a.m34290a() == null) {
            this.f32149a.m34291b();
        }
        C4987a.m22820l().m22830h();
        C4466c.m19769c().m19772a(0);
        C4466c.m19769c().m19772a(2);
        Bundle bundle = new Bundle();
        bundle.putString("comefrom", String.valueOf(C4987a.m22820l().m22826d()));
        EnumC4974d.INSTANCE.m22777a("inNavi", bundle);
        String strM19243e = C4338e.m19198E().m19243e();
        if (strM19243e != null) {
            String[] strArrSplit = strM19243e.split("%");
            if (strArrSplit.length >= 1) {
                str = strArrSplit[0];
            } else {
                str = "";
            }
        } else {
            str = "";
        }
        C7411b.m39083r().m39087a("3.1.3", str, "", "");
        List<C4500b> listM19771a = C4466c.m19769c().m19771a();
        if (listM19771a != null) {
            Iterator<C4500b> it = listM19771a.iterator();
            while (it.hasNext()) {
                m34250a(it.next().m19846b());
            }
        }
        m34253c();
    }

    /* JADX INFO: renamed from: b */
    public void m34257b() {
        C4987a.m22820l().m22833k();
        C4991a.m22843c().m22845b();
        C4466c.m19769c().m19772a(Integer.MIN_VALUE);
        EnumC4974d.INSTANCE.m22777a("outNavi", null);
    }

    /* JADX INFO: renamed from: a */
    public void m34256a(Map<String, Object> map) {
        C4462a c4462aM22834a = C4988b.m22834a();
        m34250a(c4462aM22834a);
        C4990b.m22838a().m22842a(new a(this));
        C4990b.m22838a().m22841a(c4462aM22834a, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public void m34251a(C5075b c5075b) {
        String string;
        int iOptInt;
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o;
        String strOptString = null;
        try {
            JSONObject jSONObject = new JSONObject(c5075b.m23356a().m23358a());
            string = jSONObject.getString("voiceid");
            try {
                iOptInt = jSONObject.optInt("carlogoid");
                try {
                    strOptString = jSONObject.optString("carlogo_color");
                } catch (Exception e10) {
                    e = e10;
                    e.printStackTrace();
                }
            } catch (Exception e11) {
                e = e11;
                iOptInt = -1;
                e.printStackTrace();
                if (!TextUtils.isEmpty(string)) {
                    if (voiceInterfaceImplProxyM21165o.isTaskDownloadFinish(string)) {
                        voiceInterfaceImplProxyM21165o.switchVoice(string);
                    } else {
                        voiceInterfaceImplProxyM21165o.downloadVoice(string);
                    }
                }
                if (iOptInt != -1) {
                    new C5009b().m22960a(C7326b.m38528d().m38534b("carLogoSet"), iOptInt, strOptString, new c(this));
                }
            }
        } catch (Exception e12) {
            e = e12;
            string = null;
        }
        if (!TextUtils.isEmpty(string) && (voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o()) != null) {
            if (voiceInterfaceImplProxyM21165o.isTaskDownloadFinish(string)) {
                voiceInterfaceImplProxyM21165o.switchVoice(string);
            } else {
                voiceInterfaceImplProxyM21165o.downloadVoice(string);
            }
        }
        if (iOptInt != -1) {
            new C5009b().m22960a(C7326b.m38528d().m38534b("carLogoSet"), iOptInt, strOptString, new c(this));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34250a(C4462a c4462a) {
        if (c4462a == null) {
            return;
        }
        c4462a.m19748a(new C6795b());
        c4462a.m19748a(new C6794a());
        c4462a.m19748a(new C6797d());
        c4462a.m19748a(new C6796c());
        c4462a.m19750a(new C6791a());
        c4462a.m19750a(new C6792b());
        c4462a.m19745a(new C4361b());
        c4462a.m19745a(new C6787b());
        c4462a.m19745a(new C6788c());
        c4462a.m19745a(new C6786a());
    }
}
