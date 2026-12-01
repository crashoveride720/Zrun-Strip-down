package com.baidu.navisdk.util.statistic;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.model.datastruct.C4910p;
import com.baidu.navisdk.offlinedata.BNOfflineDataManager;
import com.baidu.navisdk.util.common.C7275l0;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.o */
/* JADX INFO: loaded from: classes3.dex */
public class C7402o extends AbstractC4595f {

    /* JADX INFO: renamed from: l */
    private static C7402o f35474l;

    /* JADX INFO: renamed from: j */
    private long f35475j;

    /* JADX INFO: renamed from: k */
    private StringBuilder f35476k;

    private C7402o(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35475j = 0L;
    }

    /* JADX INFO: renamed from: o */
    public static C7402o m39019o() {
        if (f35474l == null) {
            f35474l = new C7402o(C4591b.m20535f());
        }
        return f35474l;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        String strEncode;
        m39020n();
        m20605c("down_m", Long.toString(this.f35475j / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
        m20605c("left_m", Long.toString(C7275l0.m38168b() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
        StringBuilder sb2 = this.f35476k;
        if (sb2 != null) {
            try {
                strEncode = URLEncoder.encode(sb2.toString(), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                strEncode = "";
            }
        } else {
            strEncode = "";
        }
        m20605c("down_city", strEncode);
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50007";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-OfflineDataStatItem";
    }

    /* JADX INFO: renamed from: n */
    public void m39020n() {
        this.f35476k = new StringBuilder();
        ArrayList<C4910p> downloadedList = BNOfflineDataManager.getInstance().getDownloadedList();
        if (downloadedList != null) {
            for (C4910p c4910p : downloadedList) {
                if (c4910p != null) {
                    this.f35475j += (long) c4910p.f23417e;
                    StringBuilder sb2 = this.f35476k;
                    sb2.append(c4910p.f23413a);
                    sb2.append(SystemInfoUtil.COMMA);
                }
            }
        }
        if (this.f35476k.length() > 0) {
            StringBuilder sb3 = this.f35476k;
            sb3.deleteCharAt(sb3.length() - 1);
        }
    }
}
