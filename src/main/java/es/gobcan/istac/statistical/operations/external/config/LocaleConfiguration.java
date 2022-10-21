package es.gobcan.istac.statistical.operations.external.config;

import java.io.IOException;
import java.util.Locale;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.util.WebUtils;

import es.gobcan.istac.statistical.operations.external.service.MetadataService;

@Configuration
public class LocaleConfiguration extends WebMvcConfigurerAdapter {

    private String languageCookie;

    public LocaleConfiguration(MetadataService metadataService) {
        languageCookie = metadataService.getLanguageCookie();
    }

    public class LocaleCheckInterceptor extends HandlerInterceptorAdapter {

        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {

            Cookie langCookie = WebUtils.getCookie(request, languageCookie);
            if (langCookie != null) {
                LocaleContextHolder.setLocale(Locale.forLanguageTag(langCookie.getValue()));
                this.redirect(request, response);
            }
            return true;
        }

        private void redirect(HttpServletRequest request, HttpServletResponse response) throws IOException {
            response.sendRedirect(UriComponentsBuilder.fromHttpUrl(request.getRequestURL().toString()).queryParam(languageCookie, Constants.DEFAULT_LANG).build().toString());
        }
    }


    @Bean(name = "localeResolver")
    public LocaleResolver localeResolver() {
        CookieLocaleResolver r = new CookieLocaleResolver();
        r.setDefaultLocale(new Locale(Constants.DEFAULT_LANG));
        r.setCookieName(languageCookie);
        r.setCookieMaxAge(86400); // 24 * 60 * 60
        r.setCookieHttpOnly(false);
        return r;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        LocaleChangeInterceptor localeChangeInterceptor = new LocaleChangeInterceptor();

        localeChangeInterceptor.setParamName(languageCookie);
        registry.addInterceptor(localeChangeInterceptor);

    }
}
