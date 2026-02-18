package es.gobcan.istac.statistical.operations.external.web.util;

import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;
import org.siemac.edatos.core.common.constants.CoreCommonConstants;
import org.siemac.edatos.core.common.util.CoreCommonUtil;
import org.springframework.stereotype.Component;

@Component("helpers")
public class Helpers {

    public Helpers() {
    }

    public static String html2text(String html) {
        return Jsoup.clean(html, Whitelist.none());
    }

    public static String cleanHtml(String html) {
        return Jsoup.clean(html, new Whitelist().addTags(CoreCommonConstants.WHITELIST_TAGS));
    }

}
