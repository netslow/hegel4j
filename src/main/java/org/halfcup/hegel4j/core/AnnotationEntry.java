/**
 * 
 */
package org.halfcup.hegel4j.core;

import java.lang.reflect.Field;

import org.halfcup.hegel4j.Dialectic;

/**
 * @author Stas Pozdnyakov
 *
 */
public class AnnotationEntry {

	private Class clazz;
	
	private Dialectic dvar;
	
	private Field field;

	public AnnotationEntry(Class clazz, Dialectic dvar, Field field) {
		super();
		this.clazz = clazz;
		this.dvar = dvar;
		this.field = field;
	}

	public Class getClazz() {
		return clazz;
	}

	public Dialectic getAnnt() {
		return dvar;
	}

	public Field getField() {
		return field;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((clazz == null) ? 0 : clazz.hashCode());
		result = prime * result + ((dvar == null) ? 0 : dvar.hashCode());
		result = prime * result + ((field == null) ? 0 : field.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AnnotationEntry other = (AnnotationEntry) obj;
		if (clazz == null) {
			if (other.clazz != null)
				return false;
		} else if (!clazz.equals(other.clazz))
			return false;
		if (dvar == null) {
			if (other.dvar != null)
				return false;
		} else if (!dvar.equals(other.dvar))
			return false;
		if (field == null) {
			if (other.field != null)
				return false;
		} else if (!field.equals(other.field))
			return false;
		return true;
	}
	
	
}
