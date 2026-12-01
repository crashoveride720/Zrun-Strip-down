package p671v2;

import android.net.Uri;
import com.baidu.mapapi.UIMsg;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import p631t2.C18598a;

/* JADX INFO: renamed from: v2.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C19178b0 extends AbstractC19177b {

    /* JADX INFO: renamed from: e */
    public final int f96989e;

    /* JADX INFO: renamed from: f */
    public final byte[] f96990f;

    /* JADX INFO: renamed from: g */
    public final DatagramPacket f96991g;

    /* JADX INFO: renamed from: h */
    public Uri f96992h;

    /* JADX INFO: renamed from: i */
    public DatagramSocket f96993i;

    /* JADX INFO: renamed from: j */
    public MulticastSocket f96994j;

    /* JADX INFO: renamed from: k */
    public InetAddress f96995k;

    /* JADX INFO: renamed from: l */
    public boolean f96996l;

    /* JADX INFO: renamed from: m */
    public int f96997m;

    /* JADX INFO: renamed from: v2.b0$a */
    public static final class a extends C19186j {
        public a(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public C19178b0(int i10, int i11) {
        super(true);
        this.f96989e = i11;
        byte[] bArr = new byte[i10];
        this.f96990f = bArr;
        this.f96991g = new DatagramPacket(bArr, 0, i10);
    }

    @Override // p671v2.InterfaceC19182f
    public void close() {
        this.f96992h = null;
        MulticastSocket multicastSocket = this.f96994j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) C18598a.m90016e(this.f96995k));
            } catch (IOException unused) {
            }
            this.f96994j = null;
        }
        DatagramSocket datagramSocket = this.f96993i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f96993i = null;
        }
        this.f96995k = null;
        this.f96997m = 0;
        if (this.f96996l) {
            this.f96996l = false;
            m92675p();
        }
    }

    @Override // p671v2.InterfaceC19182f
    public Uri getUri() {
        return this.f96992h;
    }

    @Override // p671v2.InterfaceC19182f
    /* JADX INFO: renamed from: l */
    public long mo72531l(C19189m c19189m) throws a {
        Uri uri = c19189m.f97022a;
        this.f96992h = uri;
        String str = (String) C18598a.m90016e(uri.getHost());
        int port = this.f96992h.getPort();
        m92676q(c19189m);
        try {
            this.f96995k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f96995k, port);
            if (this.f96995k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f96994j = multicastSocket;
                multicastSocket.joinGroup(this.f96995k);
                this.f96993i = this.f96994j;
            } else {
                this.f96993i = new DatagramSocket(inetSocketAddress);
            }
            this.f96993i.setSoTimeout(this.f96989e);
            this.f96996l = true;
            m92677r(c19189m);
            return -1L;
        } catch (IOException e10) {
            throw new a(e10, 2001);
        } catch (SecurityException e11) {
            throw new a(e11, UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND);
        }
    }

    @Override // p567q2.InterfaceC17566j
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f96997m == 0) {
            try {
                ((DatagramSocket) C18598a.m90016e(this.f96993i)).receive(this.f96991g);
                int length = this.f96991g.getLength();
                this.f96997m = length;
                m92674o(length);
            } catch (SocketTimeoutException e10) {
                throw new a(e10, 2002);
            } catch (IOException e11) {
                throw new a(e11, 2001);
            }
        }
        int length2 = this.f96991g.getLength();
        int i12 = this.f96997m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f96990f, length2 - i12, bArr, i10, iMin);
        this.f96997m -= iMin;
        return iMin;
    }

    public C19178b0(int i10) {
        this(i10, 8000);
    }

    public C19178b0() {
        this(2000);
    }
}
