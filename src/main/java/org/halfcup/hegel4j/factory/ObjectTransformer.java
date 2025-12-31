/**
 * 
 */
package org.halfcup.hegel4j.factory;

/**
 * @author Stas Pozdnyakov
 *
 */
public interface ObjectTransformer {
	
	Object transform(Object target,Class toClass);
	
}
