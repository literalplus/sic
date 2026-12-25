package li.l1t.sic;

import li.l1t.sic.config.SicProperties;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LandingControllerTest {
    @Test
    void rendersSecureCookieSettingForBothModes() {
        SicProperties properties = new SicProperties();
        LandingController controller = new LandingController(properties, null);

        assertTrue(render(controller).contains("data-secure-auth-cookie=\"true\""));
        properties.setSecureAuthCookie(false);
        assertTrue(render(controller).contains("data-secure-auth-cookie=\"false\""));
    }

    private String render(LandingController controller) {
        ExtendedModelMap model = new ExtendedModelMap();
        String view = controller.main(model);
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        SpringTemplateEngine engine = new SpringTemplateEngine();
        engine.setTemplateResolver(resolver);
        return engine.process(view, new Context(null, model));
    }
}
