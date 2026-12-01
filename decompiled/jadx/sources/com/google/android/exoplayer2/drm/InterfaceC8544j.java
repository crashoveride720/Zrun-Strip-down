package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p655ub.C19027o1;
import p701wb.InterfaceC19687b;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.j */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8544j {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final byte[] f41852a;

        /* JADX INFO: renamed from: b */
        public final String f41853b;

        /* JADX INFO: renamed from: c */
        public final int f41854c;

        public a(byte[] bArr, String str, int i10) {
            this.f41852a = bArr;
            this.f41853b = str;
            this.f41854c = i10;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m45200a() {
            return this.f41852a;
        }

        /* JADX INFO: renamed from: b */
        public String m45201b() {
            return this.f41853b;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.j$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo45149a(InterfaceC8544j interfaceC8544j, byte[] bArr, int i10, int i11, byte[] bArr2);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.j$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC8544j mo45202a(UUID uuid);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.j$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final byte[] f41855a;

        /* JADX INFO: renamed from: b */
        public final String f41856b;

        public d(byte[] bArr, String str) {
            this.f41855a = bArr;
            this.f41856b = str;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m45203a() {
            return this.f41855a;
        }

        /* JADX INFO: renamed from: b */
        public String m45204b() {
            return this.f41856b;
        }
    }

    /* JADX INFO: renamed from: a */
    Map<String, String> mo45187a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    d mo45188b();

    /* JADX INFO: renamed from: c */
    byte[] mo45189c() throws MediaDrmException;

    /* JADX INFO: renamed from: d */
    void mo45190d(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: e */
    void mo45191e(byte[] bArr) throws DeniedByServerException;

    /* JADX INFO: renamed from: f */
    int mo45192f();

    /* JADX INFO: renamed from: g */
    InterfaceC19687b mo45193g(byte[] bArr) throws MediaCryptoException;

    /* JADX INFO: renamed from: h */
    boolean mo45194h(byte[] bArr, String str);

    /* JADX INFO: renamed from: i */
    void mo45195i(byte[] bArr);

    /* JADX INFO: renamed from: j */
    byte[] mo45196j(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    /* JADX INFO: renamed from: k */
    a mo45197k(byte[] bArr, List<DrmInitData.SchemeData> list, int i10, HashMap<String, String> map) throws NotProvisionedException;

    /* JADX INFO: renamed from: l */
    void mo45198l(b bVar);

    /* JADX INFO: renamed from: m */
    default void mo45199m(byte[] bArr, C19027o1 c19027o1) {
    }

    void release();
}
