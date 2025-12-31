/**
 * 
 */
package org.halfcup.hegel4j.factory;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;


/**
 * @author Stas Pozdnyakov
 *
 */
public class SimpleObjectTransformer implements ObjectTransformer {
	
	/**
	 * Returns default value for specified type
	 * @param type
	 * @return default value
	 */
	protected Object getDefaultValue(Type type){
		if(type.equals(Integer.TYPE)){
			return -1;
		}else if(type.equals(Double.TYPE)){
			return -1;
		}else if(type.equals(Long.TYPE)){
			return -1;
		}else if(type.equals(Float.TYPE)){
			return -1;
		}else{
			return null;
		}
	}
	/**
	 * Returns array of default values for specified array of types 
	 * @param types
	 * @return
	 */
	protected Object[] getDefaultValues(Type[] types){
		Object[] values = new Object[types.length];
		for(int i=0;i<types.length;i++){
			values[i] = getDefaultValue(types[i]);
		}
		return values;
	}
	
	/**
	 * Transforms 
	 * @param target
	 * @param toClass
	 * @return
	 */
	public Object transform(Object target,Class toClass){
		Constructor[] constructors = toClass.getConstructors();
		Object resultObj = null;
		for(Constructor ctr:constructors){
			try {
				if(resultObj==null){
					resultObj = ctr.newInstance(getDefaultValues(ctr.getGenericParameterTypes()));
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(resultObj!=null){
			for(Method m:target.getClass().getDeclaredMethods()){
				try {
					if(m.getName().startsWith("get")){				
						Object beanValue = m.invoke(target, null);
						Method setMethod = getMethod("set"+m.getName().substring("get".length()), toClass);
						if(setMethod!=null){
							setMethod.invoke(resultObj,beanValue);
						}
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return resultObj;
	}
	
	protected Method getMethod(String name,Class clazz){
		for(Method method:clazz.getDeclaredMethods()){
			if(method.getName().equalsIgnoreCase(name)){
				return method;
			}
		}
		return null;
	}
}
