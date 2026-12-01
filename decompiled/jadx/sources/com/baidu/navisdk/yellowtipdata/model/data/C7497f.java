package com.baidu.navisdk.yellowtipdata.model.data;

import android.text.TextUtils;
import com.baidu.entity.p068pb.group_yellow_tips_t;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.google.protobuf.micro.ByteStringMicro;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import to.C18912h;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C7497f {

    /* JADX INFO: renamed from: f */
    public static final a f35984f = new a(null);

    /* JADX INFO: renamed from: a */
    private String f35985a;

    /* JADX INFO: renamed from: b */
    private String f35986b;

    /* JADX INFO: renamed from: c */
    private String f35987c;

    /* JADX INFO: renamed from: d */
    private int f35988d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e */
    private final ArrayList<C7495d> f35989e = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m39682a(String str) {
        this.f35985a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m39685b() {
        return this.f35985a;
    }

    /* JADX INFO: renamed from: c */
    public final String m39688c() {
        return this.f35986b;
    }

    /* JADX INFO: renamed from: d */
    public final String m39691d() {
        return this.f35987c;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<C7495d> m39693e() {
        return this.f35989e;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:49:0x010b  */
        /* JADX INFO: renamed from: a */
        public final C7497f m39694a(String str, boolean z10, int i10, int i11, group_yellow_tips_t group_yellow_tips_tVar) {
            C7495d c7495dM39679a;
            C7492a c7492aM39710c;
            if (group_yellow_tips_tVar == null) {
                return null;
            }
            C7497f c7497f = new C7497f();
            c7497f.m39692d(i11);
            c7497f.m39682a(str);
            c7497f.m39684a(z10);
            c7497f.m39686b(i10);
            int i12 = 0;
            if (group_yellow_tips_tVar.getEventIdsCount() > 0) {
                ArrayList<String> arrayList = new ArrayList<>();
                int eventIdsCount = group_yellow_tips_tVar.getEventIdsCount();
                for (int i13 = 0; i13 < eventIdsCount; i13++) {
                    arrayList.add(group_yellow_tips_tVar.getEventIds(i13) == 0 ? "" : JNIGuidanceControl.getInstance().uidCodecEncode(group_yellow_tips_tVar.getEventIds(i13)));
                }
                c7497f.m39683a(arrayList);
            }
            try {
                ByteStringMicro tag = group_yellow_tips_tVar.getTag();
                c7497f.m39687b(tag != null ? tag.toString("GBK") : null);
                ByteStringMicro tagInfo = group_yellow_tips_tVar.getTagInfo();
                c7497f.m39690c(tagInfo != null ? tagInfo.toString("GBK") : null);
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38108a("parse yellow tip group data tag error!", e10);
                }
            }
            EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("YellowTipDataParse", "parseYellowGroupData --> routeMd5 = " + c7497f.m39685b() + ", dataType = " + i11 + ", onRoute = " + z10 + ", orgIndexOfTab = " + i10 + ", tag = " + c7497f.m39688c() + ", tagInfo = " + c7497f.m39691d());
            }
            int yellowTipsCount = group_yellow_tips_tVar.getYellowTipsCount();
            int i14 = 0;
            while (i12 < yellowTipsCount) {
                C7498g c7498gM39760a = C7498g.f35990T.m39760a(group_yellow_tips_tVar.getYellowTips(i12));
                if (c7498gM39760a == null || (c7495dM39679a = C7496e.m39679a(c7498gM39760a)) == null) {
                    yellowTipsCount = yellowTipsCount;
                } else {
                    c7495dM39679a.m39666d(i14);
                    if (!C4820j.m21710e()) {
                        C7498g c7498gM39663c = c7495dM39679a.m39663c();
                        if (!TextUtils.isEmpty((c7498gM39663c == null || (c7492aM39710c = c7498gM39663c.m39710c()) == null) ? null : c7492aM39710c.m39618b())) {
                            yellowTipsCount = yellowTipsCount;
                        }
                    }
                    c7497f.m39693e().add(c7495dM39679a);
                    c7497f.m39689c(C18912h.m91896h(c7497f.m39680a(), c7495dM39679a.m39659b()));
                    EnumC7268i enumC7268i3 = EnumC7268i.ROUTE_RESULT;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("YellowTipDataParse", "parseYellowTipData --> routeMd5 = " + c7497f.m39685b() + ", dataType = " + i11 + ", onRoute = " + z10 + ", orgIndexOfTab = " + i10 + ", tag = " + c7497f.m39688c() + ", indexOfGroup = " + i14 + ", data = " + c7495dM39679a);
                    }
                    i14++;
                }
                i12++;
                yellowTipsCount = yellowTipsCount;
            }
            return c7497f;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m39683a(ArrayList<String> arrayList) {
    }

    /* JADX INFO: renamed from: b */
    public final void m39686b(int i10) {
    }

    /* JADX INFO: renamed from: c */
    public final void m39690c(String str) {
        this.f35987c = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m39692d(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m39684a(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public final void m39687b(String str) {
        this.f35986b = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m39689c(int i10) {
        this.f35988d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m39681a(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final int m39680a() {
        return this.f35988d;
    }
}
