package unbosque.edu.co.view;

import unbosque.edu.co.DroolsHelper;
import unbosque.edu.co.model.PricingContext;
import unbosque.edu.co.model.PricingDecision;
import unbosque.edu.co.service.DroolsPricingRuleService;
import unbosque.edu.co.service.PricingRuleService;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class PricingAppUI extends JFrame {

	private final PricingRuleService pricingService;

	private final Map<String, JCheckBox> contextCheckboxes = new HashMap<>();
	private JTextArea resultArea;

	private static final Map<String, String> PROP_MAP = new HashMap<>();
	static {
		PROP_MAP.put("DA (Demanda Alta)", "DemandHigh");
		PROP_MAP.put("DB (Demanda Baja)", "DemandLow");
		PROP_MAP.put("OB (Oferta Baja)", "SupplyLow");
		PROP_MAP.put("VA (Volumen Alto)", "SalesVolumeHigh");
		PROP_MAP.put("VB (Volumen Bajo)", "SalesVolumeLow");
		PROP_MAP.put("MA (Margen Alto)", "MarginHigh");
		PROP_MAP.put("MB (Margen Bajo)", "MarginLow");
		PROP_MAP.put("TL (Plazo Largo)", "RestockTimeLong");
		PROP_MAP.put("PF (Solicita Financiación)", "RequestsFinancing");
		PROP_MAP.put("EG (Envío Gratuito)", "FreeShipping");
		PROP_MAP.put("DR (Devolución Restringida)", "RestrictedReturnPolicy");
		PROP_MAP.put("GE (Garantía Extendida)", "ExtendedWarranty");
	}

	public PricingAppUI() {
		super("Motor de Reglas de Precios Dinámicos");

		final DroolsHelper config = new DroolsHelper();
		this.pricingService = new DroolsPricingRuleService(config.getKieContainer());

		setLayout(new BorderLayout(15, 15));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		buildContextPanel();
		buildActionPanel();

		pack();
		setLocationRelativeTo(null);
		setVisible(true);
	}

	private void buildContextPanel() {
		JPanel contextPanel = new JPanel();
		contextPanel.setLayout(new GridLayout(0, 2, 5, 5));
		contextPanel.setBorder(BorderFactory.createTitledBorder("Hechos/Variables de Contexto (Input)"));

		for (String var : PROP_MAP.keySet()) {
			JCheckBox checkBox = new JCheckBox(var);
			contextCheckboxes.put(var, checkBox);
			contextPanel.add(checkBox);
		}

		add(contextPanel, BorderLayout.WEST);
	}

	private void buildActionPanel() {
		JPanel actionPanel = new JPanel(new BorderLayout(10, 10));
		actionPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		JButton runButton = new JButton("> Ejecutar Motor de Reglas");
		runButton.setFont(new Font("SansSerif", Font.BOLD, 14));
		runButton.addActionListener(e -> executeRules());
		actionPanel.add(runButton, BorderLayout.NORTH);

		resultArea = new JTextArea(15, 40);
		resultArea.setEditable(false);
		resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(resultArea);
		actionPanel.add(scrollPane, BorderLayout.CENTER);

		add(actionPanel, BorderLayout.CENTER);
	}

	private void executeRules() {
		final PricingContext context = new PricingContext("SKU-UI-001"); // zzz

		context.setDemandHigh(contextCheckboxes.get("DA (Demanda Alta)").isSelected());
		context.setDemandLow(contextCheckboxes.get("DB (Demanda Baja)").isSelected());
		context.setSupplyLow(contextCheckboxes.get("OB (Oferta Baja)").isSelected());
		context.setSalesVolumeHigh(contextCheckboxes.get("VA (Volumen Alto)").isSelected());
		context.setSalesVolumeLow(contextCheckboxes.get("VB (Volumen Bajo)").isSelected());
		context.setMarginHigh(contextCheckboxes.get("MA (Margen Alto)").isSelected());
		context.setMarginLow(contextCheckboxes.get("MB (Margen Bajo)").isSelected());
		context.setRestockTimeLong(contextCheckboxes.get("TL (Plazo Largo)").isSelected());
		context.setRequestsFinancing(contextCheckboxes.get("PF (Solicita Financiación)").isSelected());
		context.setFreeShipping(contextCheckboxes.get("EG (Envío Gratuito)").isSelected());
		context.setRestrictedReturnPolicy(contextCheckboxes.get("DR (Devolución Restringida)").isSelected());
		context.setExtendedWarranty(contextCheckboxes.get("GE (Garantía Extendida)").isSelected());

		resultArea.setText("--- Ejecutando Reglas ---\n");
		PricingDecision decision = pricingService.execute(context);

		StringBuilder result = new StringBuilder();
		result.append("--------------------------------------------------\n");
		result.append("   SKU: ").append(decision.getSku()).append("\n");
		result.append("--------------------------------------------------\n");
		result.append("   Acción | ↑P Aumentar Precio:   ").append(decision.isIncreasePrice() ? "[SÍ]" : "[NO]").append("\n");
		result.append("   Acción | ↓P Disminuir Precio:  ").append(decision.isDecreasePrice() ? "[SÍ]" : "[NO]").append("\n");
		result.append("   Acción | AD Aplicar Descuento: ").append(decision.isApplyDiscount() ? "[SÍ]" : "ÑNO]").append("\n");
		result.append("   Acción | ¬AD Veto Descuento:   ").append(decision.isRemoveDiscount() ? "[SÍ]" : "[NO]").append("\n");
		result.append("--------------------------------------------------\n");
		result.append("   Reglas Disparadas:\n");
		if (decision.getRulesFired().isEmpty()) {
			result.append("   - Ninguna acción significativa disparada.\n");
		} else {
			for (String rule : decision.getRulesFired()) {
				result.append("   - ").append(rule).append("\n");
			}
		}
		result.append("--------------------------------------------------\n");

		resultArea.setText(result.toString());
	}

}