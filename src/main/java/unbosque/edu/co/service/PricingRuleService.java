package unbosque.edu.co.service;

import org.jetbrains.annotations.NotNull;
import unbosque.edu.co.model.PricingContext;
import unbosque.edu.co.model.PricingDecision;

public interface PricingRuleService {

	@NotNull PricingDecision execute(final @NotNull PricingContext context);

}
