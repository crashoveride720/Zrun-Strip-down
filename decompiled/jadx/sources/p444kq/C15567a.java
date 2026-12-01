package p444kq;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.bouncycastle.math.C17283a;
import p316eq.C13448d;
import p379hq.InterfaceC14423g;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: kq.a */
/* JADX INFO: loaded from: classes6.dex */
public class C15567a {

    /* JADX INFO: renamed from: a */
    public static final Pattern f83422a = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a */
    public static RequestBody m80004a(List<C13448d> list) {
        FormBody.Builder builder = new FormBody.Builder();
        if (list != null) {
            for (C13448d c13448d : list) {
                Object objM71985b = c13448d.m71985b();
                if (objM71985b != null) {
                    String strM71984a = c13448d.m71984a();
                    if (c13448d.m71986c()) {
                        builder.addEncoded(strM71984a, objM71985b.toString());
                    } else {
                        builder.add(strM71984a, objM71985b.toString());
                    }
                }
            }
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public static RequestBody m80005b(MediaType mediaType, List<C13448d> list, List<MultipartBody.Part> list2) {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(mediaType);
        if (list != null) {
            for (C13448d c13448d : list) {
                Object objM71985b = c13448d.m71985b();
                if (objM71985b != null) {
                    builder.addFormDataPart(c13448d.m71984a(), objM71985b.toString());
                }
            }
        }
        if (list2 != null) {
            Iterator<MultipartBody.Part> it = list2.iterator();
            while (it.hasNext()) {
                builder.addPart(it.next());
            }
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: c */
    public static Request m80006c(InterfaceC14423g interfaceC14423g, Request.Builder builder) {
        builder.url(interfaceC14423g.mo75331j()).method(interfaceC14423g.getMethod().name(), interfaceC14423g.mo75324i());
        Headers headersMo75325a = interfaceC14423g.mo75325a();
        if (headersMo75325a != null) {
            builder.headers(headersMo75325a);
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: d */
    public static HttpUrl m80007d(String str, List<C13448d> list, List<C13448d> list2) {
        if (list2 != null) {
            for (C13448d c13448d : list2) {
                String strM71984a = c13448d.m71984a();
                Object objM71985b = c13448d.m71985b();
                if (objM71985b == null) {
                    C17283a.m84787a("Path parameter \"", strM71984a, "\" value must not be null.");
                    return null;
                }
                str = str.replace("{" + strM71984a + "}", C15580n.m80068a(objM71985b.toString(), c13448d.m71986c()));
                if (f83422a.matcher(str).matches()) {
                    C18113c0.m88308a("Path parameters shouldn't perform path traversal ('.' or '..'): ", strM71984a, " is ", objM71985b);
                    return null;
                }
            }
        }
        HttpUrl httpUrl = HttpUrl.get(str);
        if (list == null || list.size() == 0) {
            return httpUrl;
        }
        HttpUrl.Builder builderNewBuilder = httpUrl.newBuilder();
        for (C13448d c13448d2 : list) {
            String strM71984a2 = c13448d2.m71984a();
            Object objM71985b2 = c13448d2.m71985b();
            String string = objM71985b2 == null ? null : objM71985b2.toString();
            if (c13448d2.m71986c()) {
                builderNewBuilder.addEncodedQueryParameter(strM71984a2, string);
            } else {
                builderNewBuilder.addQueryParameter(strM71984a2, string);
            }
        }
        return builderNewBuilder.build();
    }
}
