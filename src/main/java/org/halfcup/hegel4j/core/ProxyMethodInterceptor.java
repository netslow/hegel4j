/**
 * 
 */
package org.halfcup.hegel4j.core;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import org.halfcup.hegel4j.Dialectic;
import org.halfcup.hegel4j.factory.ObjectTransformer;
import org.halfcup.hegel4j.factory.SimpleObjectTransformer;

public class ProxyMethodInterceptor implements MethodInterceptor {
	
		private static final ExpressionValidator exprValidator = new ExpressionValidator();
		
		private Object object;
		
		public ProxyMethodInterceptor(Object object){
			this.object = object;
		}
		public void setTarget(Object target){
			this.object = target;
		}
		
		protected ObjectTransformer getTransformer(Dialectic annot){
			try {
				return (ObjectTransformer)annot.transformer().getConstructor(null).newInstance(null);
			}catch (Exception e) {
				return new SimpleObjectTransformer();
			}
		}
		
	    public Object intercept(Object object2, Method method, Object[] args, MethodProxy methodProxy) throws Throwable {
	    	Object result = methodProxy.invokeSuper(object2,args);
	    	
	    	if(method.getName().startsWith("get")){
	    		Class sourceClass = method.getDeclaringClass();
	    		if(DVarContainer.getInstance().contains(sourceClass)){
	    			Method targetMethod = object.getClass().getDeclaredMethod(method.getName(), method.getParameterTypes());
	    			if(targetMethod!=null){
	    				return targetMethod.invoke(object, args);
	    			}
	    		}
	    	}else
	    	if(method.getName().startsWith("set")){
	    		Class sourceClass = object.getClass();
	    		
	    		String propertyName = method.getName().substring("set".length());
	    		propertyName = propertyName.toLowerCase();
//	    		Dialectic annot = DVarContainer.getInstance().getAnnotation(sourceClass,propertyName).get(0);
	    		for(Dialectic annot:DVarContainer.getInstance().getAnnotation(sourceClass,propertyName)){
		    		if(annot!=null && !annot.target().equals(object.getClass())){
		    	        try {
		    	        	if(method.getDeclaringClass().equals(object.getClass())){
		    	        		method.invoke(object, args);
		    	        	}else{
		    	        		Method targetMethod = object.getClass().getDeclaredMethod(method.getName(), method.getParameterTypes());
		    	        		if(targetMethod!=null){
		    	        			targetMethod.invoke(object, args);
		    	        		}
		    	        	}
		    				Field field = object.getClass().getDeclaredField(propertyName);
		    				field.setAccessible(true);
		    				Object fieldValue = field.get(object);
		    				if(exprValidator.validate(annot.expr(), fieldValue)){
//								this.object = new SimpleObjectTransformer().transform(object, annot.target());
								this.object = getTransformer(annot).transform(object, annot.target());
								DProxy.analizeDialectic(object.getClass());
								return result;
		    				}
		    				
		    			} catch (IllegalArgumentException e) {
		    				e.printStackTrace();
		    			} catch (IllegalAccessException e) {
		    				e.printStackTrace();
		    			}
		    			catch (NoSuchFieldException e) {
		    				e.printStackTrace();
		    			}
		            }
	    		}
	    	}
	        return result; 
	    } 
	}