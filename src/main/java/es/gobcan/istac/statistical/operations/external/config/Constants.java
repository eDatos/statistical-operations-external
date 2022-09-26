package es.gobcan.istac.statistical.operations.external.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

@Component("constants")
public final class Constants {

    public static final String SPRING_PROFILE_ENV = "env";
    public static final String SPRING_PROFILE_DEVELOPMENT = "dev";

    public static final String INTERNAL_CONFIG_ID = "INTERNAL";

    public static final String DEFAULT_LANG = "es";

    public static final List<String> AVAILABLE_LANGS = Arrays.asList(Constants.DEFAULT_LANG, "en", "ca");
    public static final String LANGUAGE_COOKIE = "chosenLocale";

    private Constants() {
    }
}
