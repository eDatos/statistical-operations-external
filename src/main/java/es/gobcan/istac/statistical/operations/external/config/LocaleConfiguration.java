package es.gobcan.istac.statistical.operations.external.config;

import java.io.IOException;
import java.util.Locale;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import org.springframework.web.util.WebUtils;

import es.gobcan.istac.statistical.operations.external.service.MetadataService;

@Configuration
public class LocaleConfiguration extends WebMvcConfigurerAdapter {

    public class LocaleCheckInterceptor extends HandlerInterceptorAdapter {


        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
            Cookie langCookie = WebUtils.getCookie(request, Constants.LANGUAGE_COOKIE);
            if (langCookie != null) {
                LocaleContextHolder.setLocale(Locale.forLanguageTag(langCookie.getValue()));
            }

            return true;
        }

    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LocaleCheckInterceptor());
    }
}
