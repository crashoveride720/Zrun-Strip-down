package p438kd;

import android.net.Uri;
import com.baidu.mapapi.UIMsg;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import p456ld.C15678a;

/* JADX INFO: renamed from: kd.l0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15315l0 extends AbstractC15302f {

    /* JADX INFO: renamed from: e */
    public final int f82775e;

    /* JADX INFO: renamed from: f */
    public final byte[] f82776f;

    /* JADX INFO: renamed from: g */
    public final DatagramPacket f82777g;

    /* JADX INFO: renamed from: h */
    public Uri f82778h;

    /* JADX INFO: renamed from: i */
    public DatagramSocket f82779i;

    /* JADX INFO: renamed from: j */
    public MulticastSocket f82780j;

    /* JADX INFO: renamed from: k */
    public InetAddress f82781k;

    /* JADX INFO: renamed from: l */
    public boolean f82782l;

    /* JADX INFO: renamed from: m */
    public int f82783m;

    /* JADX INFO: renamed from: kd.l0$a */
    public static final class a extends C15318o {
        public a(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public C15315l0(int i10, int i11) {
        super(true);
        this.f82775e = i11;
        byte[] bArr = new byte[i10];
        this.f82776f = bArr;
        this.f82777g = new DatagramPacket(bArr, 0, i10);
    }

    @Override // p438kd.InterfaceC15317n
    public void close() {
        this.f82778h = null;
        MulticastSocket multicastSocket = this.f82780j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) C15678a.m80393e(this.f82781k));
            } catch (IOException unused) {
            }
            this.f82780j = null;
        }
        DatagramSocket datagramSocket = this.f82779i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f82779i = null;
        }
        this.f82781k = null;
        this.f82783m = 0;
        if (this.f82782l) {
            this.f82782l = false;
            m79198o();
        }
    }

    @Override // p438kd.InterfaceC15317n
    public Uri getUri() {
        return this.f82778h;
    }

    @Override // p438kd.InterfaceC15317n
    /* JADX INFO: renamed from: l */
    public long mo79138l(C15321r c15321r) throws a {
        Uri uri = c15321r.f82795a;
        this.f82778h = uri;
        String str = (String) C15678a.m80393e(uri.getHost());
        int port = this.f82778h.getPort();
        m79199p(c15321r);
        try {
            this.f82781k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f82781k, port);
            if (this.f82781k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f82780j = multicastSocket;
                multicastSocket.joinGroup(this.f82781k);
                this.f82779i = this.f82780j;
            } else {
                this.f82779i = new DatagramSocket(inetSocketAddress);
            }
            this.f82779i.setSoTimeout(this.f82775e);
            this.f82782l = true;
            m79200q(c15321r);
            return -1L;
        } catch (IOException e10) {
            throw new a(e10, 2001);
        } catch (SecurityException e11) {
            throw new a(e11, UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND);
        }
    }

    @Override // p438kd.InterfaceC15314l
    public int read(byte[] bArr, int i10, int i11) throws a {
        if (i11 == 0) {
            return 0;
        }
        if (this.f82783m == 0) {
            try {
                ((DatagramSocket) C15678a.m80393e(this.f82779i)).receive(this.f82777g);
                int length = this.f82777g.getLength();
                this.f82783m = length;
                m79197n(length);
            } catch (SocketTimeoutException e10) {
                throw new a(e10, 2002);
            } catch (IOException e11) {
                throw new a(e11, 2001);
            }
        }
        int length2 = this.f82777g.getLength();
        int i12 = this.f82783m;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f82776f, length2 - i12, bArr, i10, iMin);
        this.f82783m -= iMin;
        return iMin;
    }

    public C15315l0(int i10) {
        this(i10, 8000);
    }

    public C15315l0() {
        this(2000);
    }
}
