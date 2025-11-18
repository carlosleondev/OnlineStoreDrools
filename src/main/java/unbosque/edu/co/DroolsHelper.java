package unbosque.edu.co;

import org.jetbrains.annotations.NotNull;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.runtime.KieContainer;
import org.kie.internal.io.ResourceFactory;

public class DroolsHelper {

	private static final String DRL_FILE_PATH;
	private final KieContainer kieContainer;

	static {
		DRL_FILE_PATH = "rules/pricing_rules.drl";
	}

	public DroolsHelper() {
		final KieServices kieServices = KieServices.Factory.get();
		final KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

		kieFileSystem.write(ResourceFactory.newClassPathResource(DRL_FILE_PATH));

		KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
		kieBuilder.buildAll();

		final KieModule kieModule = kieBuilder.getKieModule();
		this.kieContainer = kieServices.newKieContainer(kieModule.getReleaseId());
	}

	public @NotNull KieContainer getKieContainer() {
		return this.kieContainer;
	}

}