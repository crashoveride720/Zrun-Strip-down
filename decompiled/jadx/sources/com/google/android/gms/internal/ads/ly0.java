package com.google.android.gms.internal.ads;

import android.content.Context;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import ge.C13943a;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p370he.BinderC14297r;
import p370he.C14257b1;
import p370he.InterfaceC14275h1;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21135a1;
import p781zd.C21179l1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ly0 implements w21 {

    /* JADX INFO: renamed from: a */
    public static ly0 f52331a;

    /* JADX INFO: renamed from: h */
    public static synchronized ly0 m52538h(Context context, mg0 mg0Var, int i10, boolean z10, int i11, wz0 wz0Var) {
        try {
            ly0 ly0Var = f52331a;
            if (ly0Var != null) {
                return ly0Var;
            }
            long jMo89628b = C19070s.m92449o().mo89628b();
            b40.m46816a(context);
            if (((Boolean) w50.f58916e.m53280e()).booleanValue()) {
                m30.m52604a(context);
            }
            q63 q63VarM54610a = q63.m54610a(context);
            VersionInfoParcel versionInfoParcelM54612b = q63VarM54610a.m54612b(ModuleDescriptor.MODULE_VERSION, false, i11);
            q63VarM54610a.m54613c(mg0Var);
            m01 m01Var = new m01(null);
            my0 my0Var = new my0();
            my0Var.m53182a(versionInfoParcelM54612b);
            my0Var.m53183b(context);
            my0Var.m53184c(jMo89628b);
            m01Var.m52560a(new ny0(my0Var, null));
            m01Var.m52561b(new k11(wz0Var));
            ly0 ly0VarM52562c = m01Var.m52562c();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43638Qf)).booleanValue()) {
                C19070s.m92443i().m49414a(x83.m57770b(), ly0VarM52562c.mo46768e(), context);
                C19070s.m92443i().m49415b();
            }
            ((e72) ((b01) ly0VarM52562c).f43283v.mo45900p()).m48585a();
            ((ey0) ((b01) ly0VarM52562c).f43280u.mo45900p()).m48961a(context, versionInfoParcelM54612b);
            C19070s.m92446l().m57509j(context, versionInfoParcelM54612b, ly0VarM52562c.mo46768e());
            C19070s.m92448n().m58830a(context);
            C19070s.m92441g().m98850N(context);
            C19070s.m92441g().m98851O(context);
            C21179l1.m98898a(context);
            C19070s.m92445k().m52516a(context);
            C19070s.m92435a().m98877a(context);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44024mg)).booleanValue()) {
                String str = (String) C19327a0.m93451c().m58502d(b40.f44042ng);
                if (!str.isEmpty()) {
                    if (Arrays.asList(str.split(SystemInfoUtil.COMMA)).contains(context.getPackageName())) {
                        ly0VarM52562c.mo46769f().m54056a(C19070s.m92445k());
                    }
                }
            } else {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44006lg)).booleanValue()) {
                    ly0VarM52562c.mo46769f().m54056a(C19070s.m92445k());
                }
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44204wg)).booleanValue()) {
                ((C13943a) ((b01) ly0VarM52562c).f43265p.mo45900p()).m73768c();
            }
            ((C21135a1) ((b01) ly0VarM52562c).f43168C0.mo45900p()).m98776a();
            uo0.m56657b(context);
            C19070s.m92438d().m56282a(ly0VarM52562c.mo46768e());
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue()) {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44063p1)).booleanValue()) {
                    new ed2(context, versionInfoParcelM54612b, new C9396qz(new C9582vz(context)), new ic2(new ec2(context), (tf4) ((b01) ly0VarM52562c).f43238g.mo45900p())).m48670a(C19070s.m92446l().m57519t().mo98918R0());
                }
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43899fg)).booleanValue()) {
                ly0VarM52562c.mo46776o().m53337a();
            }
            f52331a = ly0VarM52562c;
            return ly0VarM52562c;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public static ly0 m52539i(Context context, mg0 mg0Var, int i10) {
        return m52538h(context, mg0Var, ModuleDescriptor.MODULE_VERSION, false, i10, new wz0());
    }

    /* JADX INFO: renamed from: A */
    public abstract InterfaceC14275h1 mo46755A();

    /* JADX INFO: renamed from: B */
    public abstract BinderC14297r mo46756B();

    /* JADX INFO: renamed from: C */
    public abstract C14257b1 mo46757C();

    /* JADX INFO: renamed from: D */
    public abstract ce2 mo46758D();

    /* JADX INFO: renamed from: E */
    public abstract t63 mo46759E();

    /* JADX INFO: renamed from: F */
    public abstract t52 mo46760F();

    /* JADX INFO: renamed from: G */
    public abstract kb3 mo46761G();

    /* JADX INFO: renamed from: H */
    public abstract zx2 mo46762H(ez2 ez2Var);

    @Override // com.google.android.gms.internal.ads.w21
    /* JADX INFO: renamed from: a */
    public final zx2 mo52540a(zzcch zzcchVar, int i10) {
        return mo46762H(new ez2(zzcchVar, i10));
    }

    /* JADX INFO: renamed from: b */
    public abstract c42 mo46765b();

    /* JADX INFO: renamed from: c */
    public abstract j63 mo46766c();

    /* JADX INFO: renamed from: d */
    public abstract q62 mo46767d();

    /* JADX INFO: renamed from: e */
    public abstract j22 mo46768e();

    /* JADX INFO: renamed from: f */
    public abstract oz1 mo46769f();

    /* JADX INFO: renamed from: g */
    public abstract mp0 mo46770g();

    /* JADX INFO: renamed from: j */
    public abstract Executor mo46771j();

    /* JADX INFO: renamed from: k */
    public abstract ScheduledExecutorService mo46772k();

    /* JADX INFO: renamed from: l */
    public abstract vh1 mo46773l();

    /* JADX INFO: renamed from: m */
    public abstract w11 mo46774m();

    /* JADX INFO: renamed from: n */
    public abstract ne3 mo46775n();

    /* JADX INFO: renamed from: o */
    public abstract na2 mo46776o();

    /* JADX INFO: renamed from: p */
    public abstract pa2 mo46777p();

    /* JADX INFO: renamed from: q */
    public abstract a81 mo46778q();

    /* JADX INFO: renamed from: r */
    public abstract l13 mo46779r();

    /* JADX INFO: renamed from: s */
    public abstract i61 mo46780s();

    /* JADX INFO: renamed from: t */
    public abstract vz2 mo46781t();

    /* JADX INFO: renamed from: u */
    public abstract pp1 mo46782u();

    @Override // com.google.android.gms.internal.ads.w21
    /* JADX INFO: renamed from: v */
    public final mp0 mo52541v() {
        return mo46770g();
    }

    /* JADX INFO: renamed from: w */
    public abstract c33 mo46783w();

    /* JADX INFO: renamed from: x */
    public abstract mq1 mo46784x();

    /* JADX INFO: renamed from: y */
    public abstract jy1 mo46785y();

    /* JADX INFO: renamed from: z */
    public abstract s43 mo46786z();
}
