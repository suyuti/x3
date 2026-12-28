package tr.com.mkk.ksp.common.menu;

import java.io.Serializable;
import java.util.Comparator;

import tr.com.mkk.ksp.common.menu.orm.MkkMenu;

/**
 * @author bsavurur
 *
 * 
 */
public final class MKKMenuSequenceComparator implements Comparator, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6431085158867893989L;

	/**
	 * 
	 */
	public MKKMenuSequenceComparator() {
		super();

	}

	public int compare(Object o1, Object o2) {
		MkkMenu menu1 = (MkkMenu) o1;
		MkkMenu menu2 = (MkkMenu) o2;

		return menu1.getSequenceNo().compareTo(menu2.getSequenceNo());
	}

}
