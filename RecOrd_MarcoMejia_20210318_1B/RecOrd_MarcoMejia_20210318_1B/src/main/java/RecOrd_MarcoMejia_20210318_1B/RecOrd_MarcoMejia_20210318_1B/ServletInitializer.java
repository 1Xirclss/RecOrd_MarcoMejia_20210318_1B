package RecOrd_MarcoMejia_20210318_1B.RecOrd_MarcoMejia_20210318_1B;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(RecOrdMarcoMejia202103181BApplication.class);
	}

}
