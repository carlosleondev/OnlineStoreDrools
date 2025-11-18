package unbosque.edu.co.model;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class PricingDecision {

	private final String sku;

	private boolean increasePrice;
	private boolean decreasePrice;
	private boolean applyDiscount;
	private boolean removeDiscount;
	private final List<String> rulesFired;

	public PricingDecision(final @NotNull String sku) {
		this.sku = sku;
		this.increasePrice = false;
		this.decreasePrice = false;
		this.applyDiscount = false;
		this.removeDiscount = false;
		this.rulesFired = new ArrayList<>();
	}

	public void addRuleFired(final @NotNull String ruleFired) {
		this.rulesFired.add(ruleFired);
	}

	public @NotNull String getSku() {
		return sku;
	}

	public boolean isIncreasePrice() {
		return increasePrice;
	}

	public void setIncreasePrice(final boolean increasePrice) {
		this.increasePrice = increasePrice;
	}

	public boolean isDecreasePrice() {
		return decreasePrice;
	}

	public void setDecreasePrice(final boolean decreasePrice) {
		this.decreasePrice = decreasePrice;
	}

	public boolean isApplyDiscount() {
		return applyDiscount;
	}

	public void setApplyDiscount(final boolean applyDiscount) {
		this.applyDiscount = applyDiscount;
	}

	public boolean isRemoveDiscount() {
		return removeDiscount;
	}

	public void setRemoveDiscount(final boolean removeDiscount) {
		this.removeDiscount = removeDiscount;
	}

	public @NotNull List<String> getRulesFired() {
		return rulesFired;
	}

	@Override
	public String toString() {
		return "PricingDecision{" +
		       "sku='" + sku + '\'' +
		       ", increasePrice=" + increasePrice +
		       ", decreasePrice=" + decreasePrice +
		       ", applyDiscount=" + applyDiscount +
		       ", removeDiscount=" + removeDiscount +
		       ", rulesFired=" + rulesFired +
		       '}';
	}
}
