package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.p068pb.DestDrivingRecInfo;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.google.protobuf.micro.ByteStringMicro;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4888d {

    /* JADX INFO: renamed from: j */
    public static final a f23233j = new a(null);

    /* JADX INFO: renamed from: a */
    private boolean f23234a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<C4894j> f23235b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private String f23236c = "";

    /* JADX INFO: renamed from: d */
    private final ArrayList<C4893i> f23237d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private final ArrayList<C4873b> f23238e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    private final ArrayList<C4889e> f23239f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private final ArrayList<C4887c> f23240g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private String f23241h;

    /* JADX INFO: renamed from: i */
    private C4895k f23242i;

    /* JADX INFO: renamed from: b */
    public final void m22279b(String str) {
        this.f23236c = str;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<C4887c> m22280c() {
        return this.f23240g;
    }

    /* JADX INFO: renamed from: d */
    public final String m22281d() {
        return this.f23241h;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<C4889e> m22282e() {
        return this.f23239f;
    }

    /* JADX INFO: renamed from: f */
    public final String m22283f() {
        return this.f23236c;
    }

    /* JADX INFO: renamed from: g */
    public final C4873b m22284g() {
        C4895k c4895k = this.f23242i;
        if (c4895k != null) {
            return c4895k.m22336a();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final C4873b m22285h() {
        C4895k c4895k = this.f23242i;
        if (c4895k != null) {
            return c4895k.m22338b();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22286i() {
        return this.f23234a;
    }

    public String toString() {
        return "DestRecDrivingData(isStrongRec=" + this.f23234a + ", tabDataList=" + this.f23235b + ", recParkingText=" + this.f23236c + ", allRecPoiList=" + this.f23237d + ", boardList=" + this.f23240g + ", panelElementList=" + this.f23239f + ", broadcastContent=" + this.f23241h + ", tranShipData=" + this.f23242i + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4888d m22287a(DestDrivingRecInfo destDrivingRecInfo, int i10) {
            if (destDrivingRecInfo == null) {
                return null;
            }
            C4888d c4888d = new C4888d();
            c4888d.m22277a(destDrivingRecInfo.getSceneType() == 1);
            c4888d.m22275a(destDrivingRecInfo.getSceneType());
            int tabPoiInfoCount = destDrivingRecInfo.getTabPoiInfoCount();
            boolean z10 = false;
            int i11 = 0;
            for (int i12 = 0; i12 < tabPoiInfoCount; i12++) {
                C4894j c4894jM22330a = C4894j.m22330a(destDrivingRecInfo.getTabPoiInfo(i12), i12, null);
                if (c4894jM22330a != null) {
                    c4888d.f23235b.add(c4894jM22330a);
                    if (!z10) {
                        c4894jM22330a.m22332a(true);
                        z10 = true;
                    }
                    int size = c4894jM22330a.m22333b().size();
                    for (int i13 = 0; i13 < size; i13++) {
                        C4893i c4893i = c4894jM22330a.m22333b().get(i13);
                        boolean z11 = c4893i != null && c4893i.m22327m() == 1;
                        if ((i10 == -1 || i11 < i10) && z11) {
                            i11++;
                            c4888d.m22278b().add(c4893i);
                        }
                    }
                    c4888d.m22274a().addAll(c4894jM22330a.m22331a());
                }
            }
            ByteStringMicro recParkingText = destDrivingRecInfo.getRecParkingText();
            c4888d.m22279b(recParkingText != null ? recParkingText.toStringUtf8() : null);
            int boardItemsCount = destDrivingRecInfo.getBoardItemsCount();
            for (int i14 = 0; i14 < boardItemsCount; i14++) {
                C4889e c4889eM22288a = C4889e.f23243e.m22288a(destDrivingRecInfo.getBoardItems(i14));
                if (c4889eM22288a != null) {
                    c4888d.m22282e().add(c4889eM22288a);
                }
            }
            int rectBoardItemsCount = destDrivingRecInfo.getRectBoardItemsCount();
            for (int i15 = 0; i15 < rectBoardItemsCount; i15++) {
                C4887c c4887cM22271a = C4887c.f23227f.m22271a(destDrivingRecInfo.getRectBoardItems(i15));
                if (c4887cM22271a != null) {
                    c4888d.m22280c().add(c4887cM22271a);
                }
            }
            ByteStringMicro broadcastContent = destDrivingRecInfo.getBroadcastContent();
            c4888d.m22276a(broadcastContent != null ? broadcastContent.toStringUtf8() : null);
            c4888d.f23242i = C4895k.f23317c.m22339a(destDrivingRecInfo.getTranshipInfo());
            return c4888d;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22275a(int i10) {
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<C4893i> m22278b() {
        return this.f23237d;
    }

    /* JADX INFO: renamed from: a */
    public final void m22277a(boolean z10) {
        this.f23234a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C4873b> m22274a() {
        return this.f23238e;
    }

    /* JADX INFO: renamed from: a */
    public final void m22276a(String str) {
        this.f23241h = str;
    }
}
