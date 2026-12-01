package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.Objects;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class hu0 extends SSLSocketFactory {

    /* JADX INFO: renamed from: a */
    public final SSLSocketFactory f49486a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iu0 f49487b;

    public hu0(iu0 iu0Var) {
        Objects.requireNonNull(iu0Var);
        this.f49487b = iu0Var;
        this.f49486a = (SSLSocketFactory) SSLSocketFactory.getDefault();
    }

    /* JADX INFO: renamed from: a */
    public final Socket m50440a(Socket socket) throws SocketException {
        iu0 iu0Var = this.f49487b;
        if (iu0Var.m50900i() > 0) {
            socket.setReceiveBufferSize(iu0Var.m50900i());
        }
        iu0Var.m50899h(socket);
        return socket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10) throws IOException {
        Socket socketCreateSocket = this.f49486a.createSocket(str, i10);
        m50440a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f49486a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f49486a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) throws IOException {
        Socket socketCreateSocket = this.f49486a.createSocket(str, i10, inetAddress, i11);
        m50440a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10) throws IOException {
        Socket socketCreateSocket = this.f49486a.createSocket(inetAddress, i10);
        m50440a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws IOException {
        Socket socketCreateSocket = this.f49486a.createSocket(inetAddress, i10, inetAddress2, i11);
        m50440a(socketCreateSocket);
        return socketCreateSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        Socket socketCreateSocket = this.f49486a.createSocket(socket, str, i10, z10);
        m50440a(socketCreateSocket);
        return socketCreateSocket;
    }
}
