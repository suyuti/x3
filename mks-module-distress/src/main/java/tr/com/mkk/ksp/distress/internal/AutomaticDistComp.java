
package tr.com.mkk.ksp.distress.internal;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Comparator;

import tr.com.mkk.ksp.common.intface.KSPConstants;

/**
 * Otomatik haciz için yazılmış yardımcı bir sınıftır.
 */
public class AutomaticDistComp implements Comparator<Object>, Serializable {

	private static final long serialVersionUID = 1L;

	public AutomaticDistComp() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	public int compare(Object o1, Object o2) {

		AutomaticDistress input1 = (AutomaticDistress) o1;
		AutomaticDistress input2 = (AutomaticDistress) o2;
		boolean isFirstAddDefBanned = false, isSecondAddDefBanned = false;
		if (input1.getAddDefPriority().compareTo(new BigDecimal(5)) == 0 && input2.getAddDefPriority().compareTo(new BigDecimal(5)) != 0)
			isFirstAddDefBanned = true;
		if (input1.getAddDefPriority().compareTo(new BigDecimal(5)) != 0 && input2.getAddDefPriority().compareTo(new BigDecimal(5)) == 0)
			isSecondAddDefBanned = true;

		if ((!isFirstAddDefBanned && !isSecondAddDefBanned) || (isFirstAddDefBanned && isSecondAddDefBanned)) {
			if (input1.getCsdSubAccPriority().compareTo(input2.getCsdSubAccPriority()) == 1)
				return 1;
			else if (input1.getCsdSubAccPriority().compareTo(input2.getCsdSubAccPriority()) == -1)
				return -1;
			else {
				if (input1.getCsdSubAcc().equals(KSPConstants.HACZ) && input2.getCsdSubAcc().equals(KSPConstants.HACZ)) {
					if (input1.getDistInfoCount() > input2.getDistInfoCount())
						return 1;
					else if (input1.getDistInfoCount() < input2.getDistInfoCount())
						return -1;
					else {
						if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == 1)
							return 1;
						else if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == -1)
							return -1;
						else {
							if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == 1)
								return 1;
							else if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == -1)
								return -1;
							else {
								if (input1.getTlValue().compareTo(input2.getTlValue()) == 1)
									return -1;
								else if (input1.getTlValue().compareTo(input2.getTlValue()) == -1)
									return 1;
								else {
									if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == 1)
										return 1;
									else if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == -1)
										return -1;
									else {
										if (input1.getIsin().compareTo(input2.getIsin()) == 1)
											return 1;
										else if (input1.getIsin().compareTo(input2.getIsin()) == -1)
											return -1;
										else
											return 0;
									}
								}
							}
						}
					}
				}
				else {
					if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == 1)
						return 1;
					else if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == -1)
						return -1;
					else {
						if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == 1)
							return 1;
						else if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == -1)
							return -1;
						else {
							if (input1.getTlValue().compareTo(input2.getTlValue()) == 1)
								return -1;
							else if (input1.getTlValue().compareTo(input2.getTlValue()) == -1)
								return 1;
							else {
								if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == 1)
									return 1;
								else if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == -1)
									return -1;
								else {
									if (input1.getIsin().compareTo(input2.getIsin()) == 1)
										return 1;
									else if (input1.getIsin().compareTo(input2.getIsin()) == -1)
										return -1;
									else
										return 0;
								}
							}
						}
					}
				}
			}
		}
		else if (isFirstAddDefBanned && !isSecondAddDefBanned) {
			if (!input1.getCsdSubAcc().equals(KSPConstants.HACZ) && input2.getCsdSubAcc().equals(KSPConstants.HACZ)) {
				return -1;
			}
			else if (input1.getCsdSubAcc().equals(KSPConstants.HACZ) && input2.getCsdSubAcc().equals(KSPConstants.HACZ)) {
				if (input1.getDistInfoCount() > input2.getDistInfoCount())
					return 1;
				else if (input1.getDistInfoCount() < input2.getDistInfoCount())
					return -1;
				else {
					if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == 1)
						return 1;
					else if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == -1)
						return -1;
					else {
						if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == 1)
							return 1;
						else if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == -1)
							return -1;
						else {
							if (input1.getTlValue().compareTo(input2.getTlValue()) == 1)
								return -1;
							else if (input1.getTlValue().compareTo(input2.getTlValue()) == -1)
								return 1;
							else {
								if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == 1)
									return 1;
								else if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == -1)
									return -1;
								else {
									if (input1.getIsin().compareTo(input2.getIsin()) == 1)
										return 1;
									else if (input1.getIsin().compareTo(input2.getIsin()) == -1)
										return -1;
									else
										return 0;
								}
							}
						}
					}
				}
			}
			else {
				return 1;
			}
		}
		else if (!isFirstAddDefBanned && isSecondAddDefBanned) {
			if (input1.getCsdSubAcc().equals(KSPConstants.HACZ) && !input2.getCsdSubAcc().equals(KSPConstants.HACZ)) {
				return 1;
			}
			else if (input1.getCsdSubAcc().equals(KSPConstants.HACZ) && input2.getCsdSubAcc().equals(KSPConstants.HACZ)) {
				if (input1.getDistInfoCount() > input2.getDistInfoCount())
					return 1;
				else if (input1.getDistInfoCount() < input2.getDistInfoCount())
					return -1;
				else {
					if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == 1)
						return 1;
					else if (input1.getSecurityTypePriority().compareTo(input2.getSecurityTypePriority()) == -1)
						return -1;
					else {
						if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == 1)
							return 1;
						else if (input1.getAddDefPriority().compareTo(input2.getAddDefPriority()) == -1)
							return -1;
						else {
							if (input1.getTlValue().compareTo(input2.getTlValue()) == 1)
								return -1;
							else if (input1.getTlValue().compareTo(input2.getTlValue()) == -1)
								return 1;
							else {
								if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == 1)
									return 1;
								else if (input1.getCsdMbrId().compareTo(input2.getCsdMbrId()) == -1)
									return -1;
								else {
									if (input1.getIsin().compareTo(input2.getIsin()) == 1)
										return 1;
									else if (input1.getIsin().compareTo(input2.getIsin()) == -1)
										return -1;
									else
										return 0;
								}
							}
						}
					}
				}
			}
			else {
				return -1;
			}
		}
		else {
			return 0;
		}
	}

}
