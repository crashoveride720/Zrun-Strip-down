package p330fc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p416jg.C14895r;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p754yb.C20603v;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: fc.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C13650m {

    /* JADX INFO: renamed from: d */
    public static final C14895r f76322d = C14895r.m77309d(':');

    /* JADX INFO: renamed from: e */
    public static final C14895r f76323e = C14895r.m77309d('*');

    /* JADX INFO: renamed from: a */
    public final List<a> f76324a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f76325b = 0;

    /* JADX INFO: renamed from: c */
    public int f76326c;

    /* JADX INFO: renamed from: fc.m$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f76327a;

        /* JADX INFO: renamed from: b */
        public final long f76328b;

        /* JADX INFO: renamed from: c */
        public final int f76329c;

        public a(int i10, long j10, int i11) {
            this.f76327a = i10;
            this.f76328b = j10;
            this.f76329c = i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m72853b(String str) throws C18798j2 {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw C18798j2.m91184a("Invalid SEF name", null);
        }
    }

    /* JADX INFO: renamed from: f */
    public static SlowMotionData m72854f(C15681b0 c15681b0, int i10) throws C18798j2 {
        ArrayList arrayList = new ArrayList();
        List<String> listM77311f = f76323e.m77311f(c15681b0.m80419A(i10));
        for (int i11 = 0; i11 < listM77311f.size(); i11++) {
            List<String> listM77311f2 = f76322d.m77311f(listM77311f.get(i11));
            if (listM77311f2.size() != 3) {
                throw C18798j2.m91184a(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong(listM77311f2.get(0)), Long.parseLong(listM77311f2.get(1)), 1 << (Integer.parseInt(listM77311f2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw C18798j2.m91184a(null, e10);
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m72855a(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        C15681b0 c15681b0 = new C15681b0(8);
        interfaceC20590i.readFully(c15681b0.m80439d(), 0, 8);
        this.f76326c = c15681b0.m80452q() + 8;
        if (c15681b0.m80449n() != 1397048916) {
            c20603v.f101369a = 0L;
        } else {
            c20603v.f101369a = interfaceC20590i.getPosition() - ((long) (this.f76326c - 12));
            this.f76325b = 2;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m72856c(InterfaceC20590i interfaceC20590i, C20603v c20603v, List<Metadata.Entry> list) throws IOException {
        int i10 = this.f76325b;
        long j10 = 0;
        if (i10 == 0) {
            long length = interfaceC20590i.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            c20603v.f101369a = j10;
            this.f76325b = 1;
        } else if (i10 == 1) {
            m72855a(interfaceC20590i, c20603v);
        } else if (i10 == 2) {
            m72857d(interfaceC20590i, c20603v);
        } else {
            if (i10 != 3) {
                C11759a0.m64510a();
                return 0;
            }
            m72858e(interfaceC20590i, list);
            c20603v.f101369a = 0L;
        }
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m72857d(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        long length = interfaceC20590i.getLength();
        int i10 = this.f76326c - 20;
        C15681b0 c15681b0 = new C15681b0(i10);
        interfaceC20590i.readFully(c15681b0.m80439d(), 0, i10);
        for (int i11 = 0; i11 < i10 / 12; i11++) {
            c15681b0.m80435Q(2);
            short sM80454s = c15681b0.m80454s();
            if (sM80454s == 2192 || sM80454s == 2816 || sM80454s == 2817 || sM80454s == 2819 || sM80454s == 2820) {
                this.f76324a.add(new a(sM80454s, (length - ((long) this.f76326c)) - ((long) c15681b0.m80452q()), c15681b0.m80452q()));
            } else {
                c15681b0.m80435Q(8);
            }
        }
        if (this.f76324a.isEmpty()) {
            c20603v.f101369a = 0L;
        } else {
            this.f76325b = 3;
            c20603v.f101369a = this.f76324a.get(0).f76328b;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m72858e(InterfaceC20590i interfaceC20590i, List<Metadata.Entry> list) throws IOException {
        long position = interfaceC20590i.getPosition();
        int length = (int) ((interfaceC20590i.getLength() - interfaceC20590i.getPosition()) - ((long) this.f76326c));
        C15681b0 c15681b0 = new C15681b0(length);
        interfaceC20590i.readFully(c15681b0.m80439d(), 0, length);
        for (int i10 = 0; i10 < this.f76324a.size(); i10++) {
            a aVar = this.f76324a.get(i10);
            c15681b0.m80434P((int) (aVar.f76328b - position));
            c15681b0.m80435Q(4);
            int iM80452q = c15681b0.m80452q();
            int iM72853b = m72853b(c15681b0.m80419A(iM80452q));
            int i11 = aVar.f76329c - (iM80452q + 8);
            if (iM72853b == 2192) {
                list.add(m72854f(c15681b0, i11));
            } else if (iM72853b != 2816 && iM72853b != 2817 && iM72853b != 2819 && iM72853b != 2820) {
                C11759a0.m64510a();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m72859g() {
        this.f76324a.clear();
        this.f76325b = 0;
    }
}
