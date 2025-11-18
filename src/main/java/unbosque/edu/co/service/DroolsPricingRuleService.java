package unbosque.edu.co.service;

import org.jetbrains.annotations.NotNull;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import unbosque.edu.co.model.PricingContext;
import unbosque.edu.co.model.PricingDecision;

public class DroolsPricingRuleService
	implements PricingRuleService {

	private final KieContainer kieContainer;

	public DroolsPricingRuleService(final @NotNull KieContainer kieContainer) {
		this.kieContainer = kieContainer;
	}

	@Override
	public @NotNull PricingDecision execute(final @NotNull PricingContext context) {

		final PricingDecision decision = new PricingDecision(context.getSku());
		final KieSession kieSession = kieContainer.newKieSession();

		try {
			kieSession.insert(context);
			kieSession.insert(decision);

			int fired = kieSession.fireAllRules(200);

			if (fired == 200) {
				throw new RuntimeException("Loop in DRL.");
			}

		} finally {
			kieSession.dispose();
		}

		return decision;
	}
}

