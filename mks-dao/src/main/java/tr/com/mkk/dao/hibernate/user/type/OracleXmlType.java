package tr.com.mkk.dao.hibernate.user.type;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.hibernate.HibernateException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.usertype.UserType;

import oracle.sql.OPAQUE;
import oracle.xdb.XMLType;

public class OracleXmlType implements UserType, Serializable {

	private static final long serialVersionUID = 2308230823023l;
	private static final Class<?> returnedClass = String.class;
	private static final int[] SQL_TYPES = { oracle.xdb.XMLType._SQL_TYPECODE };

	public int[] sqlTypes() {
		return SQL_TYPES;
	}

	public Class<?> returnedClass() {
		return returnedClass;
	}

	public int hashCode(Object _obj) {
		return _obj.hashCode();
	}

	@Override
	public Serializable disassemble(Object value) throws HibernateException {
		try {
			return (Serializable) value;
		}
		catch (Exception e) {
			throw new HibernateException("Could not disassemble Document to Serializable", e);
		}
	}

	@Override
	public Object assemble(Serializable cached, Object owner) throws HibernateException {

		try {
			return (String) cached;
		}
		catch (Exception e) {
			throw new HibernateException("Could not assemble String to Document", e);
		}
	}

	public Object replace(Object _orig, Object _tar, Object _owner) {
		return deepCopy(_orig);
	}

	public boolean equals(Object arg0, Object arg1)
	        throws HibernateException {
		if (arg0 == null && arg1 == null)
			return true;
		else if (arg0 == null && arg1 != null)
			return false;
		else if (arg0 != null)
			return arg0.equals(arg1);
		else
			return false;
	}

	public Object deepCopy(Object value) throws HibernateException {
		if (value == null)
			return null;
		else
			return value;
	}

	public boolean isMutable() {
		return false;
	}

	@Override
	public Object nullSafeGet(ResultSet rs, String[] names, SharedSessionContractImplementor session, Object owner) throws HibernateException, SQLException {
		XMLType xmlType = null;
		String returnValue = null;
		try {
			OPAQUE opaque = (OPAQUE) rs.getObject(names[0]);
			if (opaque != null) {
				xmlType = XMLType.createXML(opaque);
				if (xmlType != null)
					returnValue = xmlType.getStringVal();
			}
		}
		finally {
			if (null != xmlType) {
				xmlType.close();
			}
		}
		return returnValue;
	}

	@Override
	public void nullSafeSet(PreparedStatement st, Object value, int index, SharedSessionContractImplementor session) throws HibernateException, SQLException {
		try {
			XMLType xmlType = null;
			if (value != null) {
				xmlType = XMLType.createXML(st.getConnection(), (String) value);
			}
			st.setObject(index, xmlType);
		}
		catch (Exception e) {
			throw new SQLException("Could not convert String to XML for storage: " + (String) value, e);
		}
	}
}