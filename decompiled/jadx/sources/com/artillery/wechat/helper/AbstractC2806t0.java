package com.artillery.wechat.helper;

import android.app.Application;
import android.content.Context;
import com.artillery.wechat.helper.AbstractC2806t0;
import com.artillery.wechat.model.InitBody;
import com.blankj.utilcode.util.C8196h;
import java.util.Locale;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p687vo.C19601a;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.artillery.wechat.helper.t0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2806t0 {

    /* JADX INFO: renamed from: a */
    public static volatile InterfaceC2798p0 f13473a = new C2771c(new InterfaceC16556a() { // from class: i8.i0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return AbstractC2806t0.m12434b();
        }
    }, null, 2, null);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20227i f13474b = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: i8.j0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return AbstractC2806t0.m12435c();
        }
    });

    /* JADX INFO: renamed from: a */
    public static final C2802r0 m12431a(InitBody initBody) {
        initBody.getClass();
        String str = initBody.mac;
        if (str == null) {
            str = "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ':' && cCharAt != '-' && !C19601a.m93796c(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        String str2 = initBody.channle;
        String string2 = C19614g0.m93920m1(str2 != null ? str2 : "").toString();
        if (upperCase.length() == 0 || string2.length() == 0) {
            return null;
        }
        return new C2802r0(upperCase, string2);
    }

    /* JADX INFO: renamed from: b */
    public static final Context m12434b() {
        Application applicationM43469a = C8196h.m43469a();
        applicationM43469a.getClass();
        return applicationM43469a;
    }

    /* JADX INFO: renamed from: c */
    public static final C2804s0 m12435c() {
        return new C2804s0(new InterfaceC16556a() { // from class: i8.k0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC2806t0.m12436d();
            }
        }, new InterfaceC16567l() { // from class: i8.l0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AbstractC2806t0.m12433a((String) obj);
            }
        }, new InterfaceC16556a() { // from class: i8.m0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC2806t0.m12437e();
            }
        }, new InterfaceC16556a() { // from class: i8.n0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC2806t0.m12438f();
            }
        }, null, 16, null);
    }

    /* JADX INFO: renamed from: d */
    public static final String m12436d() {
        return AbstractC2799q.m12367a("query_device_result_cache", null, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public static final C20221e0 m12437e() {
        AbstractC2799q.m12377b().m76688k("query_device_result_cache");
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC2798p0 m12438f() {
        return f13473a;
    }

    /* JADX INFO: renamed from: a */
    public static final C2804s0 m12432a() {
        return (C2804s0) f13474b.getValue();
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m12433a(String str) {
        str.getClass();
        AbstractC2799q.m12377b().m76686i("query_device_result_cache", str);
        return C20221e0.f100007a;
    }
}
