package com.baidu.navisdk.module.carlife;

import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.custom.C7343a;
import com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlife.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5006a {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f23902a;

    /* JADX INFO: renamed from: b */
    private C7343a f23903b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlife.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C5006a f23909a = new C5006a(null);
    }

    private C5006a() {
        this.f23902a = null;
    }

    /* JADX INFO: renamed from: b */
    private String m22906b(String str, String str2, boolean z10) {
        int iLastIndexOf;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TypeVoiceManager", "getFileName key = " + str + ", url =" + str2 + ", isTemp = " + z10);
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (iLastIndexOf = str2.lastIndexOf(46)) < 0 || iLastIndexOf >= str2.length() - 1) {
            return null;
        }
        String strSubstring = str2.substring(iLastIndexOf, str2.length());
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            str = str + "_temp";
        }
        sb2.append(str);
        sb2.append(strSubstring);
        String string = sb2.toString();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TypeVoiceManager", "getFileName fileName = ".concat(string));
        }
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static String m22908c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C7285q0.m38240j().m38249e());
        String str = File.separator;
        sb2.append(str);
        sb2.append(C7285q0.m38240j().m38248d());
        String string = sb2.toString();
        if (TextUtils.isEmpty(string)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return null;
            }
            enumC7268i.m38122e("TypeVoiceManager", "getCacheDirPath cacheDir is empty ");
            return null;
        }
        return string + str + "type_voice_data";
    }

    /* JADX INFO: renamed from: d */
    public static C5006a m22909d() {
        return b.f23909a;
    }

    /* JADX INFO: renamed from: e */
    private void m22910e() {
        if (this.f23903b == null) {
            this.f23903b = new C7343a();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m22911f() {
        if (this.f23902a == null) {
            this.f23902a = new HashMap();
        }
        this.f23902a.put("dadada", "https://lbsnavi.cdn.bcebos.com/base/online/20220601142017/navivoice_dadada.pcm");
        this.f23902a.put("dangdang", "https://lbsnavi.cdn.bcebos.com/base/online/20220601142045/navivoice_dangdang.pcm");
        this.f23902a.put("dididi", "https://lbsnavi.cdn.bcebos.com/base/online/20220601142106/navivoice_dididi.pcm");
        this.f23902a.put("digu", "https://lbsnavi.cdn.bcebos.com/base/online/20220601142123/navivoice_digu.pcm");
        this.f23902a.put("ding", "https://lbsnavi.cdn.bcebos.com/base/online/20220601142141/navivoice_ding.pcm");
        this.f23902a.put("dududu", "https://lbsnavi.cdn.bcebos.com/base/online/20220601142155/navivoice_dududu.pcm");
        this.f23902a.put("yuyuyu", "https://lbsnavi.cdn.bcebos.com/base/online/20220601142228/navivoice_yuyuyu.pcm");
        this.f23902a.put("aoaoao", "https://lbsnavi.cdn.bcebos.com/base/online/20220928112514/aoaoao.pcm");
        this.f23902a.put("hahaha", "https://lbsnavi.cdn.bcebos.com/base/online/20221205105305/hahaha.pcm");
        this.f23902a.put("nonono", "https://lbsnavi.cdn.bcebos.com/base/online/20221205105324/nonono.pcm");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TypeVoiceManager", "loadDefaultData---" + this.f23902a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22912a() {
        Map<String, String> map = C5044f.m23195c().f24111W.f24209a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TypeVoiceManager", "downloadTypeVoiceData voiceUrlMap from cloud = " + map);
        }
        Map<String, String> voiceUrlMap = BNSettingManager.getVoiceUrlMap();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TypeVoiceManager", "downloadTypeVoiceData voiceUrlMap saved in sp = " + voiceUrlMap);
        }
        if (map == null || map.size() <= 0) {
            m22911f();
        } else {
            this.f23902a = map;
        }
        for (Map.Entry<String, String> entry : this.f23902a.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String str = voiceUrlMap != null ? voiceUrlMap.get(key) : null;
            String strM22904a = m22909d().m22904a(value, key, false);
            if (!TextUtils.isEmpty(strM22904a) && (!new File(strM22904a).exists() || TextUtils.isEmpty(str) || !value.equals(str))) {
                m22909d().m22905a(strM22904a, m22909d().m22904a(value, key, true), value);
            }
        }
        BNSettingManager.setVoiceUrlMap(this.f23902a);
    }

    public /* synthetic */ C5006a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlife.a$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f23904a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f23905b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f23906c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, String str4, String str5) {
            super(str, str2);
            this.f23904a = str3;
            this.f23905b = str4;
            this.f23906c = str5;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (C5006a.this.f23903b == null) {
                return null;
            }
            C5006a.this.f23903b.mo38590a(this.f23904a, new C21518a(), new File(this.f23906c));
            return null;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.module.carlife.a$a$a, reason: collision with other inner class name */
        public class C21518a implements InterfaceC7345a {
            public C21518a() {
            }

            @Override // com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a
            /* JADX INFO: renamed from: a */
            public void mo22914a(String str, File file) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("TypeVoiceManager", "onDownloadSuccess: " + str + ", targetFilePath = " + a.this.f23905b);
                }
                if (TextUtils.isEmpty(a.this.f23905b)) {
                    return;
                }
                try {
                    File file2 = new File(a.this.f23905b);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    file.renameTo(file2);
                } catch (Exception e10) {
                    e10.printStackTrace();
                    LogUtil.printCallStack();
                }
            }

            @Override // com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a
            /* JADX INFO: renamed from: a */
            public void mo22915a(String str, File file, String str2) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("TypeVoiceManager", "onDownloadFailed: " + str + ", error:" + str2);
                }
                if (file != null) {
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        LogUtil.printCallStack();
                    }
                }
            }

            @Override // com.baidu.navisdk.util.http.custom.listeners.InterfaceC7345a
            /* JADX INFO: renamed from: a */
            public void mo22913a(String str, long j10, long j11) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("TypeVoiceManager", "onDownloadProgress: " + j10 + WatchConstant.FAT_FS_ROOT + j11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m22907b() {
        String strM22908c = m22908c();
        if (TextUtils.isEmpty(strM22908c)) {
            return false;
        }
        try {
            File file = new File(strM22908c);
            if (file.exists()) {
                return true;
            }
            return file.mkdirs();
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                e10.printStackTrace();
            }
            enumC7268i.m38116c("TypeVoiceManager", "checkCacheDir Exception = " + e10.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m22905a(String str, String str2, String str3) {
        m22910e();
        C7418c.m39119a().mo39126c(new a("downloadTypeVoiceFile", null, str3, str, str2), new C7420e(203, 0));
    }

    /* JADX INFO: renamed from: a */
    private String m22904a(String str, String str2, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TypeVoiceManager", "createCacheFilePath key = " + str2 + ", url =" + str + ", isTemp = " + z10);
        }
        if (m22907b() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            String strM22908c = m22908c();
            if (TextUtils.isEmpty(strM22908c)) {
                return null;
            }
            try {
                String strM22906b = m22906b(str2, str, z10);
                if (TextUtils.isEmpty(strM22906b)) {
                    return null;
                }
                String str3 = strM22908c + File.separator + strM22906b;
                if (!enumC7268i.m38120d()) {
                    return str3;
                }
                enumC7268i.m38122e("TypeVoiceManager", "createCacheFilePath() fp =".concat(str3));
                return str3;
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    e10.printStackTrace();
                }
                enumC7268i2.m38116c("TypeVoiceManager", "createCacheFilePath() Exception = " + e10.toString());
            }
        }
        return null;
    }
}
