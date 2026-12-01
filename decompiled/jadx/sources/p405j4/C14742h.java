package p405j4;

import androidx.media3.common.C1072a;
import com.baidu.p055ar.C2968b0;
import java.util.Objects;
import p450l4.C15631a;
import p473m4.C15904a;
import p488n4.C16383b;
import p506o4.C16648a;
import p551p4.C17386d;
import p569q4.C17595a;
import p595r4.C17994a;
import p620s4.C18354a;
import p620s4.C18360g;

/* JADX INFO: renamed from: j4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C14742h implements InterfaceC14753s.a {
    @Override // p405j4.InterfaceC14753s.a
    /* JADX INFO: renamed from: a */
    public int mo76469a(C1072a c1072a) {
        String str = c1072a.f4704o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        C2968b0.m13077a("Unsupported MIME type: ", str);
        return 0;
    }

    @Override // p405j4.InterfaceC14753s.a
    /* JADX INFO: renamed from: b */
    public boolean mo76470b(C1072a c1072a) {
        String str = c1072a.f4704o;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // p405j4.InterfaceC14753s.a
    /* JADX INFO: renamed from: c */
    public InterfaceC14753s mo76471c(C1072a c1072a) {
        String str = c1072a.f4704o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new C15631a(c1072a.f4707r);
                case "application/pgs":
                    return new C15904a();
                case "application/x-mp4-vtt":
                    return new C18354a();
                case "text/vtt":
                    return new C18360g();
                case "application/x-quicktime-tx3g":
                    return new C17595a(c1072a.f4707r);
                case "text/x-ssa":
                    return new C16383b(c1072a.f4707r);
                case "application/vobsub":
                    return new C17994a(c1072a.f4707r);
                case "application/x-subrip":
                    return new C16648a();
                case "application/ttml+xml":
                    return new C17386d();
            }
        }
        C2968b0.m13077a("Unsupported MIME type: ", str);
        return null;
    }
}
