package p755yc;

import ad.C0178a;
import bd.C1584a;
import com.qix.library.utils.OtaConstant;
import gd.C13941a;
import p283dd.C13060a;
import p305ed.C13334a;
import p331fd.C13658c;
import p369hd.C14241a;
import p369hd.C14248h;
import p640tb.C18822o1;
import p780zc.C21127a;
import p780zc.C21129c;

/* JADX INFO: renamed from: yc.i */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC20616i {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20616i f101434a = new a();

    /* JADX INFO: renamed from: yc.i$a */
    public class a implements InterfaceC20616i {
        @Override // p755yc.InterfaceC20616i
        /* JADX INFO: renamed from: b */
        public boolean mo97191b(C18822o1 c18822o1) {
            String str = c18822o1.f95614l;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str) || "text/x-exoplayer-cues".equals(str);
        }

        @Override // p755yc.InterfaceC20616i
        /* JADX INFO: renamed from: c */
        public InterfaceC20614g mo97192c(C18822o1 c18822o1) {
            String str = c18822o1.f95614l;
            if (str != null) {
                switch (str) {
                    case "application/dvbsubs":
                        return new C0178a(c18822o1.f95616n);
                    case "application/pgs":
                        return new C1584a();
                    case "application/x-mp4-vtt":
                        return new C14241a();
                    case "text/vtt":
                        return new C14248h();
                    case "application/x-quicktime-tx3g":
                        return new C13941a(c18822o1.f95616n);
                    case "text/x-ssa":
                        return new C13060a(c18822o1.f95616n);
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new C21127a(str, c18822o1.f95600D, OtaConstant.SCAN_TIMEOUT);
                    case "text/x-exoplayer-cues":
                        return new C20611d();
                    case "application/cea-708":
                        return new C21129c(c18822o1.f95600D, c18822o1.f95616n);
                    case "application/x-subrip":
                        return new C13334a();
                    case "application/ttml+xml":
                        return new C13658c();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    /* JADX INFO: renamed from: b */
    boolean mo97191b(C18822o1 c18822o1);

    /* JADX INFO: renamed from: c */
    InterfaceC20614g mo97192c(C18822o1 c18822o1);
}
