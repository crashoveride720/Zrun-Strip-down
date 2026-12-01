package p754yb;

import java.io.IOException;
import p438kd.InterfaceC15314l;

/* JADX INFO: renamed from: yb.i */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC20590i extends InterfaceC15314l {
    /* JADX INFO: renamed from: a */
    int mo97088a(int i10) throws IOException;

    /* JADX INFO: renamed from: b */
    boolean mo97089b(byte[] bArr, int i10, int i11, boolean z10) throws IOException;

    /* JADX INFO: renamed from: d */
    void mo97090d();

    /* JADX INFO: renamed from: e */
    boolean mo97091e(byte[] bArr, int i10, int i11, boolean z10) throws IOException;

    /* JADX INFO: renamed from: f */
    long mo9212f();

    /* JADX INFO: renamed from: g */
    void mo97092g(int i10) throws IOException;

    long getLength();

    long getPosition();

    /* JADX INFO: renamed from: h */
    int mo97093h(byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: i */
    void mo97094i(int i10) throws IOException;

    /* JADX INFO: renamed from: j */
    boolean mo97095j(int i10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: k */
    void mo97096k(byte[] bArr, int i10, int i11) throws IOException;

    @Override // p438kd.InterfaceC15314l
    int read(byte[] bArr, int i10, int i11) throws IOException;

    void readFully(byte[] bArr, int i10, int i11) throws IOException;
}
