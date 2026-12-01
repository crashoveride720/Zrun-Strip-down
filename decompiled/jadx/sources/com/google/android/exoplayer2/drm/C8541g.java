package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.map.NodeType;
import p456ld.C15703m0;
import p614rp.C18246q0;
import p727xb.C20129v;
import p727xb.C20131x;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C8541g {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.g$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m45182a(Throwable th2) {
            return th2 instanceof DeniedByServerException;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m45183b(Throwable th2) {
            return th2 instanceof NotProvisionedException;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.g$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static boolean m45184a(Throwable th2) {
            return th2 instanceof MediaDrm.MediaDrmStateException;
        }

        /* JADX INFO: renamed from: b */
        public static int m45185b(Throwable th2) {
            return C15703m0.m80605P(C15703m0.m80606Q(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.g$c */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static boolean m45186a(Throwable th2) {
            return th2 instanceof MediaDrmResetException;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m45181a(Exception exc, int i10) {
        int i11 = C15703m0.f83822a;
        if (i11 >= 21 && b.m45184a(exc)) {
            return b.m45185b(exc);
        }
        if (i11 >= 23 && c.m45186a(exc)) {
            return 6006;
        }
        if (i11 >= 18 && a.m45183b(exc)) {
            return NodeType.E_TRAFFIC_UGC;
        }
        if (i11 >= 18 && a.m45182a(exc)) {
            return 6007;
        }
        if (exc instanceof C20131x) {
            return ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS;
        }
        if (exc instanceof C8536b.e) {
            return 6003;
        }
        if (exc instanceof C20129v) {
            return 6008;
        }
        if (i10 == 1) {
            return 6006;
        }
        if (i10 == 2) {
            return 6004;
        }
        if (i10 == 3) {
            return NodeType.E_TRAFFIC_UGC;
        }
        C18246q0.m88765a();
        return 0;
    }
}
