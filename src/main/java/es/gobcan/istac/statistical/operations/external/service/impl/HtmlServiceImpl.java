package es.gobcan.istac.statistical.operations.external.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import org.siemac.metamac.rest.common.v1_0.domain.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import org.springframework.beans.factory.annotation.Value;

import es.gobcan.istac.statistical.operations.external.annotation.NotLogging;
import es.gobcan.istac.statistical.operations.external.service.HtmlService;
import es.gobcan.istac.statistical.operations.external.service.MetadataService;
import es.gobcan.istac.statistical.operations.external.web.dto.Instance;
import es.gobcan.istac.statistical.operations.external.web.dto.Operation;
import es.gobcan.istac.statistical.operations.external.web.util.LanguageUtil;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

@Service
@NotLogging
public class HtmlServiceImpl implements HtmlService {

    private final Logger    log = LoggerFactory.getLogger(HtmlServiceImpl.class);

    @Autowired
    private MetadataService metadataService;

    @Autowired
    private LanguageUtil    languageUtil;

    @Autowired
    private MessageSource   messageSource;

    @Value("${info.project.version}")
    private String          appVersion;

    @Override
    public String getHeaderHtml() {
        Locale locale = LocaleContextHolder.getLocale();
        String appName = messageSource.getMessage("global.title", null, locale);
        String appId = "statistical-operations-external";
        String paramLocale = metadataService.getLanguageCookie();
        String apiKey = metadataService.getOperationsApiKey();
        String theme = getTheme();
        String themeParam = theme == null ? "" : "organisation=" + theme;
        String appUrl = metadataService.getAppUrl();
        return getHtml(String.format("%s?appName=%s&appId=%s&appUrl=%s&appVersion=%s&apiKey=%s&%s=%s&%s", metadataService.getNavbarUrl(), appName, appId, appUrl, appVersion, apiKey, paramLocale, locale, themeParam));
    }

    private String getTheme() {
        List<String> acceptedThemes = Arrays.asList("ibestat", "iecm", "istac");
        String theme = getCookieValue("theme");
        if (theme != null && !theme.isEmpty() && acceptedThemes.contains(theme)) {
            return theme;
        } else {
            return null;
        }
    }

    private String getCookieValue(String name) {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (!(requestAttributes instanceof ServletRequestAttributes)) {
            return null; // no HTTP request in this thread
        }
        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            return null;
        }
        for (Cookie cookie : cookies) {
            if (name.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }

    @Override
    public String getFooterHtml() {
        Locale locale = LocaleContextHolder.getLocale();
        String paramLocale = metadataService.getLanguageCookie();
        return getHtml(String.format("%s?%s=%s", metadataService.getFooterUrl(), paramLocale, locale));
    }

    @Override
    public String getMetaKeywords(Operation operation) {
        List<String> keywords = new ArrayList<>();
        keywords.add(operation.getId());
        if (operation.getSubjectArea() != null) {
            keywords.add(languageUtil.getTranslation(operation.getSubjectArea().getName()));
        } else {
            log.error("Operation {} has no subject area or its category does not exist in SRM. Rendering without subject area.", operation.getId());
        }

        if (operation.getAcronym() != null) {
            keywords.add(languageUtil.getTranslation(operation.getAcronym()));
        }

        List<Resource> secondarySubjectAreas = operation.getSecondarySubjectAreas();
        if (secondarySubjectAreas != null) {
            for (Resource resource : secondarySubjectAreas) {
                keywords.add(languageUtil.getTranslation(resource.getName()));
            }
        }
        return String.join(",", keywords);
    }

    @Override
    public String getMetaKeywords(Instance instance) {
        if (instance == null) {
            return null;
        }
        List<String> keywords = new ArrayList<>();
        keywords.add(instance.getId());
        keywords.add(languageUtil.getTranslation(instance.getStatisticalOperation().getName()));

        if (instance.getAcronym() != null) {
            keywords.add(languageUtil.getTranslation(instance.getAcronym()));
        }
        return String.join(",", keywords);
    }

    private String getHtml(String urlToRead) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            return restTemplate.getForObject(urlToRead, String.class);
        } catch (Exception e) {
            log.error("Error when obtaining HTML from URL: {}", urlToRead);
            return null;
        }
    }

}
