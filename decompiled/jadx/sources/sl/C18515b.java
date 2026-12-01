package sl;

import ca.C2159b;
import com.drake.net.R$string;
import com.drake.net.exception.ConvertException;
import com.drake.net.exception.RequestParamsException;
import com.drake.net.exception.ResponseException;
import com.drake.net.exception.ServerResponseException;
import ga.InterfaceC13928a;
import java.lang.reflect.Type;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15546l;
import ma.C15939f;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p278d8.C13028e;
import p399ip.C14693t;
import p739xn.C20221e0;

/* JADX INFO: renamed from: sl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C18515b implements InterfaceC13928a {

    /* JADX INFO: renamed from: e */
    public static final a f94278e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final AbstractC16581b f94279f = C16613x.m83265b(null, new InterfaceC16567l() { // from class: sl.a
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C18515b.m89832b((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: b */
    public final String f94280b;

    /* JADX INFO: renamed from: c */
    public final String f94281c;

    /* JADX INFO: renamed from: d */
    public final String f94282d;

    public /* synthetic */ C18515b(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "0" : str, (i10 & 2) != 0 ? "errorCode" : str2, (i10 & 4) != 0 ? "errorMsg" : str3);
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m89832b(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        c16589f.m83184c(true);
        return C20221e0.f100007a;
    }

    @Override // ga.InterfaceC13928a
    /* JADX INFO: renamed from: a */
    public <R> R mo73705a(Type type, Response response) throws ConvertException, RequestParamsException, ServerResponseException, ResponseException {
        String strString;
        type.getClass();
        response.getClass();
        try {
            return (R) InterfaceC13928a.f77238a.mo73705a(type, response);
        } catch (ConvertException unused) {
            int iCode = response.code();
            if (200 > iCode || iCode >= 300) {
                if (400 <= iCode && iCode < 500) {
                    throw new RequestParamsException(response, String.valueOf(iCode), null, null, 12, null);
                }
                if (iCode >= 500) {
                    throw new ServerResponseException(response, String.valueOf(iCode), null, null, 12, null);
                }
                C13028e.m70183a(response, "Http status code not within range", null, 12);
                return null;
            }
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                return null;
            }
            InterfaceC15546l interfaceC15546lM81435i = C15939f.m81435i(response.request());
            if (interfaceC15546lM81435i == null) {
                C13028e.m70183a(response, "Request does not contain KType", null, 12);
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(strString);
                String string = jSONObject.getString(this.f94281c);
                if (!C15526s.m79938b(string, this.f94280b)) {
                    throw new ResponseException(response, jSONObject.optString(this.f94282d, C2159b.f9801a.m9164a().getString(R$string.no_error_message)), null, string, 4, null);
                }
                String string2 = jSONObject.getString("data");
                string2.getClass();
                return (R) m89833c(string2, interfaceC15546lM81435i);
            } catch (JSONException unused2) {
                return (R) m89833c(strString, interfaceC15546lM81435i);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final <R> R m89833c(String str, InterfaceC15546l interfaceC15546l) {
        str.getClass();
        interfaceC15546l.getClass();
        return (R) f94279f.m83163a(C14693t.m76332c(AbstractC16581b.f86297d.m83166d(), interfaceC15546l), str);
    }

    /* JADX INFO: renamed from: sl.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C18515b(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f94280b = str;
        this.f94281c = str2;
        this.f94282d = str3;
    }
}
