package com.baidu.navisdk.pronavi.data;

import com.baidu.entity.p068pb.TransCloudExplainInfo;
import com.baidu.entity.p068pb.TransDynamicInfo;
import com.baidu.entity.p068pb.TransPanel;
import com.baidu.entity.p068pb.TransVoiceInfo;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5457m {

    /* JADX INFO: renamed from: a */
    public static final a f26595a = new a(null);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private String f26596a;

        /* JADX INFO: renamed from: b */
        private String f26597b;

        /* JADX INFO: renamed from: c */
        private String f26598c;

        /* JADX INFO: renamed from: d */
        private int f26599d;

        /* JADX INFO: renamed from: e */
        private int f26600e;

        /* JADX INFO: renamed from: f */
        private int f26601f;

        /* JADX INFO: renamed from: g */
        private int f26602g;

        /* JADX INFO: renamed from: h */
        private int f26603h;

        public b(String str, String str2, String str3, int i10, int i11, int i12, int i13, int i14) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            this.f26596a = str;
            this.f26597b = str2;
            this.f26598c = str3;
            this.f26599d = i10;
            this.f26600e = i11;
            this.f26601f = i12;
            this.f26602g = i13;
            this.f26603h = i14;
        }

        /* JADX INFO: renamed from: a */
        public final int m26388a() {
            return this.f26603h;
        }

        /* JADX INFO: renamed from: b */
        public final String m26389b() {
            return this.f26596a;
        }

        /* JADX INFO: renamed from: c */
        public final String m26390c() {
            return this.f26598c;
        }

        /* JADX INFO: renamed from: d */
        public final int m26391d() {
            return this.f26599d;
        }

        /* JADX INFO: renamed from: e */
        public final String m26392e() {
            return this.f26597b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f26596a, bVar.f26596a) && C15526s.m79938b(this.f26597b, bVar.f26597b) && C15526s.m79938b(this.f26598c, bVar.f26598c) && this.f26599d == bVar.f26599d && this.f26600e == bVar.f26600e && this.f26601f == bVar.f26601f && this.f26602g == bVar.f26602g && this.f26603h == bVar.f26603h;
        }

        public int hashCode() {
            return (((((((((((((this.f26596a.hashCode() * 31) + this.f26597b.hashCode()) * 31) + this.f26598c.hashCode()) * 31) + Integer.hashCode(this.f26599d)) * 31) + Integer.hashCode(this.f26600e)) * 31) + Integer.hashCode(this.f26601f)) * 31) + Integer.hashCode(this.f26602g)) * 31) + Integer.hashCode(this.f26603h);
        }

        public String toString() {
            return "YawTransPanelData(panelContent=" + this.f26596a + ", panelSubContent=" + this.f26597b + ", panelDisplayContent=" + this.f26598c + ", panelDisplayDuration=" + this.f26599d + ", panelPattern=" + this.f26600e + ", panelIconId=" + this.f26601f + ", panelIsDefaultChoose=" + this.f26602g + ", panelBaseMapType=" + this.f26603h + ')';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.m$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private int f26604a;

        /* JADX INFO: renamed from: b */
        private b f26605b;

        public c(int i10, b bVar) {
            bVar.getClass();
            this.f26604a = i10;
            this.f26605b = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final int m26393a() {
            return this.f26604a;
        }

        /* JADX INFO: renamed from: b */
        public final b m26394b() {
            return this.f26605b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f26604a == cVar.f26604a && C15526s.m79938b(this.f26605b, cVar.f26605b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f26604a) * 31) + this.f26605b.hashCode();
        }

        public String toString() {
            return "YawTransPanelInfo(panelDisplayType=" + this.f26604a + ", yawTransPanelData=" + this.f26605b + ')';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.m$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final c m26387a(TransCloudExplainInfo transCloudExplainInfo) {
            transCloudExplainInfo.getClass();
            if (BNRoutePlaner.getInstance().m20332B()) {
                String strM37807g = C7080b.m37807g(C4662R.string.nsdk_route_result_yawing_success);
                strM37807g.getClass();
                String strM37807g2 = C7080b.m37807g(C4662R.string.nsdk_route_result_yawing_success);
                strM37807g2.getClass();
                return new c(1, new b(strM37807g, "", strM37807g2, 10, 0, 0, 0, 0));
            }
            List<TransDynamicInfo> dynamicInfoList = transCloudExplainInfo.getDynamicInfoList();
            dynamicInfoList.getClass();
            for (TransDynamicInfo transDynamicInfo : dynamicInfoList) {
                if (transDynamicInfo.getType() == 1) {
                    int type = transDynamicInfo.getType();
                    TransPanel panel = transDynamicInfo.getPanel();
                    TransVoiceInfo voiceInfo = transDynamicInfo.getVoiceInfo();
                    if (panel != null) {
                        String str = "";
                        String string = panel.hasContent() ? panel.getContent().toString("GBK") : "";
                        String string2 = panel.hasSubContent() ? panel.getSubContent().toString("GBK") : "";
                        if (voiceInfo != null) {
                            str = (voiceInfo.hasContentBeg() ? voiceInfo.getContentBeg().toString("GBK") : "") + (voiceInfo.hasContentEnd() ? voiceInfo.getContentEnd().toString("GBK") : "");
                        }
                        String str2 = str;
                        int displayDuration = panel.hasDisplayDuration() ? panel.getDisplayDuration() : 10;
                        int pattern = panel.hasPattern() ? panel.getPattern() : 0;
                        int iconId = panel.hasIconId() ? panel.getIconId() : 0;
                        int isDefaultChoose = panel.hasIsDefaultChoose() ? panel.getIsDefaultChoose() : 0;
                        int baseMapType = panel.hasBaseMapType() ? panel.getBaseMapType() : 0;
                        string.getClass();
                        string2.getClass();
                        return new c(type, new b(string, string2, str2, displayDuration, pattern, iconId, isDefaultChoose, baseMapType));
                    }
                }
            }
            return null;
        }

        private a() {
        }
    }
}
