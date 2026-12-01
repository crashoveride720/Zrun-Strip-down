package com.zijun.zrun.p266ui.device.notification;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1753i2;
import bm.AbstractC1894sa;
import cm.C2292s0;
import cm.EnumC2294t0;
import com.baidu.android.common.util.DeviceId;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.notification.NotificationActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p585ql.C17762r;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p739xn.C20221e0;
import p739xn.C20238t;
import p765yn.C20795m0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class NotificationActivity extends AbstractActivityC12349a<AbstractC1753i2> {

    /* JADX INFO: renamed from: h */
    public final Map<EnumC2294t0, Integer> f71096h = C20795m0.m97645k(C20238t.m95628a(EnumC2294t0.CALL, 0), C20238t.m95628a(EnumC2294t0.SMS, 1), C20238t.m95628a(EnumC2294t0.QQ, 2), C20238t.m95628a(EnumC2294t0.WECHAT, 3), C20238t.m95628a(EnumC2294t0.FACEBOOK, 4), C20238t.m95628a(EnumC2294t0.X, 5), C20238t.m95628a(EnumC2294t0.WHATSAPP, 6), C20238t.m95628a(EnumC2294t0.INSTAGRAM, 7), C20238t.m95628a(EnumC2294t0.LINKEDIN, 8), C20238t.m95628a(EnumC2294t0.MESSENGER, 9), C20238t.m95628a(EnumC2294t0.SKYPE, 10), C20238t.m95628a(EnumC2294t0.LINE, 11), C20238t.m95628a(EnumC2294t0.ALIPAY, 12), C20238t.m95628a(EnumC2294t0.TAOBAO, 13), C20238t.m95628a(EnumC2294t0.KAKAO_TALK, 15), C20238t.m95628a(EnumC2294t0.SNAPCHAT, 16), C20238t.m95628a(EnumC2294t0.GMAIL, 17), C20238t.m95628a(EnumC2294t0.REDBOOK, 18), C20238t.m95628a(EnumC2294t0.TITOK, 19), C20238t.m95628a(EnumC2294t0.KUAISHOU, 20), C20238t.m95628a(EnumC2294t0.WEIBO, 21), C20238t.m95628a(EnumC2294t0.FENG_HUANG, 22), C20238t.m95628a(EnumC2294t0.XMLY, 23), C20238t.m95628a(EnumC2294t0.MEITUAN, 24), C20238t.m95628a(EnumC2294t0.DD, 25), C20238t.m95628a(EnumC2294t0.ZALO, 26), C20238t.m95628a(EnumC2294t0.DING_DING, 27), C20238t.m95628a(EnumC2294t0.OTHER, 31));

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68216K(final NotificationActivity notificationActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: um.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(NotificationActivity.m68218N((C2292s0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2292s0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2292s0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2292s0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: um.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return NotificationActivity.m68219O((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.switch_s, new InterfaceC16571p() { // from class: um.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return NotificationActivity.m68217M(this.f96875a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: M */
    public static C20221e0 m68217M(NotificationActivity notificationActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2292s0 c2292s0 = (C2292s0) aVar.m93082k();
        c2292s0.m9573e(!c2292s0.m9572d());
        C21275b0 c21275b0 = C21275b0.f103086a;
        int iM99171i = c21275b0.m99171i("notify_value", 0);
        Integer num = notificationActivity.f71096h.get(c2292s0.m9571c());
        C21328y0.a aVar2 = C21328y0.f103277a;
        num.getClass();
        int iM99422r = aVar2.m99422r(iM99171i, num.intValue(), c2292s0.m9572d() ? 1 : 0);
        C17762r.f90892k1.m86958a().m86846X3(iM99422r);
        c21275b0.m99175p("notify_value", Integer.valueOf(iM99422r));
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static int m68218N(C2292s0 c2292s0, int i10) {
        c2292s0.getClass();
        return R.layout.item_notification;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m68219O(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1894sa abstractC1894sa = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1894sa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1894sa)) {
                    objInvoke = null;
                }
                AbstractC1894sa abstractC1894sa2 = (AbstractC1894sa) objInvoke;
                aVar.m93086o(abstractC1894sa2);
                abstractC1894sa = abstractC1894sa2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1894sa = (AbstractC1894sa) (interfaceC18964aM93084m instanceof AbstractC1894sa ? interfaceC18964aM93084m : null);
        }
        if (abstractC1894sa != null) {
            C2292s0 c2292s0 = (C2292s0) aVar.m93082k();
            abstractC1894sa.f8755A.setImageResource(c2292s0.m9569a());
            abstractC1894sa.f8756B.setText(c2292s0.m9570b());
            abstractC1894sa.f8757C.setChecked(c2292s0.m9572d());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    private final List<C2292s0> m68220P() {
        ArrayList arrayList = new ArrayList();
        C21275b0 c21275b0 = C21275b0.f103086a;
        int iM99171i = c21275b0.m99171i("notify_value", 0);
        int iM99171i2 = c21275b0.m99171i("notify_support", 0);
        C21328y0.a aVar = C21328y0.f103277a;
        int iM99411g = aVar.m99411g(iM99171i, 0);
        EnumC2294t0 enumC2294t0 = EnumC2294t0.CALL;
        String string = getString(R.string.notify_call);
        string.getClass();
        arrayList.add(new C2292s0(enumC2294t0, string, R.mipmap.notify_call_icon, iM99411g == 1));
        int iM99411g2 = aVar.m99411g(iM99171i, 1);
        EnumC2294t0 enumC2294t1 = EnumC2294t0.SMS;
        String string2 = getString(R.string.notify_sms);
        string2.getClass();
        arrayList.add(new C2292s0(enumC2294t1, string2, R.mipmap.notify_sms_icon, iM99411g2 == 1));
        int iM99411g3 = aVar.m99411g(iM99171i, 2);
        EnumC2294t0 enumC2294t2 = EnumC2294t0.QQ;
        String string3 = getString(R.string.notify_qq);
        string3.getClass();
        arrayList.add(new C2292s0(enumC2294t2, string3, R.mipmap.notify_qq_icon, iM99411g3 == 1));
        int iM99411g4 = aVar.m99411g(iM99171i, 3);
        EnumC2294t0 enumC2294t3 = EnumC2294t0.WECHAT;
        String string4 = getString(R.string.notify_wechat);
        string4.getClass();
        arrayList.add(new C2292s0(enumC2294t3, string4, R.mipmap.notify_wechat_icon, iM99411g4 == 1));
        int iM99411g5 = aVar.m99411g(iM99171i, 4);
        EnumC2294t0 enumC2294t4 = EnumC2294t0.FACEBOOK;
        String string5 = getString(R.string.notify_facebook);
        string5.getClass();
        arrayList.add(new C2292s0(enumC2294t4, string5, R.mipmap.notify_facebook_icon, iM99411g5 == 1));
        int iM99411g6 = aVar.m99411g(iM99171i, 5);
        EnumC2294t0 enumC2294t5 = EnumC2294t0.X;
        String string6 = getString(R.string.notify_x);
        string6.getClass();
        arrayList.add(new C2292s0(enumC2294t5, string6, R.mipmap.notify_x_icon, iM99411g6 == 1));
        int iM99411g7 = aVar.m99411g(iM99171i, 6);
        EnumC2294t0 enumC2294t6 = EnumC2294t0.WHATSAPP;
        String string7 = getString(R.string.notify_whatsapp);
        string7.getClass();
        arrayList.add(new C2292s0(enumC2294t6, string7, R.mipmap.notify_whatsapp_icon, iM99411g7 == 1));
        int iM99411g8 = aVar.m99411g(iM99171i, 7);
        EnumC2294t0 enumC2294t7 = EnumC2294t0.INSTAGRAM;
        String string8 = getString(R.string.notify_instagram);
        string8.getClass();
        arrayList.add(new C2292s0(enumC2294t7, string8, R.mipmap.notify_instagram_icon, iM99411g8 == 1));
        int iM99411g9 = aVar.m99411g(iM99171i, 8);
        EnumC2294t0 enumC2294t8 = EnumC2294t0.LINKEDIN;
        String string9 = getString(R.string.notify_linkedin);
        string9.getClass();
        arrayList.add(new C2292s0(enumC2294t8, string9, R.mipmap.notify_linkedin_icon, iM99411g9 == 1));
        int iM99411g10 = aVar.m99411g(iM99171i, 9);
        EnumC2294t0 enumC2294t9 = EnumC2294t0.MESSENGER;
        String string10 = getString(R.string.notify_messenger);
        string10.getClass();
        arrayList.add(new C2292s0(enumC2294t9, string10, R.mipmap.notify_messenger_icon, iM99411g10 == 1));
        int iM99411g11 = aVar.m99411g(iM99171i, 10);
        EnumC2294t0 enumC2294t10 = EnumC2294t0.SKYPE;
        String string11 = getString(R.string.notify_skye);
        string11.getClass();
        arrayList.add(new C2292s0(enumC2294t10, string11, R.mipmap.notify_skype_icon, iM99411g11 == 1));
        int iM99411g12 = aVar.m99411g(iM99171i, 11);
        EnumC2294t0 enumC2294t11 = EnumC2294t0.LINE;
        String string12 = getString(R.string.notify_line);
        string12.getClass();
        arrayList.add(new C2292s0(enumC2294t11, string12, R.mipmap.notify_line_icon, iM99411g12 == 1));
        int iM99411g13 = aVar.m99411g(iM99171i, 12);
        EnumC2294t0 enumC2294t12 = EnumC2294t0.ALIPAY;
        String string13 = getString(R.string.notify_alipay);
        string13.getClass();
        arrayList.add(new C2292s0(enumC2294t12, string13, R.mipmap.notify_alipay_icon, iM99411g13 == 1));
        int iM99411g14 = aVar.m99411g(iM99171i, 13);
        EnumC2294t0 enumC2294t13 = EnumC2294t0.TAOBAO;
        String string14 = getString(R.string.notify_taobao);
        string14.getClass();
        arrayList.add(new C2292s0(enumC2294t13, string14, R.mipmap.notify_taobao_icon, iM99411g14 == 1));
        int iM99411g15 = aVar.m99411g(iM99171i, 15);
        EnumC2294t0 enumC2294t14 = EnumC2294t0.KAKAO_TALK;
        String string15 = getString(R.string.notify_kakao_talk);
        string15.getClass();
        arrayList.add(new C2292s0(enumC2294t14, string15, R.mipmap.notify_kakaotalk_icon, iM99411g15 == 1));
        int iM99411g16 = aVar.m99411g(iM99171i, 16);
        EnumC2294t0 enumC2294t15 = EnumC2294t0.SNAPCHAT;
        String string16 = getString(R.string.notify_snapchat);
        string16.getClass();
        arrayList.add(new C2292s0(enumC2294t15, string16, R.mipmap.notify_snapchat_icon, iM99411g16 == 1));
        int iM99411g17 = aVar.m99411g(iM99171i, 17);
        EnumC2294t0 enumC2294t16 = EnumC2294t0.GMAIL;
        String string17 = getString(R.string.notify_gmail);
        string17.getClass();
        arrayList.add(new C2292s0(enumC2294t16, string17, R.mipmap.notify_gmial_icon, iM99411g17 == 1));
        byte[] bArrM99168c = c21275b0.m99168c("function_bytes", new byte[0]);
        boolean z10 = bArrM99168c.length >= 8 && aVar.m99412h(bArrM99168c, 52) == 1;
        boolean z11 = bArrM99168c.length >= 8 && aVar.m99412h(bArrM99168c, 55) == 1;
        if (z10 || z11) {
            int iM99411g18 = aVar.m99411g(iM99171i, 18);
            EnumC2294t0 enumC2294t17 = EnumC2294t0.REDBOOK;
            String string18 = getString(R.string.notify_red_book);
            string18.getClass();
            arrayList.add(new C2292s0(enumC2294t17, string18, R.mipmap.notify_redbook_icon, iM99411g18 == 1));
            int iM99411g19 = aVar.m99411g(iM99171i, 19);
            EnumC2294t0 enumC2294t18 = EnumC2294t0.TITOK;
            String string19 = getString(R.string.notify_titok);
            string19.getClass();
            arrayList.add(new C2292s0(enumC2294t18, string19, R.mipmap.notify_titok_icon, iM99411g19 == 1));
            int iM99411g20 = aVar.m99411g(iM99171i, 20);
            EnumC2294t0 enumC2294t19 = EnumC2294t0.KUAISHOU;
            String string20 = getString(R.string.notify_kaishou);
            string20.getClass();
            arrayList.add(new C2292s0(enumC2294t19, string20, R.mipmap.notify_kuaishou_icon, iM99411g20 == 1));
            int iM99411g21 = aVar.m99411g(iM99171i, 21);
            EnumC2294t0 enumC2294t20 = EnumC2294t0.WEIBO;
            String string21 = getString(R.string.notify_weibo);
            string21.getClass();
            arrayList.add(new C2292s0(enumC2294t20, string21, R.mipmap.notify_weibo_icon, iM99411g21 == 1));
        }
        if (z11) {
            if (aVar.m99411g(iM99171i2, 24) == 1) {
                int iM99411g22 = aVar.m99411g(iM99171i, 24);
                EnumC2294t0 enumC2294t21 = EnumC2294t0.MEITUAN;
                String string22 = getString(R.string.notify_mei_tuan);
                string22.getClass();
                arrayList.add(new C2292s0(enumC2294t21, string22, R.mipmap.notify_meituan_icon, iM99411g22 == 1));
            }
            if (aVar.m99411g(iM99171i2, 26) == 1) {
                int iM99411g23 = aVar.m99411g(iM99171i, 26);
                EnumC2294t0 enumC2294t22 = EnumC2294t0.ZALO;
                String string23 = getString(R.string.notify_zalo);
                string23.getClass();
                arrayList.add(new C2292s0(enumC2294t22, string23, R.mipmap.notify_zalo_icon, iM99411g23 == 1));
            }
            if (aVar.m99411g(iM99171i2, 27) == 1) {
                int iM99411g24 = aVar.m99411g(iM99171i, 27);
                EnumC2294t0 enumC2294t23 = EnumC2294t0.DING_DING;
                String string24 = getString(R.string.notify_ding_ding);
                string24.getClass();
                arrayList.add(new C2292s0(enumC2294t23, string24, R.mipmap.notify_dingding_icon, iM99411g24 == 1));
            }
        }
        int iM99411g25 = aVar.m99411g(iM99171i, 31);
        EnumC2294t0 enumC2294t24 = EnumC2294t0.OTHER;
        String string25 = getString(R.string.notify_other);
        string25.getClass();
        arrayList.add(new C2292s0(enumC2294t24, string25, R.mipmap.notify_other_icon, iM99411g25 == 1));
        return arrayList;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_notification;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.device_message_push);
        string.getClass();
        Toolbar toolbar = getMBind().f8090B.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        RecyclerView recyclerView = getMBind().f8089A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: um.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return NotificationActivity.m68216K(this.f96874a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(m68220P());
    }
}
