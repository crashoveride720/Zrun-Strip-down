package p720x4;

import android.media.MediaCodecInfo;
import kg.AbstractC15407z;
import kg.C15369i0;
import p416jg.InterfaceC14893p;

/* JADX INFO: renamed from: x4.j1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19984j1 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC19984j1 f99137a = new InterfaceC19984j1() { // from class: x4.h1
        @Override // p720x4.InterfaceC19984j1
        /* JADX INFO: renamed from: b */
        public final AbstractC15407z mo94788b(String str) {
            return InterfaceC19984j1.m94848c(str);
        }
    };

    /* JADX INFO: renamed from: c */
    static /* synthetic */ AbstractC15407z m94848c(final String str) {
        AbstractC15407z<MediaCodecInfo> abstractC15407zM94864h = C19989k1.m94864h(str);
        AbstractC15407z abstractC15407zM79734v = AbstractC15407z.m79734v(C15369i0.m79511d(abstractC15407zM94864h, new InterfaceC14893p() { // from class: x4.i1
            @Override // p416jg.InterfaceC14893p
            public final boolean apply(Object obj) {
                return C19989k1.m94869m((MediaCodecInfo) obj, str);
            }
        }));
        return abstractC15407zM79734v.isEmpty() ? abstractC15407zM94864h : abstractC15407zM79734v;
    }

    /* JADX INFO: renamed from: b */
    AbstractC15407z<MediaCodecInfo> mo94788b(String str);
}
