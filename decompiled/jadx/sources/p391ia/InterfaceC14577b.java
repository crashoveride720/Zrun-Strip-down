package p391ia;

import ca.C2158a;
import ca.C2159b;
import com.drake.net.R$string;
import com.drake.net.exception.ConvertException;
import com.drake.net.exception.DownloadFileException;
import com.drake.net.exception.HttpFailureException;
import com.drake.net.exception.NetConnectException;
import com.drake.net.exception.NetException;
import com.drake.net.exception.NetSocketTimeoutException;
import com.drake.net.exception.NoCacheException;
import com.drake.net.exception.RequestParamsException;
import com.drake.net.exception.ResponseException;
import com.drake.net.exception.ServerResponseException;
import com.drake.net.exception.URLParseException;
import java.net.UnknownHostException;
import p601ra.C18029d;

/* JADX INFO: renamed from: ia.b */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14577b {

    /* JADX INFO: renamed from: a */
    public static final a f79780a = a.f79781b;

    /* JADX INFO: renamed from: ia.b$a */
    public static final class a implements InterfaceC14577b {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ a f79781b = new a();

        @Override // p391ia.InterfaceC14577b
        public void onError(Throwable th2) {
            b.m75890a(this, th2);
        }
    }

    /* JADX INFO: renamed from: ia.b$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m75890a(InterfaceC14577b interfaceC14577b, Throwable th2) {
            String string;
            th2.getClass();
            if (th2 instanceof UnknownHostException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_host_error);
            } else if (th2 instanceof URLParseException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_url_error);
            } else if (th2 instanceof NetConnectException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_connect_error);
            } else if (th2 instanceof NetSocketTimeoutException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_connect_timeout_error, th2.getMessage());
            } else if (th2 instanceof DownloadFileException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_download_error);
            } else if (th2 instanceof ConvertException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_parse_error);
            } else if (th2 instanceof RequestParamsException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_request_error);
            } else if (th2 instanceof ServerResponseException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_server_error);
            } else if (th2 instanceof NullPointerException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_null_error);
            } else if (th2 instanceof NoCacheException) {
                string = C2159b.f9801a.m9164a().getString(R$string.net_no_cache_error);
            } else if (th2 instanceof ResponseException) {
                string = th2.getMessage();
            } else if (th2 instanceof HttpFailureException) {
                string = C2159b.f9801a.m9164a().getString(R$string.request_failure);
            } else {
                string = th2 instanceof NetException ? C2159b.f9801a.m9164a().getString(R$string.net_error) : C2159b.f9801a.m9164a().getString(R$string.net_other_error);
            }
            C2158a.m9159b(th2);
            C18029d.m87904c(string);
        }
    }

    void onError(Throwable th2);
}
