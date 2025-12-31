/**
 * 
 */
package org.halfcup.hegel4j.core;

import java.lang.reflect.Field;

import net.sf.cglib.proxy.Enhancer;

import org.halfcup.hegel4j.Dialectic;


/**
 * @author Stas Pozdnyakov
 * 
 */
public class DProxy {

	
	private DProxy(){}
	
	
	public static void analizeDialectic(Class clazz){
		if(!DVarContainer.getInstance().contains(clazz)){
			for(Field field:clazz.getDeclaredFields()){
				if(field.isAnnotationPresent(Dialectic.class)){
					DVarContainer.getInstance().add(clazz, field, field.getAnnotation(Dialectic.class));
				}
			}
		}
	}
	
	private static Class getSimpleType(Class clazz){
		if(clazz.equals(Integer.class)){
			return Integer.TYPE;
		}else if(clazz.equals(Boolean.class)){
			return Boolean.TYPE;
		}else if(clazz.equals(Float.class)){
			return Float.TYPE;
		}else if(clazz.equals(Long.class)){
			return Long.TYPE;
		}else if(clazz.equals(Double.class)){
			return Double.TYPE;
		}else{
			return clazz;
		}
	}
	
	private static Class[] getTypes(Object[] args){
		Class[] result = new Class[args.length];
		for(int i=0;i<args.length;i++){
			result[i] = getSimpleType(args[i].getClass());
			
		}
		return result;
	}
	public static Object newInstance(Class clazz,Object[] args,Object target) {
		try {
			Enhancer e = new Enhancer();
			e.setCallback(new ProxyMethodInterceptor(target));
			e.setSuperclass(clazz);			
			return e.create(getTypes(args),args);
		} catch (Throwable e) {
			e.printStackTrace();
			throw new Error(e.getMessage());
		}
	}
}
