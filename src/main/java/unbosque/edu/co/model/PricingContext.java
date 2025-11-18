package unbosque.edu.co.model;

import org.jetbrains.annotations.NotNull;

public class PricingContext {

	private final String sku;

	private boolean demandHigh;
	private boolean demandLow;
	private boolean supplyLow;
	private boolean salesVolumeHigh;
	private boolean salesVolumeLow;
	private boolean marginHigh;
	private boolean marginLow;
	private boolean restockTimeLong;
	private boolean requestsFinancing;
	private boolean freeShipping;
	private boolean restrictedReturnPolicy;
	private boolean extendedWarranty;

	public PricingContext(final @NotNull String sku) {
		this.sku = sku;
	}

	public @NotNull String getSku() {
		return sku;
	}

	public boolean isDemandHigh() {
		return demandHigh;
	}

	public void setDemandHigh(final boolean demandHigh) {
		this.demandHigh = demandHigh;
	}

	public boolean isDemandLow() {
		return demandLow;
	}

	public void setDemandLow(final boolean demandLow) {
		this.demandLow = demandLow;
	}

	public boolean isSupplyLow() {
		return supplyLow;
	}

	public void setSupplyLow(final boolean supplyLow) {
		this.supplyLow = supplyLow;
	}

	public boolean isSalesVolumeHigh() {
		return salesVolumeHigh;
	}

	public void setSalesVolumeHigh(final boolean salesVolumeHigh) {
		this.salesVolumeHigh = salesVolumeHigh;
	}

	public boolean isSalesVolumeLow() {
		return salesVolumeLow;
	}

	public void setSalesVolumeLow(final boolean salesVolumeLow) {
		this.salesVolumeLow = salesVolumeLow;
	}

	public boolean isMarginHigh() {
		return marginHigh;
	}

	public void setMarginHigh(final boolean marginHigh) {
		this.marginHigh = marginHigh;
	}

	public boolean isMarginLow() {
		return marginLow;
	}

	public void setMarginLow(final boolean marginLow) {
		this.marginLow = marginLow;
	}

	public boolean isRestockTimeLong() {
		return restockTimeLong;
	}

	public void setRestockTimeLong(final boolean restockTimeLong) {
		this.restockTimeLong = restockTimeLong;
	}

	public boolean isRequestsFinancing() {
		return requestsFinancing;
	}

	public void setRequestsFinancing(final boolean requestsFinancing) {
		this.requestsFinancing = requestsFinancing;
	}

	public boolean isFreeShipping() {
		return freeShipping;
	}

	public void setFreeShipping(final boolean freeShipping) {
		this.freeShipping = freeShipping;
	}

	public boolean isRestrictedReturnPolicy() {
		return restrictedReturnPolicy;
	}

	public void setRestrictedReturnPolicy(final boolean restrictedReturnPolicy) {
		this.restrictedReturnPolicy = restrictedReturnPolicy;
	}

	public boolean isExtendedWarranty() {
		return extendedWarranty;
	}

	public void setExtendedWarranty(final boolean extendedWarranty) {
		this.extendedWarranty = extendedWarranty;
	}

	@Override
	public String toString() {
		return "PricingContext{" +
		       "sku='" + sku + '\'' +
		       ", demandHigh=" + demandHigh +
		       ", demandLow=" + demandLow +
		       ", supplyLow=" + supplyLow +
		       ", salesVolumeHigh=" + salesVolumeHigh +
		       ", salesVolumeLow=" + salesVolumeLow +
		       ", marginHigh=" + marginHigh +
		       ", marginLow=" + marginLow +
		       ", restockTimeLong=" + restockTimeLong +
		       ", requestsFinancing=" + requestsFinancing +
		       ", freeShipping=" + freeShipping +
		       ", restrictedReturnPolicy=" + restrictedReturnPolicy +
		       ", extendedWarranty=" + extendedWarranty +
		       '}';
	}
}
