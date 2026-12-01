package okhttp3.internal.http;

import com.qix.library.command.CommandCode;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import p490n6.C16412h0;
import p614rp.C18231j;
import p614rp.C18241o;
import p687vo.C19606c0;
import p765yn.C20795m0;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpHeaders {
    private static final C18241o QUOTED_STRING_DELIMITERS;
    private static final C18241o TOKEN_DELIMITERS;

    static {
        C18241o.a aVar = C18241o.f93358d;
        QUOTED_STRING_DELIMITERS = aVar.m88748d("\"\\");
        TOKEN_DELIMITERS = aVar.m88748d("\t ,=");
    }

    public static final boolean hasBody(Response response) {
        response.getClass();
        return promisesBody(response);
    }

    public static final List<Challenge> parseChallenges(Headers headers, String str) {
        headers.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C19606c0.m93815H(str, headers.name(i10), true)) {
                try {
                    readChallengeHeader(new C18231j().mo88620O(headers.value(i10)), arrayList);
                } catch (EOFException e10) {
                    Platform.Companion.get().log("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean promisesBody(Response response) {
        response.getClass();
        if (C15526s.m79938b(response.request().method(), "HEAD")) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && Util.headersContentLength(response) == -1 && !C19606c0.m93815H("chunked", Response.header$default(response, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba A[EDGE_INSN: B:59:0x00ba->B:48:0x00ba BREAK  A[LOOP:2: B:22:0x0071->B:47:0x00b8], SYNTHETIC] */
    private static final void readChallengeHeader(C18231j c18231j, List<Challenge> list) throws EOFException {
        String token;
        while (true) {
            String token2 = null;
            while (true) {
                if (token2 == null) {
                    skipCommasAndWhitespace(c18231j);
                    token2 = readToken(c18231j);
                    if (token2 == null) {
                        return;
                    }
                }
                boolean zSkipCommasAndWhitespace = skipCommasAndWhitespace(c18231j);
                String token3 = readToken(c18231j);
                if (token3 == null) {
                    if (c18231j.mo88618M0()) {
                        list.add(new Challenge(token2, (Map<String, String>) C20795m0.m97642h()));
                        return;
                    }
                    return;
                }
                int iSkipAll = Util.skipAll(c18231j, (byte) 61);
                boolean zSkipCommasAndWhitespace2 = skipCommasAndWhitespace(c18231j);
                if (zSkipCommasAndWhitespace || !(zSkipCommasAndWhitespace2 || c18231j.mo88618M0())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iSkipAll2 = iSkipAll + Util.skipAll(c18231j, (byte) 61);
                    while (true) {
                        if (token3 != null) {
                            if (iSkipAll2 != 0) {
                                break;
                                break;
                            }
                            if (iSkipAll2 <= 1) {
                                return;
                            }
                            if (startsWith(c18231j, CommandCode.COMMAND_RET_STEP_DATA)) {
                                token = readQuotedString(c18231j);
                            } else {
                                token = readToken(c18231j);
                            }
                            if (token != null) {
                                return;
                            }
                            if (skipCommasAndWhitespace(c18231j)) {
                            }
                            token3 = null;
                        } else {
                            token3 = readToken(c18231j);
                            if (!skipCommasAndWhitespace(c18231j)) {
                                iSkipAll2 = Util.skipAll(c18231j, (byte) 61);
                                if (iSkipAll2 != 0) {
                                    break;
                                }
                                if (iSkipAll2 <= 1 || skipCommasAndWhitespace(c18231j)) {
                                    return;
                                }
                                if (startsWith(c18231j, CommandCode.COMMAND_RET_STEP_DATA)) {
                                    token = readQuotedString(c18231j);
                                } else {
                                    token = readToken(c18231j);
                                }
                                if (token != null || ((String) linkedHashMap.put(token3, token)) != null) {
                                    return;
                                }
                                if (skipCommasAndWhitespace(c18231j) && !c18231j.mo88618M0()) {
                                    return;
                                } else {
                                    token3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new Challenge(token2, linkedHashMap));
                    token2 = token3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, token3 + C19606c0.m93820M("=", iSkipAll));
                    mapSingletonMap.getClass();
                    list.add(new Challenge(token2, (Map<String, String>) mapSingletonMap));
                }
            }
        }
    }

    private static final String readQuotedString(C18231j c18231j) throws EOFException {
        if (c18231j.readByte() != 34) {
            C16412h0.m82600a("Failed requirement.");
            return null;
        }
        C18231j c18231j2 = new C18231j();
        while (true) {
            long jMo88631b1 = c18231j.mo88631b1(QUOTED_STRING_DELIMITERS);
            if (jMo88631b1 == -1) {
                return null;
            }
            if (c18231j.m88610F(jMo88631b1) == 34) {
                c18231j2.write(c18231j, jMo88631b1);
                c18231j.readByte();
                return c18231j2.m88654p0();
            }
            if (c18231j.size() == jMo88631b1 + 1) {
                return null;
            }
            c18231j2.write(c18231j, jMo88631b1);
            c18231j.readByte();
            c18231j2.write(c18231j, 1L);
        }
    }

    private static final String readToken(C18231j c18231j) {
        long jMo88631b1 = c18231j.mo88631b1(TOKEN_DELIMITERS);
        if (jMo88631b1 == -1) {
            jMo88631b1 = c18231j.size();
        }
        if (jMo88631b1 != 0) {
            return c18231j.mo88668y0(jMo88631b1);
        }
        return null;
    }

    public static final void receiveHeaders(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        cookieJar.getClass();
        httpUrl.getClass();
        headers.getClass();
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.Companion.parseAll(httpUrl, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(httpUrl, all);
    }

    private static final boolean skipCommasAndWhitespace(C18231j c18231j) throws EOFException {
        boolean z10 = false;
        while (!c18231j.mo88618M0()) {
            byte bM88610F = c18231j.m88610F(0L);
            if (bM88610F == 44) {
                c18231j.readByte();
                z10 = true;
            } else {
                if (bM88610F != 32 && bM88610F != 9) {
                    break;
                }
                c18231j.readByte();
            }
        }
        return z10;
    }

    private static final boolean startsWith(C18231j c18231j, byte b10) {
        return !c18231j.mo88618M0() && c18231j.m88610F(0L) == b10;
    }
}
