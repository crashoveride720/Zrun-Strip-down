package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.baidu.mapapi.UIMsg;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class pi5 extends mp4 {

    /* JADX INFO: renamed from: e */
    public final byte[] f54516e;

    /* JADX INFO: renamed from: f */
    public final DatagramPacket f54517f;

    /* JADX INFO: renamed from: g */
    public Uri f54518g;

    /* JADX INFO: renamed from: h */
    public DatagramSocket f54519h;

    /* JADX INFO: renamed from: i */
    public MulticastSocket f54520i;

    /* JADX INFO: renamed from: j */
    public InetAddress f54521j;

    /* JADX INFO: renamed from: k */
    public boolean f54522k;

    /* JADX INFO: renamed from: l */
    public int f54523l;

    public pi5(int i10, int i11) {
        super(true);
        byte[] bArr = new byte[2000];
        this.f54516e = bArr;
        this.f54517f = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws oi5 {
        if (i11 == 0) {
            return 0;
        }
        if (this.f54523l == 0) {
            try {
                DatagramSocket datagramSocket = this.f54519h;
                if (datagramSocket == null) {
                    throw null;
                }
                DatagramPacket datagramPacket = this.f54517f;
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f54523l = length;
                m53063f(length);
            } catch (SocketTimeoutException e10) {
                throw new oi5(e10, 2002);
            } catch (IOException e11) {
                throw new oi5(e11, 2001);
            }
        }
        int length2 = this.f54517f.getLength();
        int i12 = this.f54523l;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f54516e, length2 - i12, bArr, i10, iMin);
        this.f54523l -= iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws oi5 {
        Uri uri = z15Var.f60662a;
        this.f54518g = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f54518g.getPort();
        m53061d(z15Var);
        try {
            this.f54521j = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f54521j, port);
            if (this.f54521j.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f54520i = multicastSocket;
                multicastSocket.joinGroup(this.f54521j);
                this.f54519h = this.f54520i;
            } else {
                this.f54519h = new DatagramSocket(inetSocketAddress);
            }
            this.f54519h.setSoTimeout(8000);
            this.f54522k = true;
            m53062e(z15Var);
            return -1L;
        } catch (IOException e10) {
            throw new oi5(e10, 2001);
        } catch (SecurityException e11) {
            throw new oi5(e11, UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() {
        this.f54518g = null;
        MulticastSocket multicastSocket = this.f54520i;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f54521j;
                if (inetAddress == null) {
                    throw null;
                }
                multicastSocket.leaveGroup(inetAddress);
                this.f54520i = null;
            } catch (IOException unused) {
            }
        }
        DatagramSocket datagramSocket = this.f54519h;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f54519h = null;
        }
        this.f54521j = null;
        this.f54523l = 0;
        if (this.f54522k) {
            this.f54522k = false;
            m53064g();
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        return this.f54518g;
    }
}
