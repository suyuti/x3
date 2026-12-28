package tr.com.mkk.ksp.account.mernis;

import java.util.List;

/**
 * @author merden Mernis Interface
 *
 */
public interface MernisService {

	Person getPerson(long mernis) throws Exception;

	Person[] getPerson(List mernis) throws Exception;

	ForeignPerson getForeignPerson(long mernis) throws Exception;

	ForeignPerson[] getForeignPerson(List mernis) throws Exception;

}
