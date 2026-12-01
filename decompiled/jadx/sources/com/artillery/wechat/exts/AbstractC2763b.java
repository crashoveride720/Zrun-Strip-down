package com.artillery.wechat.exts;

import android.util.Log;
import jp.C15114a;
import kotlin.jvm.internal.C15512k0;
import np.AbstractC16581b;
import p399ip.C14693t;

/* JADX INFO: renamed from: com.artillery.wechat.exts.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2763b {
    /* JADX INFO: renamed from: a */
    public static final void m11967a(String str, String str2) {
        str2.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            C2764c.f13126a.m11979a(str2 + "【WX_1.0.0.65_mlt】", str, C2764c.a.INFO);
            Log.d(str2, str);
        } catch (Exception e10) {
            C2764c c2764c = C2764c.f13126a;
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            c2764c.m11979a(str2, defaultJson.m83164b(C15114a.m78173t(C14693t.m76330a(defaultJson.m83166d(), C15512k0.m79893b(Exception.class))), e10), C2764c.a.ERROR);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11969b(String str, String str2) {
        str2.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            Log.i(str2, str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m11970b(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "ACore_Log";
        }
        m11969b(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11968a(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "ACore_Log";
        }
        m11967a(str, str2);
    }
}
