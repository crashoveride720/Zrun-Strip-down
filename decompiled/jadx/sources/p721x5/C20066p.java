package p721x5;

import android.content.pm.PackageInfo;
import android.os.Build;
import com.baidu.p055ar.npc.C3389a;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p695w5.C19665f;
import p695w5.C19666g;

/* JADX INFO: renamed from: x5.p */
/* JADX INFO: loaded from: classes.dex */
public class C20066p {

    /* JADX INFO: renamed from: a */
    public static final AbstractC20051a.b f99585a = new AbstractC20051a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");

    /* JADX INFO: renamed from: b */
    public static final AbstractC20051a.b f99587b = new AbstractC20051a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");

    /* JADX INFO: renamed from: c */
    public static final AbstractC20051a.e f99589c = new AbstractC20051a.e("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");

    /* JADX INFO: renamed from: d */
    public static final AbstractC20051a.c f99591d = new AbstractC20051a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");

    /* JADX INFO: renamed from: e */
    public static final AbstractC20051a.f f99593e = new AbstractC20051a.f("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    /* JADX INFO: renamed from: f */
    @Deprecated
    public static final AbstractC20051a.f f99595f = new AbstractC20051a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: g */
    @Deprecated
    public static final AbstractC20051a.f f99597g = new AbstractC20051a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: h */
    public static final AbstractC20051a.f f99599h = new AbstractC20051a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");

    /* JADX INFO: renamed from: i */
    public static final AbstractC20051a.f f99601i = new AbstractC20051a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");

    /* JADX INFO: renamed from: j */
    public static final AbstractC20051a.f f99603j = new AbstractC20051a.f("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");

    /* JADX INFO: renamed from: k */
    public static final AbstractC20051a.c f99604k = new AbstractC20051a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");

    /* JADX INFO: renamed from: l */
    public static final AbstractC20051a.c f99605l = new AbstractC20051a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");

    /* JADX INFO: renamed from: m */
    public static final AbstractC20051a.c f99606m = new AbstractC20051a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");

    /* JADX INFO: renamed from: n */
    public static final AbstractC20051a.c f99607n = new AbstractC20051a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");

    /* JADX INFO: renamed from: o */
    public static final AbstractC20051a.c f99608o = new AbstractC20051a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");

    /* JADX INFO: renamed from: p */
    public static final AbstractC20051a.c f99609p = new AbstractC20051a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");

    /* JADX INFO: renamed from: q */
    public static final AbstractC20051a.b f99610q = new AbstractC20051a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");

    /* JADX INFO: renamed from: r */
    public static final AbstractC20051a.b f99611r = new AbstractC20051a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");

    /* JADX INFO: renamed from: s */
    public static final AbstractC20051a.c f99612s = new AbstractC20051a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");

    /* JADX INFO: renamed from: t */
    public static final AbstractC20051a.f f99613t = new AbstractC20051a.f("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");

    /* JADX INFO: renamed from: u */
    public static final AbstractC20051a.c f99614u = new AbstractC20051a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");

    /* JADX INFO: renamed from: v */
    public static final AbstractC20051a.b f99615v = new AbstractC20051a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");

    /* JADX INFO: renamed from: w */
    public static final AbstractC20051a.b f99616w = new AbstractC20051a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");

    /* JADX INFO: renamed from: x */
    public static final AbstractC20051a.f f99617x = new AbstractC20051a.f("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");

    /* JADX INFO: renamed from: y */
    public static final AbstractC20051a.f f99618y = new AbstractC20051a.f("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");

    /* JADX INFO: renamed from: z */
    public static final AbstractC20051a.f f99619z = new AbstractC20051a.f("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");

    /* JADX INFO: renamed from: A */
    public static final AbstractC20051a.b f99559A = new AbstractC20051a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");

    /* JADX INFO: renamed from: B */
    public static final AbstractC20051a.b f99560B = new AbstractC20051a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");

    /* JADX INFO: renamed from: C */
    public static final AbstractC20051a.d f99561C = new AbstractC20051a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");

    /* JADX INFO: renamed from: D */
    public static final AbstractC20051a.b f99562D = new AbstractC20051a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");

    /* JADX INFO: renamed from: E */
    public static final AbstractC20051a.b f99563E = new AbstractC20051a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");

    /* JADX INFO: renamed from: F */
    public static final AbstractC20051a.b f99564F = new AbstractC20051a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");

    /* JADX INFO: renamed from: G */
    public static final AbstractC20051a.b f99565G = new AbstractC20051a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");

    /* JADX INFO: renamed from: H */
    public static final AbstractC20051a.e f99566H = new AbstractC20051a.e("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");

    /* JADX INFO: renamed from: I */
    public static final AbstractC20051a.e f99567I = new AbstractC20051a.e("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");

    /* JADX INFO: renamed from: J */
    public static final AbstractC20051a.h f99568J = new AbstractC20051a.h("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");

    /* JADX INFO: renamed from: K */
    public static final AbstractC20051a.h f99569K = new AbstractC20051a.h("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");

    /* JADX INFO: renamed from: L */
    public static final AbstractC20051a.g f99570L = new AbstractC20051a.g("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");

    /* JADX INFO: renamed from: M */
    public static final AbstractC20062l.b f99571M = new AbstractC20062l.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");

    /* JADX INFO: renamed from: N */
    public static final AbstractC20062l.a f99572N = new AbstractC20062l.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");

    /* JADX INFO: renamed from: O */
    public static final AbstractC20051a.h f99573O = new AbstractC20051a.h("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");

    /* JADX INFO: renamed from: P */
    public static final AbstractC20051a.i f99574P = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");

    /* JADX INFO: renamed from: Q */
    public static final AbstractC20051a.d f99575Q = new AbstractC20051a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");

    /* JADX INFO: renamed from: R */
    public static final AbstractC20051a.d f99576R = new AbstractC20051a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");

    /* JADX INFO: renamed from: S */
    public static final AbstractC20051a.h f99577S = new AbstractC20051a.h("FORCE_DARK", "FORCE_DARK");

    /* JADX INFO: renamed from: T */
    public static final AbstractC20051a.d f99578T = new AbstractC20051a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");

    /* JADX INFO: renamed from: U */
    public static final AbstractC20051a.d f99579U = new AbstractC20051a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");

    /* JADX INFO: renamed from: V */
    public static final AbstractC20051a.d f99580V = new AbstractC20051a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");

    /* JADX INFO: renamed from: W */
    public static final AbstractC20051a.d f99581W = new AbstractC20051a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");

    /* JADX INFO: renamed from: X */
    public static final AbstractC20051a.d f99582X = new AbstractC20051a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");

    /* JADX INFO: renamed from: Y */
    public static final AbstractC20051a.d f99583Y = new AbstractC20051a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");

    /* JADX INFO: renamed from: Z */
    public static final AbstractC20051a.d f99584Z = new AbstractC20051a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");

    /* JADX INFO: renamed from: a0 */
    public static final AbstractC20051a.d f99586a0 = new AbstractC20051a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");

    /* JADX INFO: renamed from: b0 */
    public static final AbstractC20051a.d f99588b0 = new AbstractC20051a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");

    /* JADX INFO: renamed from: c0 */
    public static final AbstractC20051a.d f99590c0 = new b("MULTI_PROFILE", "MULTI_PROFILE");

    /* JADX INFO: renamed from: d0 */
    public static final AbstractC20051a.d f99592d0 = new AbstractC20051a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");

    /* JADX INFO: renamed from: e0 */
    public static final AbstractC20051a.d f99594e0 = new AbstractC20051a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");

    /* JADX INFO: renamed from: f0 */
    public static final AbstractC20051a.d f99596f0 = new AbstractC20051a.d("MUTE_AUDIO", "MUTE_AUDIO");

    /* JADX INFO: renamed from: g0 */
    public static final AbstractC20051a.d f99598g0 = new AbstractC20051a.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");

    /* JADX INFO: renamed from: h0 */
    public static final AbstractC20051a.d f99600h0 = new AbstractC20051a.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");

    /* JADX INFO: renamed from: i0 */
    public static final AbstractC20051a.d f99602i0 = new AbstractC20051a.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");

    /* JADX INFO: renamed from: x5.p$a */
    public class a extends AbstractC20051a.i {

        /* JADX INFO: renamed from: d */
        public final Pattern f99620d;

        public a(String str, String str2) {
            super(str, str2);
            this.f99620d = Pattern.compile("\\A\\d+");
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: c */
        public boolean mo95162c() {
            boolean zMo95162c = super.mo95162c();
            if (!zMo95162c || Build.VERSION.SDK_INT >= 29) {
                return zMo95162c;
            }
            PackageInfo packageInfoM94088d = C19665f.m94088d();
            if (packageInfoM94088d == null) {
                return false;
            }
            Matcher matcher = this.f99620d.matcher(packageInfoM94088d.versionName);
            return matcher.find() && Integer.parseInt(packageInfoM94088d.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    }

    /* JADX INFO: renamed from: x5.p$b */
    public class b extends AbstractC20051a.d {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // p721x5.AbstractC20051a
        /* JADX INFO: renamed from: c */
        public boolean mo95162c() {
            if (super.mo95162c() && C19666g.m94096a("MULTI_PROCESS")) {
                return C19665f.m94092h();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static UnsupportedOperationException m95172a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m95173b(String str) {
        return m95174c(str, AbstractC20051a.m95159d());
    }

    /* JADX INFO: renamed from: c */
    public static <T extends InterfaceC20055e> boolean m95174c(String str, Collection<T> collection) {
        HashSet hashSet = new HashSet();
        for (T t10 : collection) {
            if (t10.mo95160a().equals(str)) {
                hashSet.add(t10);
            }
        }
        if (hashSet.isEmpty()) {
            C3389a.m14818a("Unknown feature ", str);
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((InterfaceC20055e) it.next()).isSupported()) {
                return true;
            }
        }
        return false;
    }
}
