package tr.com.mkk.ksp.commonprocess.internal.component;

import java.util.List;

import tr.com.mkk.ksp.common.AuroraSessionUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MKSComponent {

	private MKSComponentType componentType;
	private String id;
	private String bounds;
	private String font;
	private String defaultValue;
	private boolean readOnly;
	private boolean visible;
	private List<MKSComponentAction> actionList;

	public MKSComponent(MKSComponentType componentType, String id, String bounds, String defaultValue) {
		this(componentType, id, bounds, null, defaultValue, true, false);
	}

	public MKSComponent(MKSComponentType componentType, String id, String bounds, String font, String defaultValue, boolean visible, boolean readOnly) {
		this(componentType, id, bounds, font, defaultValue, visible, readOnly, null);
	}

	public MKSComponent(MKSComponentType componentType, String id, String bounds, String font, String defaultValue, boolean visible, boolean readOnly, List<MKSComponentAction> actionList) {
		super();

		try {
			if(defaultValue != null) {
				if (defaultValue.contains("getLoginMember"))
					defaultValue = AuroraSessionUtil.getAuroraSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID);
				if (defaultValue.contains("getLoginUser"))
					defaultValue = AuroraSessionUtil.getAuroraSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE);
				if (defaultValue.contains("sysDate"))
					defaultValue = new MKKDateTime().toDateString();
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
		}
		
		this.componentType = componentType;
		this.id = id;
		this.font = font;
		this.bounds = bounds;
		this.defaultValue = defaultValue;
		this.readOnly = readOnly;
		this.visible = visible;
		this.actionList = actionList;
	}

	public MKSComponentType getComponentType() {
		return componentType;
	}

	public void setComponentType(MKSComponentType componentType) {
		this.componentType = componentType;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getBounds() {
		return bounds;
	}

	public void setBounds(String bounds) {
		this.bounds = bounds;
	}

	public List<MKSComponentAction> getActionList() {
		return actionList;
	}

	public void setActionList(List<MKSComponentAction> actionList) {
		this.actionList = actionList;
	}

	public String getFont() {
		return font;
	}

	public void setFont(String font) {
		this.font = font;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public boolean isReadOnly() {
		return readOnly;
	}

	public void setReadOnly(boolean readOnly) {
		this.readOnly = readOnly;
	}

	public boolean isVisible() {
		return visible;
	}

	public void setVisible(boolean visible) {
		this.visible = visible;
	}
}