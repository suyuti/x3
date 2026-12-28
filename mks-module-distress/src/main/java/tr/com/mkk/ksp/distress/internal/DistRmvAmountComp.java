package tr.com.mkk.ksp.distress.internal;

import java.io.Serializable;
import java.util.Comparator;

public class DistRmvAmountComp implements Comparator<Object>, Serializable {

	private static final long serialVersionUID = 1L;

	public DistRmvAmountComp() {
		super();
	}

	public int compare(Object o1, Object o2) {
		DistRmv firstDistRmv = (DistRmv) o1;
		DistRmv secondDistRmv = (DistRmv) o2;

		if (firstDistRmv.getAmount().compareTo(secondDistRmv.getAmount()) > 0)
			return -1;
		else if (firstDistRmv.getAmount().compareTo(secondDistRmv.getAmount()) < 0)
			return 1;
		else
			return 0;
	}

}
